package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191631AjG {
    public static FeedMusicPlaylistDetailFragment LIZ(String playlistId, String page, String enterFrom, String previousPage, String queueName, String enterMethod, String musicId, String groupId, String authorId, String isFromShootGuide, DiversionDialogTechData diversionDialogTechData, Boolean bool, int i, String showSource) {
        String str;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(isFromShootGuide, "isFromShootGuide");
        Intrinsics.checkNotNullParameter(showSource, "showSource");
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = new FeedMusicPlaylistDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("playlist_id", playlistId);
        bundle.putString("page", page);
        bundle.putString("enter_from", enterFrom);
        bundle.putString("previous_page", previousPage);
        bundle.putString("queue_name", queueName);
        bundle.putString("enter_method", enterMethod);
        bundle.putString("group_id", groupId);
        bundle.putString("author_id", authorId);
        bundle.putString("music_id", musicId);
        bundle.putString("is_from_shoot_guide", isFromShootGuide);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        bundle.putString("is_music_target", str);
        bundle.putString("show_source", showSource);
        bundle.putInt("show_contribute_promotion", i);
        if (diversionDialogTechData != null) {
            bundle.putParcelable("guide_use_luna_info", diversionDialogTechData);
        }
        feedMusicPlaylistDetailFragment.setArguments(bundle);
        return feedMusicPlaylistDetailFragment;
    }
}
