package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.promo.PromoProductFeedActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6C, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6C {
    public static void LIZ(Context context, InFeedParams param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intent intent = new Intent(context, (Class<?>) PromoProductFeedActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("inflow_feed_params", param);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
