package X;

import Y.AObjectS82S0200000_26;
import Y.AObserverS256S0100000_26;
import Y.AObserverS395S0200000_26;
import Y.ARunnableS362S0100000_26;
import android.animation.LayoutTransition;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.service.DefaultSearchLuckyImpl;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.deeplink.ISearchLuckyService;
import com.ss.android.ugc.aweme.deeplink.Task;
import com.ss.android.ugc.aweme.discover.absettings.CommonHideDynamicTabExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchResultParamManagerExperiment;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.ActivityTag;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchRequestStateViewModel;
import com.ss.android.ugc.aweme.discover.model.TagConfig;
import com.ss.android.ugc.aweme.discover.model.TagTextConf;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabJumpCenter;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabViewModel;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.PopoverGuideHelper;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper;
import com.ss.android.ugc.aweme.discover.utils.ActivityTagShowHelper;
import com.ss.android.ugc.aweme.framework.tab.OnTabFeedPageChangeListener;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBgColorHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPadAndFoldTabWidthAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTabReorderBlackListExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTabReorderPositionExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchCheckRefreshTabSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchParamsUpdateFixSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchParamsUpdateSwitchTabFixSettings;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SwitchColumnControlExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchEventExperiment;
import com.ss.android.ugc.aweme.search.components.event.VerticalSearchMonitorEvent;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchResultSwitchTabMobEvent;
import com.ss.android.ugc.aweme.search.model.PassThroughParamsHolder;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment;
import com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideSyncManager;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.TabGuideDataFromByteSync;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.aweme.settings.SearchTabJumpKeywordFixConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0gau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1175810gau extends SearchSwipeBaseFragment implements InterfaceC891270Yr4, InterfaceC1162780gFt {
    public static final int P0 = (int) C850710XIs.LIZIZ(3);
    public static final int V0 = (int) C850710XIs.LIZIZ(10);
    public static final int b1 = (int) C850710XIs.LIZIZ(44);
    public ViewGroup A;
    public ViewGroup B;
    public ViewGroup C;
    public InterfaceC1178310gew D;
    public C900880ZFr E;
    public C884030YfO F;
    public SearchFilterViewHelper G;
    public SearchTabStatusViewModel H;
    public SearchUpdateDynamicTabViewModel I;

    /* renamed from: J, reason: collision with root package name */
    public ActivityTagShowHelper f2982J;
    public ISearchCommodityTabViewModel K;
    public InterfaceC1175980gbB L;
    public C1175910gb4 M;
    public C1176450gbw Q;
    public VosViewModel S;
    public SearchSwipeBackViewModel T;
    public C1172620gVl V;
    public C1172670gVq W;
    public SearchResultParam d;
    public ViewGroup e;
    public ViewPager f;
    public C1170460gSH g;
    public InterfaceC1170470gSI h;
    public OnTabFeedPageChangeListener j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTabLayout f2986m;
    public AppCompatImageView n;
    public FrameLayout o;
    public View p;
    public View q;
    public ViewPager.OnPageChangeListener r;
    public SearchIntermediateViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public C899600ZAt f2987t;
    public SearchRequestStateViewModel u;
    public C880470YZe v;
    public int w;
    public DmtTabLayout.OnTabSelectedListener x;
    public ScrollBgColorHelper y;
    public C1176290gbg z;
    public final Gson N = new Gson();

    /* renamed from: O, reason: collision with root package name */
    public C16GU f2983O = null;
    public MultiColumnViewModel P = null;
    public C1175850gay R = null;
    public C1163700gHN U = null;

    /* renamed from: X, reason: collision with root package name */
    public Boolean f2984X = Boolean.TRUE;

    /* renamed from: Y, reason: collision with root package name */
    public final C1183050gma f2985Y = new C1183050gma(hashCode());
    public ISearchLuckyService Z = null;
    public final HashMap<String, C1162770gFs> H0 = new HashMap<>();
    public final HashMap<String, Boolean> L0 = new HashMap<>();

    public void EV() {
    }

    public void KV(int i, int i2, String str, String str2, String str3, String str4, String str5) {
    }

    public void XV() {
    }

    public void ZV() {
    }

    public void eW(Boolean bool) {
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public void pW(int i, boolean z) {
    }

    public void rW(boolean z) {
    }

    public void sW(int i, SearchCommodityCoinTaskBannerResponse searchCommodityCoinTaskBannerResponse, SearchCommodityCoinTaskBannerResponse searchCommodityCoinTaskBannerResponse2) {
    }

    public Boolean HV() {
        return Boolean.FALSE;
    }

    @Override // X.InterfaceC1162780gFt
    public final Map<String, C1162770gFs> RF() {
        return this.H0;
    }

    @Override // X.InterfaceC1162780gFt
    public final int cF() {
        ViewPager viewPager = this.f;
        if (viewPager != null) {
            return viewPager.getCurrentItem();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("search");
        return analysis;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        cW(this.w);
    }

    public final SearchEnterParam xV() {
        return C1164630gIs.al1(getActivity()).a;
    }

    public final void PV() {
        C1170460gSH c1170460gSH = this.g;
        if (c1170460gSH != null) {
            T t2 = c1170460gSH.g;
            if ((t2 instanceof SearchFragment) && (t2 instanceof C898190Z5i)) {
                t2.getClass();
            }
        }
        InterfaceC1176020gbF interfaceC1176020gbFAV = AV();
        if (interfaceC1176020gbFAV != null) {
            interfaceC1176020gbFAV.LLJZIJLIL();
        }
    }

    public final String getKeyWord() {
        if (LJJ() != null) {
            return LJJ().getKeyword();
        }
        return "";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        EventBus eventBus = EventBus.getDefault();
        if (isRegisterEventBus() && eventBus.isRegistered(this)) {
            eventBus.unregister(this);
        }
        C900120ZCt.LIZ.getClass();
    }

    public final InterfaceC1176020gbF AV() {
        C874120YAt c874120YAt;
        C1170460gSH c1170460gSH = this.g;
        if (c1170460gSH == null) {
            return null;
        }
        Object obj = (InterfaceC897950Z4k) c1170460gSH.LJJII(this.w);
        if (!(obj instanceof TabSearchModuleFeedFragment) || (c874120YAt = ((C0ZHI) obj).c) == null) {
            return null;
        }
        IModule iModuleLIZ = c874120YAt.LIZ("MultiColumnMobModule");
        if (!(iModuleLIZ instanceof InterfaceC1176020gbF)) {
            return null;
        }
        return (InterfaceC1176020gbF) iModuleLIZ;
    }

    public final SearchEnterParam BV() {
        boolean zLJJIIZ;
        EcommerceService orNull = EcommerceService.CC.getOrNull();
        if (orNull != null) {
            zLJJIIZ = orNull.LJJIIZ(getContext());
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            return this.V.al1();
        }
        return this.d.getSearchEnterParam();
    }

    public final void GV() {
        AbstractC1175840gax abstractC1175840gax;
        this.f2986m.measure(View.MeasureSpec.makeMeasureSpec(this.k, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f2986m.getLayoutParams().width, Integer.MIN_VALUE));
        uW(false);
        DmtTabLayout dmtTabLayout = this.f2986m;
        if (dmtTabLayout != null) {
            TimonTransmit.android_view_View_post(dmtTabLayout, new ARunnableS362S0100000_26(this, 6));
        }
        C1175850gay c1175850gay = this.R;
        if (c1175850gay != null && (abstractC1175840gax = c1175850gay.LJ) != null) {
            abstractC1175840gax.LJFF();
        }
    }

    public final SearchResultParam LJJ() {
        boolean zLJJIIZ;
        EcommerceService orNull = EcommerceService.CC.getOrNull();
        if (orNull != null) {
            zLJJIIZ = orNull.LJJIIZ(getContext());
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            return this.V.Zk1();
        }
        return this.d;
    }

    public final void OV() {
        AbstractC1175840gax abstractC1175840gax;
        InterfaceC1176180gbV interfaceC1176180gbV;
        FragmentActivity fragmentActivity;
        InterfaceC1176180gbV interfaceC1176180gbVLIZJ;
        C1175850gay c1175850gay = this.R;
        if (c1175850gay != null && (abstractC1175840gax = c1175850gay.LJ) != null) {
            FragmentActivity fragmentActivity2 = null;
            if (abstractC1175840gax.LIZIZ == null) {
                C1175860gaz c1175860gaz = abstractC1175840gax.LIZJ;
                if (c1175860gaz != null) {
                    fragmentActivity = c1175860gaz.LIZ;
                } else {
                    fragmentActivity = null;
                }
                if (C0ZDO.LIZ(fragmentActivity)) {
                    interfaceC1176180gbVLIZJ = abstractC1175840gax.LIZJ();
                } else {
                    interfaceC1176180gbVLIZJ = null;
                }
                abstractC1175840gax.LIZIZ = interfaceC1176180gbVLIZJ;
            }
            InterfaceC1176180gbV interfaceC1176180gbV2 = abstractC1175840gax.LIZIZ;
            if (interfaceC1176180gbV2 != null) {
                interfaceC1176180gbV2.reset();
            }
            C1175860gaz c1175860gaz2 = abstractC1175840gax.LIZJ;
            if (c1175860gaz2 != null) {
                fragmentActivity2 = c1175860gaz2.LIZ;
            }
            if (C0ZDO.LIZ(fragmentActivity2) && (interfaceC1176180gbV = abstractC1175840gax.LIZIZ) != null) {
                interfaceC1176180gbV.bind();
            }
        }
    }

    public final void YV() {
        ActivityTagShowHelper activityTagShowHelper = this.f2982J;
        if (activityTagShowHelper != null && this.f2986m != null) {
            activityTagShowHelper.LJ.clear();
            for (int i = 0; i < this.f2986m.getTabCount(); i++) {
                this.f2982J.LIZIZ(this.f2986m.getTabAt(i), false);
            }
        }
    }

    public final void d3() {
        if (!isViewValid()) {
            return;
        }
        Iterator it = ((ArrayList) this.g.LJJIFFI()).iterator();
        while (it.hasNext()) {
            ((InterfaceC897950Z4k) it.next()).d3();
        }
    }

    public final boolean fW() {
        String tabName = CV(this.w);
        SearchFilterViewHelper searchFilterViewHelper = this.G;
        if (searchFilterViewHelper == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Boolean bool = searchFilterViewHelper.LJJIIJZLJL.get(tabName);
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void kW() {
        String enterSearchFrom;
        boolean z;
        if (this.Z != null) {
            SearchEnterParam searchEnterParamXV = xV();
            if (searchEnterParamXV != null) {
                enterSearchFrom = searchEnterParamXV.getEnterSearchFrom();
            } else {
                enterSearchFrom = "";
            }
            if (!"interest_page".equals(enterSearchFrom) && !"share".equals(enterSearchFrom)) {
                z = false;
            } else {
                z = true;
            }
            if (this.Z.isSearchInterest() && z) {
                ISearchLuckyService iSearchLuckyService = this.Z;
                Task task = Task.SEARCH_INTEREST;
                iSearchLuckyService.showPendant(task, getActivity());
                this.Z.addCount(task);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1175930gb6.LIZJ = null;
        C1163700gHN c1163700gHN = this.U;
        if (c1163700gHN != null) {
            C1172620gVl c1172620gVl = this.V;
            c1172620gVl.getClass();
            c1172620gVl.b.remove(c1163700gHN);
            this.U = null;
        }
        super.onDestroy();
        CachalotALog.LIZLLL("SearchContainerFragment", "onDestroy");
        ISearchLuckyService iSearchLuckyService = this.Z;
        if (iSearchLuckyService != null) {
            Task task = Task.SEARCH_TASK;
            iSearchLuckyService.stopTimingPendant(task);
            this.Z.hidePendant(task, getActivity());
        }
        ISearchLuckyService iSearchLuckyService2 = this.Z;
        if (iSearchLuckyService2 != null) {
            iSearchLuckyService2.hidePendant(Task.SEARCH_INTEREST, getActivity());
        }
    }

    public void FV() {
        FragmentActivity activity = getActivity();
        if ((!C898990Z8k.LIZ || !(activity instanceof SearchResultActivity)) && !C1168140gOX.LIZLLL(xV())) {
            if (CommonHideDynamicTabExperiment.LIZ() && (activity instanceof SearchResultActivity)) {
                ((SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity).get(SearchUpdateDynamicTabViewModel.class)).e.observe(activity, new AObserverS256S0100000_26(this, 14));
                return;
            }
            return;
        }
        SearchResultActivity searchResultActivity = (SearchResultActivity) activity;
        SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(searchResultActivity).get(SearchUpdateDynamicTabViewModel.class);
        this.I = searchUpdateDynamicTabViewModel;
        searchUpdateDynamicTabViewModel.a.observe(searchResultActivity, new AObserverS395S0200000_26(this, searchResultActivity, 0));
        this.I.e.observe(searchResultActivity, new AObserverS256S0100000_26(this, 11));
        this.I.d.observe(searchResultActivity, new AObserverS256S0100000_26(this, 12));
        this.I.g.observe(searchResultActivity, new AObserverS256S0100000_26(this, 13));
    }

    public final void LJJJJI() {
        SearchFilterViewHelper searchFilterViewHelper;
        Boolean bool;
        C1176290gbg c1176290gbg = this.z;
        if (c1176290gbg != null) {
            PopoverGuideHelper popoverGuideHelper = c1176290gbg.LJII;
            popoverGuideHelper.getClass();
            C1181120gjT.LIZ("PopoverGuideHelper", "pop dismiss");
            DuxPopover duxPopover = popoverGuideHelper.LIZLLL;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
        }
        C1170460gSH c1170460gSH = this.g;
        if (c1170460gSH != null && c1170460gSH.g != 0) {
            EventBusWrapper.post(new C960630azq("click_out_of_result"));
            ((InterfaceC1176160gbT) this.g.g).Cy();
            ((InterfaceC1176160gbT) this.g.g).LJJJJI();
            String strCV = CV(this.w);
            if (strCV != null && (searchFilterViewHelper = this.G) != null && (bool = searchFilterViewHelper.LJJIIJZLJL.get(strCV)) != null && bool.booleanValue() && this.G.LJ().getPopIsShow()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.G.LJ().getPopWindow());
            }
            YV();
            InterfaceC1176020gbF interfaceC1176020gbFAV = AV();
            if (interfaceC1176020gbFAV != null) {
                interfaceC1176020gbFAV.LJJJJI();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C1176290gbg c1176290gbg;
        super.onResume();
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this) && isRegisterEventBus()) {
            eventBus.register(this);
        }
        DmtTabLayout dmtTabLayout = this.f2986m;
        if (dmtTabLayout != null && dmtTabLayout.getSelectedTabPosition() >= 0 && TextUtils.equals("general", C1165780gKj.LJ(this.f2986m.getSelectedTabPosition())) && (c1176290gbg = this.z) != null && c1176290gbg.LIZLLL()) {
            C1181120gjT.LIZ("PopoverGuideHelper", "switchBackToSearchMix-tryShowGuide");
            c1176290gbg.LJI();
        }
        C1162760gFr.LJIIJJI(this);
        SearchTabJumpCenter searchTabJumpCenter = SearchTabJumpCenter.INSTANCE;
        SearchTabViewModel searchTabViewModel = (SearchTabViewModel) ViewModelProviders.of(getActivity()).get(SearchTabViewModel.class);
        searchTabJumpCenter.getClass();
        SearchTabJumpCenter.LIZIZ(searchTabViewModel);
        DmtTabLayout dmtTabLayout2 = this.f2986m;
        if (dmtTabLayout2 != null && dmtTabLayout2.getSelectedTabPosition() > 0) {
            lW(this.f2986m.getSelectedTabPosition());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean wV() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r5 = r6.xV()
            if (r5 == 0) goto L1a
            java.lang.String r4 = r5.getEnterSearchFrom()
        La:
            r3 = 0
            if (r5 == 0) goto L1d
            boolean r0 = r5.isChallengeHashtag()
            if (r0 == 0) goto L1d
            boolean r0 = X.C1168140gOX.LIZLLL(r5)
            if (r0 == 0) goto L1d
            return r3
        L1a:
            java.lang.String r4 = ""
            goto La
        L1d:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.AddLifeLiveTabExp.LIZ(r5)
            r2 = 1
            if (r0 == 0) goto L2d
            if (r5 == 0) goto L45
            boolean r0 = X.C1168140gOX.LJIILJJIL(r5)
            if (r0 == 0) goto L2d
            return r2
        L2d:
            r1 = -1
            if (r5 == 0) goto L45
            int r0 = r5.getTabStatus()
            if (r0 == r1) goto L3c
            if (r0 != 0) goto L39
            return r3
        L39:
            if (r0 != r2) goto L3c
            return r2
        L3c:
            if (r5 == 0) goto L45
            int r0 = r5.isEntity()
            if (r0 != r2) goto L45
            goto L61
        L45:
            boolean r0 = X.C1168140gOX.LIZIZ(r5)
            if (r0 != 0) goto L61
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 != 0) goto L62
            android.content.Context r0 = r6.getContext()
            X.0gOT r0 = X.C1168060gOP.LIZ(r0)
            boolean r0 = r0.LIZIZ(r5)
            if (r0 == 0) goto L62
        L61:
            r3 = 1
        L62:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175810gau.wV():boolean");
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        new AnalysisStayTimeFragmentComponent(this);
    }

    public static int JV(C1175810gau c1175810gau) {
        C1176290gbg c1176290gbg;
        int iDp2px = 0;
        if (!c1175810gau.gW(null) || (c1176290gbg = c1175810gau.z) == null) {
            return 0;
        }
        int i = c1176290gbg.LJIIIZ;
        if (!c1175810gau.fW()) {
            iDp2px = UnitUtils.dp2px(12.0d);
        }
        return iDp2px + i;
    }

    public static String zV(TabSearchModuleFeedFragment tabSearchModuleFeedFragment) {
        String str;
        TabFeedModel tabFeedModel = tabSearchModuleFeedFragment.x;
        if (tabFeedModel != null) {
            return tabFeedModel.getTabType();
        }
        C0Z2H c0z2h = (C0Z2H) tabSearchModuleFeedFragment.d;
        if (c0z2h != null && (str = c0z2h.LIZLLL) != null) {
            return str;
        }
        return "";
    }

    public final String CV(int i) {
        DmtTabLayout.Tab tabAt;
        CharSequence charSequence;
        DmtTabLayout dmtTabLayout = this.f2986m;
        if (dmtTabLayout != null && dmtTabLayout.getTabCount() > i && (tabAt = this.f2986m.getTabAt(i)) != null && (charSequence = tabAt.LIZJ) != null) {
            return (String) charSequence;
        }
        return "";
    }

    @Subscribe
    public void onTabGuideResponseFromByteSync(C470520IQl c470520IQl) {
        if (c470520IQl == null) {
            return;
        }
        try {
            RV((TabGuideDataFromByteSync) this.N.fromJson(c470520IQl.LIZ, TabGuideDataFromByteSync.class));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea18", "otabgures1fbytsy", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean IV(int i) {
        C1170460gSH c1170460gSH = this.g;
        if (c1170460gSH != null) {
            Fragment fragmentLJJII = c1170460gSH.LJJII(i);
            if (fragmentLJJII instanceof TabSearchModuleFeedFragment) {
                return true;
            }
            if (fragmentLJJII == null && getActivity() != null) {
                return SearchCloudTabConfigSettings.LJFF(C1163990gHq.LIZ(getActivity()).al1(i));
            }
            return false;
        }
        return false;
    }

    public final void NV(final String str) {
        T t2;
        C1170460gSH c1170460gSH = this.g;
        if (c1170460gSH != null && (t2 = c1170460gSH.g) != 0) {
            ((InterfaceC897950Z4k) t2).LLLLLL();
        }
        new Function0() { // from class: X.0gHL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C1175810gau c1175810gau = this.a;
                String str2 = str;
                int i = C1175810gau.P0;
                SearchResultParam searchResultParamLJJ = c1175810gau.LJJ();
                if (searchResultParamLJJ != null) {
                    SearchResultParam searchResultParamCopy = searchResultParamLJJ.copy();
                    searchResultParamCopy.setKeyword(str2);
                    c1175810gau.UV(searchResultParamCopy);
                    if (c1175810gau.isViewValid()) {
                        Collection collectionLJJIFFI = c1175810gau.g.LJJIFFI();
                        T t3 = c1175810gau.g.g;
                        Iterator it = ((ArrayList) collectionLJJIFFI).iterator();
                        while (it.hasNext()) {
                            InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) it.next();
                            if (t3 != interfaceC897950Z4k) {
                                C1172670gVq c1172670gVq = c1175810gau.W;
                                if (c1172670gVq != null && (t3 instanceof TabSearchModuleFeedFragment)) {
                                    c1172670gVq.bl1(C1175810gau.zV((TabSearchModuleFeedFragment) interfaceC897950Z4k));
                                } else {
                                    interfaceC897950Z4k.uu(c1175810gau.d, null);
                                }
                            }
                        }
                    }
                }
                return null;
            }
        };
        if (TextUtils.equals(LJJ().getKeyword(), str) && !TextUtils.isEmpty(str)) {
            PV();
        }
    }

    public final void nW(boolean z) {
        if (this.f2983O == null) {
            this.f2983O = (C16GU) ViewModelProviders.of(getActivity()).get(C16GU.class);
        }
        C16GU c16gu = this.f2983O;
        if (c16gu == null) {
            return;
        }
        if (z) {
            C16GU.Yk1();
            this.f2983O.b = true;
        } else {
            c16gu.b = false;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(final Configuration configuration) {
        boolean zIsInMultiWindowMode;
        super.onConfigurationChanged(configuration);
        final boolean z = false;
        if (Build.VERSION.SDK_INT >= 24 && getActivity() != null) {
            zIsInMultiWindowMode = getActivity().isInMultiWindowMode();
        } else {
            zIsInMultiWindowMode = false;
        }
        if (zIsInMultiWindowMode != this.l) {
            z = true;
        }
        this.l = zIsInMultiWindowMode;
        DmtTabLayout dmtTabLayout = this.f2986m;
        if (dmtTabLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(dmtTabLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0gbH
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    boolean z2;
                    int iIntValue;
                    int i;
                    int iIntValue2;
                    int height;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    C1175810gau c1175810gau = this.c;
                    SearchFilterViewHelper searchFilterViewHelper = c1175810gau.G;
                    if (searchFilterViewHelper != null && c1175810gau.f2986m != null) {
                        Configuration configuration2 = configuration;
                        if (searchFilterViewHelper.LJIILJJIL.getVisibility() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ViewGroup.LayoutParams layoutParams = searchFilterViewHelper.LJJIIZI;
                        if (layoutParams != null) {
                            if (configuration2 != null) {
                                Integer numValueOf = Integer.valueOf((int) C850710XIs.LIZIZ(configuration2.screenWidthDp));
                                if (numValueOf.intValue() > 0) {
                                    searchFilterViewHelper.LJJIFFI = numValueOf.intValue();
                                }
                            }
                            if (z2) {
                                int width = searchFilterViewHelper.LJJIFFI - searchFilterViewHelper.LJIILJJIL.getWidth();
                                ViewGroup.LayoutParams layoutParams2 = searchFilterViewHelper.LJIILJJIL.getLayoutParams();
                                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                    i = marginLayoutParams.rightMargin;
                                } else {
                                    i = 0;
                                }
                                int i2 = width - i;
                                Function0<Integer> function0 = searchFilterViewHelper.LJJIJIIJI;
                                if (function0 != null) {
                                    iIntValue2 = function0.invoke().intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                layoutParams.width = i2 - iIntValue2;
                                C1179550ggw c1179550ggwLJ = searchFilterViewHelper.LJ();
                                if (c1179550ggwLJ.getPopWindow().LJII) {
                                    int containerHeight = c1179550ggwLJ.a.getContainerHeight() - c1179550ggwLJ.getHeight();
                                    View view = c1179550ggwLJ.q;
                                    if (view != null) {
                                        height = view.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    int i3 = containerHeight - height;
                                    final C1180980gjF popWindow = c1179550ggwLJ.getPopWindow();
                                    if (i3 <= 0) {
                                        if (Build.VERSION.SDK_INT >= 24) {
                                            popWindow.setHeight(-2);
                                        }
                                    } else {
                                        popWindow.setHeight(i3);
                                    }
                                    View view2 = popWindow.LJ;
                                    if (view2 != null) {
                                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0gh6
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int height2;
                                                C1180980gjF c1180980gjF = popWindow;
                                                if (c1180980gjF.LJII) {
                                                    View view3 = c1180980gjF.LJ;
                                                    if (view3 != null) {
                                                        height2 = view3.getHeight();
                                                    } else {
                                                        height2 = 0;
                                                    }
                                                    c1180980gjF.LJI(height2);
                                                    C1180980gjF c1180980gjF2 = popWindow;
                                                    c1180980gjF2.update(c1180980gjF2.getWidth(), popWindow.getHeight());
                                                }
                                            }
                                        });
                                    }
                                }
                            } else {
                                int i4 = searchFilterViewHelper.LJJIFFI;
                                Function0<Integer> function02 = searchFilterViewHelper.LJJIJIIJI;
                                if (function02 != null) {
                                    iIntValue = function02.invoke().intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                layoutParams.width = i4 - iIntValue;
                            }
                            DmtTabLayout dmtTabLayout2 = searchFilterViewHelper.LJIJJ;
                            dmtTabLayout2.setRight(dmtTabLayout2.getLeft() + layoutParams.width);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchFilterViewHelper.LJIJJ, layoutParams);
                            searchFilterViewHelper.LJJII = 0;
                            searchFilterViewHelper.LJIILLIIL();
                        }
                        int iLIZ = SearchDensityTool.LIZ(configuration.screenWidthDp);
                        if (iLIZ > 0) {
                            this.c.k = iLIZ;
                            if (!C1211300hW9.LIZJ()) {
                                this.c.GV();
                            } else if ((C860160Xhz.LIZ && z) || SearchPadAndFoldTabWidthAB.LIZ()) {
                                this.c.GV();
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.c.f2986m.getViewTreeObserver(), this);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        String searchFrom;
        String keyword;
        super.onSaveInstanceState(bundle);
        CachalotALog.LIZLLL("SearchContainerFragment", "onSaveInstance");
        C1172620gVl c1172620gVl = this.V;
        String str = "";
        String str2 = null;
        if (c1172620gVl != null) {
            SearchResultParam searchResultParam = c1172620gVl.a.LIZ;
            if (searchResultParam == null || (searchFrom = searchResultParam.getSearchFrom()) == null) {
                searchFrom = "";
            }
        } else {
            searchFrom = null;
        }
        bundle.putString("previousSearchFrom", searchFrom);
        C1172620gVl c1172620gVl2 = this.V;
        if (c1172620gVl2 != null) {
            SearchResultParam searchResultParam2 = c1172620gVl2.a.LIZ;
            if (searchResultParam2 != null && (keyword = searchResultParam2.getKeyword()) != null) {
                str = keyword;
            }
            str2 = str;
        }
        bundle.putString("previousKeyword", str2);
    }

    public final void MV(int i) {
        SearchResultParam searchResultParamLJJ;
        FragmentActivity activity;
        TabFeedModel tabFeedModelAl1;
        C0ZHZ c0zhzLIZ;
        Fragment fragmentLJJII = this.g.LJJII(i);
        if (fragmentLJJII == null || !fragmentLJJII.isAdded()) {
            if (IV(i)) {
                searchResultParamLJJ = LJJ();
            } else {
                searchResultParamLJJ = this.d;
            }
            if (searchResultParamLJJ != null && (activity = getActivity()) != null && (tabFeedModelAl1 = C1163990gHq.LIZ(activity).al1(i)) != null) {
                String str = tabFeedModelAl1.tabType;
                if (str == null) {
                    str = "";
                }
                if (!ComplianceServiceProvider.businessService().isGuestMode() && C3139013m.LIZ(str)) {
                    searchResultParamLJJ.targetTab = tabFeedModelAl1.tabType;
                    SearchFeedPrefetcher.LIZ.LJII(C899670ZBa.LIZ(activity, searchResultParamLJJ), searchResultParamLJJ);
                }
            }
        }
        if (MonitorSearchEventExperiment.LIZIZ && (c0zhzLIZ = C0ZHU.LIZ(getActivity())) != null) {
            VerticalSearchMonitorEvent verticalSearchMonitorEvent = c0zhzLIZ.a;
            verticalSearchMonitorEvent.LJJJJI("start_to_vertical");
            verticalSearchMonitorEvent.LJJJJJ(C1163990gHq.LIZ(getActivity()).Zk1(i).tabType);
            verticalSearchMonitorEvent.post();
        }
    }

    public final void cW(int i) {
        C1170460gSH c1170460gSH;
        String str;
        if (i < 0 || (c1170460gSH = this.g) == null) {
            return;
        }
        ActivityResultCaller activityResultCallerLJJII = c1170460gSH.LJJII(i);
        if (activityResultCallerLJJII instanceof InterfaceC1176160gbT) {
            if (activityResultCallerLJJII instanceof C900270ZDi) {
                TabFeedModel tabFeedModel = ((C900270ZDi) activityResultCallerLJJII).o;
                if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
                    str = "";
                }
                if (str.equals("hashtag")) {
                    str = "tag";
                }
                SearchResultStatistics.INSTANCE.sendSearchResultShow(str, getKeyWord());
                return;
            }
            SearchResultStatistics.INSTANCE.sendSearchResultShow(((InterfaceC1176160gbT) activityResultCallerLJJII).o2(), getKeyWord());
        }
    }

    @Subscribe
    public void dismissBubbleGuide(C960630azq c960630azq) {
        FragmentActivity activity;
        DuxPopover duxPopover;
        if (c960630azq == null || (activity = getActivity()) == null) {
            return;
        }
        Set<Integer> set = TabGuideHelper.LIZ;
        String str = c960630azq.LIZ;
        C1180540giX c1180540giX = (C1180540giX) ViewModelProviders.of(activity).get(C1180540giX.class);
        if (c1180540giX != null) {
            WeakReference<DuxPopover> weakReference = C1180570gia.LJIJ;
            if (weakReference != null && (duxPopover = weakReference.get()) != null && duxPopover.isShowing()) {
                C1180570gia.LJIJI.set(false);
                C1180570gia c1180570giaLJIIJ = TabGuideHelper.LJIIJ(c1180540giX);
                if (c1180570giaLJIIJ != null) {
                    TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                    IconInfo iconInfo = c1180570giaLJIIJ.LIZIZ;
                    String str2 = c1180570giaLJIIJ.LIZJ;
                    tabGuideMobHelper.getClass();
                    TabGuideMobHelper.LJFF(iconInfo, str2, str);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            C1180570gia.LJIJ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean gW(java.lang.String r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel r0 = r4.P
            r3 = 0
            if (r0 == 0) goto L5a
            boolean r0 = r0.dl1()
            if (r0 == 0) goto L5a
            if (r5 != 0) goto L13
            int r0 = r4.w
            java.lang.String r5 = r4.CV(r0)
        L13:
            boolean r0 = com.ss.android.ugc.aweme.settings.SearchMultiColumnHideOptimizeSettings.LIZ()
            java.lang.String r2 = "综合"
            if (r0 == 0) goto L55
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment.LIZ()
            if (r0 != 0) goto L55
            X.0gSH r0 = r4.g
            T extends androidx.fragment.app.Fragment r1 = r0.g
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment
            if (r0 == 0) goto L53
            X.0ZHI r1 = (X.C0ZHI) r1
            X.0YAt r1 = r1.c
            if (r1 == 0) goto L53
            java.lang.String r0 = "status_view"
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule r1 = r1.LIZ(r0)
            boolean r0 = r1 instanceof X.InterfaceC894620YwT
            if (r0 == 0) goto L53
            X.0YwT r1 = (X.InterfaceC894620YwT) r1
            android.view.View r1 = r1.getStatusView()
            boolean r0 = r1 instanceof com.bytedance.ies.dmt.ui.widget.DmtStatusView
            if (r0 == 0) goto L53
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r1 = (com.bytedance.ies.dmt.ui.widget.DmtStatusView) r1
            boolean r1 = r1.isShowingError()
        L49:
            boolean r0 = android.text.TextUtils.equals(r2, r5)
            if (r0 == 0) goto L52
            if (r1 != 0) goto L52
            r3 = 1
        L52:
            return r3
        L53:
            r1 = 0
            goto L49
        L55:
            boolean r0 = android.text.TextUtils.equals(r2, r5)
            return r0
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175810gau.gW(java.lang.String):boolean");
    }

    public void hW(GuideIconInfo guideIconInfo) {
        if (guideIconInfo != null && guideIconInfo.getIconList() != null) {
            SearchTabStatusViewModel searchTabStatusViewModel = this.H;
            if (searchTabStatusViewModel != null && searchTabStatusViewModel.Zk1().getValue().LIZ != C1165780gKj.LIZIZ) {
                for (IconInfo iconInfo : guideIconInfo.getIconList()) {
                    TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                    String keyWord = getKeyWord();
                    tabGuideMobHelper.getClass();
                    TabGuideMobHelper.LIZIZ(iconInfo, keyWord, "not_in_general_search");
                }
                return;
            }
            Iterator<IconInfo> it = guideIconInfo.getIconList().iterator();
            while (it.hasNext()) {
                jW(it.next());
            }
        }
    }

    public final void jW(IconInfo iconInfo) {
        FragmentActivity activity;
        int iZ80;
        String tabType = iconInfo.getTabType();
        if (tabType == null || (activity = getActivity()) == null || (iZ80 = C1163990gHq.LIZ(activity).z80(tabType)) == -1 || this.f2986m == null) {
            return;
        }
        try {
            Set<Integer> set = TabGuideHelper.LIZ;
            TabGuideHelper.LJIIIZ(iconInfo, getKeyWord(), this.f2986m.getTabAt(iZ80), getActivity());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea18", "stabgu", "java/lang/Exception", ProfileManager.VERSION);
            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
            String keyWord = getKeyWord();
            tabGuideMobHelper.getClass();
            TabGuideMobHelper.LIZIZ(iconInfo, keyWord, "others");
        }
    }

    @Subscribe
    public void onChangeBgColorEvent(C1163730gHQ c1163730gHQ) throws Resources.NotFoundException {
        SearchFilterViewHelper searchFilterViewHelper;
        if (!isActive()) {
            return;
        }
        if (!c1163730gHQ.LIZIZ) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setBackground(null);
                this.o.setBackground(null);
            }
            if (c1163730gHQ.LIZ != null && (searchFilterViewHelper = this.G) != null) {
                searchFilterViewHelper.LJIIZILJ(c1163730gHQ, null);
                return;
            }
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.BGPrimary);
        if (this.e != null) {
            if (getContext() != null) {
                this.e.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                this.o.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            this.e.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        ColorDrawable colorDrawable = new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        SearchFilterViewHelper searchFilterViewHelper2 = this.G;
        if (searchFilterViewHelper2 == null) {
            return;
        }
        searchFilterViewHelper2.LJIIZILJ(null, colorDrawable);
    }

    public final void RV(TabGuideDataFromByteSync tabGuideDataFromByteSync) {
        if (tabGuideDataFromByteSync == null) {
            return;
        }
        try {
            if (tabGuideDataFromByteSync.getGuideIconInfo() == null || tabGuideDataFromByteSync.getGuideIconInfo().getIconList() == null || getActivity() == null) {
                return;
            }
            Set<Integer> set = TabGuideHelper.LIZ;
            TabGuideHelper.LJII(tabGuideDataFromByteSync.getGuideIconInfo(), tabGuideDataFromByteSync.getKeyword(), (C1180540giX) ViewModelProviders.of(getActivity()).get(C1180540giX.class), "async");
            List<IconInfo> iconList = tabGuideDataFromByteSync.getGuideIconInfo().getIconList();
            if (tabGuideDataFromByteSync.getLogid() != null && tabGuideDataFromByteSync.getLogid().equals(this.I.b.getValue())) {
                TabGuideSyncManager.LIZ.getClass();
                NextLiveData<TabGuideDataFromByteSync> nextLiveData = TabGuideSyncManager.LIZJ;
                if (Intrinsics.areEqual(nextLiveData.getValue(), tabGuideDataFromByteSync)) {
                    nextLiveData.setValue(null);
                }
                hW(tabGuideDataFromByteSync.getGuideIconInfo());
                return;
            }
            for (IconInfo iconInfo : iconList) {
                TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                String keyword = tabGuideDataFromByteSync.getKeyword();
                tabGuideMobHelper.getClass();
                TabGuideMobHelper.LIZIZ(iconInfo, keyword, "logid_mismatch");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea18", "otabgures1fbytsy", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final int SV(int i) {
        FragmentActivity activity = getActivity();
        if (C331501Ag.LIZ && (activity instanceof SearchResultActivity)) {
            SearchResultActivity activity2 = (SearchResultActivity) activity;
            Lazy lazy = SearchTools.LIZ;
            String tabType = C1165780gKj.LJ(i);
            Intrinsics.checkNotNullParameter(activity2, "activity");
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            if (((List) SearchTabReorderBlackListExperiment.LIZJ.getValue()).contains(tabType)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchTools: prepositionCurrentTabFeeds tabType = ");
                sb.append(tabType);
                sb.append(" in black list");
                C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
            } else {
                int iIntValue = ((Number) SearchTabReorderPositionExperiment.LIZ.getValue()).intValue();
                int iLIZIZ = C1165780gKj.LIZIZ(tabType);
                if (iLIZIZ <= iIntValue) {
                    SearchJson.LIZ.getClass();
                    SearchTools.LJJII("search_tab_manager", SearchJson.LJFF(null, "method", "prepositionCurrentTabFeeds"), tabType, iIntValue, iLIZIZ, null, 32);
                    return i;
                }
                boolean zDl1 = C1163990gHq.LIZ(activity2).dl1(iIntValue, tabType);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SearchTools: reorderCurrentTabFeeds tabType = ");
                sb2.append(tabType);
                sb2.append(" toPos: ");
                sb2.append(iIntValue);
                C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb2));
                if (zDl1) {
                    SearchTools.LJJI(activity2, false);
                    return ((Number) SearchTabReorderPositionExperiment.LIZ.getValue()).intValue();
                }
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void TV(Integer num) {
        C874120YAt c874120YAt;
        if (!isViewValid()) {
            return;
        }
        Collection collectionLJJIFFI = this.g.LJJIFFI();
        if (!C1168140gOX.LJIILIIL(getActivity())) {
            T t2 = this.g.g;
            if (this.f.getCurrentItem() != num.intValue() && t2 != 0) {
                t2.setUserVisibleHint(false);
            }
        }
        Iterator it = ((ArrayList) collectionLJJIFFI).iterator();
        while (it.hasNext()) {
            InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) it.next();
            C1172670gVq c1172670gVq = this.W;
            if (c1172670gVq != null && (interfaceC897950Z4k instanceof TabSearchModuleFeedFragment)) {
                c1172670gVq.bl1(zV((TabSearchModuleFeedFragment) interfaceC897950Z4k));
            } else {
                interfaceC897950Z4k.vQ(this.d);
                interfaceC897950Z4k.uu(this.d, null);
            }
            if ((interfaceC897950Z4k instanceof TabSearchModuleFeedFragment) && (c874120YAt = ((C0ZHI) interfaceC897950Z4k).c) != null) {
                IModule iModuleLIZ = c874120YAt.LIZ("MultiColumnMobModule");
                if (iModuleLIZ instanceof InterfaceC1176020gbF) {
                    ((InterfaceC1176020gbF) iModuleLIZ).resetState();
                }
            }
        }
        SearchFilterViewHelper searchFilterViewHelper = this.G;
        if (searchFilterViewHelper != null) {
            searchFilterViewHelper.LJ().LJIIJJI(true);
        }
        C1176290gbg c1176290gbg = this.z;
        if (c1176290gbg != null) {
            PopoverGuideHelper popoverGuideHelper = c1176290gbg.LJII;
            popoverGuideHelper.getClass();
            C1181120gjT.LIZ("PopoverGuideHelper", "pop dismiss");
            DuxPopover duxPopover = popoverGuideHelper.LIZLLL;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            this.z.LJ();
        }
        OV();
    }

    public final void UV(SearchResultParam searchResultParam) {
        int iIntValue;
        SearchFilterViewHelper searchFilterViewHelper = this.G;
        if (searchFilterViewHelper != null) {
            searchFilterViewHelper.LJIILIIL();
        }
        MultiColumnViewModel multiColumnViewModel = this.P;
        if (multiColumnViewModel != null) {
            if (SwitchColumnControlExperiment.LIZIZ) {
                C883510YeY c883510YeY = C883530Yea.LIZIZ;
                if (c883510YeY != null && (c883510YeY.LIZ != multiColumnViewModel.al1() || c883510YeY.LIZIZ)) {
                    multiColumnViewModel.fl1().setValue(new C883510YeY(null, c883510YeY.LIZ, false, false, 30));
                }
            } else {
                Integer num = C883530Yea.LIZ;
                if (num != null && (iIntValue = num.intValue()) != multiColumnViewModel.al1()) {
                    multiColumnViewModel.fl1().setValue(new C883510YeY(null, iIntValue, false, false, 30));
                }
            }
            searchResultParam.setDoubleColumnMode(this.P.bl1());
            this.P.getClass();
            MultiColumnViewModel.cl1();
            searchResultParam.setDoubleColumnModeScene("");
        }
        this.d = searchResultParam;
        C1172620gVl c1172620gVl = this.V;
        if (c1172620gVl != null) {
            c1172620gVl.bl1(searchResultParam, -1, "");
        }
        if (!isViewValid()) {
            return;
        }
        C0YWN.LIZIZ(getContext(), searchResultParam);
        InterfaceC1170470gSI interfaceC1170470gSI = this.h;
        if (interfaceC1170470gSI != null) {
            interfaceC1170470gSI.setSearchResultParam(searchResultParam);
        }
    }

    public final void mW(boolean z) {
        ScrollHeadBgHelper scrollHeadBgHelper;
        AmbientBackgroundHelper ambientBackgroundHelper;
        int iLIZLLL;
        int i;
        int i2;
        int i3;
        int i4;
        if (!wV() && z) {
            return;
        }
        ViewGroup viewGroup = this.B;
        int i5 = 8;
        if (viewGroup != null) {
            if (z) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            viewGroup.setVisibility(i4);
        }
        View view = this.q;
        if (view != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view.setVisibility(i3);
        }
        if (C884250Yfk.LIZ() || CommonHideDynamicTabExperiment.LIZ()) {
            DmtTabLayout dmtTabLayout = this.f2986m;
            if (dmtTabLayout != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                dmtTabLayout.setVisibility(i);
            }
            SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(getActivity());
            if (searchImmersiveHelperLIZ != null) {
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelper = searchImmersiveHelperLIZ.s;
                if (searchBoxHeaderAmbientHelper != null) {
                    iLIZLLL = searchBoxHeaderAmbientHelper.LIZLLL();
                } else {
                    iLIZLLL = 0;
                }
                FrameLayout frameLayoutKl1 = searchImmersiveHelperLIZ.kl1();
                if (frameLayoutKl1 != null) {
                    C1214150hak.LJIIIIZZ(frameLayoutKl1, -iLIZLLL);
                }
            }
            if (getActivity() != null) {
                ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(getActivity());
                if (SearchAmbientRefactorAB.LIZ()) {
                    if (scrollBackgroundManagerLIZIZ != null && (ambientBackgroundHelper = scrollBackgroundManagerLIZIZ.f) != null) {
                        ambientBackgroundHelper.zl1();
                        if (SearchAmbientOptimizeSettings.LJIIJ && z) {
                            AmbientBackgroundHelper ambientBackgroundHelper2 = scrollBackgroundManagerLIZIZ.f;
                            DmtTabLayout dmtTabLayout2 = ambientBackgroundHelper2.ul1().LJIIZILJ;
                            if (dmtTabLayout2 != null) {
                                dmtTabLayout2.removeOnLayoutChangeListener(ambientBackgroundHelper2.G);
                            }
                            DmtTabLayout dmtTabLayout3 = ambientBackgroundHelper2.ul1().LJIIZILJ;
                            if (dmtTabLayout3 != null) {
                                dmtTabLayout3.addOnLayoutChangeListener(ambientBackgroundHelper2.G);
                            }
                        }
                    }
                } else if (scrollBackgroundManagerLIZIZ != null && (scrollHeadBgHelper = scrollBackgroundManagerLIZIZ.e) != null) {
                    scrollHeadBgHelper.Bl1();
                }
            }
            ViewPager viewPager = this.f;
            if (viewPager != null && (viewPager instanceof CanSetDragLazyRtlViewPager)) {
                ((CanSetDragLazyRtlViewPager) viewPager).setCanDrag(z);
            }
        }
        if (C0ZIW.LIZ(getContext())) {
            ViewGroup viewGroup2 = this.C;
            if (viewGroup2 != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                viewGroup2.setVisibility(i2);
            }
            DmtTabLayout dmtTabLayout4 = this.f2986m;
            if (dmtTabLayout4 != null) {
                if (z) {
                    i5 = 0;
                }
                dmtTabLayout4.setVisibility(i5);
            }
            ZV();
        }
        C1181120gjT.LIZLLL("SearchLog", "SearchContainerFragment visible: " + z);
    }

    @Subscribe
    public void onSearchViewAllEvent(C1175990gbC c1175990gbC) throws Resources.NotFoundException {
        C1178820gfl c1178820gfl;
        C1170460gSH c1170460gSH;
        InterfaceC897950Z4k interfaceC897950Z4k;
        String str;
        C899600ZAt c899600ZAt;
        if (this.f != null) {
            int iSV = SV(c1175990gbC.LIZ);
            boolean zOW = oW(iSV, true);
            tW(iSV, c1175990gbC.LIZJ);
            C1170460gSH c1170460gSH2 = this.g;
            if (c1170460gSH2 != null) {
                Fragment fragmentLJJII = c1170460gSH2.LJJII(iSV);
                ECSearchHybridService.LIZ.getClass();
                ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                if (eCSearchHybridServiceLIZ != null && eCSearchHybridServiceLIZ.LJJIZ(fragmentLJJII)) {
                    ArrayList<String> arrayList = SearchTabJumpKeywordFixConfig.LIZ;
                    String str2 = c1175990gbC.LIZIZ;
                    if (str2 != null) {
                        Lazy lazy = SearchTabJumpKeywordFixConfig.LIZIZ;
                        if (!((ArrayList) lazy.getValue()).isEmpty() && ((ArrayList) lazy.getValue()).contains(str2) && (str = c1175990gbC.LIZJ) != null && (c899600ZAt = this.f2987t) != null) {
                            c899600ZAt.LIZ(new C899580ZAr(str, "", ""));
                        }
                    }
                }
            }
            if (zOW && (c1170460gSH = this.g) != null && (interfaceC897950Z4k = (InterfaceC897950Z4k) c1170460gSH.LJJII(iSV)) != null) {
                SearchResultParam searchResultParamUT = interfaceC897950Z4k.UT();
                SearchResultParam searchResultParam = this.d;
                if (searchResultParamUT != null && searchResultParam != null) {
                    searchResultParamUT.setClientEngineExtra(searchResultParam.getClientEngineExtra());
                }
            }
            if (getActivity() != null && (c1178820gfl = (C1178820gfl) ViewModelProviders.of(getActivity()).get(C1178820gfl.class)) != null && c1178820gfl.b) {
                ActivityResultCaller activityResultCallerLJJII = this.g.LJJII(iSV);
                if (activityResultCallerLJJII instanceof InterfaceC897950Z4k) {
                    ((InterfaceC897950Z4k) activityResultCallerLJJII).d3();
                }
            }
            C1176270gbe.LIZIZ = true;
            C1176270gbe.LJI(true);
            C1176270gbe.LJII = c1175990gbC.LIZLLL;
            if (!TextUtils.isEmpty(c1175990gbC.LIZIZ)) {
                String str3 = c1175990gbC.LIZIZ;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                C1176270gbe.LIZLLL = str3;
            }
            if (C210600kn.LIZ) {
                C1182980gmT.LIZ.getClass();
                C1182980gmT.LJIIJJI(15, null, null, 0L);
            }
            MV(iSV);
            aW(iSV, false);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) throws JSONException {
        String searchFrom;
        SearchResultParam searchResultParam;
        super.onViewStateRestored(bundle);
        String keyword = null;
        if (bundle != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("scene_tag", "SearchContainerFragment");
                jSONObject.put("previousSearchFrom", bundle.getString("previousSearchFrom"));
                jSONObject.put("previousKeyword", bundle.getString("previousKeyword"));
                C1172620gVl c1172620gVl = this.V;
                if (c1172620gVl != null) {
                    SearchResultParam searchResultParam2 = c1172620gVl.a.LIZ;
                    if (searchResultParam2 == null || (searchFrom = searchResultParam2.getSearchFrom()) == null) {
                        searchFrom = "";
                    }
                } else {
                    searchFrom = null;
                }
                jSONObject.put("currentSearchFrom", searchFrom);
                C1172620gVl c1172620gVl2 = this.V;
                if (c1172620gVl2 != null && ((searchResultParam = c1172620gVl2.a.LIZ) == null || (keyword = searchResultParam.getKeyword()) == null)) {
                    keyword = "";
                }
                jSONObject.put("currentKeyword", keyword);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea18", "ovsta1res17", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            CachalotALog.LIZLLL("SearchContainerFragment", "onViewStateRestored: " + jSONObject);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_restore", jSONObject, "com.ss.android.ugc.aweme.discover.ui.SearchContainerFragment", "com.ss.android.ugc.aweme.discover.ui.SearchContainerFragment", "onViewStateRestored", "(Landroid/os/Bundle;)V", "0");
            return;
        }
        Lazy lazy = CachalotALog.LIZ;
        CachalotALog.LJII("SearchContainerFragment", "onViewStateRestored, savedInstanceState is null", null);
    }

    public final void lW(int i) {
        C899600ZAt c899600ZAt;
        int iIntValue;
        String keyword;
        int iHashCode = 0;
        if (ABManager.getInstance().getIntValue(true, "check_keyword_when_tab_changed", 31744, 1) == 1 && (c899600ZAt = this.f2987t) != null) {
            String editText = c899600ZAt.getEditText();
            C899580ZAr keyword2 = this.f2987t.getKeyword();
            if (this.s.tl1().getValue() != null) {
                iIntValue = this.s.tl1().getValue().intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue != i && !TextUtils.equals(editText, keyword2.LIZ) && TextUtils.isEmpty(keyword2.LIZJ)) {
                this.f2987t.LIZ(new C899580ZAr(editText, "", ""));
                d3();
                if (isViewValid()) {
                    SearchResultParam searchResultParam = this.d;
                    if (searchResultParam != null) {
                        searchResultParam.setKeyword(editText);
                    }
                    C1172620gVl c1172620gVl = this.V;
                    if (c1172620gVl != null) {
                        c1172620gVl.Yk1(editText, "update_keyword");
                        this.V.Yk1("normal_search", "update_search_from");
                    }
                    Iterator it = ((ArrayList) this.g.LJJIFFI()).iterator();
                    while (it.hasNext()) {
                        InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) it.next();
                        if (!SearchResultParamManagerExperiment.LIZ() || !(interfaceC897950Z4k instanceof TabSearchModuleFeedFragment)) {
                            SearchResultParam searchResultParamLJJ = interfaceC897950Z4k.LJJ();
                            if (searchResultParamLJJ != null) {
                                searchResultParamLJJ.setKeyword(editText);
                                searchResultParamLJJ.setSearchFrom("normal_search");
                            }
                        }
                    }
                }
                SearchHistoryManager.LJ(BV()).LJI(new SearchHistory(editText, 0));
            } else if (isViewValid()) {
                Iterator it2 = ((ArrayList) this.g.LJJIFFI()).iterator();
                while (it2.hasNext()) {
                    InterfaceC897950Z4k interfaceC897950Z4k2 = (InterfaceC897950Z4k) it2.next();
                    C1172670gVq c1172670gVq = this.W;
                    if (c1172670gVq != null && (interfaceC897950Z4k2 instanceof TabSearchModuleFeedFragment)) {
                        TabSearchModuleFeedFragment tabSearchModuleFeedFragment = (TabSearchModuleFeedFragment) interfaceC897950Z4k2;
                        String tabName = zV(tabSearchModuleFeedFragment);
                        Intrinsics.checkNotNullParameter(tabName, "tabName");
                        SearchResultParam searchResultParam2 = c1172670gVq.c.get(tabName);
                        if (searchResultParam2 != null) {
                            keyword = searchResultParam2.getKeyword();
                        } else {
                            keyword = null;
                        }
                        C1172670gVq c1172670gVq2 = this.W;
                        String tabName2 = zV(tabSearchModuleFeedFragment);
                        c1172670gVq2.getClass();
                        Intrinsics.checkNotNullParameter(tabName2, "tabName");
                        SearchResultParam searchResultParam3 = c1172670gVq2.c.get(tabName2);
                        if ((searchResultParam3 == null || !searchResultParam3.fromGuideSearch()) && !TextUtils.equals(editText, keyword)) {
                            this.W.Zk1(editText, zV(tabSearchModuleFeedFragment), "update_keyword");
                        }
                    }
                    SearchResultParam searchResultParamLJJ2 = interfaceC897950Z4k2.LJJ();
                    if (searchResultParamLJJ2 != null && interfaceC897950Z4k2.UT() != null) {
                        String keyword3 = interfaceC897950Z4k2.UT().getKeyword();
                        if (!searchResultParamLJJ2.fromGuideSearch() && !TextUtils.equals(editText, keyword3)) {
                            searchResultParamLJJ2.setKeyword(editText);
                            interfaceC897950Z4k2.d3();
                        }
                    }
                }
            }
        }
        this.j.j = i;
        this.s.tl1().setValue(Integer.valueOf(i));
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            iSearchCommonMobParamProviderLIZ.LJ(i);
        } else if (SettingsManager.getInstance().getBooleanValue("search_fix_tab_index_settings", true)) {
            C1189170gwS c1189170gwS = new C1189170gwS();
            c1189170gwS.LIZLLL = i;
            if (getActivity() != null) {
                iHashCode = getActivity().hashCode();
            }
            c1178580gfN.LIZLLL(iHashCode, c1189170gwS);
        }
        C1162760gFr.LJIIJJI(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0gaw] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0gHN, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zLJJIIZ;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.f2985Y);
        searchResultShowEventLJIIIZ.getClass();
        SearchResultShowEvent searchResultShowEvent = C1178380gf3.LIZIZ;
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ, searchResultShowEvent) && searchResultShowEventLJIIIZ.LJJ == 0) {
            searchResultShowEventLJIIIZ.LJJ = System.currentTimeMillis();
        }
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.d == null && getArguments() != null) {
                this.d = (SearchResultParam) getArguments().getSerializable("search_param");
            }
            EcommerceService orNull = EcommerceService.CC.getOrNull();
            if (orNull != null) {
                zLJJIIZ = orNull.LJJIIZ(getContext());
            } else {
                zLJJIIZ = false;
            }
            if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
                C1172620gVl c1172620gVlLIZ = C1178400gf5.LIZ(activity);
                this.V = c1172620gVlLIZ;
                ?? r1 = new InterfaceC1163710gHO() { // from class: X.0gHN
                    @Override // X.InterfaceC1163710gHO
                    public final void LIZ(int i) {
                        C1175810gau c1175810gau = this.LIZ;
                        int i2 = C1175810gau.P0;
                        c1175810gau.UV(c1175810gau.LJJ());
                        c1175810gau.TV(Integer.valueOf(i));
                    }
                };
                this.U = r1;
                c1172620gVlLIZ.getClass();
                c1172620gVlLIZ.b.add(r1);
                this.V.bl1(this.d, -1, "");
                this.W = C1178400gf5.LIZIZ(activity);
            }
            SearchResultParam searchResultParam = this.d;
            if (searchResultParam != null) {
                C0YWN.LIZIZ(activity, searchResultParam);
            }
        }
        this.s = SearchIntermediateViewModel.Yk1(getActivity());
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            SearchRequestStateViewModel.Companion.getClass();
            this.u = SearchRequestStateViewModel.Companion.LIZ(activity2);
            this.v = (C880470YZe) ViewModelProviders.of(activity2).get(C880470YZe.class);
            this.H = (SearchTabStatusViewModel) ViewModelProviders.of(activity2).get(SearchTabStatusViewModel.class);
            this.F = (C884030YfO) ViewModelProviders.of(activity2).get(C884030YfO.class);
            this.T = C860960XjH.LIZ(activity2);
            this.u.Yk1(new SearchRequestStateViewModel.OnRefreshListener() { // from class: X.0gaw
                @Override // com.ss.android.ugc.aweme.discover.model.SearchRequestStateViewModel.OnRefreshListener
                public final void LIZ(int i) {
                    LifecycleOwner lifecycleOwner;
                    if (i == C1165780gKj.LIZIZ) {
                        SearchFilterViewHelper searchFilterViewHelper = this.LIZ.G;
                        if (searchFilterViewHelper != null) {
                            searchFilterViewHelper.LJ().LJIIJJI(false);
                        }
                        C1176290gbg c1176290gbg = this.LIZ.z;
                        if (c1176290gbg != null) {
                            c1176290gbg.LJ();
                            final PopoverGuideHelper popoverGuideHelper = this.LIZ.z.LJII;
                            DuxPopover duxPopover = popoverGuideHelper.LIZLLL;
                            if (duxPopover != null && duxPopover.isShowing()) {
                                ComponentCallbacks2 componentCallbacks2 = popoverGuideHelper.LIZ;
                                if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null) {
                                    HandlerC276560Alv handlerC276560Alv = popoverGuideHelper.LJFF;
                                    if (handlerC276560Alv == null) {
                                        HandlerC276560Alv handlerC276560Alv2 = new HandlerC276560Alv(lifecycleOwner);
                                        QmiHandler.setName2(handlerC276560Alv2, "PopoverGuideHelper_dismissWithPopShow");
                                        handlerC276560Alv = handlerC276560Alv2;
                                    }
                                    popoverGuideHelper.LJFF = handlerC276560Alv;
                                    Runnable runnable = new Runnable() { // from class: X.0ZCd
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1181120gjT.LIZ("PopoverGuideHelper", "pop dismiss delay");
                                            DuxPopover duxPopover2 = popoverGuideHelper.LIZLLL;
                                            if (duxPopover2 != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                                            }
                                        }
                                    };
                                    popoverGuideHelper.getClass();
                                    if (handlerC276560Alv != null) {
                                        QmiHandler.removeCallbacks2(handlerC276560Alv, runnable);
                                    }
                                    HandlerC276560Alv handlerC276560Alv3 = popoverGuideHelper.LJFF;
                                    if (handlerC276560Alv3 != null) {
                                        handlerC276560Alv3.postDelayed(runnable, 2000L);
                                    }
                                }
                            } else {
                                DuxPopover duxPopover2 = popoverGuideHelper.LIZLLL;
                                if (duxPopover2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                                }
                            }
                        }
                        this.LIZ.OV();
                    }
                }
            });
            this.f2987t = new C899600ZAt(activity2);
            this.I = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity2).get(SearchUpdateDynamicTabViewModel.class);
        }
        this.s.yl1().observe(this, new AObjectS82S0200000_26(this, activity2, 7));
        if (C013H.LIZ > 0) {
            this.s.Sl1(System.currentTimeMillis());
        }
        this.S = (VosViewModel) ViewModelProviders.of(getActivity()).get(VosViewModel.class);
        SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(this.f2985Y);
        searchResultShowEventLJIIIZ2.getClass();
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ2, searchResultShowEvent) && searchResultShowEventLJIIIZ2.LJJI == 0) {
            searchResultShowEventLJIIIZ2.LJJI = System.currentTimeMillis();
        }
        ISearchLuckyService iSearchLuckyServiceLIZ = DefaultSearchLuckyImpl.LIZ();
        this.Z = iSearchLuckyServiceLIZ;
        Task task = Task.SEARCH_TASK;
        iSearchLuckyServiceLIZ.showPendant(task, getActivity());
        this.Z.startTimingPendant(task);
        kW();
    }

    @Subscribe
    public void onSearchTabActivityTagEvent(C0Z4Z c0z4z) {
        Integer tagID;
        TagConfig tagConfig;
        TagConfig tagConfig2;
        Integer showTimeInterval;
        String tagShowPriority;
        TagConfig tagConfig3;
        TagTextConf tagTextConf;
        Integer maxShowTime;
        String tagType;
        int iZ80;
        DmtTabLayout dmtTabLayout;
        C2235411CUm c2235411CUm;
        TextView textView;
        CharSequence text;
        String string;
        Long showEndTime;
        long jLongValue;
        Long showEndTime2;
        ActivityTag activityTag = c0z4z.LIZ;
        if (this.f2982J == null) {
            FragmentActivity activity = getActivity();
            ActivityTagShowHelper activityTagShowHelper = new ActivityTagShowHelper();
            activityTagShowHelper.LJFF = C0ZD4.LIZ(activity);
            this.f2982J = activityTagShowHelper;
        }
        ActivityTagShowHelper activityTagShowHelper2 = this.f2982J;
        activityTagShowHelper2.getClass();
        if (activityTag != null && (tagID = activityTag.getTagID()) != null) {
            tagID.intValue();
            if (activityTag.getTagConfig() != null && (tagConfig = activityTag.getTagConfig()) != null && tagConfig.getTagType() != null && (tagConfig2 = activityTag.getTagConfig()) != null && (showTimeInterval = tagConfig2.getShowTimeInterval()) != null) {
                showTimeInterval.intValue();
                TagConfig tagConfig4 = activityTag.getTagConfig();
                Integer maxShowTime2 = null;
                if (tagConfig4 != null) {
                    tagShowPriority = tagConfig4.getTagShowPriority();
                } else {
                    tagShowPriority = null;
                }
                if (!Intrinsics.areEqual(tagShowPriority, "tag_text")) {
                    TagConfig tagConfig5 = activityTag.getTagConfig();
                    if (tagConfig5 == null || tagConfig5.getTagUrl() == null) {
                        return;
                    }
                } else {
                    TagConfig tagConfig6 = activityTag.getTagConfig();
                    if (tagConfig6 == null || tagConfig6.getTagTextConf() == null || (tagConfig3 = activityTag.getTagConfig()) == null || (tagTextConf = tagConfig3.getTagTextConf()) == null || tagTextConf.getText() == null) {
                        return;
                    }
                }
                TagConfig tagConfig7 = activityTag.getTagConfig();
                if (tagConfig7 != null && (showEndTime = tagConfig7.getShowEndTime()) != null && showEndTime.longValue() > 0 && activityTag.getExtraNow() > 0) {
                    long extraNow = activityTag.getExtraNow();
                    TagConfig tagConfig8 = activityTag.getTagConfig();
                    if (tagConfig8 != null && (showEndTime2 = tagConfig8.getShowEndTime()) != null) {
                        jLongValue = showEndTime2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (extraNow >= jLongValue) {
                        return;
                    }
                }
                TagConfig tagConfig9 = activityTag.getTagConfig();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canShow, maxShowTime: ");
                if (tagConfig9 != null) {
                    maxShowTime = tagConfig9.getMaxShowTime();
                } else {
                    maxShowTime = null;
                }
                sb.append(maxShowTime);
                StringBuilderCache.release(sb);
                if (tagConfig9 == null || tagConfig9.getMaxShowTime() == null) {
                    return;
                }
                if (tagConfig9 != null) {
                    maxShowTime2 = tagConfig9.getMaxShowTime();
                }
                Intrinsics.checkNotNull(maxShowTime2);
                if (maxShowTime2.intValue() <= 0) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - activityTagShowHelper2.LIZIZ.getLong("last_show_time", 0L);
                Intrinsics.checkNotNull(tagConfig9.getShowTimeInterval());
                if (jCurrentTimeMillis <= r0.intValue() * 86400000) {
                    if (activityTagShowHelper2.LIZIZ.getBoolean("has_click_tag", false)) {
                        return;
                    }
                    if (jCurrentTimeMillis <= 86400000) {
                        Integer maxShowCnt = tagConfig9.getMaxShowCnt();
                        if (maxShowCnt == null) {
                            return;
                        }
                        maxShowCnt.intValue();
                        if (activityTagShowHelper2.LIZIZ.getInt("cur_whow_cnt", 0) >= maxShowCnt.intValue()) {
                            return;
                        }
                    } else {
                        Integer maxShowCnt2 = tagConfig9.getMaxShowCnt();
                        if (maxShowCnt2 == null) {
                            return;
                        }
                        maxShowCnt2.intValue();
                        if (activityTagShowHelper2.LIZIZ.getInt("cur_whow_cnt", 0) >= maxShowCnt2.intValue()) {
                            return;
                        }
                    }
                } else {
                    activityTagShowHelper2.LIZIZ.storeInt("cur_whow_cnt", 0);
                    activityTagShowHelper2.LIZIZ.storeBoolean("has_click_tag", false);
                }
                if (activityTag.getTagConfig() == null || (tagType = activityTag.getTagConfig().getTagType()) == null || (iZ80 = C1163990gHq.LIZ(getActivity()).z80(tagType)) == -1 || (dmtTabLayout = this.f2986m) == null) {
                    return;
                }
                ActivityTagShowHelper activityTagShowHelper3 = this.f2982J;
                DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(iZ80);
                activityTagShowHelper3.getClass();
                if (tabAt != null && (c2235411CUm = tabAt.LJII) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, android.R.id.text1)) != null && (text = textView.getText()) != null && (string = text.toString()) != null && Intrinsics.areEqual(activityTagShowHelper3.LJ.get(string), Boolean.TRUE)) {
                    return;
                }
                this.f2982J.LIZJ(this.f2986m.getTabAt(iZ80), activityTag);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void uW(boolean r15) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175810gau.uW(boolean):void");
    }

    public final void dW(SwipeBackLayout swipeBackLayout, int i) {
        if (swipeBackLayout != null) {
            if (i == C1165780gKj.LIZIZ) {
                List<String> list = SearchBackGestureOptAB.LIZ;
                swipeBackLayout.setEnableGesture(SearchBackGestureOptAB.LIZIZ(getActivity()));
            } else {
                List<String> list2 = SearchBackGestureOptAB.LIZ;
                swipeBackLayout.setEnableGesture(SearchBackGestureOptAB.LJFF(getActivity()));
            }
        }
    }

    public final boolean oW(int i, boolean z) {
        if (getActivity() == null) {
            return false;
        }
        C1178160geh c1178160geh = (C1178160geh) ViewModelProviders.of(getActivity()).get(C1178160geh.class);
        String str = c1178160geh.d;
        if (this.W != null && IV(i)) {
            String strLJ = C1165780gKj.LJ(i);
            if (str != null) {
                this.W.Zk1(str, strLJ, "update_client_engine_extra");
                if (z) {
                    c1178160geh.h = null;
                }
                return false;
            }
        } else {
            SearchResultParam searchResultParam = this.d;
            if (searchResultParam != null && str != null) {
                searchResultParam.setClientEngineExtra(c1178160geh.d);
                if (z) {
                    c1178160geh.h = null;
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public final void tW(int i, String str) {
        SearchResultParam searchResultParamLJJ;
        SearchResultFragment searchResultFragmentO4;
        if (str == null) {
            return;
        }
        String strTrim = str.trim();
        if (!strTrim.isEmpty() && (searchResultParamLJJ = LJJ()) != null && !strTrim.equals(searchResultParamLJJ.getKeyword())) {
            C1172620gVl c1172620gVl = this.V;
            if (c1172620gVl != null) {
                c1172620gVl.Yk1(strTrim, "update_keyword");
            }
            this.d.setKeyword(strTrim);
            FragmentActivity activity = getActivity();
            if ((activity instanceof SearchResultActivity) && (searchResultFragmentO4 = ((SearchResultActivity) activity).o4()) != null) {
                searchResultFragmentO4.f.setText(strTrim);
            }
            TV(Integer.valueOf(i));
        }
    }

    public void VV(boolean z, boolean z2) throws JSONException, Resources.NotFoundException {
        TabFeedModel tabFeedModelZk1;
        DmtTabLayout dmtTabLayout;
        int iBl1;
        C1170460gSH c1170460gSH = this.g;
        if (c1170460gSH != null && this.f2986m != null && this.f != null) {
            c1170460gSH.notifyDataSetChanged();
            TabFeedModel tabFeedModel = this.j.d;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                tabFeedModelZk1 = C1163990gHq.LIZ(activity).Zk1(cF());
            } else {
                tabFeedModelZk1 = null;
            }
            if (z && tabFeedModel != null && tabFeedModelZk1 != null && !TextUtils.equals(tabFeedModel.getTabType(), tabFeedModelZk1.getTabType()) && (iBl1 = C1163990gHq.LIZ(activity).bl1(tabFeedModel)) >= 0) {
                aW(iBl1, false);
                C1170600gSV.LIZ(11, null);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (activity != null) {
                    jSONObject.put("count", C1163990gHq.LIZ(activity).cl1().LIZJ());
                } else {
                    jSONObject.put("count", C1170360gS7.LIZJ().size());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea18", "reftablay", "org/json/JSONException", ProfileManager.VERSION);
                C1181120gjT.LIZLLL("SearchLog", "get TabFeedList failed");
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_tab_show", jSONObject, "com.ss.android.ugc.aweme.discover.ui.SearchContainerFragment", "com.ss.android.ugc.aweme.discover.ui.SearchContainerFragment", "refreshTabLayout", "(ZZ)V", "0");
            SearchFilterViewHelper searchFilterViewHelper = this.G;
            if (searchFilterViewHelper != null) {
                ((LayoutTransition) searchFilterViewHelper.LJIIZILJ.getValue()).setDuration(0L);
                this.G.getClass();
            }
            uW(true);
            this.G.LJIIL();
            ViewPager viewPager = this.f;
            if (viewPager != null) {
                C1176270gbe.LJIIL = viewPager.getCurrentItem();
            }
            if (activity != null && (dmtTabLayout = this.f2986m) != null) {
                TabGuideHelper.LJIIIIZZ(activity, dmtTabLayout);
            }
        }
    }

    public final void aW(int i, boolean z) throws Resources.NotFoundException {
        boolean zLJJIIZ;
        TabFeedModel tabFeedModel;
        TabFeedModel tabFeedModel2;
        InterfaceC897950Z4k interfaceC897950Z4k = null;
        if (i < 0) {
            C1170600gSV.LIZ(108, null);
            i = 0;
        } else {
            C1170460gSH c1170460gSH = this.g;
            if (c1170460gSH != null && i >= c1170460gSH.getCount()) {
                i = this.g.getCount() - 1;
            }
        }
        oW(i, false);
        C1170460gSH c1170460gSH2 = this.g;
        if (c1170460gSH2 != null) {
            interfaceC897950Z4k = (InterfaceC897950Z4k) c1170460gSH2.LJJII(i);
            if (((Boolean) SearchCheckRefreshTabSettings.LIZ.getValue()).booleanValue() && getActivity() != null) {
                C1095080eUh c1095080eUh = new C1095080eUh();
                ((ArrayList) c1095080eUh.LIZ).add(new InterfaceC1172510gVa() { // from class: X.0gVZ
                    @Override // X.InterfaceC1172510gVa
                    public final boolean LIZ(int i2, FragmentActivity activity) {
                        String str;
                        boolean zAreEqual;
                        boolean zAreEqual2;
                        boolean zAreEqual3;
                        boolean z2;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        TabFeedModel tabFeedModelZk1 = C1163990gHq.LIZ(activity).Zk1(i2);
                        if (tabFeedModelZk1 == null || (str = tabFeedModelZk1.tabType) == null) {
                            str = "";
                        }
                        Lazy<PassThroughParamsHolder> lazy = PassThroughParamsHolder.LJII;
                        PassThroughParamsHolder passThroughParamsHolderLIZ = C1168260gOj.LIZ();
                        passThroughParamsHolderLIZ.getClass();
                        if (passThroughParamsHolderLIZ.LJ.containsKey(str)) {
                            zAreEqual = Intrinsics.areEqual(passThroughParamsHolderLIZ.LJ.get(str), Boolean.TRUE);
                        } else {
                            zAreEqual = true;
                        }
                        if (passThroughParamsHolderLIZ.LJFF.containsKey(str)) {
                            zAreEqual2 = Intrinsics.areEqual(passThroughParamsHolderLIZ.LJFF.get(str), Boolean.TRUE);
                        } else {
                            zAreEqual2 = true;
                        }
                        if (passThroughParamsHolderLIZ.LJI.containsKey(str)) {
                            zAreEqual3 = Intrinsics.areEqual(passThroughParamsHolderLIZ.LJI.get(str), Boolean.TRUE);
                        } else {
                            zAreEqual3 = true;
                        }
                        if (zAreEqual && zAreEqual2 && zAreEqual3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return !z2;
                    }
                });
                ((ArrayList) c1095080eUh.LIZ).add(new InterfaceC1172510gVa() { // from class: X.0gVb
                    @Override // X.InterfaceC1172510gVa
                    public final boolean LIZ(int i2, FragmentActivity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        return !((C1178160geh) ViewModelProviders.of(activity).get(C1178160geh.class)).l;
                    }
                });
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNullParameter(activity, "activity");
                Iterator it = ((ArrayList) c1095080eUh.LIZ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((InterfaceC1172510gVa) it.next()).LIZ(i, activity)) {
                        if (interfaceC897950Z4k instanceof TabSearchModuleFeedFragment) {
                            if (!SearchResultParamManagerExperiment.LIZ()) {
                                interfaceC897950Z4k.vQ(LJJ());
                            }
                            interfaceC897950Z4k.d3();
                        }
                    }
                }
            }
        }
        if (this.f != null) {
            if (!C211300ku.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchContainerFragment: select tab = ");
                sb.append(C1165780gKj.LJ(i));
                sb.append(", position = ");
                sb.append(i);
                C1181120gjT.LIZJ("SearchLog", StringBuilderCache.release(sb), new Throwable());
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SearchContainerFragment: select tab = ");
                sb2.append(C1165780gKj.LJ(i));
                sb2.append(", position = ");
                sb2.append(i);
                C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb2));
            }
            if (!z) {
                C1176270gbe.LJIIJ = false;
            }
            this.f.setCurrentItem(i, false);
            AwemePaasTargetUtilsKt.call(new C1137680fbP(this, i));
            EcommerceService orNull = EcommerceService.CC.getOrNull();
            if (orNull != null) {
                zLJJIIZ = orNull.LJJIIZ(getContext());
            } else {
                zLJJIIZ = false;
            }
            if ((!SearchResultParamManagerExperiment.LIZ() || zLJJIIZ) && this.g != null) {
                if (((Boolean) SearchParamsUpdateFixSettings.LIZ.getValue()).booleanValue()) {
                    if (interfaceC897950Z4k != null) {
                        SearchResultParam searchResultParamUT = interfaceC897950Z4k.UT();
                        if (((Boolean) SearchParamsUpdateSwitchTabFixSettings.LIZ.getValue()).booleanValue() && searchResultParamUT != null && (interfaceC897950Z4k instanceof TabSearchModuleFeedFragment) && (tabFeedModel2 = ((TabSearchModuleFeedFragment) interfaceC897950Z4k).x) != null && tabFeedModel2.tabType != "general" && (TextUtils.equals(searchResultParamUT.getSearchFrom(), "click_more_general_list") || TextUtils.equals(searchResultParamUT.getEnterMethod(), "click_more_general_list") || TextUtils.equals(searchResultParamUT.getEnterMethod(), "switch_tab") || TextUtils.equals(searchResultParamUT.getEnterMethod(), "switch_tab"))) {
                            if (!TextUtils.isEmpty(searchResultParamUT.getSearchFrom())) {
                                searchResultParamUT.setSearchFrom(searchResultParamUT.getSearchFrom());
                            }
                            if (!TextUtils.isEmpty(searchResultParamUT.getEnterMethod())) {
                                searchResultParamUT.setEnterMethod(searchResultParamUT.getEnterMethod());
                            }
                        }
                        if ((interfaceC897950Z4k instanceof TabSearchModuleFeedFragment) && (tabFeedModel = ((TabSearchModuleFeedFragment) interfaceC897950Z4k).x) != null && "poi".equals(tabFeedModel.tabType)) {
                            return;
                        }
                        interfaceC897950Z4k.vQ(searchResultParamUT);
                        return;
                    }
                    return;
                }
                if (!(interfaceC897950Z4k instanceof SearchBaseFragment)) {
                    return;
                }
                interfaceC897950Z4k.vQ(LJJ());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x07ae  */
    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(final android.view.View r19, android.os.Bundle r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175810gau.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void WV(String str, String tabType, String switchMethod) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0ZDW c0zdwLIZ = C888640Ymp.LIZ(activity);
            c0zdwLIZ.getClass();
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            Intrinsics.checkNotNullParameter(switchMethod, "switchMethod");
            synchronized (c0zdwLIZ.j) {
                c0zdwLIZ.i.put(tabType, switchMethod);
            }
            C1176270gbe.LJJ.put(tabType, switchMethod);
        }
        if (ABManager.getInstance().getBooleanValue(true, "search_result_tab_change_dot_switch", 31744, false) && !TextUtils.equals(str, tabType)) {
            SearchResultSwitchTabMobEvent searchResultSwitchTabMobEvent = new SearchResultSwitchTabMobEvent();
            searchResultSwitchTabMobEvent.LJJI("from_search_subtab", str);
            searchResultSwitchTabMobEvent.LJJI("search_subtab", tabType);
            searchResultSwitchTabMobEvent.LJJI("switch_method", switchMethod);
            searchResultSwitchTabMobEvent.LJJZ(getKeyWord());
            searchResultSwitchTabMobEvent.LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
            searchResultSwitchTabMobEvent.post();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r10, android.view.ViewGroup r11, android.os.Bundle r12) throws java.lang.Throwable {
        /*
            r9 = this;
            X.0gmT r0 = X.C1182980gmT.LIZ
            X.0gma r0 = r9.f2985Y
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r3 = X.C1182980gmT.LJIIIZ(r0)
            r3.getClass()
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r5 = X.C1178380gf3.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            r7 = 0
            if (r0 != 0) goto L21
            long r1 = r3.LJJIFFI
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L21
            long r0 = java.lang.System.currentTimeMillis()
            r3.LJJIFFI = r0
        L21:
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB.LIZ
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB.LJ(r0)
            if (r0 != 0) goto Ld4
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize.LIZ
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize.LIZIZ(r0)
            if (r0 != 0) goto Ld4
            r0 = 2131570691(0x7f0d3003, float:1.8767044E38)
        L3c:
            r6 = 0
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r10, r0, r11, r6)
            X.0gma r0 = r9.f2985Y
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r4 = X.C1182980gmT.LJIIIZ(r0)
            r4.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r0 != 0) goto L5c
            long r1 = r4.LJJII
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L5c
            long r0 = java.lang.System.currentTimeMillis()
            r4.LJJII = r0
        L5c:
            com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r5 = r9.vV()
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB.LJ(r0)
            if (r0 == 0) goto Lcf
            if (r5 == 0) goto Lcf
            r5.setEnableGesture(r6)
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            java.lang.Integer r1 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptEdgeConfigAB.LIZ(r0)
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            if (r0 == 0) goto L90
            if (r1 == 0) goto L90
            int r1 = r1.intValue()
            X.0gT4 r0 = r9.uV()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r0 = r0.LIZJ
            if (r0 == 0) goto L90
            r0.setEdgeLevel(r1)
        L90:
            X.0gNe r1 = new X.0gNe
            r1.<init>()
            java.util.List<X.0hF5> r0 = r5.x
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel r1 = r9.T
            androidx.fragment.app.FragmentActivity r4 = r9.getActivity()
            Y.AObjectS194S0200000_26 r2 = new Y.AObjectS194S0200000_26
            r0 = 3
            r2.<init>(r9, r5, r0)
            r1.getClass()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy r0 = r1.b
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            X.03Hn r0 = new X.03Hn
            r0.<init>(r2)
            r1.observe(r4, r0)
            com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel r0 = r9.H
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r2 = r0.Zk1()
            Y.AObserverS395S0200000_26 r1 = new Y.AObserverS395S0200000_26
            r0 = 1
            r1.<init>(r9, r5, r0)
            r2.observe(r9, r1)
        Lcf:
            android.view.View r0 = r9.attachToSwipeBack(r3)
            return r0
        Ld4:
            r0 = 2131570693(0x7f0d3005, float:1.8767048E38)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175810gau.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
