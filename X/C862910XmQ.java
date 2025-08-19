package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MpClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862910XmQ implements InterfaceC864560Xp5<SearchCardParams, C863000XmZ> {
    @Override // X.InterfaceC864560Xp5
    public final C863000XmZ LIZ(SearchCardParams searchCardParams) {
        String str;
        String aid;
        String xiguaAuthorUid;
        String authorUid;
        String str2;
        String str3;
        String aid2;
        final SearchCardParams sourceModel = searchCardParams;
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        final boolean zLJI = C0YRM.LJI();
        boolean zLJI2 = C0YRM.LJI();
        Aweme aweme = sourceModel.f8617m;
        ItemMobParam itemMobParamLIZJ = sourceModel.LIZJ();
        String str4 = null;
        if (itemMobParamLIZJ != null) {
            str = itemMobParamLIZJ.LJIIL;
        } else {
            str = null;
        }
        if (aweme != null) {
            aid = aweme.getAid();
            xiguaAuthorUid = aweme.getXiguaAuthorUid();
            authorUid = aweme.getAuthorUid();
        } else {
            aid = null;
            xiguaAuthorUid = null;
            authorUid = null;
        }
        if (itemMobParamLIZJ != null) {
            str2 = itemMobParamLIZJ.LJFF;
            str3 = itemMobParamLIZJ.LJII;
        } else {
            str2 = null;
            str3 = null;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        final String strLIZIZ = C0YRM.LIZIZ(str, aid, zLJI2, xiguaAuthorUid, authorUid, str2, str3, aid2, null);
        Aweme aweme2 = sourceModel.f8617m;
        if (aweme2 != null && aweme2.getAuthor() != null) {
            str4 = strLIZIZ;
        }
        return new C863000XmZ(str4, zLJI, new InterfaceC863020Xmb() { // from class: X.0XmR
            @Override // X.InterfaceC863020Xmb
            public final void LIZ(C863010Xma event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C862910XmQ c862910XmQ = this.LIZ;
                SearchCardParams searchCardParams2 = sourceModel;
                String str5 = strLIZIZ;
                boolean z = zLJI;
                c862910XmQ.getClass();
                C862910XmQ.LIZIZ(searchCardParams2, str5, z);
            }
        }, new InterfaceC863040Xmd() { // from class: X.0XmS
            @Override // X.InterfaceC863040Xmd
            public final void LIZ(C862950XmU event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C862910XmQ c862910XmQ = this.LIZ;
                SearchCardParams searchCardParams2 = sourceModel;
                String str5 = strLIZIZ;
                boolean z = zLJI;
                c862910XmQ.getClass();
                C862910XmQ.LIZIZ(searchCardParams2, str5, z);
            }
        });
    }

    public static void LIZIZ(SearchCardParams searchCardParams, String str, boolean z) {
        Context context;
        String aid;
        String str2;
        String str3;
        String aid2;
        int i;
        String authorUid;
        String authorUid2;
        ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
        Aweme aweme = searchCardParams.f8617m;
        C0ZHL c0zhlLJIL = searchCardParams.a.LJIL();
        String aid3 = null;
        if (c0zhlLJIL != null) {
            context = c0zhlLJIL.LIZ;
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        C0YRM.LJ(context, str, z);
        MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
        mpClickMobEvent.LJJI("mp_id", "tt2bdc5d61b4f69b9e");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mpClickMobEvent.LJJIJIL(aid);
        mpClickMobEvent.LJJI(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        mpClickMobEvent.LJJIJIIJI("general_search");
        mpClickMobEvent.LJJLIIJ(Integer.valueOf(searchCardParams.p));
        if (itemMobParamLIZJ != null) {
            str2 = itemMobParamLIZJ.LJIIL;
        } else {
            str2 = null;
        }
        mpClickMobEvent.LJJLL(str2);
        if (itemMobParamLIZJ != null) {
            str3 = itemMobParamLIZJ.LJFF;
        } else {
            str3 = null;
        }
        mpClickMobEvent.LJJZ(str3);
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        mpClickMobEvent.LJLI(aid2);
        mpClickMobEvent.LJJI("position", "head");
        mpClickMobEvent.post();
        ItemMobParam itemMobParamLIZJ2 = searchCardParams.LIZJ();
        if (itemMobParamLIZJ2 == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParamLIZJ2 = new ItemMobParam();
        }
        Aweme aweme2 = searchCardParams.f8617m;
        int iLIZ = C860320XiF.LIZ(aweme2);
        int i2 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) == 0) {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        if (TextUtils.equals("search_result_click", "search_result_click")) {
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParamLIZJ2);
            searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
            searchResultClickMobEventLIZIZ.LJLLI("0");
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(searchCardParams.p));
            if (aweme2 != null) {
                authorUid2 = aweme2.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIFFI(authorUid2);
            if (aweme2 != null) {
                aid3 = aweme2.getAid();
            }
            searchResultClickMobEventLIZIZ.LJJIJIL(aid3);
            searchResultClickMobEventLIZIZ.LJJI("button_type", "click_user");
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(aweme2, "search_result_click", itemMobParamLIZJ2.LJII, itemMobParamLIZJ2));
            String strValueOf = String.valueOf(i2);
            searchResultClickMobEventLIZIZ.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ.LJ("is_red", strValueOf, c8398039t);
            searchResultClickMobEventLIZIZ.LJ("is_bold", String.valueOf(i), c8398039t);
            searchResultClickMobEventLIZIZ.post();
            return;
        }
        if (!TextUtils.equals("search_result_show", "search_result_click")) {
            return;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParamLIZJ2);
        searchResultShowMobEventLIZJ.LJZ("xigua_mp");
        searchResultShowMobEventLIZJ.LJLLI("0");
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(searchCardParams.p));
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchResultShowMobEventLIZJ.LJJIFFI(authorUid);
        if (aweme2 != null) {
            aid3 = aweme2.getAid();
        }
        searchResultShowMobEventLIZJ.LJJIJIL(aid3);
        searchResultShowMobEventLIZJ.appendExtraParams(C0YR2.LJ(aweme2, "search_result_show", itemMobParamLIZJ2.LJII, itemMobParamLIZJ2));
        String strValueOf2 = String.valueOf(i2);
        searchResultShowMobEventLIZJ.getClass();
        C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
        searchResultShowMobEventLIZJ.LJ("is_red", strValueOf2, c8398039t2);
        searchResultShowMobEventLIZJ.LJ("is_bold", String.valueOf(i), c8398039t2);
        searchResultShowMobEventLIZJ.post();
    }
}
