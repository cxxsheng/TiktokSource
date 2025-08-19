package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.consult.activity.IMConsultListActivity;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0yLF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858020yLF {
    @JvmStatic
    public static void LIZ(Context context, int i, String str, String str2) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) IMConsultListActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("key_role", i);
        if (C1748690vUu.LIZ(str) && C1748690vUu.LIZ(str2)) {
            intent.putExtra("key_sp_uid", str);
            intent.putExtra("key_sp_sec_uid", str2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
