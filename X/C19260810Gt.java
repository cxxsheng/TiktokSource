package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19260810Gt {
    public static FavoritesSubFragmentVideoList LIZ(long j, FavoritesFolderInfo favoritesFolderInfo, ActionsOnFavoritesVideos currentAction, String enterFrom, Bundle bundle, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            favoritesFolderInfo = null;
        }
        if ((i & 4) != 0) {
            currentAction = ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY;
        }
        if ((i & 16) != 0) {
            bundle = null;
        }
        Intrinsics.checkNotNullParameter(currentAction, "currentAction");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = new FavoritesSubFragmentVideoList();
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putSerializable("current_selected_folder_info", favoritesFolderInfo);
        bundle2.putSerializable("current_action_on_favorites_video", currentAction);
        bundle2.putString("enter_from", enterFrom);
        bundle2.putLong("folder_id", j);
        bundle2.putString("previous_page", null);
        bundle2.putString("feed_group_id", null);
        bundle2.putString("feed_author_id", null);
        favoritesSubFragmentVideoList.setArguments(bundle2);
        favoritesSubFragmentVideoList.c = true;
        return favoritesSubFragmentVideoList;
    }
}
