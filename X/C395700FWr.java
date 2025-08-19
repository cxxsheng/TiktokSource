package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395700FWr {
    public static void LIZ(Context context, String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intent intent = new Intent(context, (Class<?>) GroupAIManageActivity.class);
        intent.putExtra("conversation_id", conversationId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
