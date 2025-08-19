package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("LowMemStartOptimize")
/* renamed from: X.02dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C674802dT {
    public static boolean LIZ;

    @Group("默认配置")
    public static final C674902dU LIZIZ;
    public static final C674902dU LIZJ;

    static {
        C674902dU c674902dU = new C674902dU();
        LIZIZ = c674902dU;
        try {
            C674902dU c674902dU2 = (C674902dU) ABManager.getInstance().getValueSafely(true, "LowMemStartOptimize", 31744, C674902dU.class, c674902dU);
            if (c674902dU2 != null) {
                c674902dU = c674902dU2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.LowMemStartOptimizeAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c674902dU = LIZIZ;
        }
        LIZJ = c674902dU;
    }
}
