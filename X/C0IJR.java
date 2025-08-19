package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;

/* renamed from: X.0IJR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJR {
    public static boolean LIZIZ(String str) {
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        if (appContext == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appContext.getPackageManager(), str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || !packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.ToolUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZ(String str) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "use_check_app_install_v2");
        boolean z = true;
        if ((objLJIIJ instanceof Boolean) && !((Boolean) objLJIIJ).booleanValue()) {
            return LIZIZ(str);
        }
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        if (appContext == null) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appContext.getPackageManager(), str, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.ToolUtils", "isInstalledAppV2", "java/lang/Exception", ProfileManager.VERSION);
                C1160410gC4.LIZJ("ToolUtils", Log.getStackTraceString(e));
                C1156380g5Z.LIZJ(str, e.getMessage(), false);
                return false;
            }
        } else {
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
        }
        String str2 = "";
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.ToolUtils", "isInstalledAppV2", "java/lang/Throwable", ProfileManager.VERSION);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
            }
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
            str2 = "package name : " + str + " is null";
            C1160410gC4.LIZJ("ToolUtils", str2);
            z = false;
            C1156380g5Z.LIZJ(str, str2, z);
            return z;
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo == null) {
            C1160410gC4.LIZJ("ToolUtils", "package name : " + str + " is not null applicationInfo is null");
        } else {
            C1160410gC4.LIZJ("ToolUtils", "package name : " + str + " is not null enable : " + packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled);
        }
        C1156380g5Z.LIZJ(str, str2, z);
        return z;
    }

    public static boolean LIZJ(Activity activity, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(activity.getPackageManager(), str);
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.ToolUtils", "opthiapp", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    public static boolean LIZLLL(Activity activity, String str, String str2) {
        if (TextUtils.isEmpty(str) || !LIZIZ(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            LIZJ(activity, str);
        }
        Intent intent = new Intent();
        intent.setClassName(str, str2);
        intent.addFlags(268435456);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.ToolUtils", "opthiapp", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZJ(activity, str);
        }
    }
}
