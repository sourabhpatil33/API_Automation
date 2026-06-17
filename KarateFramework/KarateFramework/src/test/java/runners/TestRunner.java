package runners;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import com.intuit.karate.junit5.Karate;

class TestRunner {

    @Karate.Test
    Karate testAll() {
        return Karate.run("classpath:features/login.feature");
    }

    public static void main(String[] args) {
        Results results = Runner.path("classpath:features/login.feature").parallel(1);
        System.out.println("Scenarios passed: " + results.getScenariosPassed());
        System.out.println("Scenarios failed: " + results.getScenariosFailed());
        if (results.getFailCount() > 0) {
            System.exit(1);
        }
    }
}
