package X;

import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.locate.map.BdpMapActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803310wv0 {
    public static String LIZIZ(BdpMapActivity bdpMapActivity) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(bdpMapActivity.getPackageManager(), bdpMapActivity.getPackageName(), 0).versionName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.MapUtils", "gvena", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return "";
        }
    }

    public static boolean LIZ(BdpMapActivity bdpMapActivity, String str) {
        try {
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.MapUtils", "checkApkExist", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(bdpMapActivity.getPackageManager(), str, 0) == null) {
            return false;
        }
        return true;
    }
}
