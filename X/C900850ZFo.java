package X;

import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900850ZFo {
    public static final void LIZ(SearchResultShowEvent searchResultShowEvent, SearchResultParam searchResultParam) {
        String searchStyle;
        Intrinsics.checkNotNullParameter(searchResultShowEvent, "<this>");
        if (searchResultParam != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String keyword = searchResultParam.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            linkedHashMap.put("keyword", keyword);
            String searchFrom = searchResultParam.getSearchFrom();
            Intrinsics.checkNotNullExpressionValue(searchFrom, "getSearchFrom(...)");
            linkedHashMap.put("search_from", searchFrom);
            String searchEnterFromPage = searchResultParam.getSearchEnterFromPage();
            Intrinsics.checkNotNullExpressionValue(searchEnterFromPage, "getSearchEnterFromPage(...)");
            linkedHashMap.put("search_enter_from", searchEnterFromPage);
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            if (searchEnterParam == null || (searchStyle = searchEnterParam.getSearchStyle()) == null) {
                searchStyle = "";
            }
            linkedHashMap.put("search_style", searchStyle);
            linkedHashMap.put("is_show_shop_tab", Integer.valueOf(CommodityHasMoreTabHelper.LIZ(searchResultParam.getSearchEnterParam(), false) ? 1 : 0));
            linkedHashMap.put("from_commodity_center", Integer.valueOf(C1168140gOX.LIZLLL(searchResultParam.getSearchEnterParam()) ? 1 : 0));
            searchResultShowEvent.LJJIFFI(linkedHashMap);
        }
    }

    public static final void LIZIZ(SearchResultShowEvent searchResultShowEvent, int i, String labelName) {
        Comparable comparable;
        Intrinsics.checkNotNullParameter(searchResultShowEvent, "<this>");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tab_label_name", labelName);
        if (i == C1165780gKj.LIZLLL) {
            comparable = 2;
        } else if (i == C1165780gKj.LIZJ) {
            comparable = 1;
        } else if (i == C1165780gKj.LJ) {
            comparable = 3;
        } else if (i == C1165780gKj.LJFF) {
            comparable = 4;
        } else if (i == C1165780gKj.LJI) {
            comparable = 5;
        } else if (i == C1165780gKj.LIZIZ) {
            comparable = 0;
        } else if (i == C1165780gKj.LJII) {
            comparable = 6;
        } else if (i == C1165780gKj.LJIIIIZZ) {
            comparable = 7;
        } else if (i == C1165780gKj.LJIIIZ) {
            comparable = 8;
        } else if (i == 101) {
            comparable = 101;
        } else if (i == 102) {
            comparable = 102;
        } else {
            comparable = "";
        }
        linkedHashMap.put("tabType", comparable);
        searchResultShowEvent.LJJIFFI(linkedHashMap);
    }
}
