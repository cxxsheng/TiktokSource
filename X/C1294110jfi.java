package X;

import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294110jfi {
    public static int LIZIZ() {
        if (!LIZ("android.permission.ACCESS_FINE_LOCATION") && !LIZ("android.permission.ACCESS_COARSE_LOCATION")) {
            return 2;
        }
        return 1;
    }

    public static boolean LIZ(String str) {
        try {
            if (ContextCompat.checkSelfPermission(C840820Wrt.LIZJ(), str) != 0) {
                return false;
            }
            return true;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.per.PermissionStateUtils", "chpe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return false;
        }
    }
}
