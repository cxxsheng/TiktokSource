package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.SelfFansBatchOperationActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297780jld {
    public static void LIZ(Context context, String enterFrom, String previousPage, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intent intent = new Intent(context, (Class<?>) SelfFansBatchOperationActivity.class);
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("previous_page", previousPage);
        if (z) {
            intent.putExtra("from_homepage_familiar", true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
