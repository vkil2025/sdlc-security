package com.secure.app;

import java.sql.*;

public class UserController {

    public void login(String email) throws Exception {

        Connection connection = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/testdb", "root", "password");

        // Vulnerable SQL Injection
        String query = "SELECT * FROM users WHERE email = '" + email + "'";

        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            System.out.println("User found: " + rs.getString("email"));
        }

        connection.close();
    }
}
