package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.fund.redpacket.preview.RedPacketCoverPreviewActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184411AUi {
    public static void LIZ(Context context, String str, String coverUrl, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) RedPacketCoverPreviewActivity.class);
        intent.putExtra("extra_cover_id", str);
        intent.putExtra("extra_cover_url", coverUrl);
        intent.putExtra("extra_video_addr", str2);
        intent.putExtra("extra_effect_key", str3);
        intent.putExtra("extra_cover_desc", str4);
        intent.putExtra("extra_cover_sub_title", str5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
