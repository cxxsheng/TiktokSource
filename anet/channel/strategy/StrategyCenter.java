package anet.channel.strategy;

/* loaded from: classes3.dex */
public class StrategyCenter {
    public static volatile b instance;

    public static IStrategyInstance getInstance() {
        if (instance == null) {
            synchronized (StrategyCenter.class) {
                if (instance == null) {
                    instance = new b();
                }
            }
        }
        return instance;
    }
}
