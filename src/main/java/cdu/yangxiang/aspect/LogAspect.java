package cdu.yangxiang.aspect;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.util.Date;

@Aspect
@Component
public class LogAspect {
    @Before("execution(* cdu.yangxiang.controller.*.*(..))")
    public void logBefore() {
        System.out.println("操作时间: " + new Date());
    }
}