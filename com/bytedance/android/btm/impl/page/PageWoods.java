package com.bytedance.android.btm.impl.page;

import X.C1F0T;
import X.C1F0Y;
import X.C438700H2b;
import android.app.Activity;
import com.bytedance.android.btm.api.inner.ALogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS878S0100000_47;

/* loaded from: classes47.dex */
public final class PageWoods {
    public static final ConcurrentHashMap<C438700H2b<Activity>, C1F0T> LIZ = new ConcurrentHashMap<>();

    public static void LIZIZ(C1F0T c1f0t) {
        Object objLIZ = c1f0t.c.LIZ();
        if ((objLIZ instanceof Activity) && objLIZ != null) {
            LIZ.put(new C438700H2b<>(objLIZ), c1f0t);
        }
    }

    public static C1F0T LIZ(Object obj) {
        if (obj instanceof Activity) {
            return LIZ.get(new C438700H2b(obj));
        }
        Activity activityLIZJ = C1F0Y.LIZJ(obj);
        if (activityLIZJ != null) {
            return LIZ.get(new C438700H2b(activityLIZJ));
        }
        if (obj != null) {
            ALogger.INSTANCE.btmMonitor("1108", false, null, new ALambdaS878S0100000_47(obj, 3));
            return null;
        }
        return null;
    }
}
