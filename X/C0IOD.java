package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IOD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IOD {
    public static Double LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.ut.NumberUtils", "strToDoubleOrNull", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Long LIZIZ(int i, String str) {
        try {
            return Long.valueOf(Long.parseLong(str, i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.ut.NumberUtils", "strToLongOrNull", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
