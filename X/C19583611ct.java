package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19583611ct {
    public static String LIZIZ() {
        return C11XO.LIZ().getPackageName();
    }

    public static void LIZJ(Context context) {
        LJ(context, "android.settings.APPLICATION_DETAILS_SETTINGS");
    }

    public static boolean LIZLLL(Context context, Intent intent) {
        if (context != null) {
            try {
                if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ins.OverlayPermissionUtils", "isint19acval", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void LJ(Context context, String str) {
        Intent intent = new Intent(str);
        intent.setFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        try {
            if (C11ZL.LJJIIZ() || LIZLLL(context, intent)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ins.OverlayPermissionUtils", "repe", "java/lang/Exception", ProfileManager.VERSION);
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            String message = e.getMessage();
            adEventHandler.getClass();
            AdEventHandler.LIZJ(5000, message);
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
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19583611ct.LIZ(java.lang.String, android.content.Context):void");
    }
}
