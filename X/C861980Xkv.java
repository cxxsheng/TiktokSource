package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CommentDiversionXiGuaHelper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MpShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861980Xkv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Aweme aweme, ItemMobParam mobParam, C861990Xkw openXiGuaParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(openXiGuaParams, "openXiGuaParams");
        new CommentDiversionXiGuaHelper(context, openXiGuaParams.LIZJ).openXigua(aweme, openXiGuaParams.LIZIZ);
        if (openXiGuaParams.LIZIZ == 7) {
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(mobParam);
            searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
            searchResultClickMobEventLIZIZ.LJLLI("0");
            searchResultClickMobEventLIZIZ.LJJLIIJ(openXiGuaParams.LIZLLL);
            searchResultClickMobEventLIZIZ.LJJIFFI(aweme.getAuthorUid());
            searchResultClickMobEventLIZIZ.LJJIJIL(aweme.getAid());
            searchResultClickMobEventLIZIZ.LJJI("button_type", "click_comment_xg_bar");
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(aweme, "search_result_click", mobParam.LJII, mobParam));
            searchResultClickMobEventLIZIZ.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ.LJ("is_red", "0", c8398039t);
            searchResultClickMobEventLIZIZ.LJ("is_bold", "0", c8398039t);
            searchResultClickMobEventLIZIZ.post();
            MpShowMobEvent mpShowMobEvent = new MpShowMobEvent("click_xg_comment_bottom_bar");
            mpShowMobEvent.LJJIJIIJI("general_search");
            mpShowMobEvent.LJJJLZIJ("general_search");
            mpShowMobEvent.LJJLL(mobParam.LJIIL);
            mpShowMobEvent.LJLI(aweme.getAid());
            mpShowMobEvent.LJJI("is_fullscreen", "0");
            mpShowMobEvent.post();
        }
    }
}
