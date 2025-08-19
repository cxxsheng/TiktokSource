package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866960Xsx implements InterfaceC866970Xsy {
    @JvmStatic
    public static void LIZIZ(ItemMobParam itemMobParam, Aweme aweme, String enterFrom, Integer num, Map extraParams) {
        int size;
        Long l;
        List<ImageUrlStruct> list;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        String str = itemMobParam.LJIILLIIL;
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(itemMobParam);
        searchResultShowMobEvent.LJJIJIIJI(enterFrom);
        searchResultShowMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        searchResultShowMobEvent.LJJLL(itemMobParam.LJIIL);
        searchResultShowMobEvent.LJJLIIIJL(str);
        searchResultShowMobEvent.LJLLI("0");
        searchResultShowMobEvent.LJJIJIL(C16EO.LIZIZ(aweme));
        searchResultShowMobEvent.LJJLIIJ(num);
        searchResultShowMobEvent.LJZ(SearchCardMobHelper.LIZLLL(aweme));
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        searchResultShowMobEvent.LJJIZ(Integer.valueOf(size));
        searchResultShowMobEvent.LJLI(SearchCardMobHelper.LIZJ(aweme));
        searchResultShowMobEvent.LJJIIZI("dual");
        searchResultShowMobEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "search_result_show", "general_search"));
        if (aweme != null) {
            l = aweme.authorUserId;
        } else {
            l = null;
        }
        String strValueOf = String.valueOf(l);
        searchResultShowMobEvent.getClass();
        searchResultShowMobEvent.LJ("author_id", strValueOf, InterfaceC1992507kW.LIZ);
        searchResultShowMobEvent.appendExtraParams(extraParams);
        searchResultShowMobEvent.post();
    }

    @Override // X.InterfaceC866970Xsy
    @JvmStatic
    public final RecyclerView.ViewHolder LIZ(View view, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (C866890Xsq.LIZ) {
            int i = C866940Xsv.A;
            return new C866940Xsv(view, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        }
        return new C867050Xt6(view, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
    }
}
