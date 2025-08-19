package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186760gsZ extends C1187220gtJ {
    public static final /* synthetic */ int n = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, InterfaceC1187200gtH> f3015m;

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
        RenderItem renderItemLIZ;
        InterfaceC1188230guw mob;
        String enterFrom;
        String type;
        String strW0;
        String strW02;
        String keyword;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse2;
        if (this.l || (renderItemLIZ = LIZ()) == null) {
            return;
        }
        FilterViewModel filterViewModel = this.b;
        String searchType = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        SearchFilterShowMobEvent searchFilterShowMobEvent = new SearchFilterShowMobEvent();
        if (mob != null) {
            enterFrom = mob.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchFilterShowMobEvent.LJJ(enterFrom);
        BusinessItem businessItem = renderItemLIZ.getBusinessItem();
        if (businessItem != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        searchFilterShowMobEvent.LJIJJLI("filter_type", type);
        searchFilterShowMobEvent.LJJIIJ(renderItemLIZ.getFilterLogParams().LJIIJ());
        searchFilterShowMobEvent.LJIJJLI("filter_option", renderItemLIZ.getFilterLogParams().LIZ());
        Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        searchFilterShowMobEvent.LJIJJLI("position", renderItemLIZ.getFilterLogParams().LJI());
        Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        searchFilterShowMobEvent.LJJIIZ(strW0);
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        searchFilterShowMobEvent.LJJIII(strW02);
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        searchFilterShowMobEvent.LJJIIZI(keyword);
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
        }
        searchFilterShowMobEvent.LJIJJLI("search_type", searchType);
        Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        searchFilterShowMobEvent.post();
        this.l = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1186760gsZ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Map<String, InterfaceC1187200gtH> map = C1186910gso.LIZ;
        this.f3015m = C1186910gso.LIZ;
    }
}
