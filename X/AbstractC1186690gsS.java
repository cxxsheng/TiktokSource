package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1186690gsS extends AbstractViewOnClickListenerC1187620gtx implements InterfaceC869950Xxm {
    public boolean e;

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public boolean LJJIJ() {
        return this.e;
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam;
        HashMap<Class<?>, Object> map;
        FilterViewModel filterViewModel = this.b;
        Object obj = null;
        if (filterViewModel != null && (map = filterViewModel.o) != null) {
            obj = map.get(ItemMobParam.class);
        }
        if (!(obj instanceof ItemMobParam) || (itemMobParam = (ItemMobParam) obj) == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1186690gsS(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = true;
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public void onClick(View view) {
        FilterViewModel filterViewModel;
        InterfaceC1186810gse interfaceC1186810gse;
        ViewEventTracker.onViewClick(view);
        super.onClick(view);
        if (LJJIJ() && (filterViewModel = this.b) != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            interfaceC1186810gse.scrollToSortsViewHolder(C938603ev.LIZ(375));
        }
    }

    public static void LJJIJIIJI(AbstractC1186690gsS abstractC1186690gsS, SearchResultParam searchResultParam, int i) {
        InterfaceC1186810gse interfaceC1186810gse;
        if ((i & 4) != 0) {
            searchResultParam = new SearchResultParam();
        }
        abstractC1186690gsS.getClass();
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        FilterViewModel filterViewModel = abstractC1186690gsS.b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            interfaceC1186810gse.search(false, false, searchResultParam, false);
        }
    }

    public final void LJJIIZI(BaseFilterMobEvent baseFilterMobEvent, SearchResultParam searchResultParam, Context context) {
        String searchType;
        String enterFrom;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        Intrinsics.checkNotNullParameter(baseFilterMobEvent, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        FilterViewModel filterViewModel = this.b;
        String keyword = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
            searchType = mob2.getSearchType();
        } else {
            searchType = null;
        }
        baseFilterMobEvent.LJIJJLI("search_type", searchType);
        Intrinsics.checkNotNull(baseFilterMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
            enterFrom = mob.getEnterFrom();
        } else {
            enterFrom = null;
        }
        baseFilterMobEvent.LJJ(enterFrom);
        if (searchResultParam != null) {
            keyword = searchResultParam.getKeyword();
        }
        baseFilterMobEvent.LJJIIZI(keyword);
    }
}
