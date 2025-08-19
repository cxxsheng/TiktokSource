package X;

import com.bytedance.ies.abmock.datacenter.plugin.BaseConfigPlugin;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02EI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EI {
    public static C02EI LIZIZ;
    public final Map<BaseConfigPlugin, Boolean> LIZ = new ConcurrentHashMap();

    public static C02EI LIZ() {
        if (LIZIZ == null) {
            synchronized (C02EI.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C02EI();
                }
            }
        }
        return LIZIZ;
    }
}
