package X;

import android.os.Build;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442590HHa {
    public static int LIZIZ() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (!LIZ("android.permission.ACCESS_FINE_LOCATION") || !LIZ("android.permission.ACCESS_COARSE_LOCATION")) {
                return 2;
            }
        } else {
            if (LIZ("android.permission.ACCESS_FINE_LOCATION") || LIZ("android.permission.ACCESS_COARSE_LOCATION")) {
                return 1;
            }
            return 2;
        }
        return 1;
    }

    public static boolean LIZ(String str) {
        try {
            if (ContextCompat.checkSelfPermission(C442650HHg.LIZ().getApplicationContext(), str) != 0) {
                return false;
            }
            return true;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.ut.PermissionStateUtils", "chpe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return false;
        }
    }
}
