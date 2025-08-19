package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongActivity;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187571Aci {
    public static void LIZ(Context context, String playlistId, Integer num, PageContext pageContext, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo, FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData, boolean z, int i) {
        if ((i & 32) != 0) {
            publishPlaylistAnchorInfo = null;
        }
        if ((i & 64) != 0) {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intent intent = new Intent(context, (Class<?>) MusicPlaylistAddSongActivity.class);
        intent.putExtra("playlist_id", playlistId);
        intent.putExtra("playlist_category", num);
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        intent.putExtra("EXTRA_KEY_FROM_PUBLISHER", false);
        intent.putExtra("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO", publishPlaylistAnchorInfo);
        intent.putExtra("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO", feedAnchorPlaylistVideoCreatePageReportData);
        intent.putExtra("mini_luna", z);
        boolean z2 = context instanceof Activity;
        if (!z2) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        if (z2) {
            ((Activity) context).overridePendingTransition(R.anim.__res_0x7f010022, R.anim.__res_0x7f010024);
        }
    }
}
