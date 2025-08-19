package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.ss.android.ugc.aweme.discover.model.SearchShopNewArrivalList;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchFragmentAddressService;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C901250ZHc<T> extends ModuleFragment<T> {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f2658J = 0;
    public C0Z14 F;
    public boolean G;
    public boolean H;
    public boolean I;

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment
    public final String CV() {
        return "shop";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void d3() {
        this.G = true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/container/SearchTabModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchTabModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment
    public final boolean FV() {
        if (this.I && this.s) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ECSearchFragmentAddressService.INSTANCE.remove(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment
    public final void uV() {
        INetworkModule<T> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null) {
            iNetworkModuleMV.cancelRequest();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment
    public final LogPbBean wV() {
        CachalotViewModule cachalotViewModule;
        C0ZF3 c0zf3;
        FeedModel feedModel;
        InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV = KV();
        if (!(interfaceC901380ZHpKV instanceof CachalotViewModule) || (cachalotViewModule = (CachalotViewModule) interfaceC901380ZHpKV) == null || (c0zf3 = cachalotViewModule.h) == null || (feedModel = c0zf3.s) == null) {
            return null;
        }
        return feedModel.getLogPb();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment
    public final Integer xV() {
        CachalotViewModule cachalotViewModule;
        C0ZF3 c0zf3;
        InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV = KV();
        if (interfaceC901380ZHpKV instanceof CachalotViewModule) {
            cachalotViewModule = (CachalotViewModule) interfaceC901380ZHpKV;
        } else {
            cachalotViewModule = null;
        }
        int iFindLastVisibleItemPosition = -1;
        if (cachalotViewModule != null && (c0zf3 = cachalotViewModule.h) != null) {
            iFindLastVisibleItemPosition = c0zf3.findLastVisibleItemPosition();
        }
        return Integer.valueOf(iFindLastVisibleItemPosition);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment
    public final String getSearchId() {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        Object obj = HV().LJIILL.get(C318870CVe.class);
        if (!(obj instanceof C318870CVe)) {
            obj = null;
        }
        C318870CVe c318870CVe = (C318870CVe) obj;
        if (c318870CVe == null) {
            return null;
        }
        return c318870CVe.LIZ;
    }

    @Override // X.C900270ZDi, com.ss.android.ugc.aweme.framework.ITabFeed
    public final boolean mD() {
        String str;
        TabFeedModel tabFeedModel = this.o;
        String str2 = null;
        if (tabFeedModel != null) {
            str = tabFeedModel.tabType;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "shop")) {
            TabFeedModel tabFeedModel2 = this.o;
            if (tabFeedModel2 != null) {
                str2 = tabFeedModel2.tabType;
            }
            if (!Intrinsics.areEqual(str2, "ecom_shop")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.C0ZHK, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        CachalotViewModule cachalotViewModule;
        C0ZF3 c0zf3;
        C0Z8N c0z8nE;
        super.onPause();
        this.I = false;
        InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV = KV();
        if ((interfaceC901380ZHpKV instanceof CachalotViewModule) && (cachalotViewModule = (CachalotViewModule) interfaceC901380ZHpKV) != null && (c0zf3 = cachalotViewModule.h) != null && (c0z8nE = c0zf3.e()) != null) {
            C0Z8G.LIZ.LJIILJJIL(c0z8nE);
        }
        SearchMediaCenter.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        CachalotViewModule cachalotViewModule;
        C0ZF3 c0zf3;
        C0Z8N c0z8nE;
        super.onResume();
        this.I = true;
        InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV = KV();
        if ((interfaceC901380ZHpKV instanceof CachalotViewModule) && (cachalotViewModule = (CachalotViewModule) interfaceC901380ZHpKV) != null && (c0zf3 = cachalotViewModule.h) != null && (c0z8nE = c0zf3.e()) != null) {
            C0Z8G.LIZ.LJIILIIL(c0z8nE);
        }
        SearchMediaCenter.LIZ.LIZIZ();
        ECSearchFragmentAddressService.INSTANCE.setCurPage(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C0Z27.LIZ) {
            this.F = C0YSH.LIZ(this);
            Bundle arguments = getArguments();
            if (arguments != null) {
                Serializable serializable = arguments.getSerializable("search_key");
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.SearchResultParam");
                TV((SearchResultParam) serializable);
            }
        }
        HV().getClass();
        this.G = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment
    public final void SV(Map<String, Object> map) {
        String str;
        String searchStyle;
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("tab_label_name", getIdentifier());
        map.put("is_cachalot", ProfileManager.VERSION);
        TabFeedModel tabFeedModel = this.o;
        String str2 = "";
        if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
            str = "";
        }
        map.put("tabType", Integer.valueOf(C0Z9K.LIZ(str)));
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            map.put("keyword", searchResultParam.getKeyword());
            map.put("search_from", searchResultParam.getSearchFrom());
            map.put("search_enter_from", searchResultParam.getSearchEnterFromPage());
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            if (searchEnterParam != null && (searchStyle = searchEnterParam.getSearchStyle()) != null) {
                str2 = searchStyle;
            }
            map.put("search_style", str2);
        }
    }

    public final void TV(SearchResultParam param) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(param, "param");
        SearchResultParam searchResultParamCopy = param.copy();
        this.c = searchResultParamCopy;
        if (searchResultParamCopy != null) {
            searchResultParamCopy.setIndex(this.l);
        }
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            searchResultParam.tabName = "SearchModuleFragment";
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            searchResultParam.activityCode = iHashCode;
        }
        SearchResultParam searchResultParam2 = this.c;
        if (searchResultParam2 != null) {
            searchResultParam2.fragmentCode = hashCode();
        }
        SearchResultParam searchResultParam3 = this.c;
        if (searchResultParam3 != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via((Fragment) this);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            searchResultParam3.setEcomBtmMap(btmSDK.createReportParams("c0.d0", pageFinderVia));
        }
        C0Z14 c0z14 = this.F;
        if (c0z14 != null) {
            c0z14.a = this.c;
        }
        this.f9484m = param.getNeedCorrect();
    }

    @Override // X.C0ZHK, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        SearchResultSessionFinishMobEvent searchResultSessionFinishMobEventLJJIII;
        String str;
        super.setUserVisibleHint(z);
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
        if (z) {
            C1176270gbe.LJIIL = this.l;
            C1176270gbe.LJI(false);
            ECSearchFragmentAddressService.INSTANCE.setCurPage(this);
            if (this.G && C1176270gbe.LJIJJ) {
                INetworkModule<T> iNetworkModuleMV = MV();
                if (iNetworkModuleMV == null) {
                    return;
                }
                C899580ZAr value = ((SearchKeywordViewModel) ViewModelProviders.of(HV().LIZJ).get(SearchKeywordViewModel.class)).Yk1().getValue();
                if (value != null) {
                    str = value.LIZ;
                } else {
                    str = null;
                }
                C1183850gns<?> c1183850gnsRK = iNetworkModuleMV.rK();
                c1183850gnsRK.LJJIJIIJI("switch_tab");
                c1183850gnsRK.LJJIFFI(str);
                iNetworkModuleMV.Rv(new C901420ZHt(INetworkModule.RequestType.REFRESH, INetworkModule.RequestSource.DEFAULT), c1183850gnsRK);
                HV().LJI = c1183850gnsRK;
                this.G = false;
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LJJIII() != null) {
                SearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
            }
        }
        if (this.H && !z) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ2 != null && (searchResultSessionFinishMobEventLJJIII = iSearchBusinessServiceLIZIZ2.LJJIII()) != null) {
                searchResultSessionFinishMobEventLJJIII.logSearchSessionFinish(this.c, null, this);
            }
        }
        this.H = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC1163690gHM
    public final void uu(SearchResultParam searchResultParam, FilterOption filterOption) {
        INetworkModule<T> iNetworkModuleMV;
        C899580ZAr value;
        String str;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        TV(searchResultParam);
        FragmentActivity activity = getActivity();
        if (activity != null && (iNetworkModuleMV = MV()) != null && this.s && (value = ((SearchKeywordViewModel) ViewModelProviders.of(activity).get(SearchKeywordViewModel.class)).Yk1().getValue()) != null && (str = value.LIZ) != null) {
            if (Intrinsics.areEqual(searchResultParam.getSearchFrom(), "correct_word")) {
                C1183850gns<?> c1183850gnsRK = iNetworkModuleMV.rK();
                c1183850gnsRK.LJJIFFI(str);
                iNetworkModuleMV.Rv(new C901420ZHt(INetworkModule.RequestType.REFRESH, INetworkModule.RequestSource.CORRECT), c1183850gnsRK);
                HV().LJI = c1183850gnsRK;
                return;
            }
            C1183850gns<?> c1183850gnsRK2 = iNetworkModuleMV.rK();
            c1183850gnsRK2.LJJIFFI(str);
            Rx(c1183850gnsRK2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C0ZI1 c0zi1;
        C0ZI1 c0zi12;
        View viewLIZLLL;
        int i;
        DmtTextLoadingLayout dmtTextLoadingLayoutLJIILJJIL;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (C0Z27.LIZIZ) {
            this.F = C0YSH.LIZ(this);
            Bundle arguments = getArguments();
            if (arguments != null) {
                Serializable serializable = arguments.getSerializable("search_key");
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.SearchResultParam");
                TV((SearchResultParam) serializable);
            }
        }
        SearchShopNewArrivalList.INSTANCE.getHasCheckedNewArrivalList().postValue(MapsKt__MapsKt.emptyMap());
        InterfaceC901450ZHw interfaceC901450ZHwNV = NV();
        if (interfaceC901450ZHwNV instanceof C0ZI1) {
            c0zi1 = (C0ZI1) interfaceC901450ZHwNV;
        } else {
            c0zi1 = null;
        }
        int i4 = -1;
        if (c0zi1 != null && (dmtTextLoadingLayoutLJIILJJIL = c0zi1.LJIILJJIL()) != null) {
            ViewExtensionsKt.LJIIIZ(dmtTextLoadingLayoutLJIILJJIL);
            ViewGroup.LayoutParams layoutParams = dmtTextLoadingLayoutLJIILJJIL.getLayoutParams();
            if (layoutParams != null) {
                i2 = layoutParams.width;
            } else {
                i2 = -1;
            }
            ViewGroup.LayoutParams layoutParams2 = dmtTextLoadingLayoutLJIILJJIL.getLayoutParams();
            if (layoutParams2 != null) {
                i3 = layoutParams2.height;
            } else {
                i3 = -1;
            }
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i2, i3);
            layoutParams3.gravity = 17;
            ((ViewGroup) view).addView(dmtTextLoadingLayoutLJIILJJIL, layoutParams3);
        }
        InterfaceC901450ZHw interfaceC901450ZHwNV2 = NV();
        if ((interfaceC901450ZHwNV2 instanceof C0ZI1) && (c0zi12 = (C0ZI1) interfaceC901450ZHwNV2) != null && (viewLIZLLL = c0zi12.LIZLLL()) != null) {
            ViewExtensionsKt.LJIIIZ(viewLIZLLL);
            ViewGroup.LayoutParams layoutParams4 = viewLIZLLL.getLayoutParams();
            if (layoutParams4 != null) {
                i = layoutParams4.width;
            } else {
                i = -1;
            }
            ViewGroup.LayoutParams layoutParams5 = viewLIZLLL.getLayoutParams();
            if (layoutParams5 != null) {
                i4 = layoutParams5.height;
            }
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(i, i4);
            layoutParams6.gravity = 17;
            ((ViewGroup) view).addView(viewLIZLLL, layoutParams6);
        }
    }
}
