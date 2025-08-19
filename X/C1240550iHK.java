package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0iHK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240550iHK {
    public static volatile boolean LIZ;
    public static final Object LIZIZ = new Object();

    public static void LIZIZ() {
        if (!LIZ) {
            Object obj = LIZIZ;
            synchronized (obj) {
                LIZ = true;
                obj.notifyAll();
            }
        }
    }

    public static void LIZ() {
        if (!LIZ) {
            Object obj = LIZIZ;
            synchronized (obj) {
                if (!LIZ) {
                    try {
                        obj.wait();
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ens1", "ensloa2", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
