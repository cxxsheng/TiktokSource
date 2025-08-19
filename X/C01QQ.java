package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.01QQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QQ {
    public static long LIZ(String str) {
        if (str != null && str.length() != 0) {
            try {
                return Long.parseLong(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.ValueConvertUtil", "convertStringToLong", "java/lang/Exception", ProfileManager.VERSION);
                return -1L;
            }
        }
        return -1L;
    }
}
