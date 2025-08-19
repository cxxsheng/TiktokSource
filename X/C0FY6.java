package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FY6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FY6 {
    public static void LIZ(Context context, int i, String str, String str2, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intent intent = new Intent(context, (Class<?>) GroupInfoEditActivity.class);
        intent.putExtra("conversation_id", str);
        intent.putExtra("editInfo", "");
        intent.putExtra("source", str2);
        intent.putExtra("type", i);
        intent.putExtra("enter_from", enterFrom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
