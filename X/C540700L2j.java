package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementActivity;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540700L2j {
    public static void LIZ(Context context, String playlistId, Integer num, PageContext pageContext, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intent intent = new Intent(context, (Class<?>) MusicPlaylistBatchManagementActivity.class);
        intent.putExtra("EXTRA_KEY_PLAYLIST_ID", playlistId);
        intent.putExtra("EXTRA_KEY_PLAYLIST_CATEGORY", num);
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        intent.putExtra("EXTRA_KEY_FROM_PUBLISHER", z);
        intent.putExtra("mini_luna", z2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
