package X;

import Y.AObjectS274S0000000_4;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.experiment.LaunchLoadingAnimExperiment;
import com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlideHelper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.140Z, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C140Z<T extends BaseListPresenter> extends C1B2O implements InterfaceC928370a9o, InterfaceC1964307fy, InterfaceC2396681IlD, InterfaceC933860aIf, InterfaceC1968107ga, InterfaceC1681770tky, InterfaceC202384140t, InterfaceC1700890uFo {
    public static final /* synthetic */ int u = 0;
    public LoadMoreFrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4127m;
    public View n;
    public FeedSwipeRefreshLayout o;
    public InterfaceC202449143g p;
    public DmtStatusView q;
    public T r;
    public C1018000cUN s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4128t;

    public boolean Bq(InterfaceC1021000cZD interfaceC1021000cZD) {
        return false;
    }

    @Override // X.InterfaceC928370a9o
    public /* synthetic */ void Cc() {
    }

    public abstract DmtStatusView EV(Context context);

    public C083V FR(String str) {
        return null;
    }

    public boolean FV() {
        return this instanceof FeedFamiliarFragment;
    }

    public abstract T GV();

    public BaseListFragmentPanel HV() {
        return null;
    }

    public void KV() {
    }

    public IBaseListFragmentPanel Ll() {
        return null;
    }

    public C083V N6(String str) {
        return null;
    }

    public abstract boolean NV();

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/ui/BaseFeedListFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFeedListFragment";
    }

    public boolean CV() {
        if (this.q == null) {
            return true;
        }
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        int i = C538801wd.LIZ;
    }

    public boolean BV() {
        return !this.r.isLoading();
    }

    public void MV() {
        nf(false);
        EventBusWrapper.post(new C0UFB());
    }

    @Override // X.InterfaceC2396681IlD
    public final View TL() {
        BaseListFragmentPanel baseListFragmentPanelHV = HV();
        if (baseListFragmentPanelHV != null) {
            return baseListFragmentPanelHV.getPlayButton();
        }
        return null;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        T t2 = this.r;
        if (t2 != null) {
            t2.unBindView();
        }
    }

    @Override // X.InterfaceC1968107ga
    public final boolean VE() {
        if (!BV()) {
            return false;
        }
        boolean zPush = SceneContextTracker.push(this, "sendPreLoadRequest", "fragment");
        boolean zNV = NV();
        SceneContextTracker.pop(zPush);
        return zNV;
    }

    public final boolean JV() {
        if ((getActivity() instanceof IMainActivity) && AbstractC21647719h2.Ql1(getActivity()).isCurrentPager("page_feed") && MainActivityTabServiceImpl.LJI().isUnderMainTab(getActivity())) {
            return true;
        }
        return false;
    }

    public void onShow() {
        C1275350jBS.LIZ.getClass();
        if ((C1275350jBS.LIZJ() && C1275350jBS.LIZ("intercept_on_show_set_decor_view_bg")) || getActivity() == null || getActivity().getWindow() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getActivity().getResources(), R.color.BGPrimary));
    }

    public final void OV(String str) {
        if (!FV()) {
            return;
        }
        FeedCreateStatisticsHelper.LIZLLL(this, str);
    }

    public final void PV(String str) {
        if (!FV()) {
            return;
        }
        FeedCreateStatisticsHelper.LJ(this, str);
    }

    public void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.p = interfaceC202449143g;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Override // X.C1B2O, X.InterfaceC21632519ea
    public boolean Ts(boolean z) {
        return EdgeLeftSlideHelper.LIZ(HV(), z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        PV("onCreate");
        super.onCreate(bundle);
    }

    public C083V Q7(DeleteParams deleteParams) {
        if (!"homepage_hot".equals(getEventType())) {
            CrashlyticsWrapper.log(6, "BaseFeedListFragment", "delete(DeleteParams deleteParams) only support recommend");
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1964307fy
    public final boolean PU(Aweme aweme) {
        boolean zLJJJJLL = this.r.LJJJJLL(aweme);
        if (aweme != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteItemByAweme() aid: ");
            sb.append(aweme.getAid());
            sb.append(" desc: ");
            sb.append(aweme.getDesc());
            sb.append(" deleteItem :");
            sb.append(zLJJJJLL);
            CrashlyticsWrapper.log(4, "BaseFeedListFragment", StringBuilderCache.release(sb));
        }
        return zLJJJJLL;
    }

    @Override // X.InterfaceC1964307fy
    public boolean deleteItem(String str) {
        Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str);
        boolean zLJJJJLL = this.r.LJJJJLL(awemeLJIIJJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItem() aid: ");
        sb.append(awemeLJIIJJI.getAid());
        sb.append(" desc: ");
        sb.append(awemeLJIIJJI.getDesc());
        sb.append(" deleteItem :");
        sb.append(zLJJJJLL);
        CrashlyticsWrapper.log(4, "BaseFeedListFragment", StringBuilderCache.release(sb));
        return zLJJJJLL;
    }

    public DmtStatusView IV(boolean z) {
        if (CV() && z && this.f4128t && getContext() != null) {
            DmtStatusView dmtStatusViewEV = EV(getContext());
            this.q = dmtStatusViewEV;
            dmtStatusViewEV.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse));
            final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (this instanceof InterfaceC1676750tcs) {
                Lazy lazy = LaunchLoadingAnimExperiment.LIZIZ;
                if (((Number) lazy.getValue()).longValue() > 0 && LaunchLoadingAnimExperiment.LIZJ && LaunchLoadingAnimExperiment.LIZ) {
                    LaunchLoadingAnimExperiment.LIZ = false;
                    TimonTransmit.android_view_View_postDelayed(this.l, new Runnable() { // from class: X.0cCV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C140Z c140z = this.b;
                            c140z.l.addView(c140z.q, layoutParams);
                        }
                    }, ((Number) lazy.getValue()).longValue());
                } else {
                    LaunchLoadingAnimExperiment.LIZ = false;
                    this.l.addView(this.q, layoutParams);
                }
            } else {
                this.l.addView(this.q, layoutParams);
            }
        }
        return this.q;
    }

    @Override // X.C1B2O
    public boolean nf(boolean z) {
        if (!isViewValid()) {
            return false;
        }
        if (getActivity() != null && getActivity().getWindow() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getActivity().getResources(), R.color.ConstBGInverse));
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            ToastOpt.LIZJ(R.string.network_unavailable, new AObjectS274S0000000_4(0), getActivity());
            this.s.setRefreshing(false);
            EventBusWrapper.post(new C20222813xn());
            KV();
            return false;
        }
        return !this.r.isLoading();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        Boolean bool;
        PV("onAttach");
        if (FV()) {
            FeedCreateStatisticsHelper.LIZ.getClass();
            if (!FeedCreateStatisticsHelper.LIZJ(this, "onFirstFrame")) {
                String enterFrom = FeedCreateStatisticsHelper.LIZIZ(this);
                C202365140a c202365140a = new C202365140a(enterFrom, "first_frame");
                C202366140b c202366140b = new C202366140b();
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                if (Intrinsics.areEqual("homepage_familiar", enterFrom)) {
                    bool = AbstractC20271114Di.LIZ;
                } else {
                    bool = null;
                }
                c202366140b.LJ = bool;
                if (Intrinsics.areEqual("homepage_familiar", enterFrom)) {
                    AbstractC20271114Di.LIZ = null;
                    AbstractC20271114Di.LIZIZ = true;
                }
                c202365140a.LIZJ.add(c202366140b);
                FeedCreateStatisticsHelper.LIZIZ.add(c202365140a);
            }
        }
        super.onAttach(activity);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle arguments;
        PV("onViewCreated");
        super.onViewCreated(view, bundle);
        this.f4128t = true;
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.py_);
        this.l = loadMoreFrameLayout;
        loadMoreFrameLayout.setOnLoadMoreUiListener(this);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        this.o = feedSwipeRefreshLayout;
        InterfaceC202449143g interfaceC202449143g = this.p;
        if (interfaceC202449143g != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
        if (this.o != null) {
            C0UMT.LIZ.getClass();
            if (C0UMT.LIZIZ == 2) {
                this.o.setDistanceToTriggerSync(DoubleBallSwipeRefreshLayout.T);
            }
            if (C8403039y.LIZIZ() && (arguments = getArguments()) != null && arguments.getInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", -1) >= 0) {
                this.o.setDistanceToTriggerSync(DoubleBallSwipeRefreshLayout.U);
            }
            this.o.LJI(false, (int) UIUtils.dip2Px(getActivity(), 49.0f), (int) UIUtils.dip2Px(getActivity(), 113.0f));
            this.s = new C1018000cUN(this.o);
        }
        this.o.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.140d
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.a.MV();
            }
        });
        this.r = (T) GV();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), R.layout.__res_0x7f0d0870);
    }
}
