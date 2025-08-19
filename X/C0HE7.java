package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;

/* renamed from: X.0HE7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HE7 {
    public static final boolean LIZ(String str, String str2) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            try {
                byte[] bArrDecode2 = Base64.decode(str2, 0);
                if (bArrDecode == null || bArrDecode2 == null) {
                    return false;
                }
                return Arrays.equals(bArrDecode, bArrDecode2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.uti.TicketGuardUtilsKt", "base64Equals", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sd.bdticketguard.uti.TicketGuardUtilsKt", "base64Equals", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
