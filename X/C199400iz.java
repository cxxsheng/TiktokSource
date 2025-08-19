package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.00iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C199400iz {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static boolean LIZ() {
        if (!LIZ) {
            synchronized (C199400iz.class) {
                if (!LIZ) {
                    try {
                        boolean z = false;
                        if (ABManager.getInstance().getBooleanValue(true, "enable_polaris_adapter_opt", 31744, false)) {
                            z = true;
                        }
                        LIZIZ = z;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.gol24", "enaopt", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    LIZ = true;
                }
            }
        }
        return LIZIZ;
    }
}
