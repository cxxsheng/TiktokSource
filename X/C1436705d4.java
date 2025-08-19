package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.WorkBenchDetailActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05d4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1436705d4 {
    @JvmStatic
    public static void LIZ(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) WorkBenchDetailActivity.class);
        Bundle bundle = new Bundle();
        if (num != null) {
            bundle.putInt("card_type", num.intValue());
        }
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
