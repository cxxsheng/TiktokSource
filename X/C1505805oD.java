package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.GroupContentAndCollectActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05oD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1505805oD {
    public static void LIZ(Context context, int i, String conversationId, String enterFrom, String enterMethod, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intent intent = new Intent(context, (Class<?>) GroupContentAndCollectActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("container_select_index", i);
        intent.putExtra("conversation_id", conversationId);
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("enter_method", enterMethod);
        intent.putExtra("key_message_id", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
