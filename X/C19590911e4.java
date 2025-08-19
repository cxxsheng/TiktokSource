package X;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11e4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19590911e4 {
    public static String LIZJ() {
        return XQContext.INSTANCE.getContextSecurity().getPackageName();
    }

    public static double LIZIZ() {
        try {
            String strLIZ = C02UI.LIZ("ro.build.version.emui");
            return Double.parseDouble(strLIZ.substring(strLIZ.indexOf("_") + 1));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.per.xrb", "gemuve", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 4.0d;
        }
    }

    public static void LIZLLL(Context context) {
        LJIIIIZZ(context, "android.settings.APPLICATION_DETAILS_SETTINGS");
    }

    public static void LJ(Context context) {
        LJIIIIZZ(context, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
    }

    public static boolean LJFF(Context context) {
        boolean zCanDrawOverlays = false;
        if (context == null) {
            return false;
        }
        try {
            zCanDrawOverlays = Settings.canDrawOverlays(context);
            return zCanDrawOverlays;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.bu.fl.per.xrb", "haove1pe", "java/lang/Throwable", ProfileManager.VERSION);
            return zCanDrawOverlays;
        }
    }

    public static void LJII(Context context) {
        String str = Build.MANUFACTURER;
        str.getClass();
        switch (str) {
            case "Coolpad":
                LIZ("com.yulong.android.security:remote", context);
                break;
            case "Xiaomi":
                String strLIZ = C02UI.LIZ("ro.miui.ui.version.name");
                Intent intent = new Intent();
                if ("V5".equals(strLIZ)) {
                    String packageName = context.getPackageName();
                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", packageName, null));
                } else if (!"V6".equals(strLIZ) && !"V7".equals(strLIZ)) {
                    if (!"V8".equals(strLIZ) && !"V9".equals(strLIZ) && !"V10".equals(strLIZ)) {
                        if ("V11".equals(strLIZ)) {
                            LJ(context);
                            break;
                        } else {
                            LIZLLL(context);
                            break;
                        }
                    } else {
                        intent.setAction("miui.intent.action.APP_PERM_EDITOR");
                        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
                        intent.putExtra("extra_pkgname", LIZJ());
                    }
                } else {
                    intent.setAction("miui.intent.action.APP_PERM_EDITOR");
                    intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
                    intent.putExtra("extra_pkgname", LIZJ());
                }
                if (LJI(context, intent)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    break;
                }
                break;
            case "LG":
                try {
                    Intent intent2 = new Intent(LIZJ());
                    intent2.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$AccessLockSummaryActivity"));
                    if (LJI(context, intent2)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                        break;
                    } else {
                        LIZLLL(context);
                        break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.per.xrb", "golgmai1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZLLL(context);
                    return;
                }
            case "OPPO":
            case "oppo":
                try {
                    Intent intent3 = new Intent();
                    intent3.setFlags(268435456);
                    intent3.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent3);
                    break;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.fl.per.xrb", "gooppmai1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ("com.coloros.safecenter", context);
                    return;
                }
            case "Sony":
                try {
                    Intent intent4 = new Intent(LIZJ());
                    intent4.setComponent(new ComponentName("com.sonymobile.cta", "com.sonymobile.cta.SomcCTAMainActivity"));
                    if (LJI(context, intent4)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent4);
                        break;
                    } else {
                        LIZLLL(context);
                        break;
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.fl.per.xrb", "goson1mai1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZLLL(context);
                    return;
                }
            case "vivo":
                LIZ("com.bairenkeji.icaller", context);
                break;
            case "Meizu":
                try {
                    Intent intent5 = new Intent("com.meizu.safe.security.SHOW_APPSEC");
                    intent5.addCategory("android.intent.category.DEFAULT");
                    intent5.putExtra("packageName", LIZJ());
                    if (LJI(context, intent5)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent5);
                        break;
                    } else {
                        LIZLLL(context);
                        break;
                    }
                } catch (ActivityNotFoundException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.x.bu.fl.per.xrb", "gomeimai1", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    LIZLLL(context);
                    return;
                }
            case "samsung":
                LIZLLL(context);
                break;
            case "HUAWEI":
                try {
                    Intent intent6 = new Intent();
                    intent6.setFlags(268435456);
                    intent6.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity"));
                    if (LIZIZ() == 3.1d) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent6);
                        break;
                    } else {
                        intent6.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity"));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent6);
                        break;
                    }
                } catch (SecurityException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.x.bu.fl.per.xrb", "gohua1wei1mai1", "java/lang/SecurityException", ProfileManager.VERSION);
                    Intent intent7 = new Intent(LIZJ());
                    intent7.setFlags(268435456);
                    intent7.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
                    if (LJI(context, intent7)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent7);
                        return;
                    } else {
                        LIZLLL(context);
                        return;
                    }
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.a.x.bu.fl.per.xrb", "gohua1wei1mai1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZLLL(context);
                    return;
                }
            default:
                LIZLLL(context);
                break;
        }
    }

    public static boolean LJI(Context context, Intent intent) {
        if (context != null) {
            try {
                if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.per.xrb", "isint19acval", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void LJIIIIZZ(Context context, String str) {
        Intent intent = new Intent(str);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        try {
            if (LJI(context, intent)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.per.xrb", "repe", "java/lang/Exception", ProfileManager.VERSION);
            LJII(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r23, android.content.Context r24) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19590911e4.LIZ(java.lang.String, android.content.Context):void");
    }
}
