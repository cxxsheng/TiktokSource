package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailActivity;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ach, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187561Ach {
    public static void LIZIZ(Activity activity, int i, String str, int i2, PageContext pageContext, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo, int i3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) MusicPlaylistDetailActivity.class);
        intent.putExtra("intent_key_playlist_id", str);
        intent.putExtra("intent_key_playlist_category", i2);
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        intent.putExtra("EXTRA_KEY_FROM_PUBLISHER", true);
        intent.putExtra("mini_luna", false);
        intent.putExtra("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO", publishPlaylistAnchorInfo);
        intent.putExtra("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", i3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
    }

    public static void LIZ(Context context, String str, int i, PageContext pageContext, SongListInfo songListInfo, String str2, int i2, boolean z, Function1 function1, int i3) {
        MiniLunaPageParams miniLunaPageParams;
        if ((i3 & 16) != 0) {
            songListInfo = null;
        }
        if ((i3 & 32) != 0) {
            str2 = null;
        }
        if ((i3 & 64) != 0) {
            i2 = 0;
        }
        if ((i3 & 256) != 0) {
            z = false;
        }
        if ((i3 & 1024) != 0) {
            function1 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) MusicPlaylistDetailActivity.class);
        intent.putExtra("intent_key_playlist_id", str);
        intent.putExtra("intent_key_playlist_category", i);
        if (pageContext != null) {
            MiniLunaPageParams miniLunaPageParams2 = pageContext.f;
            if (miniLunaPageParams2 != null) {
                miniLunaPageParams = (MiniLunaPageParams) C418600GMt.LIZ(miniLunaPageParams2);
            } else {
                miniLunaPageParams = null;
            }
            pageContext.g = miniLunaPageParams;
        } else {
            pageContext = null;
        }
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        intent.putExtra("EXTRA_KEY_OWNER_USER_ID", str2);
        intent.putExtra("EXTRA_KEY_FROM_MY_LIBRARY", i2);
        intent.putExtra("EXTRA_KEY_FROM_PUBLISHER", false);
        intent.putExtra("mini_luna", z);
        intent.putExtra("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO", (Parcelable) null);
        if (function1 != null) {
            function1.invoke(intent);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (songListInfo != null) {
            intent.putExtra("intent_key_playlist_info", songListInfo);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
