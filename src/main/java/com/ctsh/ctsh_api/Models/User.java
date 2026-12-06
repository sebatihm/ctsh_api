package com.ctsh.ctsh_api.Models;

import com.ctsh.ctsh_api.Models.Enum.Role;
import com.ctsh.ctsh_api.Models.Enum.UserType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@NoArgsConstructor
public class User {
  @Id @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
  @Getter @Setter
  private String uuid;

  @Getter @Setter
  @Column(nullable = false)
  private String name;

  @Getter @Setter
  @Column(nullable = false, unique = true)
  private String email;
  
  @Getter @Setter
  @Column(nullable = false)
  private String password;

  @Enumerated(EnumType.STRING)
  @Getter @Setter
  @Column(nullable = false, length = 20)
  private UserType userType;

  @Enumerated(EnumType.STRING)
  @Getter @Setter
  @Column(nullable = false, length = 20)
  private Role role;

  @Getter @Setter
  @Column(nullable = false)
  private String profilePicture;

  public User(String uuid, String name, String email, String password, Role role, String profilePicture) {
    this.uuid = uuid;
    this.name = name;
    this.email = email;
    this.password = password;
    this.role = role;
    this.profilePicture = profilePicture;
  }

}