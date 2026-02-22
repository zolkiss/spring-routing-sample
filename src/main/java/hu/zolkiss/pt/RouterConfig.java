package hu.zolkiss.pt;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.web.servlet.function.RequestPredicates.path;

@Configuration
public class RouterConfig {
    @Bean
    public RouterFunction<ServerResponse> testEndpoints() {
        return RouterFunctions.route()
                .path("/rootPath", customizer -> customizer
                        .GET("/subPathOne", request -> ServerResponse.ok().build())
                        .GET("/subPathTwo", request -> ServerResponse.ok().build()))
                .build();

    }

    @Bean
    public RouterFunction<ServerResponse> testAlternative() {
        return RouterFunctions.route()
                .nest(path("/altPath"), customizer -> customizer
                        .GET("/subPathOne", request -> ServerResponse.ok().build())
                        .GET("/subPathTwo", request -> ServerResponse.ok().build()))
                .build();

    }
}
