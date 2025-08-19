package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.redpacket.activity.RedPacketActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18RB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RB {
    public static void LIZ(int i, Context context, C21380118ey c21380118ey, C21379518es c21379518es, String token, int i2, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        RedPacketActivity.h = Integer.valueOf(i);
        RedPacketActivity.i = c21380118ey;
        RedPacketActivity.j = c21379518es;
        RedPacketActivity.k = Integer.valueOf(i2);
        RedPacketActivity.l = token;
        RedPacketActivity.f8665m = function1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) RedPacketActivity.class));
    }
}
