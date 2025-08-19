package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297230jkk {
    public static void LIZ(Context context, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PlayletCinemaActivity.class);
        intent.putExtra("previous_page", "find");
        intent.putExtra("need_show_top_tab", z);
        intent.putExtra("need_scale", z2);
        intent.putExtra("inner_page_hashcode", i);
        C1297660jlR c1297660jlRLIZ = C1297240jkl.LIZ("playlet_center_page_cinema");
        c1297660jlRLIZ.LIZLLL(System.currentTimeMillis(), false);
        if (c1297660jlRLIZ.LJIJJ == null) {
            c1297660jlRLIZ.LJIJJ = Boolean.TRUE;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
