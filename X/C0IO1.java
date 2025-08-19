package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IO1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IO1 {
    public static Double LIZ(String str) {
        if (str != null && !str.equals("null")) {
            try {
                return Double.valueOf(Double.parseDouble(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.ut.NumberUtils", "strToDoubleOrNull", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
