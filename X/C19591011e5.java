package X;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11e5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19591011e5 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        return C840820Wrt.LIZJ().getPackageName();
    }

    public static void LIZJ(Context context) {
        LJII(context, "android.settings.APPLICATION_DETAILS_SETTINGS");
    }

    public static boolean LIZLLL(Context context) {
        boolean zCanDrawOverlays = false;
        if (context == null) {
            return false;
        }
        try {
            zCanDrawOverlays = Settings.canDrawOverlays(context);
            return zCanDrawOverlays;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fl.flo3", "haove1pe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return zCanDrawOverlays;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean LJI(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = Build.MANUFACTURER;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1678088054:
                    if (str2.equals("Coolpad")) {
                        LIZ("com.yulong.android.security:remote", context);
                        return true;
                    }
                    break;
                case -1675632421:
                    if (str2.equals("Xiaomi")) {
                        try {
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                            Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"ro.miui.ui.version.name"});
                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
                            str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fl.flo3", "gpro4", "java/lang/Exception", ProfileManager.VERSION);
                            str = "";
                        }
                        Intent intent = new Intent();
                        if (!Intrinsics.areEqual("V6", str) && !Intrinsics.areEqual("V7", str)) {
                            if (!Intrinsics.areEqual("V8", str) && !Intrinsics.areEqual("V9", str) && !Intrinsics.areEqual("V10", str)) {
                                if (Intrinsics.areEqual("V11", str)) {
                                    LJII(context, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                                    return true;
                                }
                                LIZJ(context);
                                return true;
                            }
                            intent.setAction("miui.intent.action.APP_PERM_EDITOR");
                            intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
                            intent.putExtra("extra_pkgname", LIZIZ());
                        } else {
                            intent.setAction("miui.intent.action.APP_PERM_EDITOR");
                            intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
                            intent.putExtra("extra_pkgname", LIZIZ());
                        }
                        if (LJFF(context, intent)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                            return true;
                        }
                        return false;
                    }
                    break;
                case 2427:
                    if (str2.equals("LG")) {
                        try {
                            Intent intent2 = new Intent(LIZIZ());
                            intent2.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$AccessLockSummaryActivity"));
                            if (LJFF(context, intent2)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                                return true;
                            }
                            LIZJ(context);
                            return true;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fl.flo3", "golgman", "java/lang/Exception", ProfileManager.VERSION);
                            LIZJ(context);
                            return true;
                        }
                    }
                    break;
                case 2432928:
                    if (str2.equals("OPPO")) {
                        LIZ("com.coloros.safecenter", context);
                        return true;
                    }
                    break;
                case 2582855:
                    if (str2.equals("Sony")) {
                        try {
                            Intent intent3 = new Intent(LIZIZ());
                            intent3.setComponent(new ComponentName("com.sonymobile.cta", "com.sonymobile.cta.SomcCTAMainActivity"));
                            if (LJFF(context, intent3)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent3);
                                return true;
                            }
                            LIZJ(context);
                            return true;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fl.flo3", "goson1man", "java/lang/Exception", ProfileManager.VERSION);
                            LIZJ(context);
                            return true;
                        }
                    }
                    break;
                case 3620012:
                    if (str2.equals("vivo")) {
                        LIZ("com.bairenkeji.icaller", context);
                        return true;
                    }
                    break;
                case 74224812:
                    if (str2.equals("Meizu")) {
                        try {
                            Intent intent4 = new Intent("com.meizu.safe.security.SHOW_APPSEC");
                            intent4.addCategory("android.intent.category.DEFAULT");
                            intent4.putExtra("packageName", LIZIZ());
                            if (LJFF(context, intent4)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent4);
                                return true;
                            }
                            LIZJ(context);
                            return true;
                        } catch (ActivityNotFoundException e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fl.flo3", "gomeiman", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                            LIZJ(context);
                            return true;
                        }
                    }
                    break;
                case 1864941562:
                    if (str2.equals("samsung")) {
                        LIZJ(context);
                        return true;
                    }
                    break;
                case 2141820391:
                    if (str2.equals("HUAWEI")) {
                        try {
                            Intent intent5 = new Intent(LIZIZ());
                            intent5.setFlags(268435456);
                            intent5.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
                            if (LJFF(context, intent5)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent5);
                                return true;
                            }
                            LIZJ(context);
                            return true;
                        } catch (Exception e5) {
                            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fl.flo3", "gohua1wei1man", "java/lang/Exception", ProfileManager.VERSION);
                            LIZJ(context);
                            return true;
                        }
                    }
                    break;
            }
        }
        LIZJ(context);
        return true;
    }

    public static boolean LJFF(Context context, Intent intent) {
        if (context != null) {
            try {
                if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fl.flo3", "isint19acval", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean LJII(Context context, String str) {
        Intent intent = new Intent(str);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        try {
            if (LJFF(context, intent)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fl.flo3", "repe", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r23, android.content.Context r24) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19591011e5.LIZ(java.lang.String, android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(android.content.Context r9, kotlin.jvm.functions.Function0 r10) throws android.app.PendingIntent.CanceledException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19591011e5.LJ(android.content.Context, kotlin.jvm.functions.Function0):boolean");
    }
}
