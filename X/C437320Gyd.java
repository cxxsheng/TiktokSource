package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Gyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437320Gyd {
    public static boolean LIZ() {
        try {
            Runtime runtime = Runtime.getRuntime();
            if (runtime.totalMemory() - runtime.freeMemory() > runtime.maxMemory() * 0.9d) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.rep2.uti.mem8", "isLowMemory", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
