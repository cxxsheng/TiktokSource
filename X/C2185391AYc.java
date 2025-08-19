package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185391AYc {
    public static void LIZ(FragmentActivity context, C2185381AYb redPacketParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(redPacketParams, "redPacketParams");
        Intent intent = new Intent(context, (Class<?>) RedPacketReceiveActivity.class);
        intent.addFlags(603979776);
        RedPacketReceiveActivity.n = redPacketParams;
        C0MRZ.LIZJ("RedPacketReceiveActivity", redPacketParams.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
