package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0goj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184380goj extends RecyclerView.ViewHolder implements InterfaceC877010YLw, InterfaceC869950Xxm {
    public final EcomSearchFilterPanel a;
    public ItemMobParam b;
    public final /* synthetic */ C1184390gok c;

    @Override // X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // X.InterfaceC877010YLw
    public final View getItemView() {
        return null;
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.b;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = param;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184380goj(C1184390gok c1184390gok, EcomSearchFilterPanel filterPanel) {
        super(filterPanel.LJIIZILJ);
        Intrinsics.checkNotNullParameter(filterPanel, "filterPanel");
        this.c = c1184390gok;
        this.a = filterPanel;
    }

    @Override // X.InterfaceC877010YLw
    public final void LJLZ(String str, int i, SearchAggregateCommodity searchAggregateCommodity) {
        HashMap<Class<?>, Object> map;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.c.getContext().LIZJ);
        if (selectStatusViewModelLIZ != null) {
            WeakReference<CachalotContext> weakReference = new WeakReference<>(this.c.getContext());
            selectStatusViewModelLIZ.f9388m = weakReference;
            CachalotContext cachalotContext = weakReference.get();
            if (cachalotContext != null) {
                C0ZEB.LIZ(cachalotContext, selectStatusViewModelLIZ);
            }
            FilterViewModel filterViewModel = this.a.LJIJ;
            if (filterViewModel != null && (map = filterViewModel.o) != null) {
                map.put(ItemMobParam.class, LJJJIL());
            }
            if (selectStatusViewModelLIZ.l) {
                EcomSearchFilterPanel ecomSearchFilterPanel = this.a;
                SelectInfo selectInfo = searchAggregateCommodity.getSelectInfo();
                ecomSearchFilterPanel.LJ(selectInfo, false);
                ecomSearchFilterPanel.LJJIJIL(selectInfo, !ecomSearchFilterPanel.LJJIFFI(selectInfo), ecomSearchFilterPanel.LJIILL(selectInfo));
                this.itemView.setTranslationY(0.0f);
                selectStatusViewModelLIZ.l = false;
            }
        }
    }
}
