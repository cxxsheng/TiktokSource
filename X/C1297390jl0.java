package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterActivity;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMobExtension;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297390jl0 {
    public static void LIZ(FragmentActivity context, String previousPage, boolean z, boolean z2, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intent intent = new Intent(context, (Class<?>) PlayletCenterActivity.class);
        intent.putExtra("previous_page", previousPage);
        intent.putExtra("need_show_top_tab", z);
        intent.putExtra("need_scale", z2);
        intent.putExtra("inner_page_hashcode", num);
        intent.putExtra(DetailFeedMobExtension.class.getCanonicalName(), PlayletCenterMobExtension.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
