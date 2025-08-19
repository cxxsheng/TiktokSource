package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;

/* renamed from: X.102S, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C102S {
    public static final long LIZ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        Long lValueOf = Long.valueOf(timeManager.getCurrentTime());
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return System.currentTimeMillis();
    }

    public static final long LIZIZ() {
        long jCurrentTimeMillis;
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        Long lValueOf = Long.valueOf(timeManager.getCurrentTime());
        if (lValueOf.longValue() > 0) {
            jCurrentTimeMillis = lValueOf.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return jCurrentTimeMillis / 1000;
    }
}
