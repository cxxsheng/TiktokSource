package com.bytedance.android.livesdk.floatwindow;

import X.C02UJ;
import X.C442650HHg;
import X.C940200aSt;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;

/* loaded from: classes35.dex */
public class PermissionUtil {
    public static String getMiuiVersion() {
        return C02UJ.LIZ("ro.miui.ui.version.name");
    }

    public static String LIZIZ() {
        return C442650HHg.LIZ().getPackageName();
    }

    public static void LIZJ(Context context) {
        LJFF(context, "android.settings.APPLICATION_DETAILS_SETTINGS");
    }

    public static void jumpPipPermissionPage(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            LJFF(context, "android.settings.PICTURE_IN_PICTURE_SETTINGS");
        } else {
            LJ(context);
        }
    }

    public static boolean hasOverlayPermission(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return Settings.canDrawOverlays(context);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fl.PermissionUtil", "haove1pe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean hasPipPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                if (((AppOpsManager) context.getSystemService("appops")).checkOpNoThrow("android:picture_in_picture", Binder.getCallingUid(), context.getApplicationContext().getPackageName()) != 0) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.fl.PermissionUtil", "hasPipPermission", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void jumpOverlayPermissionPage(Context context) {
        if (new SSettingKey<Boolean>() { // from class: X.0Oli
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("91101186", null, null);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LJFF(context, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
        } else {
            LJ(context);
        }
    }

    public static boolean canBackgroundStart(Context context) {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (str.equals("Xiaomi")) {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
                Class<?> cls = appOpsManager.getClass();
                Class<?> cls2 = Integer.TYPE;
                if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod("checkOpNoThrow", cls2, cls2, String.class), appOpsManager, new Object[]{10021, Integer.valueOf(Process.myUid()), context.getPackageName()})).intValue() != 0) {
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.fl.PermissionUtil", "canbastfoxi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatwindow.PermissionUtil.LJ(android.content.Context):void");
    }

    public static boolean LIZLLL(Context context, Intent intent) {
        if (context != null) {
            try {
                if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.fl.PermissionUtil", "isint19acval", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void LJFF(Context context, String str) {
        Intent intent = new Intent(str);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        try {
            if (LIZLLL(context, intent)) {
                C940200aSt.LIZ(intent);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fl.PermissionUtil", "repe", "java/lang/Exception", ProfileManager.VERSION);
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
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatwindow.PermissionUtil.LIZ(java.lang.String, android.content.Context):void");
    }
}
