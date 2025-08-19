package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742300vKb {
    @JvmStatic
    public static void LIZ(int i, long j, Context context, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1742570vL2.LJ("enter_resource_detail_perf");
        Intent intent = new Intent(context, (Class<?>) EmojiResourcesDetailActivity.class);
        intent.putExtra("id", j);
        intent.putExtra("call_type", i);
        intent.putExtra("chat_type", str);
        intent.putExtra("is_group_chat", z);
        intent.putExtra("conversation_id", str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
