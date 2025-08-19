package X;

import Y.ACListenerS263S0000000_40;
import Y.ACListenerS56S0100000_19;
import Y.ACListenerS64S0100000_27;
import Y.AObjectS144S0100000_4;
import Y.AObjectS166S0100000_29;
import Y.AObjectS177S0300000_27;
import Y.AObjectS297S0100000_4;
import Y.AObjectS487S0100000_4;
import Y.AObjectS508S0100000_29;
import Y.AObserverS257S0100000_27;
import Y.AObserverS270S0100000_40;
import Y.ARunnableS163S0000000_40;
import Y.ARunnableS363S0100000_27;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.os.Trace;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.DifTabsLeftSlidingAreaExpr;
import com.ss.android.ugc.aweme.experiment.NetRecoverOptAB;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import com.ss.android.ugc.aweme.feed.ui.LeftSlideGuideManager;
import com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView;
import com.ss.android.ugc.aweme.feed.util.FollowQualityMonitorReporter;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.vm.FeedFollowLeakAb;
import com.ss.android.ugc.aweme.follow.monitor.MonitorCache;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HomeLeftSlideExp;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.network.observer.NetworkState;
import com.ss.android.ugc.vcd.IVcdApi;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.13zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20234613zh extends C1231970i3U {
    public boolean C2;
    public final int C3;
    public int G2;
    public final int G3;
    public ARunnableS363S0100000_27 H2;
    public final TransmitHandler H3;
    public final AtomicBoolean P2;
    public final List<InterfaceC1981907io> P3;
    public boolean T2;
    public String V2;
    public boolean V3;
    public C0UFS b2;
    public final MutableLiveData<Boolean> b4;
    public C1318760kJT g2;
    public boolean k4;
    public C788920UqN l4;
    public final PublishSubject<Integer> m4;
    public final PublishSubject<Integer> n4;
    public long o3;
    public final PublishSubject<Integer> o4;
    public C202386140v p2;
    public C20192613sv u2;
    public final ARunnableS163S0000000_40 v2;
    public LeftSlideGuideManager x2;
    public boolean y2;

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleTopAndBottomSpace() {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C1231970i3U
    public final void LLLLJI() {
        C19914612pB.LIZJ();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        if (!super.checkIfShouldNotResumePlay() && getUserVisibleHint()) {
            return false;
        }
        return true;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroup, this.v2);
        }
        super.onDestroyView();
    }

    @Override // X.C1231970i3U
    public final void LLLLLZ() {
        super.LLLLLZ();
        if (C202377140m.LJIILIIL) {
            setFeedLoadingBackground(getStatusViewSafely(true), true);
        }
        C20220513xQ.LIZ(0).LJII();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isSkylightShowing() {
        C202386140v c202386140v = this.p2;
        if (c202386140v != null && Boolean.TRUE.equals(c202386140v.b.getValue())) {
            return true;
        }
        return false;
    }

    @Override // X.C1231970i3U
    public final boolean LLLFF() {
        if (getActivity() instanceof LifecycleOwner) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getActivity();
            c788130Up6.getClass();
            InterfaceC20236113zw interfaceC20236113zw = (InterfaceC20236113zw) C788130Up6.LJFF(InterfaceC20236113zw.class, lifecycleOwner);
            if (interfaceC20236113zw != null) {
                return interfaceC20236113zw.TG0();
            }
            return false;
        }
        return false;
    }

    public final void LLLZZ() {
        if (getFragment() instanceof C20234513zg) {
            C140Z c140z = (C140Z) getFragment();
            if (c140z.getActivity() != null) {
                List<? extends FollowFeed> items = ((AbstractC1023460cdB) c140z.r.getModel()).getItems();
                if (items == null) {
                    items = new ArrayList<>();
                }
                C20192613sv c20192613svYk1 = C20192613sv.Yk1(c140z.getActivity());
                c20192613svYk1.getClass();
                c20192613svYk1.e = items;
            }
        }
    }

    public final void LLZILL() {
        if (this.mAdapter.getCount() == 0 && getFragment() != null && getFragment().getActivity() != null) {
            C20223213xr.Yk1(getFragment().getActivity()).b.setValue(Boolean.TRUE);
            if (getFragment() instanceof C20234513zg) {
                ((C1B2O) getFragment()).nf(false);
            }
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void checkLoadMore() {
        InterfaceC1968107ga interfaceC1968107ga;
        if (!this.b4.getValue().booleanValue()) {
            CountDownTimer countDownTimer = new CountDownTimer() { // from class: X.13zm
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if (!this.LIZ.b4.getValue().booleanValue()) {
                            this.LIZ.b4.postValue(Boolean.TRUE);
                            C02IY.LIZ(5);
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                {
                    super(PageSessionHandleDelay.DEFAULT, 1000L);
                }
            };
            CallbackContextCarrier.captureAndSet(countDownTimer);
            countDownTimer.start();
        }
        if (!this.b4.getValue().booleanValue()) {
            return;
        }
        LLLIIII();
        if (this.mCurIndex >= this.mAdapter.getCount() - 3 && (interfaceC1968107ga = this.mCheckLoadMoreListener) != null) {
            interfaceC1968107ga.VE();
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleAfterDeletion() {
        boolean z;
        C20192613sv c20192613sv = this.u2;
        if (c20192613sv != null) {
            MutableLiveData<Boolean> mutableLiveData = c20192613sv.j;
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() != 0) {
                z = false;
            } else {
                z = true;
            }
            mutableLiveData.setValue(Boolean.valueOf(z));
            this.u2.g.setValue(Integer.valueOf(this.mViewPager.getCurrentItem()));
        }
        super.handleAfterDeletion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        Activity activity = getActivity();
        if (AnonymousClass1415.LIZ()) {
            return MainActivityTabServiceImpl.LJI().x5(activity);
        }
        if (activity instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            InterfaceC20236113zw interfaceC20236113zw = (InterfaceC20236113zw) C788130Up6.LJFF(InterfaceC20236113zw.class, (LifecycleOwner) activity);
            if (interfaceC20236113zw != null) {
                return interfaceC20236113zw.isUnderMainTab(activity);
            }
            return false;
        }
        return false;
    }

    public C20234613zh() {
        super("homepage_follow", 1);
        this.v2 = new ARunnableS163S0000000_40(5);
        this.y2 = true;
        this.C2 = false;
        this.G2 = 7;
        this.P2 = new AtomicBoolean(false);
        this.T2 = false;
        this.V2 = "";
        this.o3 = -1L;
        this.C3 = 3000;
        this.G3 = 10;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FollowFeedFragmentPanel_<init>_mHandlerNet");
        this.H3 = transmitHandler;
        this.P3 = new ArrayList();
        this.V3 = false;
        this.b4 = new MutableLiveData<>(Boolean.FALSE);
        this.k4 = false;
        this.m4 = PublishSubject.create();
        this.n4 = PublishSubject.create();
        this.o4 = PublishSubject.create();
    }

    public final Boolean LLLZZIL() {
        if (AnonymousClass1415.LIZ()) {
            return Boolean.FALSE;
        }
        if (this.mDialogShowingManager != null) {
            boolean z = false;
            if (this.mViewPager.getScrollState() == 0 && !this.mDialogShowingManager.isCommentPanelShowing() && !this.mDialogShowingManager.isSharePanelShowing() && !this.mDialogShowingManager.isLongPressLayerShowing()) {
                LeftSlideGuideManager.LIZIZ.getClass();
                if (!AbstractC1399900mQL.LJIILIIL && !AbstractC1399900mQL.LJIILJJIL && !AbstractC1399900mQL.LJIILL) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        Fragment fragmentPc1;
        CrashlyticsWrapper.log(BaseListFragmentPanel.TAG, "onAdapterFinish");
        this.m4.onNext(1);
        if (getFragment() instanceof C20234513zg) {
            Boolean bool = Boolean.TRUE;
            if (getContext() != null && (getContext() instanceof IMainActivity) && (((IMainActivity) getContext()).getCurFragment() instanceof InterfaceC2209291BSa)) {
                IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                if (iMFPageAbility != null) {
                    fragmentPc1 = iMFPageAbility.Pc1();
                } else {
                    fragmentPc1 = null;
                }
                if (fragmentPc1 != getFragment()) {
                    bool = Boolean.FALSE;
                }
            }
            C1E7Q c1e7q = C1E7Q.LIZIZ;
            if (c1e7q.LIZ() && bool.booleanValue()) {
                c1e7q.LJII(getFragment());
            }
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        this.u2.j.setValue(Boolean.TRUE);
        LLLZZ();
        PageLoadReporter.LJIJI("homepage_follow");
        super.showLoadEmpty();
        if (!isViewValid()) {
            return;
        }
        C19914612pB.LIZLLL();
        if (getFragment() != null && getFragment().getActivity() != null) {
            C20223213xr.Yk1(getFragment().getActivity()).al1(true, true);
        }
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() > 0) {
            if (getUserVisibleHint()) {
                stopPlayer();
            }
            this.mAdapter.setData(Collections.emptyList());
            this.mAdapter.f9770t = false;
        }
        LLLLLLZZ();
        Iterator it = ((ArrayList) this.P3).iterator();
        while (it.hasNext()) {
            ((InterfaceC1981907io) it.next()).onRefreshResult(new ArrayList());
        }
        EventBusWrapper.post(new C1681480tkV(this.param.getPageType(), null, this, this.param.getEventType()));
    }

    @Override // X.C1231970i3U
    public final void LLLLLLZZ() {
        VcdTopFlowView vcdTopFlowView;
        int dimensionPixelSize;
        Fragment fragment = getFragment();
        hideIvPlay();
        String str = null;
        if (fragment instanceof C20234513zg) {
            C20234513zg c20234513zg = (C20234513zg) fragment;
            T t2 = c20234513zg.r;
            if (t2 != 0) {
                str = ((FollowFeedModelV2) t2.getModel()).e;
            }
            vcdTopFlowView = c20234513zg.y;
        } else {
            vcdTopFlowView = null;
            str = "";
        }
        if (!TextUtils.isEmpty(str) && !getStatusViewSafely(true).isShowingError2()) {
            this.o4.onNext(1);
            DmtStatusView statusViewSafely = getStatusViewSafely(true);
            statusViewSafely.reset();
            DmtStatusView.Builder builderNewBuilder = statusViewSafely.newBuilder();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840aa);
            builder.title(R.string.__res_0x7f11b658);
            builder.LIZJ(str);
            IVcdApi iVcdApi = C808510Vgs.LIZJ;
            if (!iVcdApi.LIZIZ()) {
                builder.button(ButtonStyle.SOLID, R.string.__res_0x7f11b64d, new ACListenerS56S0100000_19(this, 54));
            }
            builderNewBuilder.LJI(builder.build());
            statusViewSafely.setBuilder(builderNewBuilder);
            if ((!C202377140m.LJIILIIL || !isSkylightShowing()) && (dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c)) > 0) {
                statusViewSafely.setUseScreenHeight(dimensionPixelSize);
            }
            if (!iVcdApi.LIZIZ()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("vcd_relation_acquire_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.panel.FollowFeedFragmentPanel", "com.ss.android.ugc.aweme.feed.panel.FollowFeedFragmentPanel", "showEmptyStatusView", "()V", "0");
            }
            getStatusViewSafely(true).showError2();
            if (vcdTopFlowView != null) {
                vcdTopFlowView.setVisibility(8);
            }
        } else if (!FollowFeedGroupManager.LIZLLL()) {
            getStatusViewSafely(true).showError3();
        } else if (!getStatusViewSafely(true).isShowingEmpty() && !getStatusViewSafely(true).isShowingError2()) {
            super.LLLLLLZZ();
        }
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(new ClassReference(InterfaceC1102640egt.class));
        if (obj instanceof InterfaceC1102640egt) {
            ((InterfaceC1102640egt) obj).LJIIJ(new C1025390cgI("follow"));
        }
        C20220513xQ.LIZ(0).LIZJ();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        Aweme aweme;
        T t2;
        T t3;
        int currentItem;
        super.onPageSelected();
        Aweme currentAweme = getCurrentAweme();
        C1023950cdy.LIZ.getClass();
        if (ABManager.getInstance().getBooleanValue(true, "enable_recommend_filter_follow", 31744, false)) {
            if (currentAweme != null) {
                if (!TextUtils.isEmpty(currentAweme.getAid())) {
                    String aid = currentAweme.getAid();
                    Intrinsics.checkNotNullParameter(aid, "aid");
                    HashSet<String> hashSet = C1023950cdy.LIZJ;
                    if (!hashSet.contains(aid)) {
                        hashSet.add(aid);
                        C1023950cdy.LIZIZ = true;
                    }
                }
                String aid2 = currentAweme.getAid();
                C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
                c2397141Ilx.LJJIIJZLJL(aid2);
                c2397141Ilx.LJJIIJZLJL(currentAweme.getStoryWrappedAwemeId());
            }
        } else if (currentAweme != null) {
            String aid22 = currentAweme.getAid();
            C2397141Ilx c2397141Ilx2 = C2397141Ilx.LIZIZ;
            c2397141Ilx2.LJJIIJZLJL(aid22);
            c2397141Ilx2.LJJIIJZLJL(currentAweme.getStoryWrappedAwemeId());
        }
        if (this.u2 != null && (currentItem = this.mViewPager.getCurrentItem()) == 0) {
            this.u2.g.setValue(Integer.valueOf(currentItem));
        }
        if (!TextUtils.isEmpty(null) && currentAweme != null) {
            TextUtils.equals(null, currentAweme.getAid());
        }
        if (C1030290coC.LIZ()) {
            String str = C20218513x6.LIZ;
            String strLIZ = C20218513x6.LIZ(RecUserTrigger.EMPTY_HISTORY_DATA);
            List<Aweme> items = this.mAdapter.getItems();
            int i = this.mCurIndex - 1;
            if (!CollectionUtils.isEmpty(items) && i >= 0 && i < items.size() && TextUtils.equals(items.get(i).getAid(), strLIZ)) {
                AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
                abstractFeedAdapter.LJJJJI(i);
                abstractFeedAdapter.notifyDataSetChanged();
                doUnSelect();
                handleAfterDeletion();
                tryPlayAfterDelete();
                invokeSelectCallback(this.mViewPager.getCurrentItem());
                Fragment fragment = getFragment();
                if ((fragment instanceof C20234513zg) && (t2 = ((C140Z) fragment).r) != 0 && !TextUtils.isEmpty(strLIZ) && (t3 = t2.mModel) != 0 && ((AbstractC1023460cdB) t3).getItems() != null) {
                    int size = ((AbstractC1023460cdB) t2.mModel).getItems().size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        Aweme aweme2 = ((BaseFlowFeed) ((AbstractC1023460cdB) t2.mModel).getItems().get(size)).getAweme();
                        if (aweme2 != null && TextUtils.equals(strLIZ, aweme2.getAid())) {
                            ((AbstractC1023460cdB) t2.mModel).getItems().remove(size);
                        }
                    }
                }
                LLZILL();
            }
        }
        if (C20218013x1.LIZ && (aweme = C20218013x1.LIZJ) != null && currentAweme != null && !TextUtils.equals(aweme.getAid(), currentAweme.getAid())) {
            C20218013x1.LIZ = false;
        }
        int currentItem2 = this.mViewPager.getCurrentItem();
        int count = this.mAdapter.getCount();
        int i2 = currentItem2 + 1;
        if (currentItem2 >= 0 && i2 < count) {
            C20221713xc.LIZ(getContext(), getItem(i2));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        super.handleMsg(message);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public final void onPlayCompletedToShowShareGuide(String str) {
        super.onPlayCompletedToShowShareGuide(str);
    }

    @Subscribe
    public void onFollowFeedLastReadViewEvent(C20212613w9 c20212613w9) {
        boolean z = c20212613w9.LIZ;
        this.k4 = z;
        LeftSlideGuideManager.LIZIZ.getClass();
        AbstractC1399900mQL.LJIILL = z;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (WeakNetUISwitchABNew.LIZ()) {
            C533500KpN.LIZIZ.observe(getFragment(), new Observer<Pair<Integer, Integer>>() { // from class: X.13vd
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Pair pair = (Pair) obj;
                    this.a.G2 = ((Integer) pair.getSecond()).intValue();
                    if (this.a.C2 && ((Integer) pair.getSecond()).intValue() > 4) {
                        if (AccountProxyService.userService().isLogin() && NetRecoverOptAB.LIZ()) {
                            C20234613zh c20234613zh = this.a;
                            if (c20234613zh.getFragment() instanceof C20234513zg) {
                                ((C1B2O) c20234613zh.getFragment()).nf(false);
                                c20234613zh.C2 = false;
                            }
                            NetRecoverOptAB.LIZIZ(true);
                            return;
                        }
                        NetRecoverOptAB.LIZIZ(false);
                    }
                }
            });
        }
    }

    @Override // X.C1231970i3U
    public final void LLLILZ(String str) {
        String str2 = BaseListFragmentPanel.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete aweme from uid ");
        sb.append(str);
        sb.append(", after block user in ");
        sb.append(getEventType());
        CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
        LLLLLJLJLL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPhotosVideoPlayFinish(C1965607gB c1965607gB) {
        AbstractC1399900mQL abstractC1399900mQL;
        super.onPhotosVideoPlayFinish(c1965607gB);
        LeftSlideGuideManager leftSlideGuideManager = this.x2;
        if (leftSlideGuideManager != null && (abstractC1399900mQL = leftSlideGuideManager.LIZ.get(0)) != null && abstractC1399900mQL.LJIIJJI && c1965607gB.LIZ.equals("homepage_follow") && LLLZZIL().booleanValue()) {
            this.x2.LIZ(true);
        }
    }

    @Override // X.C1231970i3U
    public final void LLLLIILLL(DmtStatusView statusView) {
        C1234050i6q.LIZ.getClass();
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        if (C1155400g3z.LIZ()) {
            C1234050i6q.LIZJ = new WeakReference<>(statusView);
            View statusView2 = statusView.getStatusView(2);
            if (statusView2 instanceof DmtDefaultView) {
                DmtDefaultView dmtDefaultView = (DmtDefaultView) statusView2;
                String descString = dmtDefaultView.getDescString();
                Intrinsics.checkNotNullExpressionValue(descString, "getDescString(...)");
                C1234050i6q.LJI = descString;
                String buttonString = dmtDefaultView.getButtonString();
                Intrinsics.checkNotNullExpressionValue(buttonString, "getButtonString(...)");
                C1234050i6q.LJFF = buttonString;
            }
            FeedNetworkStateManager.LIZ.getClass();
            if (!FeedNetworkStateManager.LJ()) {
                C1234050i6q.LIZ();
            } else {
                if (FeedNetworkStateManager.LIZIZ != NetworkState.NO_NETWORK) {
                    return;
                }
                C1234050i6q.LIZ();
            }
        }
    }

    @Override // X.C1231970i3U
    public final boolean LLLLLJLJLL(String str) {
        T t2;
        T t3;
        Fragment fragment = getFragment();
        if ((fragment instanceof C20234513zg) && (t2 = ((C140Z) fragment).r) != 0 && !TextUtils.isEmpty(str) && (t3 = t2.mModel) != 0 && ((AbstractC1023460cdB) t3).getItems() != null) {
            int size = ((AbstractC1023460cdB) t2.mModel).getItems().size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                Aweme aweme = ((BaseFlowFeed) ((AbstractC1023460cdB) t2.mModel).getItems().get(size)).getAweme();
                if (aweme != null && (TextUtils.equals(str, aweme.getAuthorUid()) || (aweme.cooperationInfo != null && TextUtils.equals(str, aweme.getProfileUid())))) {
                    ((AbstractC1023460cdB) t2.mModel).getItems().remove(size);
                }
            }
        }
        boolean zLLLLLJLJLL = super.LLLLLJLJLL(str);
        if (zLLLLLJLJLL) {
            LLZILL();
        }
        return zLLLLLJLJLL;
    }

    public final void LLZLI(DmtDefaultStatus dmtDefaultStatus) {
        int dimensionPixelSize;
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        DmtStatusView.Builder builderNewBuilder = statusViewSafely.newBuilder();
        if (SeekBarBufferBlockTypeExperiment.LIZ()) {
            builderNewBuilder.setErrorView(C1501805nZ.LIZ(getContext(), dmtDefaultStatus.LJIIJ));
        } else {
            builderNewBuilder.setErrorViewStatus(dmtDefaultStatus);
        }
        builderNewBuilder.setColorMode(1);
        statusViewSafely.setBuilder(builderNewBuilder);
        statusViewSafely.setForceDarkTheme(Boolean.TRUE);
        if ((C202377140m.LJIILIIL && isSkylightShowing()) || (dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c)) <= 0) {
            return;
        }
        statusViewSafely.setUseScreenHeight(dimensionPixelSize);
    }

    @Subscribe
    public void onDeleteProductCardEvent(C1503305no c1503305no) {
        String secKolId;
        if (c1503305no.LIZ == null) {
            if (this.mDeleteItemListener != null) {
                if (getFragment() instanceof AnonymousClass1405) {
                    ((AnonymousClass1405) getFragment()).XE();
                }
                onPageSelected();
                return;
            }
            return;
        }
        if (!TextUtils.equals(getEventType(), c1503305no.LIZIZ) || (secKolId = c1503305no.LIZ.getProductCard().getSecKolId()) == null) {
            return;
        }
        if (getFragment() instanceof AnonymousClass1405) {
            ((AnonymousClass1405) getFragment()).ke(secKolId);
        }
        onPageSelected();
    }

    @Override // X.C1231970i3U
    public final void onLivePreviewPlayEventListener(C928050a9I c928050a9I) {
        super.onLivePreviewPlayEventListener(c928050a9I);
        if (C2397141Ilx.LIZIZ.LJIIL()) {
            int i = c928050a9I.LIZIZ;
            if (i == 0) {
                if (!this.b4.getValue().booleanValue()) {
                    this.b4.postValue(Boolean.TRUE);
                    if (c928050a9I.LIZIZ == 0) {
                        C02IY.LIZ(2);
                    } else {
                        C02IY.LIZ(4);
                    }
                }
                this.V3 = true;
                LLZL(c928050a9I.LIZJ, true);
                return;
            }
            if (1 != i) {
                return;
            }
            LLZL(c928050a9I.LIZJ, false);
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onVideoPlayerEvent(final C871930Y2i status) {
        LeftSlideGuideManager leftSlideGuideManager;
        AbstractC1399900mQL abstractC1399900mQL;
        super.onVideoPlayerEvent(status);
        MonitorCache.LIZ.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        MonitorCache.LJ.submit(new Runnable() { // from class: X.13xZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual(status.LJ, "homepage_follow") && status.LIZJ == 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoPlay awemeId=");
                    sb.append(status.LJFF);
                    sb.append(", cache.size=");
                    MonitorCache monitorCache = MonitorCache.LIZ;
                    monitorCache.getClass();
                    sb.append(MonitorCache.LIZJ.size());
                    sb.append(", cache=");
                    monitorCache.getClass();
                    sb.append(MonitorCache.LIZJ);
                    CrashlyticsWrapper.log("FollowMonitor", StringBuilderCache.release(sb));
                    monitorCache.getClass();
                    C20219313xE c20219313xE = MonitorCache.LIZJ.get(status.LJFF);
                    if (c20219313xE != null) {
                        c20219313xE.LIZJ = true;
                    }
                }
            }
        });
        if (status.LIZJ == 2) {
            this.p2.a.postValue(status.LJFF);
        }
        if ("homepage_follow".equals(status.LJ)) {
            int i = status.LIZJ;
            if (i != 1) {
                if (i != 5) {
                    if (i == 7 && (leftSlideGuideManager = this.x2) != null && (abstractC1399900mQL = leftSlideGuideManager.LIZ.get(0)) != null && abstractC1399900mQL.LJIIJJI && LLLZZIL().booleanValue()) {
                        this.x2.LIZ(true);
                        return;
                    }
                    return;
                }
                if (!this.b4.getValue().booleanValue()) {
                    this.b4.postValue(Boolean.TRUE);
                    C02IY.LIZ(1);
                }
                this.V3 = true;
                LLZL(status.LJFF, true);
                return;
            }
            if (!this.b4.getValue().booleanValue()) {
                this.b4.postValue(Boolean.TRUE);
                C02IY.LIZ(3);
            }
            LLZL(status.LJFF, false);
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadError(Exception exc) {
        String errorMsg;
        this.C2 = true;
        C20223013xp.LIZ(getFragment().getActivity()).al1(false, true);
        ApiServerException apiServerExceptionLIZJ = C819590Vyk.LIZJ(exc);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        if (apiServerExceptionLIZJ != null && apiServerExceptionLIZJ.getErrorCode() == 3002100) {
            if (TextUtils.isEmpty(apiServerExceptionLIZJ.getErrorMsg())) {
                errorMsg = appContextManager.getApplicationContext().getString(R.string.__res_0x7f113179);
            } else {
                errorMsg = apiServerExceptionLIZJ.getErrorMsg();
            }
            if (this.P0) {
                this.mISwipeRefresh.setRefreshing(false);
                DmtToast.makeNegativeToast(getActivity(), errorMsg).show();
                FollowFeedGroupManager.LIZIZ.postValue(Boolean.TRUE);
                ViewGroup viewGroup = this.a;
                if (viewGroup != null) {
                    TimonTransmit.android_view_View_removeCallbacks(viewGroup, this.v2);
                    TimonTransmit.android_view_View_postDelayed(this.a, this.v2, 1000L);
                }
            } else {
                LLZLI(LLZ(applicationContext.getString(R.string.__res_0x7f11b48d), errorMsg, new ACListenerS263S0000000_40(0)));
                super.showLoadError(exc);
            }
        } else {
            ACListenerS64S0100000_27 aCListenerS64S0100000_27 = new ACListenerS64S0100000_27(this, 0);
            FeedNetworkStateManager.LIZ.getClass();
            LLZLI(LLZ(applicationContext.getString(R.string.__res_0x7f11b48d), applicationContext.getString(R.string.__res_0x7f11b489), FeedNetworkStateManager.LJFF(aCListenerS64S0100000_27)));
            super.showLoadError(exc);
        }
        C19914612pB.LIZLLL();
        C19353610gt.LIZIZ("homepage_follow");
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        String errorMsg;
        if (WeakNetUISwitchABNew.LIZ()) {
            QmiHandler.removeCallbacks2(this.H3, this.H2);
        }
        super.showLoadMoreError(exc);
        if (!isViewValid()) {
            return;
        }
        ApiServerException apiServerExceptionLIZJ = C819590Vyk.LIZJ(exc);
        if (apiServerExceptionLIZJ != null && apiServerExceptionLIZJ.getErrorCode() == 3002100) {
            if (TextUtils.isEmpty(apiServerExceptionLIZJ.getErrorMsg())) {
                errorMsg = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f113179);
            } else {
                errorMsg = apiServerExceptionLIZJ.getErrorMsg();
            }
            DmtToast.makeNegativeToast(getContext(), errorMsg).show();
            FollowFeedGroupManager.LIZIZ.postValue(Boolean.TRUE);
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_removeCallbacks(viewGroup, this.v2);
                TimonTransmit.android_view_View_postDelayed(this.a, this.v2, 1000L);
            }
        } else {
            DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f11853d).show();
        }
        if (getFragment() != null && getFragment().getActivity() != null) {
            C20223213xr c20223213xrLIZ = C20223013xp.LIZ(getFragment().getActivity());
            C1023920cdv.LIZLLL(C1023920cdv.LIZ(c20223213xrLIZ.d), false, false);
            c20223213xrLIZ.d = 4;
        }
    }

    public static void LLLZLZ(C20234613zh c20234613zh, Boolean bool) {
        c20234613zh.getClass();
        C1399940mQP c1399940mQP = LeftSlideGuideManager.LIZIZ;
        boolean zBooleanValue = bool.booleanValue();
        c1399940mQP.getClass();
        AbstractC1399900mQL.LJIILJJIL = zBooleanValue;
        if (bool.booleanValue()) {
            c20234613zh.l4.LIZIZ();
        } else {
            c20234613zh.l4.LIZ();
        }
    }

    public final void LLZL(String str, boolean z) {
        InterfaceC20219813xJ interfaceC20219813xJ;
        if (this.mCurrentPosition == 0) {
            HashMap map = (HashMap) FollowQualityMonitorReporter.LIZLLL;
            if (map.containsKey(0)) {
                InterfaceC20219813xJ interfaceC20219813xJ2 = (InterfaceC20219813xJ) map.get(0);
                if (interfaceC20219813xJ2 != null) {
                    interfaceC20219813xJ2.LJI(str, z);
                    return;
                }
                return;
            }
            if (!map.containsKey(1) || (interfaceC20219813xJ = (InterfaceC20219813xJ) map.get(1)) == null) {
                return;
            }
            interfaceC20219813xJ.LJI(str, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1023630cdS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onItemInserted(java.util.List r5, int r6) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r4.mAdapter
            int r0 = r0.getCount()
            r3 = 1
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r4.mAdapter
            r0.setData(r5)
        Le:
            if (r6 < 0) goto L3c
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r4.mAdapter
            int r0 = r0.getCount()
            if (r6 >= r0) goto L3c
            int r0 = r5.size()
            if (r6 >= r0) goto L3f
            java.lang.Object r0 = r5.get(r6)
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 == 0) goto L3f
            java.lang.Object r2 = r5.get(r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            int r1 = r2.getAwemeType()
            r0 = 140(0x8c, float:1.96E-43)
            if (r1 == r0) goto L3c
            java.util.Set<java.lang.String> r0 = X.C1675600tb1.LIZ
            boolean r0 = X.C1675600tb1.LIZLLL(r2)
            if (r0 == 0) goto L3f
        L3c:
            r4.P0 = r3
            return
        L3f:
            com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r4.mViewPager
            r0.setCurrentItem(r6)
            goto L3c
        L45:
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r4.mAdapter
            r0.LJJLI(r6, r3, r5)
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r4.mAdapter
            r0.notifyDataSetChanged()
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20234613zh.onItemInserted(java.util.List, int):void");
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        boolean z2;
        C19914612pB.LIZJ = System.currentTimeMillis();
        LLLZZ();
        super.onLoadMoreResult(list, z);
        MutableLiveData<Boolean> mutableLiveData = this.u2.j;
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        mutableLiveData.setValue(Boolean.valueOf(z2));
        if (!isViewValid()) {
            return;
        }
        Iterator it = ((ArrayList) this.P3).iterator();
        while (it.hasNext()) {
            ((InterfaceC1981907io) it.next()).onLoadMoreResult(list);
        }
        this.g2.bl1(Boolean.FALSE, "key_update_last_read_data");
        if (getFragment() != null && getFragment().getActivity() != null) {
            C20223213xr c20223213xrLIZ = C20223013xp.LIZ(getFragment().getActivity());
            C1023920cdv.LIZLLL(C1023920cdv.LIZ(c20223213xrLIZ.d), true, z);
            c20223213xrLIZ.d = 4;
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onRefreshResult(final List<Aweme> list, boolean z) {
        int size;
        boolean z2;
        boolean z3;
        Boolean value;
        final ViewTreeObserver viewTreeObserver;
        boolean z4 = this.y2;
        this.y2 = false;
        if (z4) {
            C1233880i6Z.LIZIZ("feed_frame_start");
            if (C1233890i6a.LIZ) {
                C2272091Dpk.LIZIZ(Choreographer.getInstance(), new ARunnableS163S0000000_40(4));
                ViewGroup viewGroup = this.a;
                if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1y
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            C1233880i6Z.LIZIZ("texture_available");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                            String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077270e1y.class.getName());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("predraw false ");
                            sb.append(strCheckClassName);
                            Trace.beginSection(StringBuilderCache.release(sb));
                            OnPreDrawLancet.cancelCount++;
                            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("predraw false ");
                            sb2.append(strCheckClassName);
                            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                OnPreDrawLancet.cancelCount = 0;
                                int i = OnPreDrawLancet.reportCount;
                                OnPreDrawLancet.reportCount = i + 1;
                                if (i % ReportExperiment.MASK_REPORT == 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("OnPreDrawLancet ");
                                    sb3.append(strCheckClassName);
                                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                }
                            }
                            Trace.endSection();
                            return false;
                        }
                    });
                }
            }
            C1233880i6Z.LIZIZ("on_refresh_result_start");
        }
        this.C2 = false;
        AutoRefreshType type = AutoRefreshType.TAB_FOLLOW;
        Intrinsics.checkNotNullParameter(type, "type");
        ((LinkedHashMap) C1006580cBx.LIZ).get(type);
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
        if (Lists.isEmpty(list)) {
            size = 0;
        } else {
            size = list.size();
        }
        interfaceC20123613hnLIZJ.LJII(size);
        if (getActivity() instanceof FragmentActivity) {
            C1299460joL c1299460joLZk1 = C1299460joL.Zk1((FragmentActivity) getActivity());
            if (c1299460joLZk1.Yk1()) {
                c1299460joLZk1.bl1("request_to_response");
            }
        }
        LLLZZ();
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        FollowFeedGroupManager.LIZLLL.setValue(Boolean.valueOf(!z2));
        super.onRefreshResult(list, z);
        MutableLiveData<Boolean> mutableLiveData = this.u2.j;
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        mutableLiveData.setValue(Boolean.valueOf(z3));
        C20223013xp.LIZ(getFragment().getActivity()).al1(true, false);
        this.g2.bl1(Boolean.TRUE, "key_update_last_read_data");
        C0UFS c0ufs = this.b2;
        if (c0ufs != null && c0ufs.Is()) {
            final int currentItem = this.mViewPager.getCurrentItem();
            final Aweme item = this.mAdapter.getItem(currentItem);
            TimonTransmit.android_view_View_post(this.mViewPager, new Runnable() { // from class: X.07in
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20234613zh c20234613zh = this.d;
                    VerticalViewPager verticalViewPager = c20234613zh.mViewPager;
                    if (verticalViewPager != null) {
                        c20234613zh.mCurIndex = 0;
                        if (currentItem == 0) {
                            c20234613zh.tryResumePlay(item);
                            this.d.mSetItem = false;
                        } else {
                            c20234613zh.mSetItem = true;
                            verticalViewPager.LJJIL(0, true);
                        }
                        Iterator it = ((ArrayList) this.d.P3).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1981907io) it.next()).onRefreshResult(list);
                        }
                    }
                }
            });
        } else {
            DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11226e).show();
            Iterator it = ((ArrayList) this.P3).iterator();
            while (it.hasNext()) {
                ((InterfaceC1981907io) it.next()).onRefreshResult(list);
            }
        }
        Activity activity = getActivity();
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            if (FamiliarTabService.INSTANCE.cornerExtensionsService().LIZ() && (value = C20223013xp.LIZ(fragmentActivity).b.getValue()) != null) {
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(fragmentActivity).Ol1("FollowFeedFragmentPanel#onRefreshResult", !value.booleanValue());
            }
        }
        if (list != null && list.size() != 0) {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(new ClassReference(InterfaceC1102640egt.class));
            boolean userVisibleHint = getUserVisibleHint();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter follow for onRefreshResult,visible:");
            sb.append(userVisibleHint);
            ALog.i("CurrentPageLiveData", StringBuilderCache.release(sb));
            if ((obj instanceof InterfaceC1102640egt) && userVisibleHint) {
                ((InterfaceC1102640egt) obj).LJIIJJI(new C1025390cgI("follow"));
            }
        }
        if (z4) {
            C1233880i6Z.LIZIZ("on_refresh_result_end");
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.g2 = C1318760kJT.Yk1(C1669240tQl.LIZ(getFragment(), getFragment()), getFragment());
        this.mViewPager.LJFF(new C20192413st(this));
        if (WeakNetUISwitchABNew.LIZ()) {
            this.mQPlayVM.z.observe(getFragment(), new AObserverS257S0100000_27(this, 3));
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new AObjectS297S0100000_4(this, 5)), new AObjectS144S0100000_4((Object) this, 45));
        this.l4 = new C788920UqN();
        Fragment fragment = getFragment();
        if (fragment != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            C788920UqN c788920UqN = this.l4;
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC788930UqO.class, c788920UqN, fragment);
        }
        if (getActivity() instanceof FragmentActivity) {
            C202386140v c202386140vLIZ = C2255108lm.LIZ((FragmentActivity) getActivity());
            this.p2 = c202386140vLIZ;
            c202386140vLIZ.b.observe(getFragment(), new AObserverS270S0100000_40(this, 7));
            this.u2 = C782140UfR.LIZ((FragmentActivity) getActivity());
            if (!((Boolean) FeedFollowLeakAb.LIZ.getValue()).booleanValue()) {
                this.u2.getClass();
            }
            getFragment();
        }
        C1399940mQP c1399940mQP = LeftSlideGuideManager.LIZIZ;
        c1399940mQP.getClass();
        AbstractC1399900mQL.LJIILIIL = true;
        if (!DifTabsLeftSlidingAreaExpr.LIZIZ("homepage_follow") && !HomeLeftSlideExp.LIZ()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oph);
            final AObjectS508S0100000_29 aObjectS508S0100000_29 = new AObjectS508S0100000_29(this, 4);
            final AObjectS487S0100000_4 aObjectS487S0100000_4 = new AObjectS487S0100000_4(this, 5);
            AbstractC1399900mQL abstractC1399900mQL = new AbstractC1399900mQL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aObjectS508S0100000_29, aObjectS487S0100000_4) { // from class: X.0mQK
                @Override // X.AbstractC1399900mQL
                public final void LJI() {
                }

                @Override // X.AbstractC1399900mQL
                public final boolean LIZIZ() {
                    if (!C1399880mQJ.LIZJ && !Intrinsics.areEqual(C1399880mQJ.LIZLLL, C1399880mQJ.LIZ) && C1399880mQJ.LIZIZ < 3) {
                        return true;
                    }
                    return false;
                }

                @Override // X.AbstractC1399900mQL
                public final List<String> LIZJ() {
                    Context context = this.LIZ.getContext();
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{context.getString(R.string.__res_0x7f113180), context.getString(R.string.__res_0x7f113181)});
                }

                @Override // X.AbstractC1399900mQL
                public final void LIZ(boolean z) {
                    if (z) {
                        String str = C1399880mQJ.LIZ;
                        int i = C1399880mQJ.LIZIZ + 1;
                        C1399880mQJ.LIZIZ = i;
                        String str2 = C1399880mQJ.LIZLLL;
                        C1399880mQJ.LIZ = str2;
                        Keva keva = C1399880mQJ.LJ;
                        keva.storeInt("show_guide_times", i);
                        keva.storeString("record_date", str2);
                        return;
                    }
                    String str3 = C1399880mQJ.LIZ;
                    if (C1399880mQJ.LIZJ) {
                        return;
                    }
                    C1399880mQJ.LJ.storeBoolean("has_used_left_slide_guide", true);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aObjectS508S0100000_29, aObjectS487S0100000_4);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView");
                    Intrinsics.checkNotNullParameter(aObjectS508S0100000_29, "getAvatarHeight");
                    Intrinsics.checkNotNullParameter(aObjectS487S0100000_4, "getBottomSpaceHeight");
                }
            };
            LeftSlideGuideManager leftSlideGuideManager = new LeftSlideGuideManager();
            this.x2 = leftSlideGuideManager;
            leftSlideGuideManager.LIZ.put(0, abstractC1399900mQL);
            C20192613sv c20192613sv = this.u2;
            Fragment owner = getFragment();
            AObjectS166S0100000_29 aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 129);
            c20192613sv.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            c20192613sv.i.observe(owner, aObjectS166S0100000_29);
        }
        C20192613sv c20192613sv2 = this.u2;
        Fragment owner2 = getFragment();
        AObjectS166S0100000_29 aObjectS166S0100000_292 = new AObjectS166S0100000_29(c1399940mQP, 130);
        c20192613sv2.getClass();
        Intrinsics.checkNotNullParameter(owner2, "owner");
        c20192613sv2.j.observe(owner2, aObjectS166S0100000_292);
        if (getActivity() instanceof FragmentActivity) {
            C0M4G.LIZ((FragmentActivity) getActivity());
        }
        VerticalViewPager vvp = this.mViewPager;
        AbstractFeedAdapter adapter = this.mAdapter;
        Intrinsics.checkNotNullParameter(vvp, "vvp");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (adapter.C) {
            vvp.LJFF(new C1690420tyv(vvp, adapter));
        }
        this.b4.observe(getFragment(), new Observer<Boolean>() { // from class: X.13pw
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (Boolean.TRUE.equals(obj)) {
                    this.a.checkLoadMore();
                }
            }
        });
    }

    @Override // X.C1231970i3U
    public final void LLLLLILLIL(AbstractFeedAdapter abstractFeedAdapter, Handler handler, int i) {
        CrashlyticsWrapper.log(BaseListFragmentPanel.TAG, "preloadVideoViewHolder() preloadVideoHolder");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AwemePaasTargetUtilsKt.call(new AObjectS177S0300000_27(handler, abstractFeedAdapter, this, 0));
        C1233880i6Z.LIZ("preload_view_holder_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final DmtDefaultStatus LLZ(String str, String str2, View.OnClickListener onClickListener) {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(getContext(), R.drawable.__res_0x7f0840bf));
        builder.LJFF(str);
        builder.LIZJ(str2);
        builder.needLimitedRefreshWhenFestival();
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, onClickListener);
        return builder.build();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void lazyLoadVHSuccess(int i, final long j, final boolean z) {
        super.lazyLoadVHSuccess(i, j, z);
        final boolean z2 = this.V3;
        if (!AnonymousClass1409.LIZ && i == 1) {
            AnonymousClass1409.LIZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report() position: ");
            sb.append(i);
            sb.append(", isFirstFrameRender: ");
            sb.append(z2);
            sb.append(", costTime: ");
            sb.append(j);
            sb.append(", isSyncLoad: ");
            sb.append(z);
            CrashlyticsWrapper.log("ViewPagerLazyLoadReporter", StringBuilderCache.release(sb));
            if (z) {
                z2 = false;
            }
            Task.call(new Callable() { // from class: X.01xt
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_lazy_load", z2 ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("cost_time", j);
                    eventMapBuilderNewBuilder.appendParam("is_sync_load", z ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("viewpager_lazy_load_success_rate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.ViewPagerLazyLoadReporter", "com.ss.android.ugc.aweme.feed.util.ViewPagerLazyLoadReporter$report$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
        }
    }
}
