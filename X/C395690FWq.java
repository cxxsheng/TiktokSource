package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.ui.AccountHotsoonQQDialogActivity;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0FWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395690FWq {
    @JvmStatic
    public static void LIZ(Context context, String str) {
        if (str != null && str.length() != 0 && context != null) {
            Intent intent = new Intent(context, (Class<?>) AccountHotsoonQQDialogActivity.class);
            intent.putExtra("mobile", str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
