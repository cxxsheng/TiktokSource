package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionMessageBoxActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1496605mj {
    @JvmStatic
    public static void LIZ(Context context) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start :");
        if (context != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        IMLog.i("SubscriptionMessageBoxActivity", StringBuilderCache.release(sb));
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) SubscriptionMessageBoxActivity.class));
        }
    }
}
