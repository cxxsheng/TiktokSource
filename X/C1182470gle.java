package X;

import Y.ASListenerS16S0100000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.status.UIInfoStatus;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182470gle implements InterfaceC1186810gse, InterfaceC1188230guw, InterfaceC1186710gsU, InterfaceC1188120gul {
    public final Context a;
    public final Fragment b;

    @Override // X.InterfaceC1186810gse
    public final String fetchLabelName() {
        return "commodity";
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
        return Boolean.FALSE;
    }

    @Override // X.InterfaceC1188230guw
    public final String getEnterFrom() {
        return C0YNF.LIZLLL(this.a);
    }

    @Override // X.InterfaceC1188230guw
    public final String getSearchType() {
        return C0YNF.LJIIIZ(this.a);
    }

    @Override // X.InterfaceC1188120gul
    public final String getCurrentTab() {
        SearchBaseFragment searchBaseFragment;
        Fragment fragment = this.b;
        if (!(fragment instanceof SearchBaseFragment) || (searchBaseFragment = (SearchBaseFragment) fragment) == null) {
            return null;
        }
        return searchBaseFragment.CV();
    }

    @Override // X.InterfaceC1188230guw
    public final SearchResultParam i0() {
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null) {
            return selectStatusViewModelLIZ.h;
        }
        return null;
    }

    @Override // X.InterfaceC1188230guw
    public final String w0() {
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null) {
            return selectStatusViewModelLIZ.a;
        }
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public final int getBoardExtraHeight() {
        WeakReference<InterfaceC1182630glu> weakReference;
        InterfaceC1182630glu interfaceC1182630glu;
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null && (weakReference = selectStatusViewModelLIZ.c) != null && (interfaceC1182630glu = weakReference.get()) != null) {
            return interfaceC1182630glu.LIZIZ();
        }
        return 0;
    }

    @Override // X.InterfaceC1186810gse
    public final View getContainerView() {
        WeakReference<InterfaceC1182630glu> weakReference;
        InterfaceC1182630glu interfaceC1182630glu;
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null && (weakReference = selectStatusViewModelLIZ.c) != null && (interfaceC1182630glu = weakReference.get()) != null) {
            return interfaceC1182630glu.LIZLLL();
        }
        return null;
    }

    @Override // X.InterfaceC1186710gsU
    public final String getCurrentFormat() {
        UIInfoStatus uIInfoStatusLw;
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null && (uIInfoStatusLw = selectStatusViewModelLIZ.Lw()) != null) {
            return uIInfoStatusLw.getFormat();
        }
        return null;
    }

    @Override // X.InterfaceC1188120gul
    public final Boolean n9() {
        SearchBaseFragment searchBaseFragment;
        Fragment fragment = this.b;
        if (!(fragment instanceof SearchBaseFragment) || (searchBaseFragment = (SearchBaseFragment) fragment) == null) {
            return null;
        }
        return Boolean.valueOf(searchBaseFragment.FV());
    }

    @Override // X.InterfaceC1188120gul
    public final LiveData<Boolean> LIZ() {
        FragmentActivity activity;
        NextLiveData<Boolean> nextLiveData = null;
        try {
            Fragment fragment = this.b;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity).get(SearchUpdateDynamicTabViewModel.class);
                if (searchUpdateDynamicTabViewModel == null) {
                    return null;
                }
                nextLiveData = searchUpdateDynamicTabViewModel.f;
                return nextLiveData;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.goo.car.GoodFilterSortCardAbility", "getIsFilterNeedHideTab", "java/lang/Exception", ProfileManager.VERSION);
        }
        return nextLiveData;
    }

    @Override // X.InterfaceC1188120gul
    public final List<TabFeedModel> m9() {
        FragmentActivity activity;
        TabFeedManager tabFeedManagerLJJJI;
        Fragment fragment = this.b;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (tabFeedManagerLJJJI = iSearchBusinessServiceLIZIZ.LJJJI(activity)) != null) {
                return tabFeedManagerLJJJI.m9();
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1188120gul
    public final void o9() {
        SearchBaseFragment searchBaseFragment;
        FragmentActivity activity;
        SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel;
        Fragment fragment = this.b;
        if (fragment != null && (activity = fragment.getActivity()) != null && (searchUpdateDynamicTabViewModel = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity).get(SearchUpdateDynamicTabViewModel.class)) != null) {
            searchUpdateDynamicTabViewModel.Yk1(true);
        }
        Fragment fragment2 = this.b;
        if ((fragment2 instanceof SearchBaseFragment) && (searchBaseFragment = (SearchBaseFragment) fragment2) != null) {
            searchBaseFragment.uV();
        }
    }

    @Override // X.InterfaceC1188120gul
    public final boolean q9() {
        FragmentActivity activity;
        SearchEnterParam searchEnterParam;
        Fragment fragment = this.b;
        FragmentActivity activity2 = null;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (activity == null) {
            return true;
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            Fragment fragment2 = this.b;
            if (fragment2 != null) {
                activity2 = fragment2.getActivity();
            }
            C1164630gIs c1164630gIsLJJJJZI = iSearchBusinessServiceLIZIZ.LJJJJZI(activity2);
            if (c1164630gIsLJJJJZI != null && (searchEnterParam = c1164630gIsLJJJJZI.a) != null) {
                return CommodityHasMoreTabHelper.LIZ(searchEnterParam, false);
            }
        }
        return true;
    }

    @Override // X.InterfaceC1186810gse
    public final void setFilterInfoToast(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollToSortsViewHolder(float f) {
        float f2 = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null) {
            selectStatusViewModelLIZ.cl1(f, 0, false);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final boolean needStickFilter(float f) {
        float f2 = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null) {
            return selectStatusViewModelLIZ.bl1(f);
        }
        return false;
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollToFilterViewHolder(float f) {
        float f2 = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null) {
            selectStatusViewModelLIZ.dl1(Float.MAX_VALUE);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void setScrollable(boolean z) {
        WeakReference<InterfaceC1182630glu> weakReference;
        InterfaceC1182630glu interfaceC1182630glu;
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null && (weakReference = selectStatusViewModelLIZ.c) != null && (interfaceC1182630glu = weakReference.get()) != null) {
            interfaceC1182630glu.LJFF(z);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final Integer getFilterOffsetPanY(View feedView) {
        WeakReference<InterfaceC1182630glu> weakReference;
        InterfaceC1182630glu interfaceC1182630glu;
        Intrinsics.checkNotNullParameter(feedView, "feedView");
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null && (weakReference = selectStatusViewModelLIZ.c) != null && (interfaceC1182630glu = weakReference.get()) != null) {
            return interfaceC1182630glu.getFilterOffsetPanY(feedView);
        }
        return null;
    }

    @Override // X.InterfaceC1186710gsU
    public final void changeShowFormat(C1182750gm6 param) {
        InterfaceC1182630glu interfaceC1182630glu;
        InterfaceC1182630glu interfaceC1182630glu2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(param, "param");
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ != null && param.LIZ != null) {
            C1182760gm7 c1182760gm7 = (C1182760gm7) selectStatusViewModelLIZ.d.getValue();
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
            WeakReference<InterfaceC1182630glu> weakReference = selectStatusViewModelLIZ.c;
            if (weakReference != null && (interfaceC1182630glu2 = weakReference.get()) != null) {
                interfaceC1182630glu2.LJ(param);
            }
            WeakReference<InterfaceC1182630glu> weakReference2 = selectStatusViewModelLIZ.c;
            if (weakReference2 != null && (interfaceC1182630glu = weakReference2.get()) != null) {
                recyclerView2 = interfaceC1182630glu.getRecyclerView();
            }
            if (selectStatusViewModelLIZ.j == null) {
                selectStatusViewModelLIZ.j = new ASListenerS16S0100000_26(selectStatusViewModelLIZ, 0);
            }
            ASListenerS16S0100000_26 aSListenerS16S0100000_26 = selectStatusViewModelLIZ.j;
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

    public C1182470gle(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = fragment;
    }

    @Override // X.InterfaceC1186810gse
    public final void searchWithCustomizeSortParam(String sortParams, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(sortParams, "sortParams");
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // X.InterfaceC1188120gul
    public final void p9(String str, String str2) {
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJJJ(this.b, str, str2, "tab_filter_click");
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void search(boolean z, boolean z2, SearchResultParam searchResultParam, boolean z3) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Fragment fragment = this.b;
        if (fragment instanceof C901250ZHc) {
            TabFeedModel tabFeedModel = ((C900270ZDi) fragment).o;
            if (tabFeedModel != null) {
                str = tabFeedModel.tabType;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "ecom_shop")) {
                int i = C1181600gkF.p;
                C1181600gkF c1181600gkFLIZ = C843503Be.LIZ(this.a);
                if (c1181600gkFLIZ != null) {
                    c1181600gkFLIZ.el1(z, searchResultParam);
                    return;
                }
                return;
            }
        }
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.a);
        if (selectStatusViewModelLIZ == null) {
            return;
        }
        selectStatusViewModelLIZ.el1(z, searchResultParam);
    }
}
