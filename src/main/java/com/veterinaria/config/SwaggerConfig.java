package com.veterinaria.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SwaggerConfig {
    private static final String ESQUEMA_JWT ="bearerAuth" ;

    @Bean
    public OpenAPI customOpenAPI(){
        return new OpenAPI()
            .info(new Info()
                    .title("API 2026 Servicios Veterinarios")
                    .version("1.0")
                    .description("Documentacion de la API para registro de mascotas, productos, ventas y usuarios"))
                    // Habilita el boton Authorize en Swagger UI para enviar el token JWT.
                    .addSecurityItem(new SecurityRequirement().addList(ESQUEMA_JWT))
                    .components(new Components().addSecuritySchemes(ESQUEMA_JWT,
                        new SecurityScheme()
                                .name(ESQUEMA_JWT)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}