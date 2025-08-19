package X;

import Y.ASListenerS12S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@BtmPage("a1128.b0534")
/* renamed from: X.0Z5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C898190Z5i extends C0ZC7<SearchAwemeFeed> implements InterfaceC1477705jg, InterfaceC1017920cUF, InterfaceC1017820cU5 {
    public static final /* synthetic */ int g2 = 0;
    public C1017840cU7 T1 = yW();
    public C0Z5R V1;
    public ViewGroup b2;

    @Override // X.InterfaceC1017820cU5
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z53
    public final String cx() {
        return "search_video";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/presenter/SearchFeedFragment";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void nW() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.InterfaceC1512505pI
    public final void loadMore() {
        super.loadMore();
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(C898190Z5i.class, "a1128.b0534", true);
    }

    public C898190Z5i() {
        this.f = C1165780gKj.LIZJ;
    }

    public static boolean AW() {
        return ABManager.getInstance().getBooleanValue(true, "video_search_result_is_staggered", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final boolean gW() {
        if (AW()) {
            return true;
        }
        return false;
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        CachalotALog.LJ("SearchFeedFragment", "before onDestroy");
        super.onDestroy();
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1017840cU7 c1017840cU7 = this.T1;
        Intrinsics.checkNotNull(c1017840cU7);
        c1017840cU7.onDestroyView();
    }

    public final C0Z57 zW() {
        C0Z54<?> c0z54VW = vW();
        if (c0z54VW instanceof C0Z57) {
            return (C0Z57) c0z54VW;
        }
        return null;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        Object model = vW().getModel();
        Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
        return ((AbstractC1023460cdB) model).isHasMore();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        CachalotALog.LJ("SearchFeedFragment", "before onPause");
        super.onPause();
        C1017840cU7 c1017840cU7 = this.T1;
        if (c1017840cU7 != null) {
            Intrinsics.checkNotNull(c1017840cU7);
            c1017840cU7.onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZIZ, this.T1);
        return sparseArrayRegisterComponents;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final int GV() {
        int i = 0;
        for (Object obj : VV()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer num = ((TabFeedModel) obj).feedType;
            if (num != null && num.intValue() == 2) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initAdapter() {
        C1017840cU7 c1017840cU7 = this.T1;
        Intrinsics.checkNotNull(c1017840cU7);
        Object objLLI = c1017840cU7.LLI();
        Intrinsics.checkNotNull(objLLI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.BaseAdapter<com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed>");
        BaseAdapter<D> baseAdapter = (BaseAdapter) objLLI;
        Intrinsics.checkNotNullParameter(baseAdapter, "<set-?>");
        this.T = baseAdapter;
        C1017840cU7 c1017840cU72 = this.T1;
        Intrinsics.checkNotNull(c1017840cU72);
        C1020100cXl c1020100cXl = c1017840cU72.h;
        Intrinsics.checkNotNullExpressionValue(c1020100cXl, "getCellFeedAdapterWrapper(...)");
        this.U = c1020100cXl;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C1017840cU7 c1017840cU7;
        CachalotALog.LJ("SearchFeedFragment", "before onResume");
        super.onResume();
        if (getUserVisibleHint() && !C1678910tgM.LIZ() && (c1017840cU7 = this.T1) != null) {
            Intrinsics.checkNotNull(c1017840cU7);
            c1017840cU7.onResume();
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Z5k] */
    public final C1017840cU7 yW() {
        int i;
        if (this.T1 == null) {
            SearchResultParam searchResultParam = this.d;
            if (AW()) {
                i = 15;
            } else {
                i = 9;
            }
            this.T1 = new C1017840cU7(searchResultParam, this, this, this, i, new InterfaceC872300Y3t() { // from class: X.0Z5k
                @Override // X.InterfaceC872300Y3t
                public final Fragment getContainerFragment() {
                    return null;
                }

                @Override // X.InterfaceC872300Y3t
                public final String getIdentifier() {
                    return "feed";
                }

                @Override // X.InterfaceC872300Y3t
                public final Object getAdapter() {
                    InterfaceC1017870cUA interfaceC1017870cUALLI = this.a.yW().LLI();
                    Intrinsics.checkNotNullExpressionValue(interfaceC1017870cUALLI, "getCellFeedAdapter(...)");
                    return interfaceC1017870cUALLI;
                }

                @Override // X.InterfaceC872300Y3t
                public final Context getContext() {
                    this.a.getClass();
                    C898190Z5i c898190Z5i = this.a;
                    c898190Z5i.getClass();
                    Intrinsics.checkNotNull(c898190Z5i);
                    return c898190Z5i.getActivity();
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean isActive() {
                    this.a.getClass();
                    C898190Z5i c898190Z5i = this.a;
                    c898190Z5i.getClass();
                    Intrinsics.checkNotNull(c898190Z5i);
                    if (!c898190Z5i.isDetached()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean M() {
                    this.a.getClass();
                    C898190Z5i c898190Z5i = this.a;
                    c898190Z5i.getClass();
                    Intrinsics.checkNotNull(c898190Z5i);
                    if (c898190Z5i.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                        C898190Z5i c898190Z5i2 = this.a;
                        c898190Z5i2.getClass();
                        Intrinsics.checkNotNull(c898190Z5i2);
                        if (c898190Z5i2.getUserVisibleHint()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
        }
        C1017840cU7 c1017840cU7 = this.T1;
        Intrinsics.checkNotNull(c1017840cU7);
        return c1017840cU7;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initPresenter() {
        this.L1 = new C0Z57();
        vW().LJJ(this);
        vW().b = this;
        vW().LJJLIIIJ(this);
        vW().LJJJJL(this.T1);
        C0Z5R c0z5r = new C0Z5R();
        this.V1 = c0z5r;
        Intrinsics.checkNotNull(c0z5r);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        c0z5r.b = C882260YcX.LIZ(context);
        C0Z57 c0z57ZW = zW();
        if (c0z57ZW != null) {
            c0z57ZW.bindModel(this.V1);
        }
        C0Z5R c0z5r2 = this.V1;
        if (c0z5r2 != null) {
            String str = "guide_search";
            if (!Intrinsics.areEqual(this.g, "guide_search")) {
                str = "video_search";
            }
            c0z5r2.a = str;
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0G80] */
    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void eW() {
        String str;
        String str2;
        ?? model;
        C0Z54<?> c0z54VW = vW();
        if (c0z54VW != null) {
            int iKV = KV();
            T t2 = c0z54VW.mModel;
            if (t2 != 0) {
                ((AbstractC897200Z1n) t2).LJJJLL(iKV);
            }
        }
        C0Z54<?> c0z54VW2 = vW();
        if (c0z54VW2 != null && (model = c0z54VW2.getModel()) != 0 && model.isLoading()) {
            return;
        }
        C0Z5K c0z5k = new C0Z5K(4);
        c0z5k.LIZ.LJIIJ = this.f9484m;
        c0z5k.LIZ.LJIIJJI = vV();
        C0ZDW c0zdwUV = UV();
        String str3 = null;
        if (c0zdwUV != null) {
            str = c0zdwUV.d;
        } else {
            str = null;
        }
        c0z5k.LIZ().LJI = str;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV2 = UV();
        if (c0zdwUV2 != null) {
            str2 = c0zdwUV2.f;
        } else {
            str2 = null;
        }
        c0z5k.LIZ().LJFF = str2;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV3 = UV();
        if (c0zdwUV3 != null) {
            str3 = c0zdwUV3.e;
        }
        c0z5k.LIZ().LJII = str3;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0Z5N c0z5n = c0z5k.LIZ;
        C0Z57 c0z57ZW = zW();
        if (c0z57ZW != null) {
            c0z57ZW.LJJLIIIJJI(c0z5n);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z56
    public final void LLILZIL(String str) {
        C1017840cU7 c1017840cU7 = this.T1;
        if (c1017840cU7 != null) {
            c1017840cU7.LLIIII(str);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        CachalotALog.LJ("SearchFeedFragment", "before onViewStateRestored");
        super.onViewStateRestored(bundle);
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        C1017840cU7 c1017840cU7 = this.T1;
        if (c1017840cU7 != null) {
            if (z) {
                c1017840cU7.r.resetLoadMoreState();
            } else {
                c1017840cU7.r.LLLLLLLLLL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void hW(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.hW(param);
        C1017840cU7 c1017840cU7 = this.T1;
        if (c1017840cU7 != null) {
            c1017840cU7.q = param;
            C882720YdH c882720YdH = c1017840cU7.r;
            if (c882720YdH != null) {
                c882720YdH.I = param;
            }
        }
        C0Z5R c0z5r = this.V1;
        if (c0z5r != null) {
            String str = "guide_search";
            if (!Intrinsics.areEqual(this.g, "guide_search")) {
                str = "video_search";
            }
            c0z5r.a = str;
        }
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C1017840cU7 c1017840cU7 = this.T1;
        Intrinsics.checkNotNull(c1017840cU7);
        c1017840cU7.setUserVisibleHint(z);
        if (!z) {
            C1017840cU7 c1017840cU72 = this.T1;
            Intrinsics.checkNotNull(c1017840cU72);
            C1332540kfh c1332540kfh = c1017840cU72.c;
            if (c1332540kfh != null) {
                c1332540kfh.LIZIZ();
                return;
            }
            return;
        }
        C1017840cU7 c1017840cU73 = this.T1;
        Intrinsics.checkNotNull(c1017840cU73);
        if (c1017840cU73.isViewValid()) {
            int childCount = c1017840cU73.f.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.ViewHolder childViewHolder = c1017840cU73.f.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1017840cU73.f, i));
                if (childViewHolder.getItemViewType() == 0) {
                    AbstractC874350YBq abstractC874350YBq = (AbstractC874350YBq) childViewHolder;
                    if (!abstractC874350YBq.t2()) {
                        abstractC874350YBq.q2();
                        abstractC874350YBq.u2();
                    }
                }
            }
        }
        c1017840cU73.LLIIIL(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z56
    public final boolean u(GuideSearchData guideSearchData) {
        QueryCorrectInfo queryCorrectInfoLJJIZ;
        AbstractC897200Z1n abstractC897200Z1n;
        if (!isViewValid()) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(guideSearchData.LJ(), ProfileManager.VERSION);
        C0Z57 c0z57ZW = zW();
        if (c0z57ZW != null && (abstractC897200Z1n = (AbstractC897200Z1n) c0z57ZW.getModel()) != null) {
            queryCorrectInfoLJJIZ = abstractC897200Z1n.LJJIZ();
        } else {
            queryCorrectInfoLJJIZ = null;
        }
        if (queryCorrectInfoLJJIZ != null) {
            C900910ZFu c900910ZFu = this.P;
            if (c900910ZFu != null) {
                C900910ZFu.LLJJIJIL(c900910ZFu, guideSearchData.LIZLLL(), guideSearchData.LIZ(), zV(), zAreEqual);
            }
            TV().Zk1(zV(), UGCMonitor.TYPE_VIDEO);
        }
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            Intrinsics.checkNotNull(searchResultParam);
            if (searchResultParam.fromGuideSearch()) {
                SearchResultParam searchResultParam2 = this.c;
                Intrinsics.checkNotNull(searchResultParam2);
                if (!Intrinsics.areEqual(searchResultParam2.getEnterMethod(), "switch_tab")) {
                    return true;
                }
            }
        }
        if (CollectionUtils.isEmpty(guideSearchData.LIZLLL())) {
            C900910ZFu c900910ZFu2 = this.P;
            if (c900910ZFu2 != null) {
                C900910ZFu.LLJJIJIL(c900910ZFu2, guideSearchData.LIZLLL(), guideSearchData.LIZ(), zV(), zAreEqual);
            }
            TV().Zk1(zV(), UGCMonitor.TYPE_VIDEO);
            return false;
        }
        if (this.P == null) {
            C900910ZFu c900910ZFu3 = new C900910ZFu(NV());
            c900910ZFu3.a.k = Integer.valueOf(this.P1);
            this.P = c900910ZFu3;
        }
        C900910ZFu c900910ZFu4 = this.P;
        if (c900910ZFu4 != null) {
            C900910ZFu.LLJJIJIL(c900910ZFu4, guideSearchData.LIZLLL(), guideSearchData.LIZ(), zV(), zAreEqual);
        }
        TV().Zk1(zV(), UGCMonitor.TYPE_VIDEO);
        return true;
    }

    @Override // X.C0ZC7
    public final void wW(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent.LJJIJLIJ(C1182980gmT.LJIIIIZZ(this.c));
        C0Z5K c0z5k = new C0Z5K(1);
        c0z5k.LIZ.LJIIJ = this.f9484m;
        FilterOption filterOptionVV = vV();
        C0Z5N c0z5n = c0z5k.LIZ;
        c0z5n.LJIIJJI = filterOptionVV;
        c0z5n.LJIIIZ = true;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        if (Intrinsics.areEqual("switch_tab", this.h)) {
            c0z5k.LIZ().LIZLLL = PV();
            Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
            c0z5k.LIZ().LJIIIIZZ = RV();
            Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        }
        C0ZDW c0zdwUV = UV();
        if (c0zdwUV != null) {
            str = c0zdwUV.g;
        } else {
            str = null;
        }
        c0z5k.LIZ().LJ = str;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV2 = UV();
        if (c0zdwUV2 != null) {
            str2 = c0zdwUV2.e;
        } else {
            str2 = null;
        }
        c0z5k.LIZ().LJII = str2;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV3 = UV();
        if (c0zdwUV3 != null) {
            str3 = c0zdwUV3.d;
        } else {
            str3 = null;
        }
        c0z5k.LIZ().LJI = str3;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV4 = UV();
        if (c0zdwUV4 != null) {
            str4 = c0zdwUV4.f;
        } else {
            str4 = null;
        }
        c0z5k.LIZ().LJFF = str4;
        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0Z5N c0z5n2 = c0z5k.LIZ;
        C0Z57 c0z57ZW = zW();
        if (c0z57ZW != null) {
            c0z57ZW.LJJLIIIJJI(c0z5n2);
        }
        C1182980gmT.LJIIIIZZ(this.c).LJJIJL(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onLoadLatestResult(List<? extends SearchAwemeFeed> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1017840cU7 c1017840cU7 = this.T1;
        Intrinsics.checkNotNull(c1017840cU7);
        c1017840cU7.onLoadMoreResult(list, z);
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        CachalotALog.LJ("SearchFeedFragment", "before onViewCreated");
        super.onViewCreated(view, bundle);
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void kW(int i, FilterOption filterOption) {
        super.kW(i, filterOption);
        C1017840cU7 c1017840cU7 = this.T1;
        if (c1017840cU7 != null) {
            SearchResultParam searchResultParam = this.d;
            c1017840cU7.q = searchResultParam;
            C882720YdH c882720YdH = c1017840cU7.r;
            if (c882720YdH != null) {
                c882720YdH.I = searchResultParam;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onLoadMoreResult(List<? extends SearchAwemeFeed> list, boolean z) {
        C1017840cU7 c1017840cU7 = this.T1;
        Intrinsics.checkNotNull(c1017840cU7);
        c1017840cU7.onLoadMoreResult(list, z);
        C1170960gT5.LIZLLL("result", UGCMonitor.TYPE_VIDEO);
        C1183110gmg.LIZ.LJFF(this.d);
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZAk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1183110gmg c1183110gmg = C1183110gmg.LIZ;
                    C1183120gmh c1183120gmhLIZLLL = C1183110gmg.LIZLLL(this.a.d);
                    c1183120gmhLIZLLL.LJIIIIZZ();
                    c1183120gmhLIZLLL.LJ();
                    c1183120gmhLIZLLL.LJFF(0);
                    c1183120gmhLIZLLL.LIZLLL();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onRefreshResult(List<? extends SearchAwemeFeed> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!isViewValid()) {
            return;
        }
        if (!list.isEmpty()) {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8, 16, 1}, 1000L, JatoTrigger.ON_REFRESH);
        }
        if (getMRecyclerView() != null) {
            C1017840cU7 c1017840cU7 = this.T1;
            Intrinsics.checkNotNull(c1017840cU7);
            c1017840cU7.onRefreshResult(list, z);
            SearchFragment.jW(this);
            oW(false);
        }
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.reset();
        }
        pW();
        fW(true);
        scrollToTop();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void WV(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        initStatusView();
        C1017840cU7 c1017840cU7 = this.T1;
        Intrinsics.checkNotNull(c1017840cU7);
        c1017840cU7.onViewCreated(view, bundle);
        C1017840cU7 c1017840cU72 = this.T1;
        Intrinsics.checkNotNull(c1017840cU72);
        c1017840cU72.getClass();
        C1017840cU7 c1017840cU73 = this.T1;
        if (c1017840cU73 != null) {
            c1017840cU73.s = UGCMonitor.TYPE_VIDEO;
        }
        initAdapter();
        RecyclerView recyclerView = getMRecyclerView();
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new ASListenerS12S0100000_21(this, 8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC898240Z5n(this, recyclerView));
        OV().b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198);
        C1017840cU7 c1017840cU74 = this.T1;
        Intrinsics.checkNotNull(c1017840cU74);
        if (AW()) {
            i = 15;
        } else {
            i = 9;
        }
        c1017840cU74.p = i;
        C1017840cU7 c1017840cU75 = this.T1;
        Intrinsics.checkNotNull(c1017840cU75);
        C0YVS c0yvs = new C0YVS();
        RecyclerView recyclerView2 = c1017840cU75.f;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(c0yvs);
        }
        C1017840cU7 c1017840cU76 = this.T1;
        Intrinsics.checkNotNull(c1017840cU76);
        Object obj = c1017840cU76.g;
        if (obj != null) {
            ((AbstractC1334170kiK) obj).o = this;
        }
        C1017840cU7 c1017840cU77 = this.T1;
        Intrinsics.checkNotNull(c1017840cU77);
        c1017840cU77.l = this;
        C1017840cU7 c1017840cU78 = this.T1;
        Intrinsics.checkNotNull(c1017840cU78);
        RecyclerView recyclerView3 = c1017840cU78.f;
        if (recyclerView3 != null && (recyclerView3 instanceof FpsRecyclerView)) {
            ((FpsRecyclerView) recyclerView3).setLabel("");
        }
        FpsMonitorFactory.LIZ("").startRecyclerView(c1017840cU78.f);
        C882720YdH c882720YdH = c1017840cU78.r;
        if (c882720YdH != null) {
            c882720YdH.j = "";
        }
        if (gW()) {
            if (!AW()) {
                getMRecyclerView().setPadding(0, (int) UIUtils.dip2Px(getMRecyclerView().getContext(), 8.0f), 0, 0);
            }
            getMRecyclerView().setClipToPadding(false);
        }
        View view2 = (View) this.f9486J.getValue();
        if (view2 != null) {
            view2.setBackground(null);
        }
        this.b2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        this.w = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo);
        ViewGroup viewGroup = this.b2;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CachalotALog.LJ("SearchFeedFragment", "before onCreateView");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String label) {
        String str;
        int i;
        SearchCommonMobParam searchCommonMobParamLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(label, "label");
        FragmentActivity activity = getActivity();
        if (activity == null || aweme == null) {
            return;
        }
        Object model = vW().getModel();
        Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) model;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZ) == null) {
            str = "";
        }
        int enterpriseType = aweme.getEnterpriseType();
        if (AW()) {
            i = 15;
        } else {
            i = 9;
        }
        C0YAC.LIZ(view, aweme, label, activity, abstractC1023460cdB, enterpriseType, i, zV(), str, this.j);
    }
}
