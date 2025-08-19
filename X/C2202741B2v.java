package X;

import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.formatimpl.enterroom.FormatLiveActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202741B2v {
    @JvmStatic
    public static void LIZ(C2202751B2w builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intent intent = new Intent(builder.LIZ, (Class<?>) FormatLiveActivity.class);
        Bundle bundle = new Bundle();
        String str = builder.LIZIZ;
        if (str != null) {
            bundle.putString("format_live_play_id", str);
        }
        String str2 = builder.LIZJ;
        if (str2 != null) {
            bundle.putString("format_live_nick_name", str2);
        }
        bundle.putInt("format_live_preview_type", builder.LIZLLL);
        Bundle bundle2 = builder.LJFF;
        if (bundle2 != null) {
            bundle.putBundle("format_live_mob_param", bundle2);
        }
        Bundle bundle3 = builder.LJ;
        if (bundle3 != null) {
            bundle.putBundle("format_live_extra_param", bundle3);
        }
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(builder.LIZ, intent);
        long longExtra = intent.getLongExtra("enter_click_time", 0L);
        if (longExtra > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activityStartCost ");
            sb.append(System.currentTimeMillis() - longExtra);
            ALogger.i("Format_TimeTrace", StringBuilderCache.release(sb));
        }
    }
}
