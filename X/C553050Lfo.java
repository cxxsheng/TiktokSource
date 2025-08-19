package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553050Lfo {
    public static void LIZ(Context context, String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intent intent = new Intent(context, (Class<?>) ChatThemeSettingActivity.class);
        intent.putExtra("conversation_id", str);
        intent.putExtra("enter_from", enterFrom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
