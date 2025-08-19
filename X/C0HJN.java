package X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;

/* renamed from: X.0HJN, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HJN {
    public static boolean LIZJ() {
        try {
            String str = Build.BRAND;
            if (StringUtils.isEmpty(str) || !str.toLowerCase().startsWith("oppo")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("oppo")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean LIZLLL() {
        try {
            String str = Build.BRAND;
            if (StringUtils.isEmpty(str) || !str.toLowerCase().startsWith("vivo")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("vivo")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean LIZIZ(Context context, String str) {
        if (context == null || StringUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, ViewCompat.MEASURED_STATE_TOO_SMALL) == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void LJ(Context context, String str) {
        if (context != null && !StringUtils.isEmpty(str)) {
            try {
                Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str);
                intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
            } catch (Exception unused) {
            }
        }
    }

    public static Intent LIZ(Context context, String str) {
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str);
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
            return intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
        }
        if (!intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.setPackage(null);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(2097152);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
        return intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
    }
}
