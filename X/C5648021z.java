package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.021z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5648021z {
    public static boolean LIZ(String str, String str2) throws NumberFormatException {
        float f;
        float f2;
        try {
            f = Float.parseFloat(str);
            f2 = Float.parseFloat(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.car.w.exp20", "neespri1suf", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
        if (f2 == f || f2 <= 0.0f) {
            return false;
        }
        return true;
    }
}
