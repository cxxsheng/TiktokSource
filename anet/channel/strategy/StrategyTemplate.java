package anet.channel.strategy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class StrategyTemplate {
    public final Map<String, ConnProtocol> templateMap = new ConcurrentHashMap();

    public static class a {
        public static StrategyTemplate a = new StrategyTemplate();
    }

    public static StrategyTemplate getInstance() {
        return a.a;
    }

    public ConnProtocol getConnProtocol(String str) {
        return this.templateMap.get(str);
    }

    public void registerConnProtocol(String str, ConnProtocol connProtocol) {
        if (connProtocol != null) {
            this.templateMap.put(str, connProtocol);
        }
    }
}
