package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.12O1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12O1 {
    public static volatile long LIZ = -1;

    public static long LIZ(Context context) {
        long longVersionCode;
        if (LIZ != -1) {
            return LIZ;
        }
        PackageInfo packageInfoLIZIZ = LIZIZ(context);
        if (packageInfoLIZIZ == null) {
            LIZ = 0L;
            return LIZ;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfoLIZIZ.getLongVersionCode();
        } else {
            longVersionCode = packageInfoLIZIZ.versionCode;
        }
        LIZ = longVersionCode;
        return LIZ;
    }

    public static PackageInfo LIZIZ(Context context) {
        int i;
        if (Build.VERSION.SDK_INT >= 28) {
            i = 134217728;
        } else {
            i = 64;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.ss.android.lark", i);
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.lark.sha.LarkShareApi", "gpaci", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
