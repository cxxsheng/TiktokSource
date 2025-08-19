package X;

import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19553211Vf {
    public static boolean LIZ(String str) {
        try {
            if (ContextCompat.checkSelfPermission(C936210aMS.LIZ.getApplicationContext(), str) != 0) {
                return false;
            }
            return true;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.ut.PermissionStateUtils", "chpe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return false;
        }
    }
}
