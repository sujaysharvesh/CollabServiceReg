package com.example.CollabServerReg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class CollabServerRegApplication {

	public static void main(String[] args) {
		SpringApplication.run(CollabServerRegApplication.class, args);
	}

}
