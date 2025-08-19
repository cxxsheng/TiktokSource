package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0VEL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VEL {
    public static boolean LIZ(Context context) {
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.ss.android.ugc.aweme.lite", 0) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.app50", "isdylins3", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZIZ(Context context) {
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.ss.android.ugc.aweme", 0) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.app50", "ismaidou2ins3", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
