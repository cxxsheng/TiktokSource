package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.content.PermissionChecker;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19591111e6 {
    public static final RenamedSimpleArrayMap<String, Integer> LIZ;

    public static String LIZIZ() {
        String packageName = C936210aMS.LIZ.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    static {
        RenamedSimpleArrayMap<String, Integer> renamedSimpleArrayMap = new RenamedSimpleArrayMap<>(8);
        LIZ = renamedSimpleArrayMap;
        renamedSimpleArrayMap.put("com.android.voicemail.permission.ADD_VOICEMAIL", 14);
        renamedSimpleArrayMap.put("android.permission.BODY_SENSORS", 20);
        renamedSimpleArrayMap.put("android.permission.READ_CALL_LOG", 16);
        renamedSimpleArrayMap.put("android.permission.READ_EXTERNAL_STORAGE", 16);
        renamedSimpleArrayMap.put("android.permission.USE_SIP", 9);
        renamedSimpleArrayMap.put("android.permission.WRITE_CALL_LOG", 16);
        renamedSimpleArrayMap.put("android.permission.SYSTEM_ALERT_WINDOW", 23);
        renamedSimpleArrayMap.put("android.permission.WRITE_SETTINGS", 23);
    }

    public static void LIZJ(Context context) {
        LJI(context, "android.settings.APPLICATION_DETAILS_SETTINGS");
    }

    @JvmStatic
    public static final boolean LIZLLL(Context context) {
        boolean zCanDrawOverlays = false;
        if (context == null) {
            return false;
        }
        try {
            zCanDrawOverlays = Settings.canDrawOverlays(context);
            return zCanDrawOverlays;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.PermissionUtils", "haove1pe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return zCanDrawOverlays;
        }
    }

    public static boolean LJFF(Context context, Intent intent) {
        if (context != null) {
            try {
                if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.PermissionUtils", "isint19acval", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(Context context, String... permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (String str : permissions) {
            RenamedSimpleArrayMap<String, Integer> renamedSimpleArrayMap = LIZ;
            Intrinsics.checkNotNull(renamedSimpleArrayMap);
            Integer num = renamedSimpleArrayMap.get(str);
            if ((num != null && Build.VERSION.SDK_INT < num.intValue()) || PermissionChecker.LIZIZ(context, str) == 0) {
                try {
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.PermissionUtils", "hasSelfPermission", "java/lang/RuntimeException", ProfileManager.VERSION);
                }
            }
            return false;
        }
        return true;
    }

    public static void LJI(Context context, String str) {
        Intent intent = new Intent(str);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        try {
            if (LJFF(context, intent)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.PermissionUtils", "repe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r23, android.content.Context r24) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19591111e6.LIZ(java.lang.String, android.content.Context):void");
    }
}
