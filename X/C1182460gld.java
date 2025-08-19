package X;

import Y.ASListenerS16S0100000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.status.UIInfoStatus;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182460gld implements InterfaceC1186810gse, InterfaceC1188230guw, InterfaceC1186710gsU, InterfaceC1188120gul {
    public final Context a;
    public final Fragment b;

    @Override // X.InterfaceC1186810gse
    public final String fetchLabelName() {
        return "commodity";
    }

    @Override // X.InterfaceC1186810gse
    public final int getBoardExtraHeight() {
        return 0;
    }

    @Override // X.InterfaceC1186810gse
    public final InterfaceC1186710gsU getLayoutFormatSwitch() {
        return this;
    }

    @Override // X.InterfaceC1186810gse
    public final InterfaceC1188230guw getMob() {
        return this;
    }

    @Override // X.InterfaceC1186810gse
    public final InterfaceC1188120gul getTabFilterAbility() {
        return this;
    }

    @Override // X.InterfaceC1186810gse
    public final boolean hasRemoveCard() {
        return false;
    }

    @Override // X.InterfaceC1186810gse
    public final boolean onRefreshLoading() {
        return false;
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollWithOffset(float f) {
    }

    @Override // X.InterfaceC1188230guw
    public final Boolean d0() {
        return Boolean.TRUE;
    }

    @Override // X.InterfaceC1188230guw
    public final Boolean l0() {
        return Boolean.TRUE;
    }

    @Override // X.InterfaceC1188230guw
    public final String getEnterFrom() {
        return C0YNF.LIZLLL(this.a);
    }

    @Override // X.InterfaceC1188120gul
    public final String getCurrentTab() {
        InterfaceC1175140gZp interfaceC1175140gZp;
        ActivityResultCaller activityResultCaller = this.b;
        if (!(activityResultCaller instanceof InterfaceC1175140gZp) || (interfaceC1175140gZp = (InterfaceC1175140gZp) activityResultCaller) == null) {
            return null;
        }
        return interfaceC1175140gZp.getTabType();
    }

    @Override // X.InterfaceC1188230guw
    public final String w0() {
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null) {
            return filterSelectStatusViewModelLIZ.h;
        }
        return null;
    }

    @Override // X.InterfaceC1188120gul
    public final LiveData<Boolean> LIZ() {
        ECSearchResultFragment eCSearchResultFragment;
        InterfaceC1175240gZz interfaceC1175240gZzZV;
        Fragment fragment = this.b;
        if (!(fragment instanceof ECSearchResultFragment) || (eCSearchResultFragment = (ECSearchResultFragment) fragment) == null || (interfaceC1175240gZzZV = eCSearchResultFragment.zV()) == null) {
            return null;
        }
        return interfaceC1175240gZzZV.LIZ();
    }

    @Override // X.InterfaceC1186810gse
    public final View getContainerView() {
        InterfaceC1182630glu interfaceC1182630glu;
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null && (interfaceC1182630glu = filterSelectStatusViewModelLIZ.b) != null) {
            return interfaceC1182630glu.LIZLLL();
        }
        return null;
    }

    @Override // X.InterfaceC1186710gsU
    public final String getCurrentFormat() {
        UIInfoStatus uIInfoStatus;
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null && (uIInfoStatus = ((C1182760gm7) filterSelectStatusViewModelLIZ.d.getValue()).LIZ) != null) {
            return uIInfoStatus.getFormat();
        }
        return null;
    }

    @Override // X.InterfaceC1188230guw
    public final String getSearchType() {
        ECSearchParam eCSearchParam;
        String enterFrom;
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ == null || (eCSearchParam = filterSelectStatusViewModelLIZ.j) == null || (enterFrom = eCSearchParam.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    @Override // X.InterfaceC1188230guw
    public final SearchResultParam i0() {
        ECSearchParam eCSearchParam;
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null && (eCSearchParam = filterSelectStatusViewModelLIZ.j) != null) {
            return eCSearchParam.getSearchResultParam();
        }
        return null;
    }

    @Override // X.InterfaceC1188120gul
    public final List<TabFeedModel> m9() {
        ECSearchResultFragment eCSearchResultFragment;
        InterfaceC1175240gZz interfaceC1175240gZzZV;
        C0ZJ9 c0zj9Tc;
        Fragment fragment = this.b;
        if (!(fragment instanceof ECSearchResultFragment) || (eCSearchResultFragment = (ECSearchResultFragment) fragment) == null || (interfaceC1175240gZzZV = eCSearchResultFragment.zV()) == null || (c0zj9Tc = interfaceC1175240gZzZV.Tc()) == null) {
            return null;
        }
        return c0zj9Tc.m9();
    }

    @Override // X.InterfaceC1188120gul
    public final boolean q9() {
        ECSearchParam eCSearchParam;
        SearchEnterParam searchEnterParam;
        C1182720gm3 c1182720gm3LIZ = C2053407uL.LIZ(this.b);
        if (c1182720gm3LIZ != null && (eCSearchParam = c1182720gm3LIZ.b) != null && (searchEnterParam = eCSearchParam.getSearchEnterParam()) != null) {
            return CommodityHasMoreTabHelper.saasHasMoreTabs(searchEnterParam);
        }
        return true;
    }

    @Override // X.InterfaceC1188120gul
    public final Boolean n9() {
        ECSearchResultFragment eCSearchResultFragment;
        C1182260glJ c1182260glJ;
        Fragment fragment = this.b;
        if (!(fragment instanceof ECSearchResultFragment) || (eCSearchResultFragment = (ECSearchResultFragment) fragment) == null || (c1182260glJ = eCSearchResultFragment.P) == null) {
            return null;
        }
        boolean z = false;
        if (c1182260glJ.LIZ.isAdded()) {
            ECSearchResultFragment eCSearchResultFragment2 = c1182260glJ.LIZ;
            if (eCSearchResultFragment2.N && eCSearchResultFragment2.M) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // X.InterfaceC1188120gul
    public final void o9() {
        C1175250ga0 c1175250ga0;
        Disposable disposable;
        ECSearchResultFragment eCSearchResultFragment;
        InterfaceC1175240gZz interfaceC1175240gZzZV;
        Fragment fragment = this.b;
        if ((fragment instanceof ECSearchResultFragment) && (eCSearchResultFragment = (ECSearchResultFragment) fragment) != null && (interfaceC1175240gZzZV = eCSearchResultFragment.zV()) != null) {
            interfaceC1175240gZzZV.Qc(true);
        }
        ECSearchRequestViewModel eCSearchRequestViewModelLIZ = C2070307x4.LIZ(this.b);
        if (eCSearchRequestViewModelLIZ != null && (c1175250ga0 = eCSearchRequestViewModelLIZ.f12062m) != null && (disposable = c1175250ga0.LIZ) != null) {
            disposable.dispose();
            c1175250ga0.LIZ = null;
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void setFilterInfoToast(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollToSortsViewHolder(float f) {
        float f2 = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null) {
            filterSelectStatusViewModelLIZ.al1(f, 0, false);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final Integer getFilterOffsetPanY(View feedView) {
        InterfaceC1182630glu interfaceC1182630glu;
        Intrinsics.checkNotNullParameter(feedView, "feedView");
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null && (interfaceC1182630glu = filterSelectStatusViewModelLIZ.b) != null) {
            return interfaceC1182630glu.getFilterOffsetPanY(feedView);
        }
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public final boolean needStickFilter(float f) {
        float f2 = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null) {
            return filterSelectStatusViewModelLIZ.Zk1(f);
        }
        return false;
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollToFilterViewHolder(float f) {
        float f2 = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null) {
            filterSelectStatusViewModelLIZ.bl1(Float.MAX_VALUE);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void setScrollable(boolean z) {
        InterfaceC1182630glu interfaceC1182630glu;
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null && (interfaceC1182630glu = filterSelectStatusViewModelLIZ.b) != null) {
            interfaceC1182630glu.LJFF(z);
        }
    }

    @Override // X.InterfaceC1186710gsU
    public final void changeShowFormat(C1182750gm6 param) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(param, "param");
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null && param.LIZ != null) {
            C1182760gm7 c1182760gm7 = (C1182760gm7) filterSelectStatusViewModelLIZ.d.getValue();
            String str = param.LIZ;
            c1182760gm7.getClass();
            UIInfoStatus uIInfoStatus = new UIInfoStatus();
            uIInfoStatus.setFormat(str);
            c1182760gm7.LIZ = uIInfoStatus;
            View view = param.LIZLLL;
            RecyclerView recyclerView2 = null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if ((parent instanceof RecyclerView) && (recyclerView = (RecyclerView) parent) != null) {
                    if (view.getLeft() < 0) {
                        recyclerView.scrollBy(view.getLeft() - recyclerView.getPaddingLeft(), 0);
                    } else {
                        int right = view.getRight();
                        Object parent2 = view.getParent();
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                        if (right > ((View) parent2).getWidth()) {
                            recyclerView.scrollBy((view.getRight() - recyclerView.getWidth()) + recyclerView.getPaddingRight(), 0);
                        }
                    }
                }
            }
            InterfaceC1182630glu interfaceC1182630glu = filterSelectStatusViewModelLIZ.b;
            if (interfaceC1182630glu != null) {
                interfaceC1182630glu.LJ(param);
            }
            InterfaceC1182630glu interfaceC1182630glu2 = filterSelectStatusViewModelLIZ.b;
            if (interfaceC1182630glu2 != null) {
                recyclerView2 = interfaceC1182630glu2.getRecyclerView();
            }
            if (filterSelectStatusViewModelLIZ.e == null) {
                filterSelectStatusViewModelLIZ.e = new ASListenerS16S0100000_26(filterSelectStatusViewModelLIZ, 8);
            }
            ASListenerS16S0100000_26 aSListenerS16S0100000_26 = filterSelectStatusViewModelLIZ.e;
            if (aSListenerS16S0100000_26 != null && recyclerView2 != null) {
                recyclerView2.removeOnScrollListener(aSListenerS16S0100000_26);
                recyclerView2.addOnScrollListener(aSListenerS16S0100000_26);
            }
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void refresh(String str, SearchRequestTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
    }

    @Override // X.InterfaceC1186810gse
    public final void sendGlobalEvent(String str, JSONObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC1186810gse
    public final void searchWithCustomizeSortParam(String sortParams, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(sortParams, "sortParams");
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    public C1182460gld(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = context;
        this.b = fragment;
    }

    @Override // X.InterfaceC1188120gul
    public final void p9(String str, String str2) {
        String str3 = str;
        if (str3 == null) {
            str3 = "";
        }
        EventBusWrapper.post(new C1175130gZo(this.b, str3, "switch_tab", null, "click_commodity_tab_filter", str2, "tab_filter_click"));
    }

    @Override // X.InterfaceC1186810gse
    public final void search(boolean z, boolean z2, SearchResultParam searchResultParam, boolean z3) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(this.b);
        if (filterSelectStatusViewModelLIZ != null) {
            filterSelectStatusViewModelLIZ.cl1(z, searchResultParam);
        }
    }
}
