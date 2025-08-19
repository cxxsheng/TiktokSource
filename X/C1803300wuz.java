package X;

import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.map.AppbrandMapActivity;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wuz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803300wuz {
    public static String LIZIZ(AppbrandMapActivity appbrandMapActivity) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appbrandMapActivity.getPackageManager(), appbrandMapActivity.getPackageName(), 0).versionName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.ut.MapUtils", "gvena", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "MapUtils", e.getStackTrace());
            return "";
        }
    }

    public static boolean LIZ(AppbrandMapActivity appbrandMapActivity, String str) {
        try {
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.ut.MapUtils", "checkApkExist", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "MapUtils", e.getStackTrace());
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appbrandMapActivity.getPackageManager(), str, 0) == null) {
            return false;
        }
        return true;
    }
}
