package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439970H6y {
    public static boolean LIZ(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            if (StringUtils.isEmpty(str)) {
                return false;
            }
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ut.thi1", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.ut.thi1", "isappins2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }
}
