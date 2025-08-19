package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;

/* renamed from: X.0TFK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TFK {
    public static long LIZ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        Long lValueOf = Long.valueOf(timeManager.getCurrentTime());
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return System.currentTimeMillis();
    }
}
