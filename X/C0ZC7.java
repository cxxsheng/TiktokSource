package X;

import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZC7, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0ZC7<D> extends SearchFragment<D> implements C0YWK {
    public C0Z54<?> L1;
    public int P1;

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchOriginalFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchOriginalFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.framework.ITabFeed
    public final boolean mD() {
        return false;
    }

    public boolean uW() {
        return this instanceof C898190Z5i;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final int getPageIndex() {
        return this.P1;
    }

    public final C0Z54<?> vW() {
        C0Z54<?> c0z54 = this.L1;
        if (c0z54 != null) {
            return c0z54;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (C3255017y.LIZ && this.L1 != null) {
            vW().unBindView();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (!C3255017y.LIZ && this.L1 != null) {
            vW().unBindView();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public void showLoadEmpty() {
        ISearchBusinessModel iSearchBusinessModel;
        if (vW().getModel() != null) {
            C0ZAU c0zau = (C0ZAU) this.y1.getValue();
            Object data = vW().getModel().getData();
            if (data instanceof ISearchBusinessModel) {
                iSearchBusinessModel = (ISearchBusinessModel) data;
            } else {
                iSearchBusinessModel = null;
            }
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C0ZAU.LIZIZ(c0zau, iSearchBusinessModel, null, 2);
            if (dmtDefaultStatusLIZIZ != null) {
                rW(dmtDefaultStatusLIZIZ);
                return;
            }
        }
        ZV();
        SearchFragment.jW(this);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public void eW() {
        FilterOption filterOption;
        C0Z54<?> c0z54VW = vW();
        int iKV = KV();
        T t2 = c0z54VW.mModel;
        if (t2 != 0) {
            ((AbstractC897200Z1n) t2).LJJJLL(iKV);
        }
        if (vW().getModel().isLoading()) {
            return;
        }
        C0Z54<?> c0z54VW2 = vW();
        Object[] objArr = new Object[4];
        objArr[0] = 4;
        objArr[1] = 1;
        objArr[2] = Integer.valueOf(this.f9484m);
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            filterOption = searchResultParam.getFilterOption();
        } else {
            filterOption = null;
        }
        objArr[3] = filterOption;
        c0z54VW2.sendRequest(objArr);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z = C0Z27.LIZ;
        boolean z2 = C0Z27.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void setPageIndex(int i) {
        T t2;
        if (this.L1 != null && (t2 = vW().mModel) != 0) {
            ((AbstractC897200Z1n) t2).LJJLIL(i);
        }
        this.P1 = i;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
    }

    public void wW(int i) {
        vW().sendRequest(1, Integer.valueOf(i), Integer.valueOf(this.f9484m));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void fW(boolean z) {
        boolean z2;
        SearchAdInfo searchAdInfoLJIJJ;
        GlobalDoodleConfig globalDoodleConfig;
        String strO2 = o2();
        Object model = vW().getModel();
        Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.presenter.SearchBaseModel<*, *>");
        AbstractC897200Z1n abstractC897200Z1n = (AbstractC897200Z1n) model;
        ISearchBusinessModel iSearchBusinessModel = (ISearchBusinessModel) abstractC897200Z1n.getData();
        if (iSearchBusinessModel != null && (globalDoodleConfig = iSearchBusinessModel.getGlobalDoodleConfig()) != null && globalDoodleConfig.jumpGeneral == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJJJJ = abstractC897200Z1n.LJJJJ();
        String strZV = zV();
        T t2 = abstractC897200Z1n.mData;
        if (t2 == 0) {
            searchAdInfoLJIJJ = null;
        } else {
            searchAdInfoLJIJJ = ((ISearchBusinessModel) t2).LJIJJ();
        }
        lW(strO2, strLJJJJ, strZV, z, searchAdInfoLJIJJ, z2);
        C0Z2L.LIZ.onSendSearchEvent(strO2, abstractC897200Z1n.LJJJJ());
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.L1 != null) {
            C0Z54<?> c0z54VW = vW();
            int i = this.P1;
            T t2 = c0z54VW.mModel;
            if (t2 != 0) {
                ((AbstractC897200Z1n) t2).LJJLIL(i);
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(activity).yl1().observe(activity, new AObjectS159S0100000_21(this, 234));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public void kW(int i, FilterOption filterOption) {
        String str;
        String str2;
        C0ZCB c0zcb;
        String first;
        Pair<String, String> pair;
        super.kW(i, filterOption);
        if (NetworkUtils.isNetworkAvailable(getActivity())) {
            if (C0Z27.LIZ) {
                SearchResultParam searchResultParam = this.c;
                this.d = searchResultParam;
                String second = this.h;
                if (C1176270gbe.LIZJ) {
                    if (searchResultParam != null && !searchResultParam.isDirectJump()) {
                        Pair<String, String> pair2 = SV().j;
                        if (pair2 != null) {
                            first = pair2.getFirst();
                        } else {
                            first = null;
                        }
                        if (!Intrinsics.areEqual(first, C1176270gbe.LJIILL) || (pair = SV().j) == null || (second = pair.getSecond()) == null) {
                            second = "click_more_general_list";
                        }
                    }
                } else if (C1176270gbe.LJIIJ && C1176270gbe.LJIIL != this.P1 && searchResultParam != null && !searchResultParam.isDirectJump()) {
                    second = "switch_tab";
                }
                C0Z54<?> c0z54VW = vW();
                int iKV = KV();
                T t2 = c0z54VW.mModel;
                if (t2 != 0) {
                    ((AbstractC897200Z1n) t2).LJJJLL(iKV);
                }
                vW().LJJLIIIJILLIZJL(second);
                wW(i);
            } else {
                C0Z54<?> c0z54VW2 = vW();
                int iKV2 = KV();
                T t3 = c0z54VW2.mModel;
                if (t3 != 0) {
                    ((AbstractC897200Z1n) t3).LJJJLL(iKV2);
                }
                vW().LJJLIIIJILLIZJL(this.h);
                wW(i);
            }
            TabFeedModel tabFeedModel = this.L;
            if (tabFeedModel != null && (str2 = tabFeedModel.tabType) != null && (c0zcb = (C0ZCB) this.I.getValue()) != null) {
                c0zcb.Zk1(str2, true);
            }
            C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
            When when = When.SEARCH_RESULT_PAGE_REFRESH_LOADING;
            TabFeedModel tabFeedModel2 = this.L;
            if (tabFeedModel2 == null || (str = tabFeedModel2.tabType) == null) {
                str = "";
            }
            c1169800gRDLIZ.LIZJ(when, new C0ZC8(str));
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            Worker.postMain(new Runnable(this) { // from class: X.0ZC6
                public CallbackRunnable _d_p;
                public final /* synthetic */ C0ZC7<D> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.isViewValid()) {
                        return;
                    }
                    this.a.dW();
                    this.a.RD();
                }
            }, 100);
        }
    }
}
