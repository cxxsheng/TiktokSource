package X;

import Y.ACallableS220S0000000_23;
import Y.AObjectS310S0100000_19;
import Y.AObjectS329S0100000_40;
import Y.AObjectS506S0100000_27;
import Y.AObserverS257S0100000_27;
import Y.ARunnableS376S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.HpFollowFeedNotUseCachePanel;
import com.ss.android.ugc.aweme.experiment.HpFragmentDelayFollowCrashFix;
import com.ss.android.ugc.aweme.experiment.ViewPagerPopulateOptAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.FollowPageLoadOpt;
import com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.SkyLightLiveAnimHelper;
import com.ss.android.ugc.aweme.feed.ui.LeftSlideGuideManager;
import com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView;
import com.ss.android.ugc.aweme.feed.util.ErrorType;
import com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter;
import com.ss.android.ugc.aweme.feed.util.IFollowLoadStateHook;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedFakeRefresh;
import com.ss.android.ugc.aweme.follow.monitor.MonitorCache;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedStatusViewInflate;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.util.FollowFeedActiveManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.experiment.MainPageMobHelperImpl;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

@BtmPage(auto = false, singleton = true, value = "a1128.b8477")
/* renamed from: X.13zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20234513zg extends C140Z<C20222613xl> implements C0UFS, LazyFragmentPagerAdapter.Laziable, InterfaceC1981907io, InterfaceC994480bsR, InterfaceC1024720cfD, C19WD, AnonymousClass1405, InterfaceC1972907hM, InterfaceC21013084y<Aweme>, InterfaceC1079350e5K, InterfaceC202383140s, IBtmFragment {

    /* renamed from: O, reason: collision with root package name */
    public static String f4125O = "";
    public volatile C20234613zh A;
    public AbstractC21647719h2 C;
    public AnonymousClass1400 D;
    public C773360UFf E;
    public C1318760kJT F;
    public View v;
    public View w;
    public View x;
    public VcdTopFlowView y;
    public int z = -1;
    public final Object B = new Object();
    public boolean G = false;
    public boolean H = true;
    public boolean I = false;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4126J = true;
    public C1102800eh9 K = null;
    public final List<IFollowLoadStateHook> L = new ArrayList();
    public long M = 0;
    public final C20234913zk N = new InterfaceC1277160jEN() { // from class: X.13zk
        @Override // X.InterfaceC1277160jEN
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterBackGround() {
            T t2;
            if (this.a.getUserVisibleHint()) {
                this.a.M = System.currentTimeMillis();
                T t3 = this.a.r;
                int i = 0;
                if (t3 != 0 && (t2 = t3.mModel) != 0 && ((AbstractC1023460cdB) t2).isHasMore()) {
                    i = 1;
                }
                C1021110cZO.LIZ(i, "onAppEnterBackGround", null);
            }
            AnonymousClass1419.LIZ.getClass();
            AnonymousClass1419.LIZIZ = true;
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterForeground() {
            if (this.a.getUserVisibleHint()) {
                if (System.currentTimeMillis() - this.a.M > 7200000) {
                    C142S.LIZLLL();
                }
                C1021110cZO.LIZ((int) (System.currentTimeMillis() - this.a.M), "onAppEnterForeground", null);
            }
            this.a.M = 0L;
            AnonymousClass1419.LIZ.getClass();
            AnonymousClass1419.LIZIZ = false;
        }
    };

    @Override // X.C140Z
    public final boolean FV() {
        return true;
    }

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC202383140s
    public final void K9(boolean z) {
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return "FeedFollowFragment";
    }

    @Override // X.C1B2O
    public final String getEnterFrom() {
        return "homepage_follow";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/ui/FeedFollowFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedFollowFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1981907io
    public final void onLoadMoreResult(List<Aweme> list) {
    }

    @Override // X.InterfaceC202383140s
    public final View I5() {
        return this.w;
    }

    @Override // com.bytedance.android.btm.api.viewpager.IBtmFragment
    public final Boolean disableUserVisibleHint() {
        return Boolean.TRUE;
    }

    @Override // X.InterfaceC202383140s
    public final View v8() {
        return this.x;
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return VV();
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return VV();
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
        if (this.f4127m) {
            this.f4127m = false;
        }
    }

    @Override // X.C140Z
    public final boolean CV() {
        DmtStatusView dmtStatusView = this.q;
        if (dmtStatusView != null && dmtStatusView.getParent() == this.l) {
            return false;
        }
        return true;
    }

    @Override // X.C0UFS
    public final boolean Is() {
        T t2 = this.r.mModel;
        if (t2 != 0 && ((FollowFeedModelV2) t2).o) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return VV().getCurFeedViewHolder();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, VV());
        return sparseArrayRegisterComponents;
    }

    @Override // X.C140Z
    public final boolean BV() {
        T t2;
        T t3 = this.r;
        if (t3 == 0 || t3.isLoading() || (t2 = this.r.mModel) == 0 || !((AbstractC1023460cdB) t2).isHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z, X.InterfaceC1700890uFo
    public final void onShow() {
        super.onShow();
        if (!this.f4127m) {
            this.f4127m = true;
            C1289380jY5.LJIIJJI(0, 2, "feed", "follow");
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (C2397141Ilx.LIZIZ.LJIIL()) {
            MonitorCache.LIZ.getClass();
            MonitorCache.LJ.submit(new RunnableC20222113xg());
        }
    }

    @Override // X.C1B2O
    public final boolean uV() {
        if (SettingsManager.getInstance().getIntValue("check_scroll_state_on_main_top_tab_click", 1) != C20236413zz.LIZ || VV().g == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C140Z
    public final boolean NV() {
        ((C20222613xl) this.r).c = true;
        C20223013xp.LIZ(getActivity()).d = 5;
        C1023920cdv.LIZJ(C1023920cdv.LIZ(5));
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-main_follow_feed_loadmore_trytoLocate_cache_first", "");
        try {
            return RV();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.C140Z
    /* renamed from: UV, reason: merged with bridge method [inline-methods] */
    public final C20222613xl GV() {
        if (this.r == 0) {
            if (getActivity() != null) {
                boolean z = FollowFeedRequestViewModel.g;
                this.r = C782100UfN.LIZ(getActivity()).f;
            } else {
                this.r = new C20222613xl();
            }
        }
        return (C20222613xl) this.r;
    }

    public final void ZV() {
        if (TextUtils.isEmpty(f4125O)) {
            if (getActivity() instanceof IMainActivity) {
                C1021910cag c1021910cag = C21626919dg.Yk1(getActivity()).b;
                String str = c1021910cag.LIZ;
                c1021910cag.LIZ = null;
                f4125O = str;
                if (TextUtils.isEmpty(str)) {
                    C20223513xu c20223513xu = C20192613sv.Yk1(getActivity()).c;
                    String str2 = c20223513xu.LJ;
                    c20223513xu.LJ = null;
                    f4125O = str2;
                }
            }
            WV(false);
        }
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        C20223013xp.LIZ(getActivity()).d = 4;
        C1023920cdv.LIZJ(C1023920cdv.LIZ(4));
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-main_follow_feed_loadmore_trytoLocate_cache_first", "");
        try {
            RV();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AnonymousClass1400 anonymousClass1400 = this.D;
        if (anonymousClass1400 != null) {
            anonymousClass1400.onPause();
        }
        this.I = false;
        C19353610gt.LIZIZ("homepage_follow");
        C20220513xQ.LIZJ(ErrorType.TO_OTHER_PAGE);
        C1102800eh9 c1102800eh9 = this.K;
        if (c1102800eh9 != null) {
            c1102800eh9.LJ = false;
            c1102800eh9.LIZLLL = false;
            c1102800eh9.LIZ(false);
        }
    }

    @Override // X.C1B2O
    public final void zV() {
        if (AnonymousClass1415.LIZ()) {
            if (getUserVisibleHint() && (getActivity() instanceof IMainActivity) && this.c == -1 && MainActivityTabServiceImpl.LJI().x5(getActivity())) {
                this.c = System.currentTimeMillis();
                return;
            }
            return;
        }
        super.zV();
    }

    public final boolean RV() {
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.with("bpea-main_follow_feed_loadmore_trytoLocate_cache_first"), null);
        T t2 = this.r;
        C20220013xL c20220013xLLIZIZ = C20218813x9.LIZIZ((FollowFeedList) this.r.getModel().getData());
        c20220013xLLIZIZ.LJIILJJIL = 0;
        c20220013xLLIZIZ.LJIILIIL = FollowFeedGroupManager.LIZJ().LIZ.getId();
        return t2.sendRequest(4, c20220013xLLIZIZ);
    }

    public final DmtStatusView SV() {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2;
        DmtStatusView dmtStatusView3;
        DmtStatusView.Builder builderNewBuilder;
        FollowFeedStatusViewInflate followFeedStatusViewInflate = (FollowFeedStatusViewInflate) Lego.INSTANCE.getComponent(new FollowFeedStatusViewInflate());
        DmtStatusView.Builder builder = null;
        if (followFeedStatusViewInflate == null) {
            return null;
        }
        C19331210dH c19331210dH = new C19331210dH(this);
        followFeedStatusViewInflate.c = new SoftReference<>(c19331210dH);
        SoftReference<DmtStatusView> softReference = followFeedStatusViewInflate.a;
        if (softReference != null && (dmtStatusView3 = softReference.get()) != null && (builderNewBuilder = dmtStatusView3.newBuilder()) != null) {
            c19331210dH.getEmptyView();
            builderNewBuilder.setEmptyView(c19331210dH);
            builder = builderNewBuilder;
        }
        SoftReference<DmtStatusView> softReference2 = followFeedStatusViewInflate.a;
        if (softReference2 != null && (dmtStatusView2 = softReference2.get()) != null) {
            dmtStatusView2.setBuilder(builder);
        }
        followFeedStatusViewInflate.b = new WeakReference<>(new AObjectS506S0100000_27(this, 6));
        Context context = requireContext();
        Intrinsics.checkNotNullParameter(context, "context");
        SoftReference<DmtStatusView> softReference3 = followFeedStatusViewInflate.a;
        if (softReference3 != null && (dmtStatusView = softReference3.get()) != null) {
            if (dmtStatusView.getParent() != null) {
                return followFeedStatusViewInflate.LIZ(context);
            }
            C143X.LIZJ("getDmtStatusView use cache");
            return dmtStatusView;
        }
        return followFeedStatusViewInflate.LIZ(context);
    }

    public final C20234613zh VV() {
        boolean zBooleanValue = ((Boolean) HpFragmentDelayFollowCrashFix.LIZ.getValue()).booleanValue();
        if (this.A == null) {
            if (zBooleanValue) {
                synchronized (this.B) {
                    if (this.A == null) {
                        this.A = new C20234613zh();
                    }
                }
            } else {
                if (!((Boolean) HpFollowFeedNotUseCachePanel.LIZ.getValue()).booleanValue()) {
                    C20234613zh c20234613zh = AnonymousClass1401.LIZ;
                    AnonymousClass1401.LIZ = null;
                    this.A = c20234613zh;
                }
                if (this.A == null) {
                    this.A = new C20234613zh();
                }
            }
        }
        return this.A;
    }

    @Override // X.AnonymousClass1405
    public final void XE() {
        T t2 = this.r;
        if (((AbstractC1023460cdB) t2.mModel).getItems() != null) {
            int size = ((AbstractC1023460cdB) t2.mModel).getItems().size();
            while (true) {
                size--;
                if (size >= 0) {
                    Aweme aweme = ((BaseFlowFeed) ((AbstractC1023460cdB) t2.mModel).getItems().get(size)).getAweme();
                    if (aweme != null && aweme.getAwemeType() == 112) {
                        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) t2.mModel;
                        abstractC1023460cdB.deleteItem(abstractC1023460cdB.getItems().get(size));
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void YV() {
        if (AccountProxyService.userService().isLogin()) {
            C20223513xu c20223513xu = C20192613sv.Yk1(getActivity()).c;
            String str = c20223513xu.LJFF;
            c20223513xu.LJFF = null;
            if (this.G) {
                this.G = false;
                this.o.setEnabled(true);
                nf(false);
            } else if ((TextUtils.equals(str, "outside_push") || TextUtils.equals(str, "inner_push")) && !TextUtils.isEmpty(f4125O)) {
                CrashlyticsWrapper.log("Main_FeedFollowFragment", "refresh by push");
                TV(false, RefreshTrigger.BY_PUSH);
            } else {
                if (!TextUtils.equals(str, "widget") || TextUtils.isEmpty(f4125O)) {
                    return;
                }
                TV(false, RefreshTrigger.BY_WIDGET);
            }
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (getActivity() != null) {
            boolean z = FollowFeedRequestViewModel.g;
            FollowFeedRequestViewModel followFeedRequestViewModelLIZ = C782100UfN.LIZ(getActivity());
            followFeedRequestViewModelLIZ.b = true;
            followFeedRequestViewModelLIZ.c = 0.0f;
            FollowFeedRequestViewModel.g = false;
            followFeedRequestViewModelLIZ.f.bindModel(new FollowFeedModelV2());
        }
        this.r = null;
        this.A = null;
        Lazy lazy = FollowFeedIndicatorReporter.LIZ;
        ((HashMap) FollowFeedIndicatorReporter.LIZ.getValue()).clear();
        ((HashMap) FollowFeedIndicatorReporter.LIZIZ.getValue()).clear();
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        FollowFeedGroupManager.LIZ();
        AnonymousClass1417.LJJIIJZLJL = true;
        this.f4126J = false;
        VV().onDestroyView();
        BusinessComponentServiceUtils.getAppStateReporter().LIZ(this.N);
        SkyLightLiveAnimHelper.LIZ().cancel();
        SkyLightLiveAnimHelper.LIZ.clear();
        SkyLightLiveAnimHelper.LIZIZ = false;
        C20217513ww c20217513ww = C20217513ww.LIZ;
        c20217513ww.getClass();
        Lazy lazy = FollowFeedFakeRefresh.LIZ;
        if (!C20217513ww.LIZJ()) {
            c20217513ww.getClass();
            C20217513ww.LIZLLL(null, 0L);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (C2397141Ilx.LIZIZ.LJIIL()) {
            this.I = true;
            View view = this.v;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new ARunnableS376S0100000_40(this, 1));
            }
            ZV();
            YV();
            MonitorCache.LIZ.getClass();
            MonitorCache.LJ.submit(RunnableC20222013xf.a);
        }
        AnonymousClass1400 anonymousClass1400 = this.D;
        if (anonymousClass1400 != null) {
            anonymousClass1400.onResume();
        }
        C1102800eh9 c1102800eh9 = this.K;
        if (c1102800eh9 != null) {
            if (!c1102800eh9.LJ && !c1102800eh9.LIZLLL && c1102800eh9.LJFF) {
                c1102800eh9.LIZ(true);
            }
            if (c1102800eh9.LIZLLL || (!c1102800eh9.LJFF && !c1102800eh9.LJ)) {
                c1102800eh9.LIZIZ = true;
            }
            c1102800eh9.LJFF = true;
        }
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        RefreshTrigger refreshTrigger;
        if (z) {
            refreshTrigger = RefreshTrigger.BY_NAV;
        } else {
            refreshTrigger = RefreshTrigger.DEFAULT;
        }
        return TV(z, refreshTrigger);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        OV("onAttach");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        C1102800eh9 c1102800eh9 = this.K;
        if (c1102800eh9 != null) {
            c1102800eh9.LJ = true;
            c1102800eh9.LIZ(!z);
        }
    }

    @Subscribe
    public void onVcdAuthorizeEvent(C808350Vgc c808350Vgc) {
        VcdTopFlowView vcdTopFlowView;
        if (c808350Vgc.LIZ && (vcdTopFlowView = this.y) != null) {
            vcdTopFlowView.setVisibility(8);
        }
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V Q7(DeleteParams deleteParams) {
        T t2 = this.r;
        if (t2 != 0) {
            t2.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.add(t2);
            return C2124508Dw.LIZ(deleteParams, ((AbstractC1023460cdB) t2.mModel).getItems(), arrayList);
        }
        return null;
    }

    @Override // X.C140Z, X.C1B2O, X.InterfaceC21632519ea
    public final boolean Ts(boolean z) {
        if (super.Ts(z) && !VV().k4) {
            return true;
        }
        return false;
    }

    @Override // X.C19WD
    public final boolean nd(boolean z) {
        if (!this.H) {
            C1318760kJT c1318760kJT = this.F;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Boolean.FALSE, "CHANGE_FOLLOW_DOT");
            }
            this.H = true;
            return false;
        }
        return TV(z, RefreshTrigger.BY_LIVE_NOTICE);
    }

    @Subscribe
    public void onAntiCrawlerEvent(C2263631Dc6 c2263631Dc6) {
        String str = c2263631Dc6.LIZ;
        if (str != null && str.contains("/aweme/v2/follow/feed/?")) {
            EventBusWrapper.cancelEventDelivery(c2263631Dc6);
            nf(false);
        }
    }

    @Subscribe
    public void onRecUserFinishShowEvent(C19386910mG c19386910mG) {
        if (c19386910mG.LIZ.equals("homepage_follow")) {
            TV(false, RefreshTrigger.BY_FINISH_RECOMMEND_USER_CARD);
        }
    }

    @Override // X.C1B2O
    public final void wV(long j) {
        T t2 = this.r;
        if (t2 != 0 && t2.getModel() != null) {
            ((FollowFeedModelV2) this.r.getModel()).b = j;
        }
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        C2127808Fd c2127808Fd = new C2127808Fd();
        c2127808Fd.LIZ.LIZ = 1;
        c2127808Fd.LIZIZ(str);
        c2127808Fd.LIZ.LIZJ = VV().getCurrentIndex();
        String currentAwemeId = VV().getCurrentAwemeId();
        DeleteParams deleteParams = c2127808Fd.LIZ;
        deleteParams.LIZLLL = currentAwemeId;
        deleteParams.LIZIZ = 4;
        return Q7(c2127808Fd.LIZ());
    }

    @Override // X.C140Z
    public final DmtStatusView IV(boolean z) {
        DmtStatusView dmtStatusViewIV = super.IV(z);
        if (dmtStatusViewIV != null && (dmtStatusViewIV.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && ((ViewGroup.MarginLayoutParams) dmtStatusViewIV.getLayoutParams()).topMargin != C14HE.LJIIJJI()) {
            ((ViewGroup.MarginLayoutParams) dmtStatusViewIV.getLayoutParams()).topMargin = C14HE.LJIIJJI();
            dmtStatusViewIV.requestLayout();
        }
        return dmtStatusViewIV;
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        int i = insertParam.position;
        for (int i2 = 0; i2 < insertParam.LIZ; i2++) {
            FollowFeed followFeed = new FollowFeed();
            followFeed.setFeedType(1);
            followFeed.setAweme(insertParam.toInsertList.get(i2));
            followFeed.setFromSort(true);
            T t2 = this.r;
            if (t2 != 0) {
                ((C20222613xl) t2).LJJJLL(followFeed, i + i2);
            }
        }
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V N6(String str) {
        C2127808Fd c2127808Fd = new C2127808Fd();
        c2127808Fd.LIZ.LIZ = 2;
        c2127808Fd.LIZJ(str);
        c2127808Fd.LIZ.LIZJ = VV().getCurrentIndex();
        String currentAwemeId = VV().getCurrentAwemeId();
        DeleteParams deleteParams = c2127808Fd.LIZ;
        deleteParams.LIZLLL = currentAwemeId;
        deleteParams.LIZIZ = 4;
        return Q7(c2127808Fd.LIZ());
    }

    public final void XV(boolean z) {
        RefreshTrigger refreshTrigger = RefreshTrigger.DEFAULT;
        C20191513sk c20191513sk = C20192613sv.Yk1(getActivity()).d;
        boolean z2 = c20191513sk.LIZJ;
        c20191513sk.LIZJ = false;
        if (z2) {
            refreshTrigger = RefreshTrigger.BY_FEED_BTN;
        }
        ((C20222613xl) this.r).LJJLIIIJ(getActivity(), false, z, f4125O, this.E.a ? 1 : 0, refreshTrigger, true, false);
        this.E.a = false;
        f4125O = "";
    }

    @Subscribe
    public void onFollowPublishVideoEvent(C1024710cfC c1024710cfC) {
        if (!getUserVisibleHint() || c1024710cfC.LIZ == null || c1024710cfC.LJ.equals("FAMILIAR") || !this.I) {
            return;
        }
        VV().LLLFFI();
        C1024700cfB.LIZIZ(this, c1024710cfC, 5);
    }

    @Subscribe
    public void onInsertRecUserCardEvent(C19387910mQ c19387910mQ) {
        VV().getClass();
        if (c19387910mQ.LIZ) {
            C20222613xl c20222613xlGV = GV();
            if (((AbstractC1023460cdB) c20222613xlGV.mModel).isDataEmpty()) {
                ((FollowFeedModelV2) c20222613xlGV.mModel).LJJJJ(RecUserTrigger.EMPTY_PAGE);
                return;
            }
            return;
        }
        VV().getClass();
        VV().showLoadEmpty();
    }

    @Override // X.InterfaceC1024720cfD
    public final void XS(Aweme aweme) {
        if (aweme == null) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113041, 1).show();
            return;
        }
        List<Aweme> items = VV().getAdapter().getItems();
        int currentIndex = VV().getCurrentIndex();
        int i = 0;
        while (true) {
            if (i >= items.size()) {
                break;
            }
            if (items.get(i).getAid().equals(aweme.getAid())) {
                if (i == -1) {
                    break;
                }
                if (i != currentIndex) {
                    if (i > currentIndex) {
                        VV().deleteAwemeAtPos(i, aweme);
                    } else {
                        VV().deleteAwemeAtPos(i, aweme);
                    }
                } else {
                    return;
                }
            } else {
                i++;
            }
        }
        currentIndex++;
        if (currentIndex != -1) {
            C20222613xl c20222613xl = (C20222613xl) this.r;
            FollowFeed followFeed = new FollowFeed();
            followFeed.setFeedType(1);
            followFeed.setAweme(aweme);
            c20222613xl.LJJJLL(followFeed, currentIndex);
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        this.I = false;
        EventBusWrapper.post(new C1679660thZ(2, VV().getCurrentAweme(), VV()));
        EventBusWrapper.post(new C1384070m0o(2, VV().getCurrentAweme()));
        VV().handlePageStop(z);
        this.H = true;
        if (SkyLightLiveAnimHelper.LIZ().isRunning()) {
            SkyLightLiveAnimHelper.LIZ().cancel();
            SkyLightLiveAnimHelper.LIZIZ = false;
            SkyLightLiveAnimHelper.LIZIZ = true;
        }
        VV().LLLJ();
        MonitorCache.LIZ.getClass();
        MonitorCache.LJ.submit(new RunnableC20222113xg());
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
            if (VV() != null) {
                VV().handlePauseP(c1690660tzJ);
                return;
            }
            return;
        }
        C822060W6n.LIZ(getClass().getSimpleName());
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        if (VV() == null) {
            return;
        }
        VV().handlePauseP(c1690660tzJ);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
            if (VV() != null) {
                VV().handleResumeP(c1690660tzJ);
                return;
            }
            return;
        }
        C822060W6n.LIZIZ(getClass().getSimpleName());
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        if (VV() == null) {
            return;
        }
        VV().handleResumeP(c1690660tzJ);
    }

    @Override // X.AnonymousClass1405
    public final void ke(String str) {
        T t2 = this.r;
        t2.getClass();
        if (!TextUtils.isEmpty(str) && ((AbstractC1023460cdB) t2.mModel).getItems() != null) {
            int size = ((AbstractC1023460cdB) t2.mModel).getItems().size();
            while (true) {
                size--;
                if (size >= 0) {
                    Aweme aweme = ((BaseFlowFeed) ((AbstractC1023460cdB) t2.mModel).getItems().get(size)).getAweme();
                    if (aweme != null && aweme.getProductCard() != null && aweme.getProductCard().getSecKolId() != null && TextUtils.equals(str, aweme.getProductCard().getSecKolId())) {
                        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) t2.mModel;
                        abstractC1023460cdB.deleteItem(abstractC1023460cdB.getItems().get(size));
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC1981907io
    public final void onRefreshResult(List<Aweme> list) {
        T t2;
        if (getActivity() == null) {
            return;
        }
        AwemePaasTargetUtilsKt.call(new AObjectS310S0100000_19(this, 12));
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            C782130UfQ.b.getClass();
            C782120UfP.LIZ(activity).a = null;
            C20192613sv c20192613svLIZ = C782140UfR.LIZ(getActivity());
            this.r.getModel().getClass();
            c20192613svLIZ.l = false;
        }
        if (((C20222613xl) this.r).LJJJLZIJ() || ((t2 = this.r.mModel) != 0 && C20218413x5.LIZJ((FollowFeedList) t2.getData()))) {
            this.z = 0;
        } else {
            this.z = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r4) {
        /*
            r3 = this;
            super.setUserVisibleHint(r4)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.ColdBootPanelInitOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 == 0) goto L3f
            if (r4 != 0) goto L3f
            boolean r0 = X.C1025100cfp.LIZ
            if (r0 != 0) goto L3f
        L18:
            boolean r0 = r3.isViewValid()
            if (r0 == 0) goto L28
            java.lang.String r0 = "homepage_follow"
            X.C19353610gt.LIZIZ(r0)
            com.ss.android.ugc.aweme.feed.util.ErrorType r0 = com.ss.android.ugc.aweme.feed.util.ErrorType.TO_OTHER_PAGE
            X.C20220513xQ.LIZJ(r0)
        L28:
            X.1400 r0 = r3.D
            if (r0 == 0) goto L31
            if (r4 == 0) goto L3b
            r0.onResume()
        L31:
            X.0eh9 r0 = r3.K
            if (r0 == 0) goto L3a
            r0.LIZLLL = r2
            r0.LIZ(r4)
        L3a:
            return
        L3b:
            r0.onPause()
            goto L31
        L3f:
            X.13zh r0 = r3.VV()
            r0.setUserVisibleHint(r4)
            if (r4 == 0) goto L18
            com.ss.android.ugc.aweme.service.MainPageExperimentService r0 = com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl.LJI()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L28
            X.1BTa r1 = new X.1BTa
            java.lang.String r0 = "FeedFollowFragment"
            r1.<init>(r2, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20234513zg.setUserVisibleHint(boolean):void");
    }

    public final void WV(boolean z) {
        if (getActivity() != null) {
            C20223513xu c20223513xu = C782140UfR.LIZ(getActivity()).c;
            String str = c20223513xu.LIZIZ;
            HashMap<? extends String, ? extends String> map = null;
            c20223513xu.LIZIZ = null;
            if (!z && TextUtils.isEmpty(f4125O) && !TextUtils.equals(str, "widget")) {
                return;
            }
            C20223513xu c20223513xu2 = C782140UfR.LIZ(getActivity()).c;
            String str2 = c20223513xu2.LIZJ;
            c20223513xu2.LIZJ = null;
            C20223513xu c20223513xu3 = C782140UfR.LIZ(getActivity()).c;
            String str3 = c20223513xu3.LJII;
            c20223513xu3.LJII = null;
            try {
                map = (HashMap) GsonUtil.getGson().fromJson(str3, new TypeToken<HashMap<String, String>>() { // from class: X.08BS
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee76", "menfolfebpus", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!TextUtils.isEmpty(str)) {
                C20192613sv c20192613svLIZ = C782140UfR.LIZ(getActivity());
                c20192613svLIZ.getClass();
                c20192613svLIZ.a = "0";
            }
            if (TextUtils.equals(str2, "click_inner_push") || TextUtils.equals(str2, "click_outside_push") || TextUtils.equals(str2, "click_follow_widget")) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                eventMapBuilderNewBuilder.appendParam(map);
                if (C20191713sm.LIZJ()) {
                    eventMapBuilderNewBuilder.appendParam("from_group_id", C20191713sm.LIZ);
                    eventMapBuilderNewBuilder.appendParam("from_group_id", C20191713sm.LIZJ);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.FeedFollowFragment", "com.ss.android.ugc.aweme.feed.ui.FeedFollowFragment", "mobEnterFollowFeedByPush", "(Z)V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    @Override // X.C1B2O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handlePageResume(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.getUserVisibleHint()
            if (r0 == 0) goto L6e
            boolean r0 = r6.isViewValid()
            if (r0 == 0) goto L6e
            super.handlePageResume(r7)
            r2 = 1
            r6.I = r2
            X.0thZ r3 = new X.0thZ
            X.13zh r0 = r6.VV()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getCurrentAweme()
            X.13zh r0 = r6.VV()
            r3.<init>(r2, r1, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r3)
            X.0m0o r1 = new X.0m0o
            X.13zh r0 = r6.VV()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentAweme()
            r1.<init>(r2, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
            r6.ZV()
            r6.YV()
            if (r7 == 0) goto L6f
            X.13zh r0 = r6.VV()
            r0.tryResumePlay()
        L45:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r6.getViewHolder()
            if (r0 == 0) goto L4e
            r0.onPanelHandlePageResume()
        L4e:
            r6.xV()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L62
            X.13zh r0 = r6.VV()
            r0.LLLIZZ()
        L62:
            com.ss.android.ugc.aweme.follow.monitor.MonitorCache r0 = com.ss.android.ugc.aweme.follow.monitor.MonitorCache.LIZ
            r0.getClass()
            java.util.concurrent.ExecutorService r1 = com.ss.android.ugc.aweme.follow.monitor.MonitorCache.LJ
            X.13xf r0 = X.RunnableC20222013xf.a
            r1.submit(r0)
        L6e:
            return
        L6f:
            r4 = 0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r5 = r6.IV(r4)
            int r0 = r6.z
            if (r0 <= 0) goto Lde
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r0 = r6.r
            X.13xl r0 = (X.C20222613xl) r0
            boolean r0 = r0.LJJJLZIJ()
            if (r0 != 0) goto L94
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r0 = r6.r
            T extends X.0G80 r0 = r0.mModel
            if (r0 == 0) goto Lde
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.follow.presenter.FollowFeedList r0 = (com.ss.android.ugc.aweme.follow.presenter.FollowFeedList) r0
            boolean r0 = X.C20218413x5.LIZJ(r0)
            if (r0 == 0) goto Lde
        L94:
            r0 = 1
        L95:
            r3 = 5
            if (r0 != 0) goto Lb6
            int[] r1 = new int[r2]
            r1[r4] = r3
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LIZ
            int r0 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LJI(r1)
            if (r0 > 0) goto Lb6
            if (r5 == 0) goto Lac
            boolean r0 = r5.isReset()
            if (r0 == 0) goto Ld5
        Lac:
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r0 = r6.r
            X.13xl r0 = (X.C20222613xl) r0
            boolean r0 = r0.LJJJLZIJ()
            if (r0 == 0) goto Ld5
        Lb6:
            r6.nf(r4)
            int[] r0 = new int[r2]
            r0[r4] = r3
            java.lang.String r2 = "FeedFollowFragment_clearNoticeAndNotify"
            com.ss.android.ugc.aweme.notice.api.NoticeManager.LIZ(r2, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2 r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog2.INSTANCE
            com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate r1 = r0.getDelegate()
            java.lang.String r0 = "FeedFollow clearNoticeAndNotify"
            r1.logPostUnread(r3, r4, r0)
            com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator r0 = new com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator
            r0.<init>(r2, r3)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
        Ld5:
            X.13zh r0 = r6.VV()
            r0.handlePageResume()
            goto L45
        Lde:
            r0 = 0
            goto L95
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20234513zg.handlePageResume(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca A[LOOP:1: B:33:0x0091->B:42:0x00ca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b1 A[EDGE_INSN: B:56:0x00b1->B:40:0x00b1 BREAK  A[LOOP:1: B:33:0x0091->B:42:0x00ca], SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRecommendFollowEvent(X.AnonymousClass1404 r12) {
        /*
            r11 = this;
            int r0 = r12.LIZIZ
            r6 = 1
            if (r0 != r6) goto L17
            com.ss.android.ugc.aweme.profile.model.User r0 = r12.LIZ
            if (r0 == 0) goto L16
            X.13zh r1 = r11.VV()
            com.ss.android.ugc.aweme.profile.model.User r0 = r12.LIZ
            java.lang.String r0 = r0.getUid()
            r1.LLLLLJLJLL(r0)
        L16:
            return
        L17:
            X.13zh r5 = r11.VV()
            int r7 = r12.LIZIZ
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r5.mAdapter
            java.util.List r0 = r0.getItems()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            r4 = 3
            r3 = 2
            if (r0 == 0) goto L82
            r10 = 0
        L2c:
            androidx.fragment.app.Fragment r1 = r5.getFragment()
            boolean r0 = r1 instanceof X.C20234513zg
            if (r0 == 0) goto Ldb
            X.140Z r1 = (X.C140Z) r1
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r2 = r1.r
            if (r2 == 0) goto Ldb
            T extends X.0G80 r0 = r2.mModel
            if (r0 == 0) goto Ldb
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto Ldb
            T extends X.0G80 r0 = r2.mModel
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            java.util.List r0 = r0.getItems()
            int r1 = r0.size()
            int r1 = r1 - r6
        L53:
            if (r1 < 0) goto Ldb
            T extends X.0G80 r0 = r2.mModel
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            java.util.List r0 = r0.getItems()
            java.lang.Object r0 = r0.get(r1)
            com.ss.android.ugc.aweme.follow.presenter.FollowFeed r0 = (com.ss.android.ugc.aweme.follow.presenter.FollowFeed) r0
            if (r7 != r3) goto L79
            boolean r0 = r0.isRecommendInterestedItem()
            if (r0 == 0) goto L76
        L6b:
            T extends X.0G80 r0 = r2.mModel
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            java.util.List r0 = r0.getItems()
            r0.remove(r1)
        L76:
            int r1 = r1 + (-1)
            goto L53
        L79:
            if (r7 != r4) goto L76
            int r0 = r0.getFollowFeedSceneType()
            if (r0 != r6) goto L76
            goto L6b
        L82:
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r9 = r5.mAdapter
            java.util.List r0 = r9.getItems()
            int r0 = r0.size()
            int r8 = r0 + (-1)
            r10 = 0
            if (r8 < 0) goto L2c
        L91:
            int r2 = r8 + (-1)
            java.util.List r0 = r9.getItems()
            java.lang.Object r0 = r0.get(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            if (r7 == r3) goto Lcc
            if (r7 != r4) goto Laf
            boolean r0 = X.C1022300cbJ.LIZ(r1)
            if (r0 == 0) goto Laf
        Lab:
            r9.LJJJJI(r8)
            r10 = 1
        Laf:
            if (r2 >= 0) goto Lca
            if (r10 == 0) goto L2c
            r9.notifyDataSetChanged()
            r5.doUnSelect()
            r5.handleAfterDeletion()
            r5.tryPlayAfterDelete()
            com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r5.mViewPager
            int r0 = r0.getCurrentItem()
            r5.invokeSelectCallback(r0)
            goto L2c
        Lca:
            r8 = r2
            goto L91
        Lcc:
            int r0 = X.C1022300cbJ.LIZ
            X.1Ilx r0 = X.C2397141Ilx.LIZIZ
            X.0ayz r0 = r0.LJIIJJI(r1)
            if (r0 == 0) goto Laf
            boolean r0 = r0.LIZ
            if (r0 != r6) goto Laf
            goto Lab
        Ldb:
            if (r10 == 0) goto L16
            r5.LLZILL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20234513zg.onRecommendFollowEvent(X.1404):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @Override // X.C140Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.dmt.ui.widget.DmtStatusView EV(final android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20234513zg.EV(android.content.Context):com.bytedance.ies.dmt.ui.widget.DmtStatusView");
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        Long l;
        InterfaceC20123613hn interfaceC20123613hnLIZLLL;
        super.onCreate(bundle);
        this.f4126J = true;
        if (getActivity() != null && FollowFeedRequestViewModel.g) {
            z = true;
        } else {
            z = false;
        }
        if (((Boolean) FollowPageLoadOpt.LIZ.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && !C19353610gt.LIZJ("homepage_follow").isValid() && (interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ("homepage_follow"), "homepage_follow")) != null) {
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
        }
        C20220513xQ.LIZIZ(0);
        boolean z3 = FollowFeedRequestViewModel.g;
        C782100UfN.LIZ(getActivity()).b = false;
        C20222613xl c20222613xlGV = GV();
        this.r = c20222613xlGV;
        if (!z) {
            c20222613xlGV.bindModel(new FollowFeedModelV2());
            ((FollowFeedModelV2) this.r.getModel()).b = System.currentTimeMillis();
        }
        if (getActivity() != null) {
            this.E = C782040UfH.LIZ(getActivity());
        }
        if (AccountProxyService.userService().isLogin()) {
            if (z) {
                this.E.a = false;
                FollowFeedRequestViewModel.g = false;
                C19353610gt.LIZJ("homepage_follow").LJIIZILJ();
            } else {
                this.r.LJJ(new C1015390cQA<List<Aweme>>() { // from class: X.0cQ8
                    @Override // X.C1015390cQA, X.C0XH9
                    public final void showLoadEmpty() {
                        C1289380jY5.LJI("feed", "follow", null);
                    }

                    @Override // X.C1015390cQA, X.C0XH9
                    public final void showLoadError(Exception exc) {
                        C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "feed", "follow", null);
                    }

                    @Override // X.C1015390cQA, X.C0XH9
                    public final void onRefreshResult(List<List<Aweme>> list, boolean z4) {
                        int size;
                        C1289380jY5.LJI("feed", "follow", null);
                        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
                        if (Lists.isEmpty(list)) {
                            size = 0;
                        } else {
                            size = list.size();
                        }
                        interfaceC20123613hnLIZJ.LJII(size);
                    }
                });
                ZV();
                XV(true);
            }
            List arrayList = (CopyOnWriteArrayList) FollowFeedActiveManager.LIZIZ.getValue();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.isEmpty()) {
                l = 0L;
            } else {
                l = (Long) arrayList.get(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
            }
            Intrinsics.checkNotNull(l);
            if (!DateUtils.isSameDay(l.longValue())) {
                if (l.longValue() > System.currentTimeMillis()) {
                    arrayList.clear();
                }
                arrayList.add(Long.valueOf(System.currentTimeMillis()));
                FollowFeedActiveManager.LIZ(arrayList);
            }
        }
        OV("onCreate");
        Task.call(new Callable() { // from class: X.02IV
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CrashlyticsWrapper.log("FollowFeedPreloadTaskHitReporter", "report() mHit: " + C02IW.LIZ + ", mCostTime: " + C02IW.LIZIZ);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("is_hit", C02IW.LIZ ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("cost_time", C02IW.LIZIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_preload_task_hit_rate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedPreloadTaskHitReporter", "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedPreloadTaskHitReporter$report$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(new ClassReference(InterfaceC1102640egt.class));
        if (obj instanceof InterfaceC1102640egt) {
            ((InterfaceC1102640egt) obj).LJIIJJI(new C1025390cgI("follow"));
        }
        this.K = new C1102800eh9(new AObjectS329S0100000_40(this, 1));
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (TextUtils.equals(VV().getEventType(), str) && (viewHolderByAwemeId = VV().getViewHolderByAwemeId(str2)) != null) {
            return viewHolderByAwemeId.getTrackNode();
        }
        return null;
    }

    public final boolean TV(boolean z, RefreshTrigger refreshTrigger) {
        boolean z2 = false;
        if (!AccountProxyService.userService().isLogin()) {
            T t2 = this.r;
            if (t2 == 0 || !((C20222613xl) t2).LJJLI()) {
                VV().showLoadEmpty();
            }
            Task.call(new ACallableS220S0000000_23(1), Task.UI_THREAD_EXECUTOR);
            return false;
        }
        Iterator it = ((ArrayList) this.L).iterator();
        while (it.hasNext()) {
            ((IFollowLoadStateHook) it.next()).LIZIZ(z, refreshTrigger);
        }
        C1318760kJT c1318760kJT = this.F;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.FALSE, "CHANGE_FOLLOW_DOT");
        }
        if (!super.nf(z)) {
            return false;
        }
        C20222613xl c20222613xl = (C20222613xl) this.r;
        boolean z3 = !JV();
        c20222613xl.mModel.getClass();
        c20222613xl.a = z;
        c20222613xl.d = z3;
        ((C20222613xl) this.r).LJJLIIIJ(getActivity(), z, false, f4125O, this.E.a ? 1 : 0, refreshTrigger, false, false);
        f4125O = "";
        this.E.a = false;
        LiveOuterService.LLLLLLIL().LLL().getClass();
        if (refreshTrigger == RefreshTrigger.BY_NAV || refreshTrigger == RefreshTrigger.BY_PULL_DOWN) {
            z2 = true;
        }
        Iterator it2 = ((ArrayList) this.L).iterator();
        while (it2.hasNext()) {
            ((IFollowLoadStateHook) it2.next()).LIZ(z2, refreshTrigger);
        }
        return true;
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (C00DX.LIZ == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#121212"));
        }
        VcdTopFlowView vcdTopFlowView = (VcdTopFlowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_r_res_0x7f0ac477);
        this.y = vcdTopFlowView;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vcdTopFlowView.getLayoutParams();
        marginLayoutParams.topMargin += UIUtils.getStatusBarHeight(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.y, marginLayoutParams);
        xV();
        this.o.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.13zp
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C20234513zg c20234513zg = this.a;
                c20234513zg.getClass();
                c20234513zg.TV(false, RefreshTrigger.BY_PULL_DOWN);
                MainPageMobHelperImpl.LIZIZ().LIZ(c20234513zg.VV().getCurrentAweme(), 1);
            }
        });
        this.F = C1318760kJT.Yk1(C1669240tQl.LIZ(this, this), this);
        if (!this.f4126J) {
            ZV();
        }
        this.C = AbstractC21647719h2.Ql1(getActivity());
        VV().onViewCreated(view, bundle);
        C20234613zh c20234613zhVV = VV();
        boolean zLIZ = C1674100tYb.LIZ("homepage_follow");
        VerticalViewPager verticalViewPager = c20234613zhVV.mViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.setEnablePrefetchView(zLIZ);
        }
        VV().LLLLLLZ(this);
        this.C.Cl1(this, new AObserverS257S0100000_27(this, 5));
        LoadMoreFrameLayout loadMoreFrameLayout = this.l;
        if (loadMoreFrameLayout != null) {
            loadMoreFrameLayout.setLoadMoreWithEmptyStatusListener(new InterfaceC928370a9o() { // from class: X.1402
                @Override // X.InterfaceC928370a9o
                public final /* synthetic */ void Cc() {
                }

                @Override // X.InterfaceC928370a9o
                public final void onLoadMore() {
                    C19914612pB.LIZJ();
                }
            });
        }
        C20234613zh c20234613zhVV2 = VV();
        boolean zLIZ2 = ViewPagerPopulateOptAB.LIZ("homepage_follow");
        VerticalViewPager verticalViewPager2 = c20234613zhVV2.mViewPager;
        if (verticalViewPager2 != null) {
            verticalViewPager2.setEnablePrepopulate(zLIZ2);
        }
        VV().b2 = this;
        VV().setCheckLoadMoreListener(this);
        VV().setDeleteItemListener(this);
        VV().setInsertItemListener(this);
        ((ArrayList) VV().P3).add(this);
        this.r.LJJ(VV());
        ((C20222613xl) this.r).b = VV();
        ((C20222613xl) this.r).h = VV();
        if (!this.f4126J) {
            ((C20222613xl) this.r).bindModel(new FollowFeedModelV2());
            ((FollowFeedModelV2) this.r.getModel()).b = System.currentTimeMillis();
        }
        this.r.LJJJJLI(VV());
        if (SettingsManager.getInstance().getBooleanValue("follow_feed_refresh_bugfix", true)) {
            this.H = false;
        } else {
            this.H = true;
        }
        BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this.N);
        WV(true);
        FeedNetworkStateManager feedNetworkStateManager = FeedNetworkStateManager.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0i52
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.nf(false);
            }
        };
        feedNetworkStateManager.getClass();
        if (C1155400g3z.LIZ()) {
            C1155380g3x c1155380g3x = FeedNetworkStateManager.LIZJ;
            if (c1155380g3x != null) {
                c1155380g3x.d = runnable;
            } else {
                FeedNetworkStateManager.LJ = new WeakReference<>(runnable);
            }
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new AObjectS329S0100000_40(this, 0)), new Observer() { // from class: X.13wx
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowFeedList followFeedList;
                List<FollowFeed> items;
                String authorUid;
                String aid;
                C20234513zg c20234513zg = this.a;
                FollowStatus followStatus = (FollowStatus) obj;
                c20234513zg.getClass();
                if (followStatus.getFollowStatus() == 0) {
                    c20234513zg.z--;
                }
                if (c20234513zg.z >= 0 && (followStatus.getFollowStatus() == 1 || followStatus.getFollowStatus() == 2)) {
                    c20234513zg.z++;
                }
                C20217513ww c20217513ww = C20217513ww.LIZ;
                c20217513ww.getClass();
                if (FollowFeedFakeRefresh.LIZIZ()) {
                    if (followStatus.getFollowStatus() == 0) {
                        String userId = followStatus.getUserId();
                        boolean z = false;
                        if (userId != null && !StringsKt__StringsKt.isBlank(userId) && (followFeedList = C20217513ww.LIZLLL) != null && (items = followFeedList.getItems()) != null) {
                            Iterator<FollowFeed> it = items.iterator();
                            while (it.hasNext()) {
                                FollowFeed next = it.next();
                                Aweme aweme = next.getAweme();
                                if (aweme != null) {
                                    authorUid = aweme.getAuthorUid();
                                } else {
                                    authorUid = null;
                                }
                                if (Intrinsics.areEqual(authorUid, userId)) {
                                    it.remove();
                                    Aweme aweme2 = next.getAweme();
                                    if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                                        LinkedHashMap<String, String> linkedHashMap = C20217513ww.LIZJ;
                                        if (linkedHashMap.containsKey(aid)) {
                                            linkedHashMap.remove(aid);
                                            z = true;
                                        }
                                    }
                                }
                            }
                            if (z) {
                                LinkedHashMap<String, String> linkedHashMap2 = C20217513ww.LIZJ;
                                if (!linkedHashMap2.isEmpty()) {
                                    C20217513ww.LIZIZ.storeString("persist_cache", linkedHashMap2.values().toString());
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                c20217513ww.getClass();
                C20217513ww.LIZLLL(null, 0L);
            }
        });
        if (AccountProxyService.userService().isLogin()) {
            if (this.f4126J) {
                if (this.r.getModel().isLoading()) {
                    VV().showLoading();
                } else {
                    List<Aweme> awemeList = ((FollowFeedModelV2) this.r.getModel()).getAwemeList();
                    if (!Lists.isEmpty(awemeList)) {
                        VV().onRefreshResult(awemeList, ((AbstractC1023460cdB) this.r.getModel()).isHasMore());
                    } else {
                        C19353610gt.LIZIZ("homepage_follow");
                        XV(false);
                    }
                }
            } else {
                C19353610gt.LIZIZ("homepage_follow");
                XV(true);
            }
        } else {
            this.G = true;
            LeftSlideGuideManager.LIZIZ.getClass();
            AbstractC1399900mQL.LJIILIIL = true;
            VV().showLoadEmpty();
            this.o.setEnabled(false);
        }
        OV("onViewCreated");
        try {
            final InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
            if (interfaceC20123613hnLIZJ.isValid()) {
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cSm
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        }
                        interfaceC20123613hnLIZJ.LIZLLL();
                        if (!this.c.getUserVisibleHint()) {
                            interfaceC20123613hnLIZJ.LIZJ(1, "is_preload");
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee76", "obsfirdra", "java/lang/Exception", ProfileManager.VERSION);
            C19353610gt.LIZIZ("homepage_follow");
        }
        C1233880i6Z.LIZIZ("container_create_end");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        AnonymousClass1400 anonymousClass1400;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 1 && (anonymousClass1400 = this.D) != null) {
            anonymousClass1400.LIZ();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        PV("onCreateView");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C143X.LIZIZ(R.layout.__res_0x7f0d11ca)) {
            str = "nita_cache";
        } else {
            str = "nita";
        }
        View viewLIZ = C143X.LIZ(getActivity(), R.layout.__res_0x7f0d11ca);
        if (viewLIZ == null) {
            viewLIZ = C2397141Ilx.LIZIZ.LJJLIIIJL(R.layout.__res_0x7f0d11ca);
            str = "follow_service";
            if (viewLIZ == null) {
                viewLIZ = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), R.layout.__res_0x7f0d11ca);
                str = "default";
            }
        }
        OV("onCreateView");
        C1102800eh9 c1102800eh9 = this.K;
        if (c1102800eh9 != null) {
            c1102800eh9.LIZJ = true;
        }
        C1233880i6Z.LIZ("feed_container_view_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        C1233880i6Z.LIZ("feed_container_view_from", str);
        return viewLIZ;
    }

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> list, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        FollowFeedModelV2 followFeedModelV2 = (FollowFeedModelV2) this.r.getModel();
        if (followFeedModelV2 != null) {
            return followFeedModelV2.replaceItems(list, i, i2, interfaceC999670c0o);
        }
        interfaceC999670c0o.LIZ(null, "unsupported");
        return null;
    }
}
