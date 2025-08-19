package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistPreviewActivity;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ack, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187591Ack {
    public static void LIZ(Context context, SongListInfo PlayListDetail, PageContext pageContext, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(PlayListDetail, "PlayListDetail");
        C2187601Acl.LIZ = PlayListDetail;
        Intent intent = new Intent(context, (Class<?>) MusicPlaylistPreviewActivity.class);
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        intent.putExtra("mini_luna", z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
