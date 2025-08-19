package X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297070jkU {
    public static void LIZ(Context context, Intent intent, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, MvDetailActivity.class);
        if (view != null) {
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            ContextCompat.startActivity(context, intent, c1eaqLIZ.toBundle());
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
