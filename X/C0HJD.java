package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Random;

/* renamed from: X.0HJD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJD {
    public static String LIZ(Long l) {
        new StringBuilder();
        String strValueOf = String.valueOf(l);
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        do {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(36)));
            i++;
        } while (i < 16);
        return O.C(strValueOf, Constants.ACCEPT_TIME_SEPARATOR_SERVER, stringBuffer.toString(), Constants.ACCEPT_TIME_SEPARATOR_SERVER, String.valueOf(System.currentTimeMillis()));
    }

    public static void LIZIZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(O.C("tel:", Uri.encode(str))));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.ut.ToolUtils", "stphoscr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
