package X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistVideoDownloadActivity;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4X, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4X {
    public static void LIZ(Context context, String playlistId, String title, String coverUrl, PageContext pageContext, ShootPlaylistAnchorConfig shootPlaylistAnchorConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intent intent = new Intent(context, (Class<?>) MusicPlaylistVideoDownloadActivity.class);
        intent.putExtra("playlist_id", playlistId);
        intent.putExtra("playlist_title", title);
        intent.putExtra("cover_url", coverUrl);
        if (!(shootPlaylistAnchorConfig instanceof Parcelable)) {
            shootPlaylistAnchorConfig = null;
        }
        intent.putExtra("extra_shoot_playlist_anchor", (Parcelable) shootPlaylistAnchorConfig);
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
