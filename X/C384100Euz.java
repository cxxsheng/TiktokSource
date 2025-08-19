package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;

/* renamed from: X.0Euz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384100Euz {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            TimeManager timeManager = TimeManager.INSTANCE;
            timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            long currentTime = timeManager.getCurrentTime();
            if (currentTime >= 1609430400000L) {
                return currentTime;
            }
        }
        return jCurrentTimeMillis;
    }
}
