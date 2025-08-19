package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2224908gu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenTrackMobHelper.LIZ.trackEvent(view, "teen_author_card_show", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"author_id", "enter_from", "show_type", "search_id", "search_attach_info"}));
    }

    public static void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenTrackMobHelper.LIZ.trackEvent(view, "teen_album_show", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "show_type", "album_id", "album_title", "source", "episode_continue", "search_id", "search_attach_info", "rank", "query"}));
    }

    public static void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenTrackMobHelper.LIZ.trackEvent(view, "teen_author_card_click", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"author_id", "enter_from", "show_type", "click_type", "search_id", "search_attach_info"}));
    }

    public static void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenTrackMobHelper.LIZ.trackEvent(view, "teen_encyclopedia_entrance_click", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "show_type", "pedia_id", "knowledge_keyword_id", "knowledge_keyword_title", "encyclopedia_type", "search_id", "search_attach_info"}));
    }

    public static void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenTrackMobHelper.LIZ.trackEvent(view, "teen_video_card_click", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"group_id", "author_id", "enter_from", "can_auto_play", "show_type", "click_type", "search_id", "search_attach_info"}));
    }

    public static void LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenTrackMobHelper.LIZ.trackEvent(view, "teen_video_card_show", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"group_id", "author_id", "enter_from", "can_auto_play", "show_type", "search_id", "search_attach_info"}));
    }

    public static MobParams LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        HashMap map = new HashMap(TeenTrackMobHelper.LIZ.read(view, null));
        String str = (String) map.get("enter_from");
        if (str == null) {
            str = "";
        }
        return new MobParams(str, map, new HashMap());
    }

    public static void LIZ(C03B7 params, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        TeenTrackMobHelper.LIZ.fillTrackParams(params, aweme);
        params.LIZJ(aweme.getAid(), "search_result_id", false, "default");
        params.LIZJ(0, "is_fullscreen", false, "default");
    }
}
