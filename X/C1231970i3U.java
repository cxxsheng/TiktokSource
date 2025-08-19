package X;

import O.O;
import Y.ACallableS115S0200000_20;
import Y.ACallableS220S0000000_23;
import Y.ACallableS414S0100000_27;
import Y.AConsumerS106S0100000_19;
import Y.AConsumerS114S0100000_27;
import Y.AConsumerS182S0000000_19;
import Y.AConsumerS276S0200000_19;
import Y.AConsumerS279S0200000_27;
import Y.AContinuationS301S0200000_13;
import Y.AFunctionS232S0000000_19;
import Y.AObjectS120S0000000_27;
import Y.AObjectS161S0100000_23;
import Y.AObjectS195S0200000_27;
import Y.AObjectS297S0100000_4;
import Y.AObjectS318S0100000_27;
import Y.AObjectS335S0200000_27;
import Y.AObjectS495S0100000_13;
import Y.AObjectS506S0100000_27;
import Y.AObjectS733S0100000_4;
import Y.AObserverS257S0100000_27;
import Y.ARunnableS146S0200000_4;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS343S0100000_4;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS8S0210000_27;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragmentPanel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.AdFeedContextRefactorAB;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.InsertOutOfRangeException;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.NewRenderCallBackExp;
import com.ss.android.ugc.aweme.experiment.AdFpsMonitorSceneOpt;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusByteLinkOpt;
import com.ss.android.ugc.aweme.experiment.FeedEmptyErrorShowAB;
import com.ss.android.ugc.aweme.experiment.FeedRefreshViewModel;
import com.ss.android.ugc.aweme.experiment.FixStatusViewAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;
import com.ss.android.ugc.aweme.experiment.VideoSnapshotExp;
import com.ss.android.ugc.aweme.experiment.ViewHolderBootPreloadExp;
import com.ss.android.ugc.aweme.experiment.WeakNetAbility;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.DescLayerMaskServiceImpl;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAdapter;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsApi;
import com.ss.android.ugc.aweme.feed.bottomdialog.OfflineModeGuideDialog;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.data.FeedDataDeleteEmptyFix;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.experiment.AwemeShrinkExperiment;
import com.ss.android.ugc.aweme.feed.experiment.AwemeShrinkPreloadPlan;
import com.ss.android.ugc.aweme.feed.experiment.FeedPreloadAwemeCountExp;
import com.ss.android.ugc.aweme.feed.experiment.FixAutoChangeExp;
import com.ss.android.ugc.aweme.feed.experiment.GlobalPopupInterceptResumePlayExperiment;
import com.ss.android.ugc.aweme.feed.experiment.LaunchLoadingNoCreateAB;
import com.ss.android.ugc.aweme.feed.experiment.LoadMoreScrollOpt;
import com.ss.android.ugc.aweme.feed.experiment.MediumAndFilmAnchorOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.experiment.OfflineModeIncreaseCoverExp;
import com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelVideoQuaLowSortExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatisticsBackup;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.FeedPanelPlayerService;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.ab.EnterHomeTriggerDelayTimeOpt;
import com.ss.android.ugc.aweme.feed.panel.ab.TopViewSkipOpt;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.VideoMaskLayerConfigExp;
import com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeExtentsions;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService;
import com.ss.android.ugc.aweme.feed.settings.TestFeedBackSettings;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.feed.utils.RealAdFeedFpsMonitor;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.FollowSourceService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.main.manager.NetChangedTrigger;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.specact.f2.FestivalF2Impl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.store.TaskRecord;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.IFpsMonitorListener;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.simcommon.bitrate.AdBitrateSetStrategy;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0i3U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1231970i3U extends BaseListFragmentPanel implements C0XH9<Aweme>, C0Z31, InterfaceC1232210i3s, InterfaceC1972907hM, InterfaceC20222913xo, InterfaceC1232220i3t {
    public static Boolean P1 = Boolean.FALSE;
    public static String T1 = null;
    public static String V1 = "";
    public String A;
    public long B;
    public final int C;
    public boolean C1;
    public final int D;
    public final int E;
    public final TransmitHandler F;
    public OfflineModeGuideDialog G;
    public boolean H;
    public boolean H0;
    public int H1;
    public final long I;

    /* renamed from: J, reason: collision with root package name */
    public final long f3101J;
    public C1232150i3m K;
    public boolean L;
    public boolean L0;
    public boolean L1;
    public boolean M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f3102O;
    public IPreviewPerformanceManager P;
    public boolean P0;
    public final AtomicBoolean Q;
    public final C1232130i3k R;
    public final Runnable S;
    public Disposable T;
    public C21629419e5 U;
    public Disposable V;
    public int V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f3103X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1289630jYU f3104Y;
    public AbstractC21647719h2 Z;
    public ViewGroup a;
    public boolean b;
    public boolean b1;
    public C0UFQ c;
    public boolean d;
    public Boolean e;
    public int f;
    public int g;
    public final List<Pair<Aweme, Integer>> g1;
    public Disposable h;
    public Disposable i;
    public LinearLayout j;
    public int k;
    public C1232270i3y l;

    /* renamed from: m, reason: collision with root package name */
    public String f3105m;
    public String n;
    public long o;
    public long p;
    public final InterfaceC1232230i3u p1;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f3106t;
    public boolean u;
    public final InterfaceC1232230i3u u1;
    public boolean v;
    public String v1;
    public final int w;
    public ARunnableS363S0100000_27 x;
    public int x1;
    public final AtomicBoolean y;
    public boolean y1;
    public boolean z;

    public boolean LLLIIIIL() {
        return !(this instanceof MomentFeedListFragmentPanel);
    }

    public boolean LLLIIIL() {
        return !(this instanceof C1679360th5);
    }

    public boolean LLLLII() {
        return false;
    }

    public void LLLLIL() {
    }

    public void LLLLILI() {
    }

    public void LLLLJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void checkScrollLiveStatus() {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19891312lQ
    public final boolean isDetail() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public final void onProgressUpdated(String str, int i) {
    }

    @Subscribe(sticky = true)
    public void onSettingSyncDone(C1294810jgq c1294810jgq) {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public final boolean showSwipeUpGuide2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final ViewGroup getViewRoot() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isNotAllowPageSelectToDeleteAweme() {
        return this.mIsDeleteAwemeLoadMore;
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        isViewValid();
    }

    public final void LLLFFI() {
        if (this.mCommentDialogShowing) {
            LLLLLLLLLL();
        }
    }

    public void LLLIZZ() {
        C1006580cBx.LIZ(getEventType());
    }

    public final void LLLJ() {
        C1006580cBx.LIZJ(getEventType());
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onPause() {
        super.onPause();
        stopLiveStatusTimer();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkUnloginDiggToastPendingShow() {
        if (!super.checkUnloginDiggToastPendingShow()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public final void hideSharePanelGuide() {
        InterfaceC2195308c8 currentFeedUGView = getCurrentFeedUGView();
        if (currentFeedUGView != null && currentFeedUGView.getRootView() != null) {
            currentFeedUGView.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public boolean isUnderMainTab() {
        return MainActivityTabServiceImpl.LJI().isUnderMainTab(getActivity());
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroy() {
        Disposable disposable = this.T;
        if (disposable != null) {
            disposable.dispose();
            this.T = null;
        }
        super.onDestroy();
    }

    private boolean LLLJIL() {
        FragmentActivity fragmentActivityLLLIL = LLLIL();
        if (fragmentActivityLLLIL != null) {
            C2001707m0 c2001707m0LIZ = C1970907h2.LIZ(fragmentActivityLLLIL);
            if (c2001707m0LIZ.Yk1(getCurrentAwemeId()) && !c2001707m0LIZ.c) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0() {
        if (C1232370i48.LIZ) {
            C1232370i48.LIZ = false;
        }
        DmtStatusView statusViewSafely = getStatusViewSafely(false);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(8);
            statusViewSafely.reset();
        }
    }

    public boolean LLLFF() {
        return AbstractC21647719h2.Ql1((FragmentActivity) getActivity()).isCurrentPager("page_feed");
    }

    public final FragmentActivity LLLIL() {
        if (getActivity() instanceof FragmentActivity) {
            return (FragmentActivity) getActivity();
        }
        return null;
    }

    public final boolean LLLLIIIILLL() {
        String eventType = getEventType();
        if (!"homepage_hot".equals(eventType) && !"homepage_familiar".equals(eventType) && !"homepage_follow".equals(eventType)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void initPanel() {
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null) {
            abstractFeedAdapter.x = isAllowFeedRecall();
        }
        this.mRefreshLayout.setViewPager(this.mViewPager);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onStop() {
        super.onStop();
        if (getUserVisibleHint()) {
            FamiliarTabService.INSTANCE.getSocialSceneService().onPanelStop(getEventType(), getCurrentAweme());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void showSharePanelGuide() {
        InterfaceC2195308c8 currentFeedUGView = getCurrentFeedUGView();
        if (currentFeedUGView != null && currentFeedUGView.getRootView() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(currentFeedUGView.getRootView(), R.id.w6m);
            currentFeedUGView.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void startLiveStatusTimer() {
        super.startLiveStatusTimer();
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZJ("enable_close_live_status_degrade", new AObjectS506S0100000_27(this, 3));
        } else {
            C1233220i5V.LIZ("enable_close_live_status_degrade", new AObjectS506S0100000_27(this, 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void stopLiveStatusTimer() {
        super.stopLiveStatusTimer();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
            this.h = null;
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
            this.i = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryPlay() {
        if (getActivity() != null && isUnderMainTab() && isActive()) {
            super.tryPlay();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryPlayAfterDelete() {
        if (shouldNotChangePageForDelete()) {
            return;
        }
        TimonTransmit.android_view_View_post(this.mViewPager, new ARunnableS343S0100000_4(this, 6));
    }

    public final boolean LLJLLL() {
        if (!NetworkStateManager.getInstance().LIZ() && OfflineKevaUtils.LJII() && DeviceInfo.getAvailableInternalStorageSize() / 1073741824 > this.K.LIZIZ) {
            return true;
        }
        return false;
    }

    public final int LLLIILIL() {
        int i = 3;
        if (SmartFeedLoadMoreService.instance().isSmartFeedLoadMoreScene(getEventType())) {
            FeedPreloadAwemeCountExp.LIZ.getClass();
            int iIntValue = ((Number) FeedPreloadAwemeCountExp.LIZIZ.getValue()).intValue();
            if (iIntValue > 0) {
                i = iIntValue;
            }
            int loadmoreBlockTimeResult = SmartFeedLoadMoreService.instance().getLoadmoreBlockTimeResult();
            if (loadmoreBlockTimeResult != -1) {
                return loadmoreBlockTimeResult;
            }
        }
        return i;
    }

    public final boolean LLLJL() {
        InterfaceC202373140i adapter = getAdapter();
        if ((adapter != null && adapter.getCount() > 0 && C1670170tSG.LJ(adapter.getItem(0))) || CommonAdDataBaseUtils.LJJJ(C2002107m4.al1(LLLIL()))) {
            return true;
        }
        return false;
    }

    public final void LLLLLLLLLL() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        try {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIIJJI(context);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pa.ful1", "saf1clocom1di", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }

    public final void LLLLZI() {
        View view = this.a;
        if (view == null && (getFragment() == null || (view = getFragment().getView()) == null)) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0i43
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if ((this.a.isRecommendFeed() || this.a.isFamiliarFeed() || (this.a.isNearbyFeed() && this.a.LLLLII())) && this.a.LLLIL() != null && (this.a.LLLIL() instanceof IMainActivity) && PopViewManager.LJI(NetChangedTrigger.LIZ).isEmpty() && HomepageCommonService.LJII().isHomeDialogTriggerEnable(this.a.LLLIL())) {
                    if (!C19841812dR.LIZIZ.LJII()) {
                        Lazy lazy = EnterHomeTriggerDelayTimeOpt.LIZ;
                        Task.callInBackground(new Callable() { // from class: X.02eL
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                TrackerAttributionWrapper.LIZLLL("enter_home_trigger_registry_error", "com.ss.android.ugc.aweme.feed.panel.ab.EnterHomeTriggerDelayTimeOpt", "com.ss.android.ugc.aweme.feed.panel.ab.EnterHomeTriggerDelayTimeOpt$mobEnterHomeTriggerError$1", "call", "()V", "0");
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    if (C018L.LIZ) {
                        final boolean zLLLJL = this.a.LLLJL();
                        PopViewManager.LJIIIIZZ(this.a.getFragment(), new String[]{"EnterHomeSplashAdRegistry"}, new Function0() { // from class: X.0i44
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(zLLLJL);
                            }
                        });
                        this.a.LLLLZ();
                    } else {
                        if (this.a.LLLJL()) {
                            HomepageCommonService.LJII().LJJIIJ(this.a.LLLIL(), true);
                            return;
                        }
                        this.a.LLLLZ();
                        HomepageCommonService.LJII().LJJIIJ(this.a.LLLIL(), false);
                        AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(5));
                    }
                }
            }
        }, ((Number) EnterHomeTriggerDelayTimeOpt.LIZ.getValue()).intValue());
    }

    public final void LLLLZIL() {
        if (TextUtils.equals(getEventType(), "homepage_hot")) {
            if (!C2319031FjG.LJ() && !ABManager.getInstance().getBooleanValue(true, "cold_boot_net_fetch_opt", 31744, false)) {
                C19363210iR.LIZIZ.LJIIL().LJ();
            } else {
                Task.callInBackground(new ACallableS220S0000000_23(0));
            }
        }
    }

    public final void LLLZLL() {
        if (TTLiveService.getLiveService() != null) {
            C1232140i3l c1232140i3l = (C1232140i3l) TTLiveService.getLiveService().getLiveSettingValue("live_update_live_status", new C1232140i3l());
            if (c1232140i3l.LIZ) {
                long j = c1232140i3l.LIZIZ;
                this.i = Observable.interval(j, j, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19(this, 134), new AConsumerS114S0100000_27(this, 47));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final C1979107iM createProxy() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        String simpleName = InterfaceC1232080i3f.class.getSimpleName();
        c788130Up6.getClass();
        InterfaceC1232080i3f interfaceC1232080i3f = (InterfaceC1232080i3f) C788130Up6.LJI(InterfaceC1232080i3f.class, simpleName);
        if (interfaceC1232080i3f != null) {
            return new C1232310i42(this, interfaceC1232080i3f.Wy0());
        }
        return new C1232310i42(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handleAfterDeletion() {
        super.handleAfterDeletion();
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() == 0) {
            C1020950cZ8.LIZLLL(this, "after_delete");
        }
        Map<String, InterfaceC1024010ce4> map = C1020950cZ8.LIZ;
        if (Intrinsics.areEqual(getFeedParamP().getEventType(), "homepage_hot") && ((Boolean) FeedDataDeleteEmptyFix.LIZ.getValue()).booleanValue()) {
            postDelayed(new Runnable() { // from class: X.0i3c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1231970i3U c1231970i3U = this.a;
                    if (c1231970i3U.mCheckLoadMoreListener != null && c1231970i3U.mCurIndex > c1231970i3U.mAdapter.getCount() - 3) {
                        C1240930iHw.LIZIZ.debug("FullFeedFragmentPanel", "handleAfterDeletion and need loadmore");
                        this.a.mCheckLoadMoreListener.VE();
                    }
                }
            }, 200L);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isAllowDeleteRecallAweme() {
        if (C1232200i3r.LIZIZ == null) {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "recommend_feed_recall_delete_test", 31744, 0) != 1) {
                z = false;
            }
            C1232200i3r.LIZIZ = Boolean.valueOf(z);
        }
        Boolean bool = C1232200i3r.LIZIZ;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroyView() {
        this.mAdapter.unregisterDataSetObserver(this.R);
        C1234390i7O.LIZIZ = null;
        C1234400i7P.LIZIZ = null;
        C215293197g c215293197g = C215293197g.LIZIZ;
        c215293197g.LJJJI().LIZJ();
        c215293197g.LJJIL().LIZJ();
        super.onDestroyView();
        C1006580cBx.LIZLLL(getEventType());
        VideoCoverPreloader.LIZJ().LIZLLL(this.mPlaySceneID);
        C19363210iR.LIZIZ.LJIIL().onClear();
        this.v = false;
        this.u = false;
    }

    public final void LLLIIII() {
        if (SmartFeedLoadMoreService.instance().isSmartFeedLoadMoreScene(getEventType())) {
            SmartFeedLoadMoreService.instance().setLoadMoreWhenPreloadFinishedCallback(this.u1);
            if (SmartFeedLoadMoreService.instance().needCheckLoadMore(this.mCurIndex, this.mAdapter.getCount(), this.mAdapter.getItem(this.mCurIndex))) {
                SmartFeedLoadMoreService.instance().startSmartFeedLoadMoreJudge(this.mAdapter.getItem(this.mCurIndex), getEventType(), this.p1);
            }
        }
    }

    public void LLLLLLZZ() {
        String str = BaseListFragmentPanel.TAG;
        ALog.i(str, "showEmptyStatusView");
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed_show_empty_error ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
            ALog.i(str, StringBuilderCache.release(sb));
            Ensure.ensureNotReachHere(new Throwable(), "feed_show_empty_error");
        }
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.showEmpty();
            setFeedLoadingBackground(statusViewSafely, false);
        }
        C1020950cZ8.LIZLLL(this, "empty_status");
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJI(getPageType(), "failed", null, null, "feed_data_is_empty");
    }

    public void LLLLLZ() {
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            try {
                statusViewSafely.showError();
                setFeedLoadingBackground(statusViewSafely, false);
                C1234050i6q.LIZ.getClass();
                C1234050i6q.LJI(this instanceof C20234613zh);
                C1327660kXp c1327660kXp = C1327660kXp.LIZ;
                FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.mRefreshLayout;
                c1327660kXp.getClass();
                C1327660kXp.LIZ(feedSwipeRefreshLayout, false);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.ful1", "serstav", "java/lang/RuntimeException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void checkLoadMore() {
        InterfaceC1968107ga interfaceC1968107ga;
        LLLIIII();
        int count = this.mAdapter.getCount() - LLLIILIL();
        boolean z = false;
        if ("homepage_learn".equals(this.param.getEventType()) || "homepage_ecom_merge".equals(this.param.getEventType()) || "allowance_flow_page".equals(this.param.getEventType()) || "homepage_trending".equals(this.param.getEventType()) ? this.mCurIndex >= count : this.mCurIndex == count) {
            z = true;
        }
        if (((this.mAdapter.getCount() > 5 && this.mCurIndex > count && SmartFeedLoadMoreService.instance().loadMoreCheckOpt()) || z) && (interfaceC1968107ga = this.mCheckLoadMoreListener) != null) {
            interfaceC1968107ga.VE();
        }
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        Activity activity;
        SplashAdServices.LIZ().LIZJ();
        C19353610gt.LIZIZ(getEventType());
        if (!isViewValid()) {
            return;
        }
        this.mISwipeRefresh.setRefreshing(false);
        if (!this.P0) {
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() != 0) {
                String str = BaseListFragmentPanel.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showLoadEmpty showEmptyStatsView");
                sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
                ALog.i(str, StringBuilderCache.release(sb));
                Ensure.ensureNotReachHere(new Throwable(), "show_load_empty_error");
            }
            LLLLLLZZ();
        }
        LLLLZI();
        if (isRecommendFeed() && (activity = getActivity()) != null) {
            PerfServiceImpl.LIZ().getRoutePageReportHelper("main", activity).addDataFailedStage(activity, 1, "dataFailed");
        }
        this.mFeedComponentsRoot.onLoadError(null);
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        if (WeakNetAbility.LIZ()) {
            this.F.postDelayed(new ARunnableS363S0100000_27(this, 46), this.D);
        }
        this.mLoadMoreLayout.LJIIIIZZ();
        this.F.postDelayed(new ARunnableS363S0100000_27(this, 40), PageSessionHandleDelay.DEFAULT);
        if (this.K == null) {
            this.K = (C1232150i3m) OfflineModeIncreaseCoverExp.LIZIZ.getValue();
        }
        if (this.K.LIZ != 0 && !NetworkStateManager.getInstance().LIZ()) {
            this.F.postDelayed(new ARunnableS363S0100000_27(this, 41), this.K.LIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryResumePlay() {
        if (checkIfShouldNotResumePlay()) {
            return;
        }
        super.tryResumePlay();
        if (C197900ik.LIZ && (getActivity() instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) getActivity();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && currentAweme != C2002107m4.al1(fragmentActivity)) {
                String str = BaseListFragmentPanel.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fix aweme mismatch, set aweme of activity to ");
                sb.append(currentAweme.getAid());
                sb.append(", current event type is ");
                sb.append(getEventType());
                CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
                EventBusWrapper.post(new C1232430i4E(currentAweme));
                C2002107m4.cl1(fragmentActivity, currentAweme);
            }
            LLLLZLLLI(currentAweme);
            LLLZL(currentAweme);
        }
    }

    public boolean LLL() {
        AbstractFeedAdapter abstractFeedAdapter;
        FragmentActivity fragmentActivityLLLIL;
        C2001707m0 c2001707m0LIZ;
        boolean zLLLFF = LLLFF();
        if (this.L0 && isUnderMainTab() && zLLLFF) {
            this.L0 = false;
            return false;
        }
        Aweme currentAweme = getCurrentAweme();
        if (((Boolean) GlobalPopupInterceptResumePlayExperiment.LIZ.getValue()).booleanValue()) {
            if (currentAweme != null) {
                if (currentAweme.isLive() && FestivalF2Impl.LJ().LIZ(LLLIL())) {
                    return false;
                }
                if (currentAweme.isLive() && (fragmentActivityLLLIL = LLLIL()) != null) {
                    c2001707m0LIZ = C1970907h2.LIZ(fragmentActivityLLLIL);
                    if (c2001707m0LIZ.Yk1(getCurrentAwemeId()) && c2001707m0LIZ.c) {
                        return false;
                    }
                }
            }
        } else if (currentAweme != null) {
            if (currentAweme.isLive()) {
                c2001707m0LIZ = C1970907h2.LIZ(fragmentActivityLLLIL);
                if (c2001707m0LIZ.Yk1(getCurrentAwemeId())) {
                    return false;
                }
            }
        }
        Boolean bool = (Boolean) AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(this, 7));
        if (bool != null && bool.booleanValue() && C191800hl.LIZ) {
            ALog.i(BaseListFragmentPanel.TAG, "checkIfOnResumeResumePlay return false in dylite task show");
            return false;
        }
        if (!isUnderMainTab() || (abstractFeedAdapter = this.mAdapter) == null || abstractFeedAdapter.getCount() <= 0 || !zLLLFF) {
            return false;
        }
        if (this.mViewPager != null && VideoMaskLayerConfigExp.LIZ() && this.mViewPager.getFirstLayout()) {
            return false;
        }
        return true;
    }

    public final void LLLLZ() {
        FragmentActivity fragmentActivityLLLIL = LLLIL();
        Fragment fragment = getFragment();
        if (fragmentActivityLLLIL != null && fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isColdBoot", true);
            Fragment fragment2 = getFragment();
            EnterHomeTrigger enterHomeTrigger = EnterHomeTrigger.LIZ;
            enterHomeTrigger.getClass();
            PopViewManager.LJIIIIZZ(fragment2, new String[]{C0LNW.LIZ(enterHomeTrigger)}, new AObjectS495S0100000_13(bundle, 4));
            Bundle bundle2 = new Bundle();
            bundle2.putInt("from_scene", 0);
            PopViewManager.LJIIIIZZ(getFragment(), new String[]{"login_guide_from_scene"}, new AObjectS495S0100000_13(bundle2, 4));
            Fragment fragment3 = getFragment();
            C11D4 c11d4 = C11D4.LIZ;
            PopViewManager.LJIIIIZZ(fragment3, new String[]{"ShowAutoPlayPromptRegistry"}, new AObjectS506S0100000_27(this, 0));
            PopViewManager.LJIIJJI(C112J.LIZIZ(fragmentActivityLLLIL, getFragment()), enterHomeTrigger);
            HomepageCommonService.LJII().LJJJIL(LLLIL());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startEnterHomeTrigger, context=");
        sb.append(fragmentActivityLLLIL);
        sb.append(", fragment=");
        sb.append(fragment);
        Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onPageSelected() {
        Aweme item;
        super.onPageSelected();
        Aweme currentAweme = getCurrentAweme();
        this.mSelectedAweme = currentAweme;
        if (NPreCreateV2AB.LJI() && this.mViewPager != null && this.mAdapter != null) {
            Context context = getContext();
            getFrom();
            getEventType();
            NitaOptInflate.LIZLLL(this.mViewPager.getCurrentItem(), context, this.mAdapter.getItems());
        }
        if (this.c != null && currentAweme != null && currentAweme.getAuthor() != null && currentAweme.getAuthor().getFollowStatus() != 1) {
            currentAweme.getAuthor().getFollowStatus();
        }
        LLLZ(currentAweme);
        Task.callInBackground(new ACallableS414S0100000_27(currentAweme, 15));
        this.H1 = this.mCurIndex;
        FamiliarTabService.INSTANCE.getSocialSceneService().onAwemeSelected(getEventType(), currentAweme);
        int currentItem = this.mViewPager.getCurrentItem();
        int i = currentItem + 1;
        if (currentItem > 0 && i < this.mAdapter.getCount() && (item = this.mAdapter.getItem(i)) != null) {
            ILiveService liveService = TTLiveService.getLiveService();
            RoomFeedCellStruct roomFeedCellStruct = item.getRoomFeedCellStruct();
            if (liveService != null && roomFeedCellStruct != null) {
                liveService.processPicoRoom((Room) ModelXCastToKt.getFlexOriginInstance(roomFeedCellStruct.rawRoom), getContext());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onResume() {
        InterfaceC1969607gp interfaceC1969607gp;
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LIZLLL("full_feed_fragment_panel_resume_duration", false);
        }
        super.onResume();
        Task.callInBackground(new ACallableS115S0200000_20(this, new AtomicBoolean(false), 2));
        if (!getUserVisibleHint()) {
            return;
        }
        this.basePanelProxy.LJJIJL();
        if (LLL() && !checkIfShouldNotResumePlay()) {
            FamiliarTabService.INSTANCE.getSocialSceneService().onAwemeSelected(getEventType(), getCurrentAweme());
            super.tryResumePlayByOnResume(false);
        }
        startLiveStatusTimer();
        if (c1259950imc.LJ) {
            c1259950imc.LJI("full_feed_fragment_panel_resume_duration", false);
        }
        if (C1965407g9.LIZ(getEventType()) && this.mPageResumed && "page_feed".equals(getScrollSwitchStateManager(LLLIL()).getCurrentPagerName()) && !TiktokSkinHelper.isNightMode()) {
            StatusBarUtil.LJ(getActivity(), false);
        }
        if (!MediumAndFilmAnchorOptimizeExperiment.LIZ() && DialogShowingManager.getInstance(getActivity()).getMovieAnchorDialogShowing() && (interfaceC1969607gp = this.mPlayerController) != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIIZI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0158  */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean checkIfShouldNotResumePlay() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1231970i3U.checkIfShouldNotResumePlay():boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handlePageResume() {
        String str;
        String aid;
        super.handlePageResume();
        if (!getUserVisibleHint()) {
            return;
        }
        IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
        if (curFeedViewHolder != null) {
            curFeedViewHolder.getAwemeType();
            curFeedViewHolder.handlePageResume();
        } else {
            DmtStatusView statusViewSafely = getStatusViewSafely(!((Boolean) LaunchLoadingNoCreateAB.LIZ.getValue()).booleanValue());
            if (statusViewSafely != null) {
                if (statusViewSafely.isShowingEmpty()) {
                    str = "feed_data_is_empty";
                } else if (statusViewSafely.isShowingError()) {
                    str = "feed_data_net_error";
                }
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJI(getPageType(), "failed", null, null, str);
            }
        }
        if (this.mAdapter != null && this.mViewPager != null) {
            this.basePanelProxy.LJJIJL();
            Aweme item = this.mAdapter.getItem(this.mViewPager.getCurrentItem());
            if ((getActivity() instanceof FragmentActivity) && isInMainPage()) {
                EventBusWrapper.post(new C1232430i4E(item));
                C2002107m4.cl1((FragmentActivity) getActivity(), item);
            }
            IFeedViewHolder curViewHolder = getCurViewHolder();
            if (isUseSurfaceView() && curViewHolder != null) {
                curViewHolder.onHolderResume(1);
            }
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play video, index: ");
            sb.append(getCurIndex());
            String strRelease = StringBuilderCache.release(sb);
            String aid2 = "";
            if (item == null) {
                aid = "";
            } else {
                aid = item.getAid();
            }
            DPlayerLogger.LJIIIZ("FullFeedFragmentPanel", "handlePageResume", strRelease, aid, getEventType(), null);
            String strTryPlay = tryPlay(item);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryPlay result: ");
            sb2.append(strTryPlay);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (item != null) {
                aid2 = item.getAid();
            }
            DPlayerLogger.LJIIIZ("FullFeedFragmentPanel", "handlePageResume", strRelease2, aid2, getEventType(), null);
            LLLLZLLLI(item);
            LLLZL(item);
            LLLZ(item);
            Task.callInBackground(new ACallableS414S0100000_27(item, 15));
        }
        String eventType = getEventType();
        boolean z = this.isInHomePage;
        if (C19944712u2.LIZ) {
            MLCommonService.instance().onHomePageResume(eventType, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showLoading() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1231970i3U.showLoading():void");
    }

    public final void LLLF() {
        final User author;
        Aweme item;
        long j;
        long j2;
        List<String> listLJII;
        if ((CheckLiveStatusByteLinkOpt.LIZ().LIZ() && (listLJII = CheckLiveStatusByteLinkOpt.LIZ().LJII()) != null && listLJII.contains(getEventType())) || this.mCurIndex > this.mAdapter.getCount() - 1) {
            return;
        }
        final int i = this.mCurIndex + 1;
        final Aweme item2 = this.mAdapter.getItem(i);
        if (item2 != null && (author = item2.getAuthor()) != null && !TextUtils.isEmpty(author.getUid())) {
            Long lValueOf = -1L;
            long jValueOf = -1L;
            try {
                lValueOf = Long.valueOf(Long.parseLong(author.getUid()));
                if (item2.isLive()) {
                    j2 = 0;
                } else {
                    j2 = Long.parseLong(item2.getAid());
                }
                jValueOf = Long.valueOf(j2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.ful1", "chlivsta", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (lValueOf.longValue() == -1) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            HashSet hashSet = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(jValueOf);
            final LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
            IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
            for (int iMax = Math.max(this.mCurIndex - 5, 0); iMax <= i + 5; iMax++) {
                if (iMax != this.mCurIndex) {
                    if (iMax >= this.mAdapter.getCount() - 1 || (item = this.mAdapter.getItem(iMax)) == null || item.getAuthor() == null) {
                        break;
                    }
                    try {
                        if (item.getAuthor().getUid() != null) {
                            arrayList.add(Long.valueOf(Long.parseLong(item.getAuthor().getUid())));
                            arrayList2.add(Integer.valueOf(liveStateManagerV2LLLIILIL.LJ(item, getEventType())));
                            arrayList3.add(Integer.valueOf(iAdSupportServiceLJIJ.LJIIIIZZ(item)));
                            arrayList4.add(Integer.valueOf(iAdSupportServiceLJIJ.LJIIL(item)));
                            hashSet.add(item.getRequestId());
                            if (item.isLive()) {
                                j = 0;
                            } else {
                                j = Long.parseLong(item.getAid());
                            }
                            arrayList5.add(Long.valueOf(j));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pa.ful1", "chlivsta", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    long liveUidFromDesc = GifImageSpanUtilsKt.getLiveUidFromDesc(item);
                    if (liveUidFromDesc > 0) {
                        arrayList.add(Long.valueOf(liveUidFromDesc));
                        arrayList2.add(Integer.valueOf(liveStateManagerV2LLLIILIL.LJ(item, getEventType())));
                        arrayList3.add(Integer.valueOf(iAdSupportServiceLJIJ.LJIIIIZZ(item)));
                        arrayList4.add(Integer.valueOf(iAdSupportServiceLJIJ.LJIIL(item)));
                    }
                }
            }
            hashSet.add(item2.getRequestId());
            LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
            final long jLongValue = lValueOf.longValue();
            builder.LIZLLL(Collections.singletonList(lValueOf));
            builder.LIZJ(Collections.singletonList(Integer.valueOf(liveStateManagerV2LLLIILIL.LJ(item2, getEventType()))));
            builder.LIZ(Collections.singletonList(Integer.valueOf(iAdSupportServiceLJIJ.LJIIIIZZ(item2))));
            builder.LIZIZ(Collections.singletonList(Integer.valueOf(iAdSupportServiceLJIJ.LJIIL(item2))));
            builder.LIZIZ = arrayList;
            builder.LIZLLL = arrayList2;
            builder.LJFF = arrayList3;
            builder.LJII = arrayList4;
            builder.LJIIIIZZ = new ArrayList(hashSet);
            builder.LJIIJ = "polling";
            builder.LJIIJJI = arrayList5;
            builder.LJIIIZ = new Function1() { // from class: X.0UmN
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    C1231970i3U c1231970i3U = this.a;
                    InterfaceC787010UnI interfaceC787010UnI = liveStateManagerV2LLLIILIL;
                    Aweme aweme = item2;
                    long j3 = jLongValue;
                    int i2 = i;
                    User user = author;
                    Aweme currentAweme = c1231970i3U.getCurrentAweme();
                    Map map = (Map) ((Map) obj).get(Integer.valueOf(interfaceC787010UnI.LJ(aweme, c1231970i3U.getEventType())));
                    if (map == null) {
                        return Unit.INSTANCE;
                    }
                    UserLiveStatus userLiveStatus = (UserLiveStatus) map.get(Long.valueOf(j3));
                    if (currentAweme != null && currentAweme.equals(aweme)) {
                        return Unit.INSTANCE;
                    }
                    if (c1231970i3U.getCurIndex() >= i2) {
                        return Unit.INSTANCE;
                    }
                    if (userLiveStatus == null) {
                        userLiveStatus = new UserLiveStatus();
                        userLiveStatus.setRoomId(0L);
                        userLiveStatus.setLiveStatus(0);
                    }
                    if (!aweme.isLive()) {
                        long j4 = user.roomId;
                        user.roomId = userLiveStatus.LIZJ();
                        long j5 = user.liveStatus;
                        user.liveStatus = userLiveStatus.getLiveStatus();
                        long liveStatus = userLiveStatus.getLiveStatus();
                        long jLIZJ = userLiveStatus.LIZJ();
                        if ((j5 != liveStatus || j4 != jLIZJ) && liveStatus != 0) {
                            LiveStateManagerV2 liveStateManagerV2LLLIILIL2 = LiveOuterService.LLLLLLIL().LLLIILIL();
                            String strValueOf = String.valueOf(userLiveStatus.LIZJ());
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(strValueOf, userLiveStatus.LIZ());
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.pa.ful1", "refrobfeti", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                            liveStateManagerV2LLLIILIL2.LJI().getMultipleRoomByScene(strValueOf, "feed_new_struct", String.valueOf(userLiveStatus.getLiveStatus()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel$15
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 0;
                                }
                            }).second).map(new AFunctionS232S0000000_19(5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS276S0200000_19(userLiveStatus, user, 1), new AConsumerS182S0000000_19(5));
                        }
                        if (userLiveStatus.getLiveStatus() == 0 && !CollectionUtils.isEmpty(aweme.getInteractStickerStructs())) {
                            Iterator<InteractStickerStruct> it = aweme.getInteractStickerStructs().iterator();
                            while (it.hasNext()) {
                                LiveNoticeStruct liveNoticeStruct = it.next().getLiveNoticeStruct();
                                if (liveNoticeStruct != null && liveNoticeStruct.getStatus() == 2) {
                                    liveNoticeStruct.setStatus(3);
                                }
                            }
                        }
                    }
                    if (aweme.isLive() && (0 == userLiveStatus.LIZJ() || (aweme.getLiveRoom() != null && userLiveStatus.LIZJ() != aweme.getLiveRoom().getId()))) {
                        EventBusWrapper.post(new DeleteAwemeEvent(aweme, c1231970i3U.getEventType(), "BaseListFragmentPanel.checkLiveStatus"));
                    }
                    return Unit.INSTANCE;
                }
            };
            liveStateManagerV2LLLIILIL.LIZLLL(new LiveStateRequest(builder));
        }
    }

    @Override // X.InterfaceC20222913xo
    public final void LJJII(int i) {
        this.k = i;
    }

    @Override // X.InterfaceC1232220i3t
    public final void LJLJJLL(C1232270i3y c1232270i3y) {
        this.l = c1232270i3y;
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
        this.b = z;
    }

    @Subscribe
    public void onDeleteAwemeEvent(DeleteAwemeEvent deleteAwemeEvent) {
        LLLLJ(deleteAwemeEvent);
    }

    public final void LLLLLLZ(InterfaceC928370a9o interfaceC928370a9o) {
        LoadMoreFrameLayout loadMoreFrameLayout = this.mLoadMoreLayout;
        if (loadMoreFrameLayout != null) {
            loadMoreFrameLayout.setLoadMoreListener(interfaceC928370a9o);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onPageSelectVisible(Aweme aweme) {
        LLLLZLLLI(aweme);
        LLLZL(aweme);
    }

    @Subscribe
    public void onRefreshEvent(C0UFB c0ufb) {
        this.V0 = c0ufb.LIZ;
    }

    @Subscribe
    public void onFollowBubbleShowEvent(C0UEQ c0ueq) {
        this.f3103X = 0;
        this.W = this.mViewPager.getCurrentItem();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPushPauseVideoEvent(C0UFT c0uft) {
        CrashlyticsWrapper.log(4, BaseListFragmentPanel.TAG, "rev onPushPauseVideoEvent");
        pauseCurrentPlayerWithListener();
    }

    public static void LLLLLJIL(IFeedViewHolder iFeedViewHolder) {
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        if (iFeedViewHolder != null && (iFeedViewHolder instanceof VideoViewHolder) && (baseFeedPlayerViewLJIILIIL = ((BaseFeedVideoViewHolder) iFeedViewHolder).LJIILIIL()) != null && (videoSurfaceHolderLJ = baseFeedPlayerViewLJIILIIL.LJ()) != null) {
            videoSurfaceHolderLJ.release();
        }
    }

    public static void LLLLLLJ(int i) {
        C20175513qA.LIZ().LIZJ(C13Q2.LIZ().LIZIZ, TTNetInit.getEffectiveConnectionType(), i, C13Q2.LIZ().LIZ);
    }

    public static void LLLZ(Aweme aweme) {
        String aid;
        String requestId = "";
        if (aweme == null) {
            aid = "";
        } else {
            aid = aweme.getAid();
        }
        C1289670jYY.LJ(aid);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        }
        if (!TextUtils.isEmpty(requestId)) {
            C1289670jYY.LIZLLL = requestId;
        }
    }

    public final void LLJZIJLIL(Aweme aweme) {
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZJ("enable_publish_icon_degrade", new AObjectS335S0200000_27(this, aweme, 1));
        } else {
            C1233220i5V.LIZ("enable_publish_icon_degrade", new AObjectS335S0200000_27(this, aweme, 2));
        }
    }

    public final void LLLZL(Aweme aweme) {
        if (this.Z != null && aweme != null) {
            if (aweme.getAwemeType() == 147 || aweme.isAwemeFromXiGua()) {
                this.Z.Ol1("FullFeedFragmentPanel#tryUnableScrollToProfile for aweme", false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public DmtStatusView getStatusViewSafely(boolean z) {
        DmtStatusView statusViewSafely = super.getStatusViewSafely(z);
        if (C1155400g3z.LIZ() && z && !this.H0 && statusViewSafely != null) {
            this.H0 = true;
            LLLLIILLL(statusViewSafely);
        }
        return statusViewSafely;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        if (CheckLiveStatusByteLinkOpt.LIZ().LJ()) {
            LiveOuterService.LLLLLLIL().LLILZIL().LJFF(getEventType());
        }
    }

    @Subscribe
    public void onInterceptedResumePlayOnResume(C545880LMh c545880LMh) {
        if (getActivity() != null && getActivity().hashCode() == c545880LMh.LIZIZ) {
            this.L0 = !c545880LMh.LIZ;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1023630cdS
    public void onItemDeleted(int i) throws JSONException {
        super.onItemDeleted(i);
        if (!ABManager.getInstance().getBooleanValue(true, "feed_delete_item_play_optimize", 31744, true) && i == getCurrentIndex()) {
            tryPlay();
        }
    }

    @Subscribe
    public void onMaskLayerCancelFollowEvent(C2032507qy c2032507qy) {
        Aweme aweme;
        if (!TextUtils.equals(c2032507qy.LIZJ, getEventType()) || (aweme = c2032507qy.LIZ) == null) {
            return;
        }
        onCancelFollow(aweme, c2032507qy.LIZIZ, c2032507qy.LIZLLL, c2032507qy.LJ, c2032507qy);
    }

    @Subscribe
    public void onUnsubscribeProductEvent(C941180aUT c941180aUT) {
        Aweme aweme;
        if (!TextUtils.equals(c941180aUT.LIZIZ, getEventType()) || (aweme = c941180aUT.LIZ) == null) {
            return;
        }
        showUnsubscribeDialog(aweme, getEventType());
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FamiliarTabService.INSTANCE.getSocialSceneService().onPanelVisibleChange(getEventType(), getCurrentAweme(), z);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryResumePlay(Aweme aweme) {
        if (checkIfShouldNotResumePlay()) {
            return;
        }
        FamiliarTabService.INSTANCE.getSocialSceneService().onAwemeSelected(getEventType(), getCurrentAweme());
        super.tryResumePlay(aweme);
    }

    public static boolean LLLL(Aweme aweme) {
        if (P1.booleanValue()) {
            return false;
        }
        String str = T1;
        if (str != null && !str.equals(aweme.getAid())) {
            if (!T1.equals(aweme.getAid())) {
                P1 = Boolean.TRUE;
            }
            return false;
        }
        T1 = aweme.getAid();
        return true;
    }

    public final boolean LLLLIIL(String str) {
        ActivityResultCaller parentFragment;
        if (getFragment() != null) {
            parentFragment = getFragment().getParentFragment();
        } else {
            parentFragment = null;
        }
        if ("FAMILIAR".equals(str) && (parentFragment instanceof C1BXO)) {
            return TextUtils.equals(((C1BXO) parentFragment).Gv(), "friend_moment");
        }
        if (!"HOME".equals(str) && !"FAMILIAR".equals(str)) {
            return false;
        }
        return true;
    }

    public boolean LLLLLJLJLL(String str) {
        if (!CollectionUtils.isEmpty(this.mAdapter.getItems()) && !TextUtils.isEmpty(str)) {
            boolean zLJJLIL = this.mAdapter.LJJLIL(str);
            if (zLJJLIL) {
                doUnSelect();
                handleAfterDeletion();
                invokeSelectCallback(this.mViewPager.getCurrentItem());
            }
            return zLJJLIL;
        }
        return false;
    }

    public final void LLLZI(List<Aweme> list) {
        DmtStatusView statusViewSafely;
        Lazy lazy = FixStatusViewAB.LIZ;
        if (((Boolean) FixStatusViewAB.LIZ.getValue()).booleanValue() && !Lists.isEmpty(list) && (statusViewSafely = getStatusViewSafely(true)) != null && statusViewSafely.getVisibility() != 8) {
            if (!this.P0) {
                this.P0 = true;
                LLLII(statusViewSafely);
            } else {
                statusViewSafely.setVisibility(8);
                statusViewSafely.reset();
            }
        }
    }

    public final void LLLZIIL(boolean z) {
        FragmentActivity fragmentActivityLLLIL = LLLIL();
        if (fragmentActivityLLLIL != null) {
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivityLLLIL).gl1() instanceof InterfaceC1339640kr9) {
                C788130Up6.LIZ.getClass();
                InterfaceC1232240i3v interfaceC1232240i3v = (InterfaceC1232240i3v) C788130Up6.LJI(InterfaceC1232240i3v.class, "PublishStickerViewAbility");
                if (interfaceC1232240i3v != null) {
                    interfaceC1232240i3v.lu0(z);
                }
            }
        }
    }

    public final void LLLZIL(Aweme aweme) {
        FragmentActivity fragmentActivityLLLIL = LLLIL();
        if (fragmentActivityLLLIL != null) {
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivityLLLIL).gl1() instanceof InterfaceC1339640kr9) {
                C788130Up6.LIZ.getClass();
                InterfaceC1232240i3v interfaceC1232240i3v = (InterfaceC1232240i3v) C788130Up6.LJI(InterfaceC1232240i3v.class, "PublishStickerViewAbility");
                if (interfaceC1232240i3v != null) {
                    interfaceC1232240i3v.QI(aweme);
                }
            }
        }
    }

    @Subscribe
    public void onBackupUpdateEvent(C411050FxM c411050FxM) {
        Map<String, AwemeStatisticsBackup> map = c411050FxM.LIZ;
        if (isRecommendFeed() && map != null && map.size() != 0) {
            AConsumerS279S0200000_27 aConsumerS279S0200000_27 = new AConsumerS279S0200000_27(map, c411050FxM, 1);
            VerticalViewPager verticalViewPager = this.mViewPager;
            if (verticalViewPager != null) {
                int childCount = verticalViewPager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    IFeedViewHolder curViewHolderByPosition = getCurViewHolderByPosition(i);
                    if (curViewHolderByPosition != null) {
                        try {
                            aConsumerS279S0200000_27.accept(curViewHolderByPosition);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.ful1", "ovholfoea", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onBlockUserEvent(C1050920dLT c1050920dLT) {
        super.onBlockUserEvent(c1050920dLT);
        if (TextUtils.equals(C16EO.LIZJ(getCurrentAweme()), c1050920dLT.LIZ) && C087000Ef.LIZ && c1050920dLT.LIZJ == 1) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && RelationService.INSTANCE.isRecUserBigCard(currentAweme)) {
                return;
            }
            LLLILZ(c1050920dLT.LIZ);
        }
    }

    @Subscribe
    public void onCommentDialogEvent(C1043940dAD c1043940dAD) {
        VideoItemParams videoItemParams;
        InterfaceC1666790tMo interfaceC1666790tMo;
        boolean z = true;
        if (c1043940dAD.LIZ != 1) {
            z = false;
        }
        this.C1 = z;
        setCommentDialogShowing(z);
        if (!isRecommendFeed()) {
            return;
        }
        handleCommentDialogShow(this.C1);
        if (!this.C1 && this.y1) {
            IFeedViewHolder curViewHolder = getCurViewHolder();
            if (curViewHolder != null && (videoItemParams = curViewHolder.getVideoItemParams()) != null && (interfaceC1666790tMo = videoItemParams.commonVideoDelegate) != null) {
                interfaceC1666790tMo.LJI();
            }
            showShareGuide(0);
            this.y1 = false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onExitGuestModeEvent(C18QP c18qp) {
        VerticalViewPager verticalViewPager = this.mViewPager;
        if (verticalViewPager == null) {
            return;
        }
        for (int childCount = verticalViewPager.getChildCount() - 1; childCount >= 0; childCount--) {
            IFeedViewHolder curViewHolderByPosition = getCurViewHolderByPosition(childCount);
            if (curViewHolderByPosition != null) {
                curViewHolderByPosition.onExitGuestMode();
            }
        }
        LLLLZLLLI(getCurrentAweme());
    }

    @Subscribe
    public void onFakeLikeEvent(C0UES c0ues) {
        if (this.mDiggLayout != null && c0ues != null && TextUtils.equals(getEventType(), null)) {
            this.mDiggLayout.LIZIZ(UIUtils.getScreenWidth(getContext()) / 2, UIUtils.getScreenHeight(getContext()) / 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onNetStateChangeEvent(C459680Htb c459680Htb) {
        int i;
        super.onNetStateChangeEvent(c459680Htb);
        if (this.L && !NetworkStateManager.getInstance().LIZ()) {
            C1232150i3m c1232150i3m = (C1232150i3m) OfflineModeIncreaseCoverExp.LIZIZ.getValue();
            this.K = c1232150i3m;
            if (c1232150i3m.LIZ == 0) {
                return;
            }
            if (OfflineKevaUtils.LJIIIIZZ() > 0) {
                i = 2;
            } else if (LLJLLL()) {
                i = 1;
            } else {
                i = 0;
            }
            LLLLLZIL(i, 1);
        }
    }

    @Subscribe
    public void onResumeVideoPlay(C1080450e76 c1080450e76) {
        IDescLayerMaskService iDescLayerMaskServiceLIZLLL;
        FragmentActivity fragmentActivityLLLIL = LLLIL();
        if (fragmentActivityLLLIL != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDescLayerMaskService.class, false);
            if (serviceFromMap != null) {
                iDescLayerMaskServiceLIZLLL = (IDescLayerMaskService) serviceFromMap;
            } else {
                iDescLayerMaskServiceLIZLLL = DescLayerMaskServiceImpl.LIZLLL();
            }
            if (iDescLayerMaskServiceLIZLLL != null && iDescLayerMaskServiceLIZLLL.LIZIZ(fragmentActivityLLLIL) && !iDescLayerMaskServiceLIZLLL.LIZ(fragmentActivityLLLIL)) {
                return;
            }
        }
        resumePlay(getCurrentAweme());
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onTopViewStateChange(C21337418Vl c21337418Vl) {
        C18VI c18vi;
        super.onTopViewStateChange(c21337418Vl);
        if (c21337418Vl != null && !c21337418Vl.LIZ && (c18vi = c21337418Vl.LIZJ) != null && c18vi.LIZ && !this.P0 && !this.b) {
            Lazy lazy = TopViewSkipOpt.LIZ;
            if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
                showLoading();
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.mISwipeRefresh.setRefreshing(false);
        if (this.mAdapter.getCount() == 0) {
            DmtStatusView statusViewSafely = getStatusViewSafely(true);
            if (statusViewSafely != null) {
                statusViewSafely.setVisibility(0);
                statusViewSafely.showError();
                setFeedLoadingBackground(statusViewSafely, false);
                return;
            }
            return;
        }
        DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f11540b).show();
    }

    public void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        if (WeakNetUISwitchABNew.LIZ()) {
            QmiHandler.removeCallbacks2(this.F, this.x);
        }
        this.mLoadMoreLayout.LJIIL();
        this.mFeedComponentsRoot.showLoadMoreError(exc);
        if (this.p != -1) {
            LLLLLL(2, exc.getMessage(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final String tryPlay(Aweme aweme) {
        if (isUnderMainTab() && isActive()) {
            return super.tryPlay(aweme);
        }
        return "23";
    }

    public final void LLLII(DmtStatusView dmtStatusView) {
        if (C1232370i48.LIZ && !NoDidFeedServerOptAB.LIZ() && ABManager.getInstance().getBooleanValue(true, "fix_feed_black_background_enable", 31744, true)) {
            QmiHandler.removeCallbacks2(this.f3106t, this.S);
            this.f3106t.postDelayed(this.S, ABManager.getInstance().getIntValue(true, "fix_feed_black_delay_time", 31744, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        } else if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
            dmtStatusView.reset();
        }
        LLLLILI();
    }

    public void LLLILZ(String str) {
        String aid;
        IFeedViewHolder curViewHolder = getCurViewHolder();
        if (curViewHolder != null && curViewHolder.getWrappedOriginalAweme() != null) {
            aid = curViewHolder.getWrappedOriginalAweme().getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            String str2 = BaseListFragmentPanel.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete aweme ");
            sb.append(aid);
            sb.append(", after block user in ");
            sb.append(getEventType());
            CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
            onItemDeleteSuccess(aid, null);
        }
    }

    public final void LLLILZLLLI(C1232390i4A c1232390i4A) {
        int iIntValue;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && !"homepage_familiar".equals(getEventType()) && (currentAweme.getAwemeType() == 4000 || currentAweme.getAwemeType() == 4020)) {
            RelationService relationService = RelationService.INSTANCE;
            Integer num = relationService.feedService().LJIJJ().get(currentAweme.getAid());
            InterfaceC19423310s8 interfaceC19423310s8FeedService = relationService.feedService();
            String eventType = getEventType();
            String str = c1232390i4A.LIZIZ;
            if (num == null) {
                iIntValue = -1;
            } else {
                iIntValue = num.intValue();
            }
            interfaceC19423310s8FeedService.LJI(new C19423410s9(currentAweme, eventType, "delete", str, iIntValue, new C1233120i5L(C14BS.LIZIZ.getMobService().LIZLLL(getFragment()), this.param)));
        }
        User user = c1232390i4A.LIZ;
        if (user != null) {
            LLLLLJLJLL(user.getUid());
        }
    }

    public void LLLLIILLL(DmtStatusView statusView) {
        C1234050i6q.LIZ.getClass();
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        if (C1155400g3z.LIZ()) {
            C1234050i6q.LIZIZ = new WeakReference<>(statusView);
            if (statusView instanceof C566090M2a) {
                View viewLIZ = ((C566090M2a) statusView).LIZ(2);
                if (viewLIZ instanceof DmtDefaultView) {
                    DmtDefaultView dmtDefaultView = (DmtDefaultView) viewLIZ;
                    String descString = dmtDefaultView.getDescString();
                    Intrinsics.checkNotNullExpressionValue(descString, "getDescString(...)");
                    C1234050i6q.LJ = descString;
                    String buttonString = dmtDefaultView.getButtonString();
                    Intrinsics.checkNotNullExpressionValue(buttonString, "getButtonString(...)");
                    C1234050i6q.LIZLLL = buttonString;
                }
            }
            FeedNetworkStateManager.LIZ.getClass();
            if (!FeedNetworkStateManager.LJ()) {
                C1234050i6q.LIZ();
            }
        }
    }

    public final void LLLLLIL(boolean z) {
        if (isRecommendFeed()) {
            Activity activity = getActivity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity instanceof FragmentActivity) {
                FragmentActivity activity2 = (FragmentActivity) activity;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                FeedRefreshViewModel feedRefreshViewModel = (FeedRefreshViewModel) ViewModelProviders.of(activity2).get(FeedRefreshViewModel.class);
                if (feedRefreshViewModel != null) {
                    ((LiveData) feedRefreshViewModel.c.getValue()).postValue(Boolean.valueOf(z));
                    ((LiveData) feedRefreshViewModel.d.getValue()).postValue(Boolean.valueOf(z));
                }
            }
        }
        FeedRefreshViewModel feedRefreshViewModel2 = (FeedRefreshViewModel) ViewModelProviders.of(getFragment()).get(FeedRefreshViewModel.class);
        ((LiveData) feedRefreshViewModel2.c.getValue()).postValue(Boolean.valueOf(z));
        ((LiveData) feedRefreshViewModel2.d.getValue()).postValue(Boolean.valueOf(z));
    }

    public final void LLLLZLLLI(Aweme aweme) {
        if (this.Z != null) {
            boolean z = true;
            if (aweme != null && !isAd(aweme) && !aweme.isLive() && isRecommendFeed()) {
                AbstractC21647719h2 abstractC21647719h2 = this.Z;
                if (ComplianceServiceProvider.businessService().isGuestMode() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || aweme == null || aweme.isAwemeFromXiGua()) {
                    z = false;
                }
                abstractC21647719h2.Ol1("FullFeedFragmentPanel#tryFixUnableScrollToProfile", z);
                this.Z.i.setValue(Boolean.FALSE);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void deleteIMGreetCardAndScrollNextFeed(C406300Fph c406300Fph) {
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getItems() != null) {
            if (c406300Fph.LIZJ) {
                C083V c083vLJIIJ = feedDataContext().LJIIJ(c406300Fph.LIZ, "im_great_card");
                if (c083vLJIIJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteIMGreetCardAndScrollNextFeed remove ");
                    sb.append(c083vLJIIJ.LIZJ);
                    sb.append(" aid = ");
                    sb.append(c406300Fph.LIZ);
                    IMLog.i(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            boolean zMoveViewPagerToNext = feedViewPagerContext().moveViewPagerToNext(true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deleteIMGreetCardAndScrollNextFeed moveViewPagerToNext success = ");
            sb2.append(zMoveViewPagerToNext);
            sb2.append("aid = ");
            sb2.append(c406300Fph.LIZ);
            IMLog.i(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void invokeSelectCallback(int i) {
        super.invokeSelectCallback(i);
        if (C1965407g9.LIZ(getEventType())) {
            AdFeedContextRefactorAB.LIZ.getClass();
            if (((Boolean) AdFeedContextRefactorAB.LIZIZ.getValue()).booleanValue()) {
                C1234400i7P.LIZIZ = new WeakReference<>(this);
                C215293197g c215293197g = C215293197g.LIZIZ;
                InterfaceC1293500jej interfaceC1293500jejLJJJI = c215293197g.LJJJI();
                C1234400i7P c1234400i7P = C1234400i7P.LIZ;
                getCurrentAweme();
                interfaceC1293500jejLJJJI.LJ(c1234400i7P);
                c215293197g.LJJIL().LJII(getCurrentAweme(), i, c1234400i7P);
                return;
            }
            C1234390i7O.LIZIZ = new WeakReference<>(this);
            C215293197g c215293197g2 = C215293197g.LIZIZ;
            InterfaceC1293500jej interfaceC1293500jejLJJJI2 = c215293197g2.LJJJI();
            C1234390i7O c1234390i7O = C1234390i7O.LIZ;
            getCurrentAweme();
            interfaceC1293500jejLJJJI2.LJ(c1234390i7O);
            c215293197g2.LJJIL().LJII(getCurrentAweme(), i, c1234390i7O);
        }
    }

    @Subscribe
    public void onDeleteLivePreviewEvent(C0LNJ c0lnj) {
        if (!TextUtils.equals(getEventType(), c0lnj.LIZIZ) || c0lnj.LIZ == null) {
            return;
        }
        if (!"draw".equals(c0lnj.LIZJ) && !"block_draw_next".equals(c0lnj.LIZJ)) {
            if ("boost".equals(c0lnj.LIZJ) && c0lnj.LIZ != getCurrentAweme() && c0lnj.LIZ != null) {
                feedDataContext().LJIIJ(c0lnj.LIZ.getAid(), "live_delete");
                return;
            }
            return;
        }
        Task<Void> taskDelay = Task.delay(500L);
        AContinuationS301S0200000_13 aContinuationS301S0200000_13 = new AContinuationS301S0200000_13(this, c0lnj, 1);
        Executor executor = Task.UI_THREAD_EXECUTOR;
        taskDelay.continueWith(aContinuationS301S0200000_13, executor);
        Task.delay(700L).continueWith(new AContinuationS301S0200000_13(this, c0lnj, 0), executor);
    }

    @Subscribe
    public void onDislikeAwemeEvent(C1351460lAD c1351460lAD) {
        boolean z;
        int i;
        if (ignoreDislikeAwemeEvent() || c1351460lAD.LJ != getActivity().hashCode()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullFeedFragmentPanel event:enterFrom = ");
        sb.append(c1351460lAD.LIZIZ);
        sb.append(" isEnter = ");
        sb.append(c1351460lAD.LIZ);
        sb.append(" type = ");
        sb.append(c1351460lAD.LJFF);
        CrashlyticsWrapper.log(4, "DislikeAwemeEvent", StringBuilderCache.release(sb));
        if (c1351460lAD.LJII) {
            CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "FullFeedFragmentPanel return because without ui change");
            return;
        }
        if (LLLIL() != null && ((i = c1351460lAD.LJFF) == 5 || i == 9 || i == 0)) {
            DialogShowingManager.getInstance(LLLIL()).setLongPressLayerShowing(c1351460lAD.LIZ);
        }
        boolean z2 = c1351460lAD.LIZ;
        int i2 = c1351460lAD.LJFF;
        boolean z3 = true;
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
            if (i2 == 7 || i2 == 6) {
                z3 = false;
            }
        }
        handleMaskLayer(z2, z, z3, i2);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public void onPlayCompletedToShowShareGuide(String str) {
        if (!isViewValid()) {
            return;
        }
        if (TextUtils.equals(this.v1, str)) {
            this.x1++;
        } else {
            this.x1 = 1;
            this.v1 = str;
        }
        if (this.x1 == 2 && ShareUtilImpl.LJJJLIIL().LJJIJLIJ(0)) {
            if (!C0LNQ.LIZ.LIZIZ(str)) {
                if (this.C1) {
                    this.y1 = true;
                } else {
                    showShareGuide(0);
                }
                String strLJJJIL = ShareUtilImpl.LJJJLIIL().LJJJIL();
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("awe_share_guide_type", strLJJJIL);
                TerminalMonitor.monitorCommonLog("awe_share_guide_type_log", eventJsonBuilderNewBuilder.build());
                return;
            }
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder2.addValuePair("awe_share_guide_type", "none");
            TerminalMonitor.monitorCommonLog("awe_share_guide_type_log", eventJsonBuilderNewBuilder2.build());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVideoRecordFragmentStart(C1232410i4C c1232410i4C) {
        IExternalService orDefault;
        IABTestService iABTestServiceAbTestService;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        LiveData<Boolean> liveDataVideoRecordFragmentState;
        FragmentActivity fragmentActivityLLLIL;
        if (!this.v && (orDefault = IExternalService.Companion.getOrDefault()) != null && (iABTestServiceAbTestService = orDefault.abTestService()) != null && Boolean.TRUE.equals(Boolean.valueOf(iABTestServiceAbTestService.enableVideoRecordFragment())) && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault.recordPageFragmentService()) != null && (liveDataVideoRecordFragmentState = iRecordPageFragmentServiceRecordPageFragmentService.videoRecordFragmentState()) != null && (fragmentActivityLLLIL = LLLIL()) != null) {
            liveDataVideoRecordFragmentState.observe(fragmentActivityLLLIL, new AObserverS257S0100000_27(this, 1));
            this.v = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0i3k] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0jYU] */
    public C1231970i3U(FeedParam feedParam) {
        super(feedParam);
        this.d = true;
        this.e = Boolean.FALSE;
        this.f = -1;
        this.g = 0;
        this.j = null;
        this.k = 0;
        this.f3105m = null;
        this.n = null;
        this.o = -1L;
        this.p = -1L;
        this.q = true;
        this.r = false;
        this.s = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FullFeedFragmentPanel_<init>_mMainHandler");
        this.f3106t = transmitHandler;
        this.u = false;
        this.v = false;
        this.w = 7;
        this.y = new AtomicBoolean(false);
        this.z = false;
        this.A = "";
        this.B = -1L;
        this.C = 5000;
        this.D = 8000;
        this.E = 10;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "FullFeedFragmentPanel_<init>_mHandlerNet");
        this.F = transmitHandler2;
        this.G = null;
        this.H = false;
        this.I = 86400000L;
        this.f3101J = 604800000L;
        this.K = null;
        this.L = true;
        this.M = true;
        this.P = null;
        this.Q = new AtomicBoolean(false);
        this.R = new DataSetObserver() { // from class: X.0i3k
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                this.LIZ.getClass();
            }
        };
        this.S = new ARunnableS363S0100000_27(this, 42);
        this.T = null;
        this.V = null;
        this.W = 0;
        this.f3103X = 0;
        this.f3104Y = new C1289640jYV() { // from class: X.0jYU
            public int LIZ;

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStart(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                int currentItem = this.LIZIZ.mViewPager.getCurrentItem();
                this.LIZ = currentItem;
                C1289590jYQ.LIZ(type, -1, this.LIZ, this.LIZIZ.mAdapter.getItem(currentItem));
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStop(String scene) {
                boolean z;
                int i;
                IFpsMonitorListener.DefaultImpls.onPreStop(this, scene);
                C1231970i3U c1231970i3U = this.LIZIZ;
                AbstractFeedAdapter adapter = c1231970i3U.mAdapter;
                int currentItem = c1231970i3U.mViewPager.getCurrentItem();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene);
                sb.append("_ad");
                String scene2 = StringBuilderCache.release(sb);
                List<String> list = AdFpsMonitorSceneOpt.LIZ;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                List list2 = (List) AdFpsMonitorSceneOpt.LIZIZ.getValue();
                boolean z2 = false;
                if (list2 != null && list2.contains(scene2)) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C2033507r8.LIZ;
                    Object realAdFeedFpsMonitor = linkedHashMap.get(scene2);
                    if (realAdFeedFpsMonitor == null) {
                        realAdFeedFpsMonitor = new RealAdFeedFpsMonitor(scene2);
                        linkedHashMap.put(scene2, realAdFeedFpsMonitor);
                    }
                    RealAdFeedFpsMonitor realAdFeedFpsMonitor2 = (RealAdFeedFpsMonitor) realAdFeedFpsMonitor;
                    if (realAdFeedFpsMonitor2.LIZLLL.compareAndSet(true, false)) {
                        if (currentItem >= realAdFeedFpsMonitor2.LIZJ) {
                            z = true;
                            i = currentItem + 1;
                        } else {
                            z = false;
                            i = currentItem - 1;
                        }
                        Aweme awemeLIZIZ = RealAdFeedFpsMonitor.LIZIZ(adapter, z, currentItem, 0);
                        Aweme awemeLIZIZ2 = RealAdFeedFpsMonitor.LIZIZ(adapter, z, currentItem, 1);
                        realAdFeedFpsMonitor2.LIZ(0, currentItem, awemeLIZIZ);
                        realAdFeedFpsMonitor2.LIZ(1, i, awemeLIZIZ2);
                        String type = realAdFeedFpsMonitor2.LIZ;
                        if (currentItem != realAdFeedFpsMonitor2.LIZJ) {
                            z2 = true;
                        }
                        Intrinsics.checkNotNullParameter(type, "type");
                        C1289540jYL c1289540jYLLIZ = C1289510jYI.LIZ(type);
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
                        c1289540jYLLIZ.LIZ(boolValueOf, "is_page_changed");
                        realAdFeedFpsMonitor2.LIZJ().stop();
                    }
                }
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStop(String type) {
                int i;
                Intrinsics.checkNotNullParameter(type, "type");
                int currentItem = this.LIZIZ.mViewPager.getCurrentItem();
                C1231970i3U c1231970i3U = this.LIZIZ;
                if (c1231970i3U.P == null) {
                    c1231970i3U.P = (IPreviewPerformanceManager) ServiceManager.getService(IPreviewPerformanceManager.class);
                }
                IPreviewPerformanceManager iPreviewPerformanceManager = this.LIZIZ.P;
                if (iPreviewPerformanceManager != null) {
                    String roomType = iPreviewPerformanceManager.getRoomType();
                    int i2 = C1289590jYQ.LIZIZ;
                    FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                    companion.getClass();
                    FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(type);
                    if (fpsMonitorLIZ != null && roomType != null) {
                        fpsMonitorLIZ.putExtra("room_type", roomType);
                    }
                    String strValueOf = String.valueOf(this.LIZIZ.P.getNetQuality());
                    companion.getClass();
                    FpsMonitor fpsMonitorLIZ2 = FpsMonitorFactory.Companion.LIZ(type);
                    if (fpsMonitorLIZ2 != null && strValueOf != null) {
                        fpsMonitorLIZ2.putExtra("net_quality", strValueOf);
                    }
                }
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ3 = FpsMonitorFactory.Companion.LIZ(type);
                if (fpsMonitorLIZ3 != null) {
                    C1670810tTI c1670810tTI = AutoNextViewModel.e;
                    Context context = this.LIZIZ.getContext();
                    c1670810tTI.getClass();
                    AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
                    if (autoNextViewModelLIZ != null) {
                        fpsMonitorLIZ3.putExtra("is_auto_slide_on", Integer.valueOf(autoNextViewModelLIZ.Zk1() ? 1 : 0));
                    }
                }
                C1289590jYQ.LIZ(type, 0, currentItem, this.LIZIZ.mAdapter.getItem(currentItem));
                if (currentItem > this.LIZ) {
                    i = currentItem + 1;
                } else {
                    i = currentItem - 1;
                }
                C1289590jYQ.LIZ(type, 1, i, this.LIZIZ.mAdapter.getItem(i));
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStart(String scene, boolean z) {
                IFpsMonitorListener.DefaultImpls.onPreStart(this, scene, z);
                C1231970i3U c1231970i3U = this.LIZIZ;
                AbstractFeedAdapter adapter = c1231970i3U.mAdapter;
                int currentItem = c1231970i3U.mViewPager.getCurrentItem();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene);
                sb.append("_ad");
                String scene2 = StringBuilderCache.release(sb);
                List<String> list = AdFpsMonitorSceneOpt.LIZ;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                List list2 = (List) AdFpsMonitorSceneOpt.LIZIZ.getValue();
                if (list2 != null && list2.contains(scene2)) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C2033507r8.LIZ;
                    Object realAdFeedFpsMonitor = linkedHashMap.get(scene2);
                    if (realAdFeedFpsMonitor == null) {
                        realAdFeedFpsMonitor = new RealAdFeedFpsMonitor(scene2);
                        linkedHashMap.put(scene2, realAdFeedFpsMonitor);
                    }
                    RealAdFeedFpsMonitor realAdFeedFpsMonitor2 = (RealAdFeedFpsMonitor) realAdFeedFpsMonitor;
                    if (!realAdFeedFpsMonitor2.LIZLLL.get()) {
                        realAdFeedFpsMonitor2.LIZJ = currentItem;
                        Aweme awemeLIZIZ = RealAdFeedFpsMonitor.LIZIZ(adapter, z, currentItem, 2);
                        Aweme awemeLIZIZ2 = RealAdFeedFpsMonitor.LIZIZ(adapter, z, currentItem, 1);
                        Aweme awemeLIZIZ3 = RealAdFeedFpsMonitor.LIZIZ(adapter, z, currentItem, 0);
                        if ((awemeLIZIZ != null && awemeLIZIZ.isAd()) || ((awemeLIZIZ2 != null && awemeLIZIZ2.isAd()) || (awemeLIZIZ3 != null && awemeLIZIZ3.isAd()))) {
                            realAdFeedFpsMonitor2.LIZLLL.set(true);
                            realAdFeedFpsMonitor2.LIZ(-1, currentItem, awemeLIZIZ3);
                            realAdFeedFpsMonitor2.LIZJ().start();
                        }
                    }
                }
            }
        };
        this.Z = null;
        this.H0 = false;
        this.L0 = false;
        this.P0 = false;
        this.V0 = -1;
        this.b1 = false;
        this.g1 = new ArrayList();
        this.p1 = new InterfaceC1232230i3u() { // from class: X.0i3i
            @Override // X.InterfaceC1232230i3u
            public final void LIZ(int i, int i2, boolean z) {
                C1231970i3U.LLJLILLLLZIIL(this.LIZ, z, i, i2);
            }
        };
        this.u1 = new InterfaceC1232230i3u() { // from class: X.07hQ
            @Override // X.InterfaceC1232230i3u
            public final void LIZ(int i, final int i2, boolean z) {
                final C1231970i3U c1231970i3U = this.LIZ;
                if (c1231970i3U.mCheckLoadMoreListener != null) {
                    c1231970i3U.postDelayed(new Runnable() { // from class: X.07hP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1231970i3U c1231970i3U2 = c1231970i3U;
                            if (c1231970i3U2.mCheckLoadMoreListener != null && c1231970i3U2.mCurIndex < c1231970i3U2.mAdapter.getCount() - c1231970i3U.LLLIILIL()) {
                                C1231970i3U c1231970i3U3 = c1231970i3U;
                                if (c1231970i3U3.mCurIndex >= c1231970i3U3.mAdapter.getCount() - i2) {
                                    c1231970i3U.mCheckLoadMoreListener.VE();
                                }
                            }
                        }
                    }, i);
                }
            }
        };
        this.v1 = null;
        this.x1 = 0;
        this.y1 = false;
        this.C1 = false;
        this.H1 = 0;
        this.L1 = false;
    }

    public void LLLLJ(DeleteAwemeEvent deleteAwemeEvent) {
        InterfaceC1964307fy interfaceC1964307fy;
        if (TextUtils.equals(getEventType(), deleteAwemeEvent.LIZIZ) || (getEventType() != null && getEventType().startsWith(deleteAwemeEvent.LIZIZ))) {
            String str = BaseListFragmentPanel.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeleteAwemeEvent, source: ");
            sb.append(deleteAwemeEvent.LIZJ);
            sb.append(", event type: ");
            sb.append(deleteAwemeEvent.LIZIZ);
            CrashlyticsWrapper.logExcludePoorDevice(4, str, StringBuilderCache.release(sb));
            if (deleteAwemeEvent.LIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDeleteAwemeEvent");
                sb2.append(deleteAwemeEvent.LIZ.getAid());
                CrashlyticsWrapper.logExcludePoorDevice(4, str, StringBuilderCache.release(sb2));
                AwemeService.LJIJI().LLIIIZ(deleteAwemeEvent.LIZ);
                feedMobContext().LJII(deleteAwemeEvent.LIZ.getAid());
            }
            Aweme aweme = deleteAwemeEvent.LIZ;
            if (aweme != null && !TextUtils.isEmpty(aweme.getStoryWrappedAwemeId()) && isCurStoryWrappedAweme()) {
                Aweme aweme2 = deleteAwemeEvent.LIZ;
                this.mStoryFeedViewModel.Sn(aweme2, aweme2.getStoryWrappedAwemeId(), new AObjectS733S0100000_4(this, 4), true);
                return;
            }
            Aweme aweme3 = deleteAwemeEvent.LIZ;
            if (aweme3 == null || (interfaceC1964307fy = this.mDeleteItemListener) == null || !interfaceC1964307fy.PU(aweme3)) {
                return;
            }
            onPageSelected();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handlePageStop(boolean r9) {
        /*
            r8 = this;
            super.handlePageStop(r9)
            r5 = 0
            r8.stopCalPlayTime(r5)
            boolean r0 = com.ss.android.ugc.aweme.feed.panel.ab.StopPlayerWhenPageStop.LIZ()
            if (r0 == 0) goto Lb2
            X.07m7 r0 = com.ss.android.ugc.aweme.feed.panel.ab.StopPlayerWhenPageStopWhiteList.LIZ
            com.ss.android.ugc.aweme.feed.panel.TabChangeType r4 = X.C1232120i3j.LIZIZ
            java.lang.String r3 = X.C1232120i3j.LIZ
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r3 == 0) goto Lb2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.panel.ab.StopPlayerWhenPageStopWhiteList.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.07m7 r0 = (X.C2002407m7) r0
            java.util.List r0 = r0.LIZ()
            java.util.Iterator r1 = r0.iterator()
        L2a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r2 = r1.next()
            r0 = r2
            X.07mA r0 = (X.C2002707mA) r0
            com.ss.android.ugc.aweme.feed.panel.TabChangeType r0 = r0.LIZIZ()
            if (r0 != r4) goto L2a
        L3d:
            X.07mA r2 = (X.C2002707mA) r2
            if (r2 == 0) goto Lb2
            com.ss.android.ugc.aweme.feed.panel.TabChangeType r1 = r2.LIZIZ()
            com.ss.android.ugc.aweme.feed.panel.TabChangeType r0 = com.ss.android.ugc.aweme.feed.panel.TabChangeType.UNKNOWN
            if (r1 == r0) goto Lb2
            java.util.List r0 = r2.LIZ()
            if (r0 == 0) goto Lb2
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger r0 = com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ
            java.lang.String r2 = "FullFeedFragmentPanel"
            java.lang.String r3 = "handlePageStop"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "call stopPlayer, index: "
            r1.append(r0)
            int r0 = r8.getCurIndex()
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = ""
            java.lang.String r6 = r8.getEventType()
            r7 = 0
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LJIIIZ(r2, r3, r4, r5, r6, r7)
            r8.stopPlayer()
        L7c:
            X.0a8b r0 = X.C927620a8b.LIZ()
            r0.LIZJ()
            X.0i3o r0 = X.C1232170i3o.LIZ
            r0.getClass()
            int r0 = X.C1232170i3o.LIZIZ
            if (r0 <= 0) goto L98
            X.0UTR r1 = new X.0UTR
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getCurrentAweme()
            r1.<init>(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
        L98:
            r8.hideSharePanelGuide()
            r8.stopLiveStatusTimer()
            java.lang.String r2 = r8.getEventType()
            boolean r1 = r8.isInHomePage
            boolean r0 = X.C19944712u2.LIZ
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.ml.api.IMLCommonService r0 = com.ss.android.ugc.aweme.ml.api.MLCommonService.instance()
            r0.onHomePageStop(r2, r9, r1)
        Laf:
            return
        Lb0:
            r2 = r5
            goto L3d
        Lb2:
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger r0 = com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ
            java.lang.String r2 = "FullFeedFragmentPanel"
            java.lang.String r3 = "handlePageStop"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "call pausePlayer, index: "
            r1.append(r0)
            int r0 = r8.getCurIndex()
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = ""
            java.lang.String r6 = r8.getEventType()
            r7 = 0
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LJIIIZ(r2, r3, r4, r5, r6, r7)
            r8.pausePlayer()
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1231970i3U.handlePageStop(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0UFQ] */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
        Integer num;
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LIZLLL("full_feed_fragment_panel_create_duration", false);
        }
        super.onCreate(bundle);
        if (this.c == null) {
            this.c = new Object() { // from class: X.0UFQ
            };
        }
        Activity activity = getActivity();
        if (activity instanceof FragmentActivity) {
            FragmentActivity activity2 = (FragmentActivity) activity;
            Intrinsics.checkNotNullParameter(activity2, "activity");
            ((LiveData) ((FeedRefreshViewModel) ViewModelProviders.of(activity2).get(FeedRefreshViewModel.class)).a.getValue()).observe(AnonymousClass0857.LIZ(LLLIL(), getFragment()), new AObserverS257S0100000_27(this, 0));
        }
        Context context = getContext();
        if (!C1488905lU.LIZIZ && context != null) {
            C1488905lU.LIZIZ = true;
            if (LongPressPanelVideoQuaLowSortExp.LIZ() >= 1) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext()) && !NetworkUtils.isWifi(appContextManager.getApplicationContext()) && (num = C1488905lU.LIZJ) != null && num.intValue() == 3) {
                    C01VX.LIZ().setBitrateQuality(3);
                }
            }
            NetworkStateManager.getInstance().registerChangeListener(new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0i3W
                @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
                public final void onChange(NetworkUtils.NetworkType networkType) {
                    Integer num2 = C1488905lU.LIZJ;
                    if (num2 != null) {
                        int i = 3;
                        if (num2.intValue() == 3) {
                            InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
                            if (networkType == NetworkUtils.NetworkType.WIFI) {
                                i = 1;
                            }
                            interfaceC20056613SvLIZ.setBitrateQuality(i);
                        }
                    }
                }
            });
        }
        if (c1259950imc.LJ) {
            c1259950imc.LJI("full_feed_fragment_panel_create_duration", false);
        }
        this.T = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27(this, 45));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onDeleteOldAwemeEvent(C1232100i3h c1232100i3h) {
        Aweme awemeByIndex;
        String str = c1232100i3h.LIZLLL;
        if (!TextUtils.equals(str, getEventType())) {
            return;
        }
        if (c1232100i3h.LIZIZ) {
            LLLFZ(this.mAdapter.getCount(), c1232100i3h.LIZJ, str, c1232100i3h.LIZ);
            return;
        }
        List<String> list = c1232100i3h.LIZ;
        String str2 = c1232100i3h.LIZJ;
        int count = this.mAdapter.getCount();
        do {
            count--;
            if (count < 0) {
                return;
            } else {
                awemeByIndex = getAwemeByIndex(count);
            }
        } while (!LLJZ(awemeByIndex, list));
        deleteAwemeAtPosNew(count, awemeByIndex);
        String eventType = getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("duplicate_id", awemeByIndex.getAid());
        eventMapBuilderNewBuilder.appendParam("duplicate_aweme_type", awemeByIndex.getSource());
        eventMapBuilderNewBuilder.appendParam("come_from", str2);
        eventMapBuilderNewBuilder.appendParam("is_fast", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_duplicate_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "deleteOldAweme", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "0");
        if (!TextUtils.equals(eventType, "homepage_familiar") || awemeByIndex.getSource() != 0) {
            return;
        }
        AwemeStatsApi.LIZIZ(awemeByIndex.getAid());
    }

    @Subscribe
    public void onFollowStatusUpdate(FollowStatus followStatus) {
        Aweme story;
        List<StoryStruct> storyList;
        User author;
        List<StoryStruct> storyList2;
        StoryStruct storyStruct;
        if (TextUtils.equals(getEventType(), "homepage_hot") || TextUtils.equals(getEventType(), "homepage_follow")) {
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            String uid = followStatus.getUserId();
            int followStatus2 = followStatus.getFollowStatus();
            abstractFeedAdapter.getClass();
            Intrinsics.checkNotNullParameter(uid, "uid");
            List<Aweme> items = abstractFeedAdapter.getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (TextUtils.equals(uid, ((Aweme) obj).getAuthorUid())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    author2.setFollowStatus(followStatus2);
                }
                if (!AggregatedPlayerRefactorExperiment.LJFF() && aweme.isStory()) {
                    StoryGroupStruct storyGroup = aweme.getStoryGroup();
                    if (storyGroup != null && (storyList2 = storyGroup.getStoryList()) != null && (storyStruct = (StoryStruct) CollectionsKt___CollectionsKt.firstOrNull((List) storyList2)) != null) {
                        story = storyStruct.getStory();
                    } else {
                        story = null;
                    }
                    StoryGroupStruct storyGroupStructAU0 = abstractFeedAdapter.f9768J.AU0(story);
                    if (storyGroupStructAU0 != null && (storyList = storyGroupStructAU0.getStoryList()) != null) {
                        Iterator<T> it2 = storyList.iterator();
                        while (it2.hasNext()) {
                            if (((StoryStruct) it2.next()).getStory() != null && (author = aweme.getAuthor()) != null) {
                                author.setFollowStatus(followStatus2);
                            }
                        }
                    }
                }
                z = true;
            }
            if (z) {
                abstractFeedAdapter.notifyDataSetChanged();
            }
            if (followStatus.getFollowStatus() == 0) {
                LLLLIILL(-1, followStatus.getUserId());
            }
        }
    }

    @Subscribe
    public void onLivePreviewPlayEventListener(C928050a9I c928050a9I) {
        Aweme item;
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ(getEventType());
        if (interfaceC20123613hnLIZJ.isValid() && c928050a9I.LIZIZ == 0 && (item = this.mAdapter.getItem(0)) != null && TextUtils.equals(item.getAid(), c928050a9I.LIZJ)) {
            interfaceC20123613hnLIZJ.LIZJ(1, "is_live");
            interfaceC20123613hnLIZJ.LJIIIIZZ();
            if (!AppLaunchFpsReportHelp.LJIIIZ) {
                C1289510jYI.LIZLLL(item, "system_launch");
            }
            AppLaunchFpsReportHelp.LIZJ(getActivity(), getEventType(), true);
        }
        C1BUW.LIZIZ.LIZLLL(getEventType());
        if (!NewRenderCallBackExp.LIZ()) {
            ((InterfaceC1232500i4L) C818850VxY.LIZ.LJI.getValue()).onEvent("play_first_frame");
            BizDegradeStrategy.LJI();
        }
        this.F.postDelayed(new ARunnableS155S0000000_27(32), 0L);
        this.F.postDelayed(new ARunnableS155S0000000_27(33), 1000L);
        this.F.postDelayed(new ARunnableS155S0000000_27(29), 2000L);
        this.F.postDelayed(new ARunnableS155S0000000_27(30), 4000L);
    }

    @Subscribe
    public void onMaskLayerLiveFollowEvent(C1232070i3e c1232070i3e) {
        int followFromType;
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            return;
        }
        Aweme aweme = c1232070i3e.LIZ;
        if (aweme != null && aweme.getAuthor() != null) {
            String uid = aweme.getAuthor().getUid();
            String secUid = aweme.getAuthor().getSecUid();
            int followerStatus = aweme.getAuthor().getFollowerStatus();
            reportFollowBehavior(aweme);
            C19358810hj c19358810hj = new C19358810hj();
            if (c1232070i3e.LIZJ) {
                c19358810hj.LIZJ(uid);
                c19358810hj.LIZIZ(secUid);
                c19358810hj.LIZ.LIZJ = 1;
                c19358810hj.LIZ.LJI = getEventType();
                String strLJFF = C21629519e6.LJFF(getCurrentAweme());
                C19358710hi c19358710hi = c19358810hj.LIZ;
                c19358710hi.LJII = strLJFF;
                c19358710hi.LJIIIIZZ = aweme;
                c19358710hi.LJIIIZ = c1232070i3e.LIZIZ;
                c19358710hi.LJFF = c1232070i3e.LJFF;
                c19358710hi.LJ = c1232070i3e.LIZLLL;
                c19358710hi.LIZLLL = c1232070i3e.LJ;
                c19358710hi.LJIIJJI = followerStatus;
            } else {
                c19358810hj.LIZJ(uid);
                c19358810hj.LIZIZ(secUid);
                c19358810hj.LIZ.LIZJ = 1;
                c19358810hj.LIZ.LJI = getEventType();
                String strLJFF2 = C21629519e6.LJFF(getCurrentAweme());
                C19358710hi c19358710hi2 = c19358810hj.LIZ;
                c19358710hi2.LJII = strLJFF2;
                c19358710hi2.LJIIIIZZ = aweme;
                c19358710hi2.LJIIIZ = c1232070i3e.LIZIZ;
                if (TextUtils.equals(getEventType(), "homepage_hot")) {
                    followFromType = -1;
                } else {
                    followFromType = FollowSourceService.INSTANCE.getFollowFromType(this.param.getEventType());
                }
                c19358810hj.LIZ.LJ = followFromType;
                int followFromTypeInFullScreen = FollowSourceService.INSTANCE.getFollowFromTypeInFullScreen(this.param.getEventType(), aweme);
                C19358710hi c19358710hi3 = c19358810hj.LIZ;
                c19358710hi3.LIZLLL = followFromTypeInFullScreen;
                c19358710hi3.LJIIJJI = followerStatus;
            }
            if (this.mFollowPresenter.LJIIZILJ(c19358810hj.LIZ())) {
                DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f113298);
            }
        }
    }

    @Subscribe
    public void onSeekBarDragEvent(C545980LMr c545980LMr) {
        IFeedViewHolder curFeedViewHolderExcludeLive = getCurFeedViewHolderExcludeLive();
        if (c545980LMr.LIZJ == this && curFeedViewHolderExcludeLive != null && c545980LMr.LIZIZ != null && curFeedViewHolderExcludeLive.getAweme() != null) {
            Aweme aweme = curFeedViewHolderExcludeLive.getAweme();
            if (C21621719cq.LJIIL(curFeedViewHolderExcludeLive.getViewHolderType())) {
                aweme = curFeedViewHolderExcludeLive.getWrappedOriginalAweme();
            }
            if (!c545980LMr.LIZIZ.getAid().equals(aweme.getAid())) {
                String str = BaseListFragmentPanel.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoCleanModeEvent#  aid is not equal, isEnter = ");
                sb.append(c545980LMr.LIZ);
                CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb));
                return;
            }
            String str2 = BaseListFragmentPanel.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onVideoCleanModeEvent#isEnter = ");
            sb2.append(c545980LMr.LIZ);
            CrashlyticsWrapper.log(3, str2, StringBuilderCache.release(sb2));
            if (curFeedViewHolderExcludeLive.getFeedVM() != null) {
                curFeedViewHolderExcludeLive.getFeedVM().R4.setValue(Boolean.valueOf(c545980LMr.LIZ));
                return;
            }
            return;
        }
        String str3 = BaseListFragmentPanel.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onVideoCleanModeEvent#viewHolder or aweme is null, isEnter = ");
        sb3.append(c545980LMr.LIZ);
        CrashlyticsWrapper.log(3, str3, StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onVideoPlayerEvent(C871930Y2i c871930Y2i) {
        super.onVideoPlayerEvent(c871930Y2i);
        if (this.H) {
            OfflineModeGuideDialog offlineModeGuideDialog = this.G;
            if (offlineModeGuideDialog != null) {
                offlineModeGuideDialog.dismiss();
            }
            this.H = false;
        }
        this.L = false;
        Fragment fragment = getFragment();
        if ((fragment instanceof C140Z) && !this.r && isFirstPosition() && ((C140Z) fragment).FV() && c871930Y2i.LIZJ == 5) {
            this.r = true;
            FeedCreateStatisticsHelper.LIZ(fragment, Integer.valueOf(c871930Y2i.LJIIIIZZ));
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            if (c871930Y2i.LIZJ != 5 && !C21629519e6.LJIJI(currentAweme)) {
                return;
            }
            C2397141Ilx.LIZIZ.LJJIIJZLJL(c871930Y2i.LJFF);
            String eventType = getEventType();
            String str = "homepage_familiar";
            if ((!TextUtils.equals("homepage_familiar", eventType) && !TextUtils.equals("homepage_hot", eventType)) || !(!TextUtils.isEmpty(currentAweme.getStoryWrappedAwemeId()))) {
                return;
            }
            String eventType2 = getEventType();
            if (!TextUtils.equals(c871930Y2i.LJ, eventType2)) {
                return;
            }
            List<String> listLJI = C21621719cq.LJI(this.mStoryFeedViewModel.Y01(currentAweme.getStoryWrappedAwemeId()));
            LLLFZ(getCurIndex(), eventType2, eventType2, listLJI);
            if (TextUtils.equals("homepage_familiar", eventType2)) {
                str = "homepage_hot";
            }
            EventBusWrapper.post(new C1232100i3h(listLJI, eventType2, str));
        }
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        boolean z;
        String string;
        Activity activity;
        C19353610gt.LIZIZ(getEventType());
        if (!isViewValid()) {
            return;
        }
        InterfaceC202373140i adapter = getAdapter();
        if (adapter != null && adapter.getCount() == 1 && CommonAdDataBaseUtils.LJJJ(adapter.getItem(0))) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(null)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("timestamp", System.currentTimeMillis());
                jSONObject.put("URL", (Object) null);
                throw null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fee19", "lreter", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                TerminalMonitor.monitorCommonLog("feed_retry_e", jSONObject);
            }
        }
        this.mISwipeRefresh.setRefreshing(false);
        if (getFragment() != null && this.Q.compareAndSet(false, true)) {
            boolean z2 = getFragment() instanceof C1B2O;
            C1BTA.LIZIZ.LJIIJJI(getFragment(), false);
        }
        if (!this.P0 && !z) {
            LLLLLZ();
        } else {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        }
        LLLLZI();
        DialogShowingManager dialogShowingManager = this.mDialogShowingManager;
        if (dialogShowingManager != null && dialogShowingManager.isSwipeUpGuideShowing()) {
            InterfaceC1690430tyw interfaceC1690430tyw = this.mSwipeUpGuideManager;
            if (interfaceC1690430tyw != null) {
                interfaceC1690430tyw.LIZJ();
            }
            InterfaceC1345240l0B interfaceC1345240l0B = this.swipeUpGuide;
            if (interfaceC1345240l0B != null) {
                interfaceC1345240l0B.dismiss();
            }
            this.mDialogShowingManager.setSwipeUpGuideShowing(false);
        }
        LLLLLIL(false);
        SplashAdServices.LIZ().LIZJ();
        if (isRecommendFeed() && (activity = getActivity()) != null) {
            PerfServiceImpl.LIZ().getRoutePageReportHelper("main", activity).addDataFailedStage(activity, 1, "dataFailed");
        }
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        int pageType = getPageType();
        if (exc != null) {
            string = exc.toString();
        } else {
            string = "";
        }
        FrameTabReporter.LJI(pageType, "failed", null, null, string);
        this.mFeedComponentsRoot.onLoadError(exc);
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [X.0dLx] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0dLx] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0dLx] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0dLx] */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handleVideoEvent(C21629419e5 c21629419e5) {
        Aweme aweme;
        TaskRecord taskRecord;
        Aweme aweme2;
        if (c21629419e5.LIZ == 0) {
            if (isUnderMainTab() && isActive() && !PoiServiceImpl.LLJJJJLIIL().LJLJJI(getCurrentAwemeId()) && !PoiServiceImpl.LLJJJJLIIL().LLILIL() && !ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService().LJII(LLLIL()) && !LLLJIL() && !CommentServiceImpl.LLLL().LJJZ(LLLIL()) && !CommentServiceImpl.LLLL().LLIIIZ(LLLIL())) {
                String eventType = getEventType();
                FragmentActivity fragmentActivityLLLIL = LLLIL();
                if ((fragmentActivityLLLIL != null && SplashAdServices.getSplashAdService().LJJI(fragmentActivityLLLIL, getCurrentAweme(), eventType, false)) || this.u) {
                    return;
                }
            } else {
                return;
            }
        }
        int i = c21629419e5.LIZ;
        if (i != 5) {
            if (i != 44) {
                if (i == 2) {
                    this.U = c21629419e5;
                }
                super.handleVideoEvent(c21629419e5);
                if (isRecommendFeed()) {
                    Object obj = c21629419e5.LIZIZ;
                    if (obj instanceof Aweme) {
                        aweme = (Aweme) obj;
                    } else {
                        aweme = null;
                    }
                    int i2 = c21629419e5.LIZ;
                    if (i2 != 3) {
                        if (i2 != 35) {
                            if (i2 != 5) {
                                if (i2 != 6) {
                                    if (i2 == 7 && aweme != null) {
                                        C1051190dLu c1051190dLu = C1051200dLv.LIZ;
                                        String aid = aweme.getAid();
                                        c1051190dLu.getClass();
                                        if (InterfaceC234500oe.LIZ) {
                                            if (c1051190dLu.LIZ.LIZ(aid) == null) {
                                                c1051190dLu.LIZ.LIZIZ(aid, new Object() { // from class: X.0dLx
                                                });
                                            }
                                            C1231980i3V c1231980i3VLIZ = C1231980i3V.LIZ();
                                            CommentService.LIZ.getClass();
                                            C1052850dOa c1052850dOaLLJLIL = CommentServiceImpl.LLLL().LLJLIL();
                                            Iterator it = ((ArrayList) c1231980i3VLIZ.LIZ).iterator();
                                            while (it.hasNext()) {
                                                RunnableC1232030i3a runnableC1232030i3a = (RunnableC1232030i3a) it.next();
                                                if (runnableC1232030i3a != null && (taskRecord = runnableC1232030i3a.a) != null && (aweme2 = taskRecord.LIZIZ) != null && aweme2.getAid() != null && runnableC1232030i3a.a.LIZIZ.getAid().equals(aid) && runnableC1232030i3a.a.LIZLLL == c1052850dOaLLJLIL) {
                                                    TaskRecord taskRecord2 = runnableC1232030i3a.a;
                                                    int i3 = taskRecord2.LJ;
                                                    if (i3 != 0 && i3 != 1) {
                                                        if (i3 != 3) {
                                                            if (i3 == 4) {
                                                                taskRecord2.LIZ(5);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        taskRecord2.LIZ(6);
                                                        return;
                                                    }
                                                    taskRecord2.LIZ(2);
                                                    return;
                                                }
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (aweme == null) {
                                    return;
                                }
                                C1051190dLu c1051190dLu2 = C1051200dLv.LIZ;
                                String aid2 = aweme.getAid();
                                c1051190dLu2.getClass();
                                if (!InterfaceC234500oe.LIZ) {
                                    return;
                                }
                                c1051190dLu2.LIZ.LIZ(aid2);
                                return;
                            }
                            if (aweme == null) {
                                return;
                            }
                            C1051190dLu c1051190dLu3 = C1051200dLv.LIZ;
                            String aid3 = aweme.getAid();
                            c1051190dLu3.getClass();
                            if (!InterfaceC234500oe.LIZ || c1051190dLu3.LIZ.LIZ(aid3) != null) {
                                return;
                            }
                            c1051190dLu3.LIZ.LIZIZ(aid3, new Object() { // from class: X.0dLx
                            });
                            return;
                        }
                        if (aweme == null) {
                            return;
                        }
                        C1051190dLu c1051190dLu4 = C1051200dLv.LIZ;
                        String aid4 = aweme.getAid();
                        c1051190dLu4.getClass();
                        if (!InterfaceC234500oe.LIZ || c1051190dLu4.LIZ.LIZ(aid4) != null) {
                            return;
                        }
                        c1051190dLu4.LIZ.LIZIZ(aid4, new Object() { // from class: X.0dLx
                        });
                        return;
                    }
                    if (aweme == null) {
                        return;
                    }
                    C1051190dLu c1051190dLu5 = C1051200dLv.LIZ;
                    String aid5 = aweme.getAid();
                    c1051190dLu5.getClass();
                    if (!InterfaceC234500oe.LIZ || c1051190dLu5.LIZ.LIZ(aid5) != null) {
                        return;
                    }
                    c1051190dLu5.LIZ.LIZIZ(aid5, new Object() { // from class: X.0dLx
                    });
                    return;
                }
                return;
            }
            CommentService.LIZ.getClass();
            if (!CommentServiceImpl.LLLL().LJZI(getContext()) && !FeedPanelPlayerService.LJ().LIZ(null)) {
                pauseCurrentPlayerWithListener();
                return;
            }
            return;
        }
        super.handleVideoEvent(c21629419e5);
    }

    @Subscribe
    public void onBlockUserBaseEvent(C1232420i4D c1232420i4D) {
        C083V c083vLJIILIIL;
        int i;
        int i2;
        int i3 = c1232420i4D.LIZIZ;
        if (i3 != 2 && i3 != 4) {
            return;
        }
        boolean z = false;
        if (getCurrentAweme() != null && getCurrentAweme().getAuthor() != null && TextUtils.equals(getCurrentAweme().getAuthor().getUid(), c1232420i4D.LIZ)) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && i3 == 2 && !C21629519e6.LJJJZ(currentAweme)) {
                getCurrentAweme().getAuthor().setUserNotSee(c1232420i4D.LIZJ);
            } else {
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null && i3 == 4 && C21629519e6.LJJJZ(currentAweme2)) {
                    User author = getCurrentAweme().getAuthor();
                    if (c1232420i4D.LIZJ == 1) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    C192188100p.LIZIZ(author, 2, i2);
                }
            }
        }
        if (c1232420i4D.LIZJ == 1) {
            InterfaceC1232160i3n interfaceC1232160i3nLJIIIZ = AnonymousClass1164.LIZIZ.LJIIIZ();
            List<Aweme> items = this.mAdapter.getItems();
            String str = c1232420i4D.LIZ;
            if (i3 == 4) {
                z = true;
            }
            List<String> listLIZ = interfaceC1232160i3nLJIIIZ.LIZ(str, items, z);
            if ("homepage_hot".equals(getEventType())) {
                if (C00E0.LIZ) {
                    IFeedDataContext iFeedDataContextFeedDataContext = feedDataContext();
                    C2127808Fd c2127808Fd = new C2127808Fd();
                    c2127808Fd.LIZ.LIZJ = getCurrentIndexP();
                    String currentAwemeId = getCurrentAwemeId();
                    DeleteParams deleteParams = c2127808Fd.LIZ;
                    deleteParams.LIZLLL = currentAwemeId;
                    deleteParams.LIZ = 1;
                    deleteParams.LIZIZ = 4;
                    c2127808Fd.LIZ.LJFF = new HashSet<>(listLIZ);
                    c083vLJIILIIL = iFeedDataContextFeedDataContext.LIZ(c2127808Fd.LIZ(), "social_block_user");
                } else {
                    c083vLJIILIIL = feedDataContext().LJIILIIL(c1232420i4D.LIZ, "social_block_user");
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("uid", c1232420i4D.LIZ);
                if (c083vLJIILIIL != null) {
                    i = c083vLJIILIIL.LIZJ;
                } else {
                    i = -1;
                }
                eventMapBuilderNewBuilder.appendParam("delete_result", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_delete_by_uid", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "onBlockUserBaseEvent", "(Lcom/ss/android/ugc/aweme/profile/event/BlockUserBaseEvent;)V", "0");
                CrashlyticsWrapper.log(4, BaseListFragmentPanel.TAG, O.C("Deleted all Awemes of uid user new delete interface:", c1232420i4D.LIZ));
                return;
            }
            if (C00E0.LIZ) {
                for (String str2 : listLIZ) {
                    InterfaceC1964307fy interfaceC1964307fy = this.mDeleteItemListener;
                    if (interfaceC1964307fy != null && interfaceC1964307fy.deleteItem(str2)) {
                        onPageSelected();
                    }
                }
                return;
            }
            LLLLLJLJLL(c1232420i4D.LIZ);
            CrashlyticsWrapper.log(4, BaseListFragmentPanel.TAG, O.C("Deleted all Awemes of uid:", c1232420i4D.LIZ));
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0i3k] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0jYU] */
    public C1231970i3U(boolean z) {
        super("homepage_hot", 0, z);
        this.d = true;
        this.e = Boolean.FALSE;
        this.f = -1;
        this.g = 0;
        this.j = null;
        this.k = 0;
        this.f3105m = null;
        this.n = null;
        this.o = -1L;
        this.p = -1L;
        this.q = true;
        this.r = false;
        this.s = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FullFeedFragmentPanel_<init>_mMainHandler");
        this.f3106t = transmitHandler;
        this.u = false;
        this.v = false;
        this.w = 7;
        this.y = new AtomicBoolean(false);
        this.z = false;
        this.A = "";
        this.B = -1L;
        this.C = 5000;
        this.D = 8000;
        this.E = 10;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "FullFeedFragmentPanel_<init>_mHandlerNet");
        this.F = transmitHandler2;
        this.G = null;
        this.H = false;
        this.I = 86400000L;
        this.f3101J = 604800000L;
        this.K = null;
        this.L = true;
        this.M = true;
        this.P = null;
        this.Q = new AtomicBoolean(false);
        this.R = new DataSetObserver() { // from class: X.0i3k
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                this.LIZ.getClass();
            }
        };
        this.S = new ARunnableS363S0100000_27(this, 42);
        this.T = null;
        this.V = null;
        this.W = 0;
        this.f3103X = 0;
        this.f3104Y = new C1289640jYV() { // from class: X.0jYU
            public int LIZ;

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStart(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                int currentItem = this.LIZIZ.mViewPager.getCurrentItem();
                this.LIZ = currentItem;
                C1289590jYQ.LIZ(type, -1, this.LIZ, this.LIZIZ.mAdapter.getItem(currentItem));
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStop(String scene) {
                boolean z2;
                int i;
                IFpsMonitorListener.DefaultImpls.onPreStop(this, scene);
                C1231970i3U c1231970i3U = this.LIZIZ;
                AbstractFeedAdapter adapter = c1231970i3U.mAdapter;
                int currentItem = c1231970i3U.mViewPager.getCurrentItem();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene);
                sb.append("_ad");
                String scene2 = StringBuilderCache.release(sb);
                List<String> list = AdFpsMonitorSceneOpt.LIZ;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                List list2 = (List) AdFpsMonitorSceneOpt.LIZIZ.getValue();
                boolean z22 = false;
                if (list2 != null && list2.contains(scene2)) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C2033507r8.LIZ;
                    Object realAdFeedFpsMonitor = linkedHashMap.get(scene2);
                    if (realAdFeedFpsMonitor == null) {
                        realAdFeedFpsMonitor = new RealAdFeedFpsMonitor(scene2);
                        linkedHashMap.put(scene2, realAdFeedFpsMonitor);
                    }
                    RealAdFeedFpsMonitor realAdFeedFpsMonitor2 = (RealAdFeedFpsMonitor) realAdFeedFpsMonitor;
                    if (realAdFeedFpsMonitor2.LIZLLL.compareAndSet(true, false)) {
                        if (currentItem >= realAdFeedFpsMonitor2.LIZJ) {
                            z2 = true;
                            i = currentItem + 1;
                        } else {
                            z2 = false;
                            i = currentItem - 1;
                        }
                        Aweme awemeLIZIZ = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 0);
                        Aweme awemeLIZIZ2 = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 1);
                        realAdFeedFpsMonitor2.LIZ(0, currentItem, awemeLIZIZ);
                        realAdFeedFpsMonitor2.LIZ(1, i, awemeLIZIZ2);
                        String type = realAdFeedFpsMonitor2.LIZ;
                        if (currentItem != realAdFeedFpsMonitor2.LIZJ) {
                            z22 = true;
                        }
                        Intrinsics.checkNotNullParameter(type, "type");
                        C1289540jYL c1289540jYLLIZ = C1289510jYI.LIZ(type);
                        Boolean boolValueOf = Boolean.valueOf(z22);
                        Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
                        c1289540jYLLIZ.LIZ(boolValueOf, "is_page_changed");
                        realAdFeedFpsMonitor2.LIZJ().stop();
                    }
                }
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStop(String type) {
                int i;
                Intrinsics.checkNotNullParameter(type, "type");
                int currentItem = this.LIZIZ.mViewPager.getCurrentItem();
                C1231970i3U c1231970i3U = this.LIZIZ;
                if (c1231970i3U.P == null) {
                    c1231970i3U.P = (IPreviewPerformanceManager) ServiceManager.getService(IPreviewPerformanceManager.class);
                }
                IPreviewPerformanceManager iPreviewPerformanceManager = this.LIZIZ.P;
                if (iPreviewPerformanceManager != null) {
                    String roomType = iPreviewPerformanceManager.getRoomType();
                    int i2 = C1289590jYQ.LIZIZ;
                    FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                    companion.getClass();
                    FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(type);
                    if (fpsMonitorLIZ != null && roomType != null) {
                        fpsMonitorLIZ.putExtra("room_type", roomType);
                    }
                    String strValueOf = String.valueOf(this.LIZIZ.P.getNetQuality());
                    companion.getClass();
                    FpsMonitor fpsMonitorLIZ2 = FpsMonitorFactory.Companion.LIZ(type);
                    if (fpsMonitorLIZ2 != null && strValueOf != null) {
                        fpsMonitorLIZ2.putExtra("net_quality", strValueOf);
                    }
                }
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ3 = FpsMonitorFactory.Companion.LIZ(type);
                if (fpsMonitorLIZ3 != null) {
                    C1670810tTI c1670810tTI = AutoNextViewModel.e;
                    Context context = this.LIZIZ.getContext();
                    c1670810tTI.getClass();
                    AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
                    if (autoNextViewModelLIZ != null) {
                        fpsMonitorLIZ3.putExtra("is_auto_slide_on", Integer.valueOf(autoNextViewModelLIZ.Zk1() ? 1 : 0));
                    }
                }
                C1289590jYQ.LIZ(type, 0, currentItem, this.LIZIZ.mAdapter.getItem(currentItem));
                if (currentItem > this.LIZ) {
                    i = currentItem + 1;
                } else {
                    i = currentItem - 1;
                }
                C1289590jYQ.LIZ(type, 1, i, this.LIZIZ.mAdapter.getItem(i));
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStart(String scene, boolean z2) {
                IFpsMonitorListener.DefaultImpls.onPreStart(this, scene, z2);
                C1231970i3U c1231970i3U = this.LIZIZ;
                AbstractFeedAdapter adapter = c1231970i3U.mAdapter;
                int currentItem = c1231970i3U.mViewPager.getCurrentItem();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene);
                sb.append("_ad");
                String scene2 = StringBuilderCache.release(sb);
                List<String> list = AdFpsMonitorSceneOpt.LIZ;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                List list2 = (List) AdFpsMonitorSceneOpt.LIZIZ.getValue();
                if (list2 != null && list2.contains(scene2)) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C2033507r8.LIZ;
                    Object realAdFeedFpsMonitor = linkedHashMap.get(scene2);
                    if (realAdFeedFpsMonitor == null) {
                        realAdFeedFpsMonitor = new RealAdFeedFpsMonitor(scene2);
                        linkedHashMap.put(scene2, realAdFeedFpsMonitor);
                    }
                    RealAdFeedFpsMonitor realAdFeedFpsMonitor2 = (RealAdFeedFpsMonitor) realAdFeedFpsMonitor;
                    if (!realAdFeedFpsMonitor2.LIZLLL.get()) {
                        realAdFeedFpsMonitor2.LIZJ = currentItem;
                        Aweme awemeLIZIZ = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 2);
                        Aweme awemeLIZIZ2 = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 1);
                        Aweme awemeLIZIZ3 = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 0);
                        if ((awemeLIZIZ != null && awemeLIZIZ.isAd()) || ((awemeLIZIZ2 != null && awemeLIZIZ2.isAd()) || (awemeLIZIZ3 != null && awemeLIZIZ3.isAd()))) {
                            realAdFeedFpsMonitor2.LIZLLL.set(true);
                            realAdFeedFpsMonitor2.LIZ(-1, currentItem, awemeLIZIZ3);
                            realAdFeedFpsMonitor2.LIZJ().start();
                        }
                    }
                }
            }
        };
        this.Z = null;
        this.H0 = false;
        this.L0 = false;
        this.P0 = false;
        this.V0 = -1;
        this.b1 = false;
        this.g1 = new ArrayList();
        this.p1 = new InterfaceC1232230i3u() { // from class: X.0i3i
            @Override // X.InterfaceC1232230i3u
            public final void LIZ(int i, int i2, boolean z2) {
                C1231970i3U.LLJLILLLLZIIL(this.LIZ, z2, i, i2);
            }
        };
        this.u1 = new InterfaceC1232230i3u() { // from class: X.07hQ
            @Override // X.InterfaceC1232230i3u
            public final void LIZ(int i, final int i2, boolean z2) {
                final C1231970i3U c1231970i3U = this.LIZ;
                if (c1231970i3U.mCheckLoadMoreListener != null) {
                    c1231970i3U.postDelayed(new Runnable() { // from class: X.07hP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1231970i3U c1231970i3U2 = c1231970i3U;
                            if (c1231970i3U2.mCheckLoadMoreListener != null && c1231970i3U2.mCurIndex < c1231970i3U2.mAdapter.getCount() - c1231970i3U.LLLIILIL()) {
                                C1231970i3U c1231970i3U3 = c1231970i3U;
                                if (c1231970i3U3.mCurIndex >= c1231970i3U3.mAdapter.getCount() - i2) {
                                    c1231970i3U.mCheckLoadMoreListener.VE();
                                }
                            }
                        }
                    }, i);
                }
            }
        };
        this.v1 = null;
        this.x1 = 0;
        this.y1 = false;
        this.C1 = false;
        this.H1 = 0;
        this.L1 = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1023630cdS
    public void onItemInserted(List<Aweme> list, int i) {
        super.onItemInserted(list, i);
        this.P0 = true;
    }

    public final void LLLLLLL(List<Aweme> list, boolean z) {
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS8S0210000_27(this, list, z, 0), "TASK_ADD_MEDIA"));
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void deleteAwemeAtPos(int i, Aweme aweme) {
        super.deleteAwemeAtPos(i, aweme);
        InterfaceC1964307fy interfaceC1964307fy = this.mDeleteItemListener;
        if (interfaceC1964307fy != null && aweme != null) {
            interfaceC1964307fy.deleteItem(aweme.getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1068720doB
    public final void onItemDeleteFailed(Exception exc, C0LNP c0lnp) {
        if (!isViewValid()) {
            return;
        }
        final Activity activity = getActivity();
        if (!C813750VpK.LIZ(activity, exc, new SingleObserver() { // from class: X.07q8
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(Object obj) throws JSONException {
                C1231970i3U c1231970i3U = this.b;
                C21629419e5 c21629419e5 = c1231970i3U.U;
                if (c21629419e5 != null) {
                    c1231970i3U.handleVideoEvent(c21629419e5);
                    this.b.U = null;
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                if (activity != null) {
                    DmtToast.makeNeutralToast(this.b.getActivity(), R.string.__res_0x7f11232c).show();
                }
            }
        })) {
            C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f11232c);
        }
    }

    public void onRefreshResult(List<Aweme> list, boolean z) {
        int size;
        if ("homepage_hot".equals(getEventType())) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_hot");
            if (ListUtils.isEmpty(list)) {
                size = 0;
            } else {
                size = list.size();
            }
            interfaceC20123613hnLIZJ.LJII(size);
        }
        LLLLL(list, z);
    }

    public final boolean LLJZ(Aweme aweme, List list) {
        boolean zEquals;
        if (aweme == null) {
            return false;
        }
        boolean zEquals2 = "homepage_familiar".equals(getEventType());
        boolean zIsAwemeFromRecommend = FamiliarTabService.INSTANCE.isAwemeFromRecommend(aweme);
        if (C21629519e6.LJJLIIIJLJLI(aweme) && !aweme.isFamiliarGroup()) {
            List<String> listLJI = C21621719cq.LJI(aweme);
            if (((ArrayList) listLJI).size() > 0 && !CollectionsKt___CollectionsKt.intersect(listLJI, list).isEmpty()) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else {
            if (!TextUtils.isEmpty(aweme.getStoryWrappedAwemeId())) {
                return false;
            }
            zEquals = TextUtils.equals(aweme.getAid(), (CharSequence) list.get(0));
        }
        if (zEquals2) {
            if (!zEquals || !zIsAwemeFromRecommend) {
                return false;
            }
            return true;
        }
        return zEquals;
    }

    public final void LLLLLLLLL(List<Aweme> list, boolean z) {
        int size;
        if (C20058113Tk.LJIIIZ() && !C1232350i46.LIZ.LJIIIIZZ() && !CollectionUtils.isEmpty(list)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("full addMedias:");
            if (list == null) {
                size = -1;
            } else {
                size = list.size();
            }
            sb.append(size);
            StringBuilderCache.release(sb);
            boolean z2 = !z;
            C13S7.LIZ(this.mPlaySceneID, getEventType(), list, z2, z2);
        }
        VideoCoverPreloader.LIZJ().LIZ(getSimKitSceneID(), list, !z);
    }

    public final void LLLLLLLZIL(List<? extends Aweme> list, boolean z) {
        DmtStatusView statusViewSafely;
        InterfaceC1232190i3q interfaceC1232190i3q;
        if (this.mAdapter == null) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            this.b1 = true;
        }
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (z && (interfaceC1232190i3q = abstractFeedAdapter.h) != null) {
            interfaceC1232190i3q.LIZ();
        }
        abstractFeedAdapter.setData(list);
        Lazy lazy = FeedEmptyErrorShowAB.LIZ;
        if (((Boolean) FeedEmptyErrorShowAB.LIZ.getValue()).booleanValue() && (statusViewSafely = getStatusViewSafely(false)) != null && list != null && list.size() > 0 && statusViewSafely.isShowingEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAdapterData feed_show_empty_error ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
            ALog.i("BaseListFragmentPanel", StringBuilderCache.release(sb));
            Ensure.ensureNotReachHere(new Throwable(), "feed_show_empty_error");
            statusViewSafely.reset();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1068720doB
    public final void onItemDeleteSuccess(String str, C0LNP c0lnp) {
        if (!isViewValid()) {
            return;
        }
        boolean zLJJJJLL = C21629519e6.LJJJJLL(getCurrentAweme());
        if (!isStoryListItemDelete() || (!TextUtils.isEmpty(str) && str.startsWith("story_"))) {
            InterfaceC1964307fy interfaceC1964307fy = this.mDeleteItemListener;
            if (interfaceC1964307fy != null && interfaceC1964307fy.deleteItem(str)) {
                onPageSelected();
            } else {
                if (c0lnp != null) {
                    c0lnp.LIZ(getActivity());
                    return;
                }
                return;
            }
        }
        if ((c0lnp == null || !c0lnp.LIZ(getActivity())) && zLJJJJLL) {
            IExternalService.Companion.getOrDefault().infoService().uiKitService().showToast(getActivity(), R.string.__res_0x7f112339);
        }
        super.onItemDeleteSuccess(str, c0lnp);
    }

    public final List<Aweme> LLLIIL(InterfaceC787010UnI interfaceC787010UnI, List<Aweme> list) {
        List<Aweme> mutableList;
        FeedCacheLoader.LIZ.getClass();
        if (FeedCacheLoader.LJIIJ()) {
            FeedCacheLiveStatusHelper.LIZ.getClass();
            if ((FeedCacheLiveStatusHelper.LIZ() == 1 || FeedCacheLiveStatusHelper.LIZ() == 2 || FeedCacheLiveStatusHelper.LIZ() == 3) && isRecommendFeed()) {
                if (FeedCacheLiveStatusHelper.LJ && list != null && !list.isEmpty()) {
                    String strLJFF = FeedCacheLoader.LJFF();
                    if (strLJFF != null && strLJFF.length() > 0) {
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                        String aid = mutableList.get(0).getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        if (StringsKt__StringsKt.contains$default((CharSequence) strLJFF, (CharSequence) aid, false, 2, (Object) null)) {
                            mutableList.remove(0);
                        }
                    } else {
                        FeedCacheLiveStatusHelper.LJ = false;
                        mutableList = list;
                    }
                } else {
                    mutableList = list;
                }
                if (interfaceC787010UnI != null && mutableList != null && list != null && list.size() > 0 && mutableList.size() < list.size()) {
                    Aweme aweme = list.get(0);
                    if (FeedCacheLoader.LJIIJ() && ((FeedCacheLiveStatusHelper.LIZ() == 1 || FeedCacheLiveStatusHelper.LIZ() == 2 || FeedCacheLiveStatusHelper.LIZ() == 3) && !FeedCacheLiveStatusHelper.LIZLLL && isRecommendFeed() && aweme != null)) {
                        BehaviorSubject behaviorSubjectLIZIZ = FeedCacheLiveStatusHelper.LIZIZ(interfaceC787010UnI, aweme);
                        if (behaviorSubjectLIZIZ != null) {
                            this.V = behaviorSubjectLIZIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19(this, 132), new AConsumerS106S0100000_19(this, 133));
                        }
                        FeedCacheLiveStatusHelper.LIZLLL = true;
                    }
                }
                return mutableList;
            }
        }
        return list;
    }

    public final void LLLLIILL(int i, String uid) {
        Aweme story;
        List<StoryStruct> storyList;
        List<StoryStruct> storyList2;
        StoryStruct storyStruct;
        if (!CollectionUtils.isEmpty(this.mAdapter.getItems()) && !TextUtils.isEmpty(uid)) {
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            abstractFeedAdapter.getClass();
            Intrinsics.checkNotNullParameter(uid, "uid");
            List<Aweme> items = abstractFeedAdapter.getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (TextUtils.equals(uid, ((Aweme) obj).getAuthorUid())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                RelationDynamicLabel relationLabel = aweme.getRelationLabel();
                if (relationLabel != null && relationLabel.getMarkFriendLabelStatus() == 0) {
                    aweme.setNeedMarkFriend(false);
                    RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
                    if (relationLabel2 != null) {
                        relationLabel2.setMarkFriendLabelStatus(i);
                    }
                    z = true;
                }
                if (!AggregatedPlayerRefactorExperiment.LJFF() && aweme.isStory()) {
                    StoryGroupStruct storyGroup = aweme.getStoryGroup();
                    if (storyGroup != null && (storyList2 = storyGroup.getStoryList()) != null && (storyStruct = (StoryStruct) CollectionsKt___CollectionsKt.firstOrNull((List) storyList2)) != null) {
                        story = storyStruct.getStory();
                    } else {
                        story = null;
                    }
                    StoryGroupStruct storyGroupStructAU0 = abstractFeedAdapter.f9768J.AU0(story);
                    if (storyGroupStructAU0 != null && (storyList = storyGroupStructAU0.getStoryList()) != null) {
                        Iterator<T> it2 = storyList.iterator();
                        while (it2.hasNext()) {
                            Aweme story2 = ((StoryStruct) it2.next()).getStory();
                            if (story2 != null) {
                                story2.setNeedMarkFriend(false);
                                RelationDynamicLabel relationLabel3 = story2.getRelationLabel();
                                if (relationLabel3 != null) {
                                    relationLabel3.setMarkFriendLabelStatus(i);
                                }
                                z = true;
                            }
                        }
                    }
                }
            }
            if (z) {
                abstractFeedAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void LLLLLZIL(final int i, final int i2) {
        if (i == 0) {
            return;
        }
        if (i == 1 && this.K.LIZ == 2) {
            return;
        }
        if (i == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = OfflineKevaUtils.LIZ;
            if (jCurrentTimeMillis - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("offline_guide_cache_dialog", 0L) >= this.I) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("offline_guide_cache_no_open", 0) >= 1 && System.currentTimeMillis() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("offline_guide_cache_dialog", 0L) < this.f3101J) {
                    return;
                }
            } else {
                return;
            }
        } else if (i == 2) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Lazy lazy2 = OfflineKevaUtils.LIZ;
            if (jCurrentTimeMillis2 - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("offline_guide_use_dialog", 0L) < this.I) {
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("offline_guide_use_next_time", 0) >= 2 && System.currentTimeMillis() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("offline_guide_use_dialog", 0L) < this.f3101J) {
                return;
            }
        }
        if (this.G == null) {
            OfflineModeGuideDialog offlineModeGuideDialogCreateSettingDialog = OfflineModeGuideDialog.createSettingDialog();
            this.G = offlineModeGuideDialogCreateSettingDialog;
            Activity activityP = getActivityP();
            Objects.requireNonNull(activityP);
            offlineModeGuideDialogCreateSettingDialog.setFeedDetailContext(activityP);
        }
        this.H = true;
        if (i == 1) {
            Lazy lazy3 = OfflineKevaUtils.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("offline_guide_cache_dialog", System.currentTimeMillis());
        } else if (i == 2) {
            Lazy lazy4 = OfflineKevaUtils.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("offline_guide_use_dialog", System.currentTimeMillis());
        }
        this.F.postDelayed(new Runnable() { // from class: X.0WOa
            @Override // java.lang.Runnable
            public final void run() {
                C1231970i3U c1231970i3U = this.a;
                int i3 = i2;
                int i4 = i;
                OfflineModeGuideDialog offlineModeGuideDialog = c1231970i3U.G;
                if (!offlineModeGuideDialog.isDialogShowing(offlineModeGuideDialog, i3, i4)) {
                    try {
                        if (!c1231970i3U.G.isAdded()) {
                            c1231970i3U.G.showNow(c1231970i3U.getChildFragmentManager(), "bottom_use_dialog");
                            if (i4 == 2) {
                                c1231970i3U.G.setBtnStatusForVideo();
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.ful1", "lam9offmod1gui3", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }, 1000L);
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
        boolean z2;
        if (!isViewValid()) {
            return;
        }
        LLLZI(list);
        AdBitrateSetStrategy adBitrateSetStrategy = AdBitrateSetStrategy.LIZ;
        AdBitrateSetStrategy.LIZ(list);
        this.mISwipeRefresh.setRefreshing(false);
        if (!z && !this.b) {
            if (getUserVisibleHint() && getActivity() != null && isUnderMainTab()) {
                DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11226e).show();
                if (this.mViewPager.getCurrentItem() > 1) {
                    this.mViewPager.LJJIL(0, false);
                    return;
                } else {
                    this.mViewPager.setCurrentItemWithDefaultVelocity(0);
                    return;
                }
            }
            return;
        }
        if (this.b && !CollectionUtils.isEmpty(list) && this.mAdapter.getCount() != list.size()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mWillPageChangeByPreLoad = z2;
        int count = this.mAdapter.getCount();
        if (this.mAdapter != null) {
            C938320aPr.LIZIZ.LIZLLL(38, list);
        }
        LLLLLLLZIL(list, false);
        if (PlayerSettingCenter.INSTANCE.getAddAllMediaListWhenUpdateLatest()) {
            LLLLLLL(list, false);
        } else {
            int count2 = this.mAdapter.getCount();
            if (count < count2 && list != null && list.size() >= count2) {
                LLLLLLL(list.subList(count, count2), true);
            } else if (PlayerSettingCenter.getAddPreloadMediaForDefault()) {
                LLLLLLL(list, false);
            }
        }
        if (this.b) {
            return;
        }
        TimonTransmit.android_view_View_post(this.mViewPager, new Runnable() { // from class: X.07hH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1231970i3U c1231970i3U = this.a;
                VerticalViewPager verticalViewPager = c1231970i3U.mViewPager;
                if (verticalViewPager != null) {
                    c1231970i3U.mCurIndex = 0;
                    c1231970i3U.mSetItem = true;
                    verticalViewPager.LJJIL(0, false);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0i3k] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0jYU] */
    public C1231970i3U(String str, int i) {
        super(str, i);
        this.d = true;
        this.e = Boolean.FALSE;
        this.f = -1;
        this.g = 0;
        this.j = null;
        this.k = 0;
        this.f3105m = null;
        this.n = null;
        this.o = -1L;
        this.p = -1L;
        this.q = true;
        this.r = false;
        this.s = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FullFeedFragmentPanel_<init>_mMainHandler");
        this.f3106t = transmitHandler;
        this.u = false;
        this.v = false;
        this.w = 7;
        this.y = new AtomicBoolean(false);
        this.z = false;
        this.A = "";
        this.B = -1L;
        this.C = 5000;
        this.D = 8000;
        this.E = 10;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "FullFeedFragmentPanel_<init>_mHandlerNet");
        this.F = transmitHandler2;
        this.G = null;
        this.H = false;
        this.I = 86400000L;
        this.f3101J = 604800000L;
        this.K = null;
        this.L = true;
        this.M = true;
        this.P = null;
        this.Q = new AtomicBoolean(false);
        this.R = new DataSetObserver() { // from class: X.0i3k
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                this.LIZ.getClass();
            }
        };
        this.S = new ARunnableS363S0100000_27(this, 42);
        this.T = null;
        this.V = null;
        this.W = 0;
        this.f3103X = 0;
        this.f3104Y = new C1289640jYV() { // from class: X.0jYU
            public int LIZ;

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStart(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                int currentItem = this.LIZIZ.mViewPager.getCurrentItem();
                this.LIZ = currentItem;
                C1289590jYQ.LIZ(type, -1, this.LIZ, this.LIZIZ.mAdapter.getItem(currentItem));
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStop(String scene) {
                boolean z2;
                int i2;
                IFpsMonitorListener.DefaultImpls.onPreStop(this, scene);
                C1231970i3U c1231970i3U = this.LIZIZ;
                AbstractFeedAdapter adapter = c1231970i3U.mAdapter;
                int currentItem = c1231970i3U.mViewPager.getCurrentItem();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene);
                sb.append("_ad");
                String scene2 = StringBuilderCache.release(sb);
                List<String> list = AdFpsMonitorSceneOpt.LIZ;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                List list2 = (List) AdFpsMonitorSceneOpt.LIZIZ.getValue();
                boolean z22 = false;
                if (list2 != null && list2.contains(scene2)) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C2033507r8.LIZ;
                    Object realAdFeedFpsMonitor = linkedHashMap.get(scene2);
                    if (realAdFeedFpsMonitor == null) {
                        realAdFeedFpsMonitor = new RealAdFeedFpsMonitor(scene2);
                        linkedHashMap.put(scene2, realAdFeedFpsMonitor);
                    }
                    RealAdFeedFpsMonitor realAdFeedFpsMonitor2 = (RealAdFeedFpsMonitor) realAdFeedFpsMonitor;
                    if (realAdFeedFpsMonitor2.LIZLLL.compareAndSet(true, false)) {
                        if (currentItem >= realAdFeedFpsMonitor2.LIZJ) {
                            z2 = true;
                            i2 = currentItem + 1;
                        } else {
                            z2 = false;
                            i2 = currentItem - 1;
                        }
                        Aweme awemeLIZIZ = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 0);
                        Aweme awemeLIZIZ2 = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 1);
                        realAdFeedFpsMonitor2.LIZ(0, currentItem, awemeLIZIZ);
                        realAdFeedFpsMonitor2.LIZ(1, i2, awemeLIZIZ2);
                        String type = realAdFeedFpsMonitor2.LIZ;
                        if (currentItem != realAdFeedFpsMonitor2.LIZJ) {
                            z22 = true;
                        }
                        Intrinsics.checkNotNullParameter(type, "type");
                        C1289540jYL c1289540jYLLIZ = C1289510jYI.LIZ(type);
                        Boolean boolValueOf = Boolean.valueOf(z22);
                        Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
                        c1289540jYLLIZ.LIZ(boolValueOf, "is_page_changed");
                        realAdFeedFpsMonitor2.LIZJ().stop();
                    }
                }
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStop(String type) {
                int i2;
                Intrinsics.checkNotNullParameter(type, "type");
                int currentItem = this.LIZIZ.mViewPager.getCurrentItem();
                C1231970i3U c1231970i3U = this.LIZIZ;
                if (c1231970i3U.P == null) {
                    c1231970i3U.P = (IPreviewPerformanceManager) ServiceManager.getService(IPreviewPerformanceManager.class);
                }
                IPreviewPerformanceManager iPreviewPerformanceManager = this.LIZIZ.P;
                if (iPreviewPerformanceManager != null) {
                    String roomType = iPreviewPerformanceManager.getRoomType();
                    int i22 = C1289590jYQ.LIZIZ;
                    FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                    companion.getClass();
                    FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(type);
                    if (fpsMonitorLIZ != null && roomType != null) {
                        fpsMonitorLIZ.putExtra("room_type", roomType);
                    }
                    String strValueOf = String.valueOf(this.LIZIZ.P.getNetQuality());
                    companion.getClass();
                    FpsMonitor fpsMonitorLIZ2 = FpsMonitorFactory.Companion.LIZ(type);
                    if (fpsMonitorLIZ2 != null && strValueOf != null) {
                        fpsMonitorLIZ2.putExtra("net_quality", strValueOf);
                    }
                }
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ3 = FpsMonitorFactory.Companion.LIZ(type);
                if (fpsMonitorLIZ3 != null) {
                    C1670810tTI c1670810tTI = AutoNextViewModel.e;
                    Context context = this.LIZIZ.getContext();
                    c1670810tTI.getClass();
                    AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
                    if (autoNextViewModelLIZ != null) {
                        fpsMonitorLIZ3.putExtra("is_auto_slide_on", Integer.valueOf(autoNextViewModelLIZ.Zk1() ? 1 : 0));
                    }
                }
                C1289590jYQ.LIZ(type, 0, currentItem, this.LIZIZ.mAdapter.getItem(currentItem));
                if (currentItem > this.LIZ) {
                    i2 = currentItem + 1;
                } else {
                    i2 = currentItem - 1;
                }
                C1289590jYQ.LIZ(type, 1, i2, this.LIZIZ.mAdapter.getItem(i2));
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStart(String scene, boolean z2) {
                IFpsMonitorListener.DefaultImpls.onPreStart(this, scene, z2);
                C1231970i3U c1231970i3U = this.LIZIZ;
                AbstractFeedAdapter adapter = c1231970i3U.mAdapter;
                int currentItem = c1231970i3U.mViewPager.getCurrentItem();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene);
                sb.append("_ad");
                String scene2 = StringBuilderCache.release(sb);
                List<String> list = AdFpsMonitorSceneOpt.LIZ;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                List list2 = (List) AdFpsMonitorSceneOpt.LIZIZ.getValue();
                if (list2 != null && list2.contains(scene2)) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C2033507r8.LIZ;
                    Object realAdFeedFpsMonitor = linkedHashMap.get(scene2);
                    if (realAdFeedFpsMonitor == null) {
                        realAdFeedFpsMonitor = new RealAdFeedFpsMonitor(scene2);
                        linkedHashMap.put(scene2, realAdFeedFpsMonitor);
                    }
                    RealAdFeedFpsMonitor realAdFeedFpsMonitor2 = (RealAdFeedFpsMonitor) realAdFeedFpsMonitor;
                    if (!realAdFeedFpsMonitor2.LIZLLL.get()) {
                        realAdFeedFpsMonitor2.LIZJ = currentItem;
                        Aweme awemeLIZIZ = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 2);
                        Aweme awemeLIZIZ2 = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 1);
                        Aweme awemeLIZIZ3 = RealAdFeedFpsMonitor.LIZIZ(adapter, z2, currentItem, 0);
                        if ((awemeLIZIZ != null && awemeLIZIZ.isAd()) || ((awemeLIZIZ2 != null && awemeLIZIZ2.isAd()) || (awemeLIZIZ3 != null && awemeLIZIZ3.isAd()))) {
                            realAdFeedFpsMonitor2.LIZLLL.set(true);
                            realAdFeedFpsMonitor2.LIZ(-1, currentItem, awemeLIZIZ3);
                            realAdFeedFpsMonitor2.LIZJ().start();
                        }
                    }
                }
            }
        };
        this.Z = null;
        this.H0 = false;
        this.L0 = false;
        this.P0 = false;
        this.V0 = -1;
        this.b1 = false;
        this.g1 = new ArrayList();
        this.p1 = new InterfaceC1232230i3u() { // from class: X.0i3i
            @Override // X.InterfaceC1232230i3u
            public final void LIZ(int i2, int i22, boolean z2) {
                C1231970i3U.LLJLILLLLZIIL(this.LIZ, z2, i2, i22);
            }
        };
        this.u1 = new InterfaceC1232230i3u() { // from class: X.07hQ
            @Override // X.InterfaceC1232230i3u
            public final void LIZ(int i2, final int i22, boolean z2) {
                final C1231970i3U c1231970i3U = this.LIZ;
                if (c1231970i3U.mCheckLoadMoreListener != null) {
                    c1231970i3U.postDelayed(new Runnable() { // from class: X.07hP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1231970i3U c1231970i3U2 = c1231970i3U;
                            if (c1231970i3U2.mCheckLoadMoreListener != null && c1231970i3U2.mCurIndex < c1231970i3U2.mAdapter.getCount() - c1231970i3U.LLLIILIL()) {
                                C1231970i3U c1231970i3U3 = c1231970i3U;
                                if (c1231970i3U3.mCurIndex >= c1231970i3U3.mAdapter.getCount() - i22) {
                                    c1231970i3U.mCheckLoadMoreListener.VE();
                                }
                            }
                        }
                    }, i2);
                }
            }
        };
        this.v1 = null;
        this.x1 = 0;
        this.y1 = false;
        this.C1 = false;
        this.H1 = 0;
        this.L1 = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LIZLLL("full_feed_fragment_panel_view_created_duration", false);
        }
        super.onViewCreated(view, bundle);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
        this.N = view;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String channel = appContextManager.getChannel();
        if (channel.equals("douyin_outer_abtest") || channel.equals("douyin_outer_test") || channel.equals("release_test") || (appContextManager.isHotsoon() && channel.startsWith("outer_test"))) {
            this.f3102O = true;
        }
        Activity activity = getActivity();
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            C2002107m4.Yk1(fragmentActivity, fragmentActivity, new InterfaceC2137908Ja() { // from class: X.0i41
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    Fragment fragment;
                    if (this.a.getActivity() instanceof AmeActivity) {
                        C1231970i3U c1231970i3U = this.a;
                        if (!c1231970i3U.d) {
                            ((AmeActivity) c1231970i3U.getActivity()).tryRemoveDeeplinkBackView();
                        }
                    }
                    C1231970i3U c1231970i3U2 = this.a;
                    if (c1231970i3U2.mPageResumed) {
                        c1231970i3U2.LLJZIJLIL(aweme);
                    }
                    C1231970i3U c1231970i3U3 = this.a;
                    c1231970i3U3.d = false;
                    if (aweme != null && C0W45.LIZLLL() && (fragment = c1231970i3U3.getFragment()) != null && (fragment.getParentFragment() instanceof InterfaceC2209291BSa)) {
                        fragment.getParentFragment();
                    }
                    C1231970i3U c1231970i3U4 = this.a;
                    if (c1231970i3U4.j != null || c1231970i3U4.f3102O) {
                        if (!C1975207hj.LIZ(aweme) && !PureCardModeExtentsions.LIZ(aweme, this.a.param)) {
                            final C1231970i3U c1231970i3U5 = this.a;
                            if (c1231970i3U5.f3102O) {
                                c1231970i3U5.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1231970i3U5.N, R.id.igy);
                                c1231970i3U5.f3102O = false;
                            }
                            c1231970i3U5.j.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1231970i3U5.j, new View.OnClickListener() { // from class: X.0XVm
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ViewEventTracker.onViewClick(view2);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view2);
                                    } else {
                                        OperateMonitor.onClick(view2, ViewOnClickListenerC854030XVm.class.getName());
                                        LIZ(this, view2);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC854030XVm viewOnClickListenerC854030XVm, View view2) {
                                    boolean z;
                                    String strLIZIZ;
                                    c1231970i3U5.getActivityP();
                                    if ((ReplayUploadExp.LIZ() & 64) != 0 && ReplaySdkExp.LIZ()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    String simpleName = null;
                                    if (z) {
                                        C851880XNf c851880XNf = C851880XNf.LIZJ;
                                        C0KUT c0kut = C0KUT.LIZ;
                                        C851880XNf.LIZJ(c851880XNf, new C0XNY(c0kut));
                                        C851880XNf.LIZLLL(new C0XNV(c0kut, c1231970i3U5.getEventType(), null, 0L, 12), null);
                                    }
                                    c1231970i3U5.getClass();
                                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                    C854040XVn c854040XVn = TestFeedBackSettings.LIZ;
                                    boolean zIsLogin = AccountProxyService.userService().isLogin();
                                    C854040XVn c854040XVn2 = (C854040XVn) TestFeedBackSettings.LIZIZ.getValue();
                                    if (!zIsLogin ? (strLIZIZ = c854040XVn2.LIZIZ()) == null : (strLIZIZ = c854040XVn2.LIZ()) == null) {
                                        strLIZIZ = "aweme://webview/?url=https://helpdesk.bytedance.com/sites/standalone/helpcenter/feedback/index.html?biz_id=12&feedback_source=helpcenter_btn&hide_feedback_title_bar_back=0&source=&test=&theme=&hide_nav_bar=1&should_full_screen=&experimental_adjust_pan=&experimental_fix_status_bar=&disableBounces=1";
                                    }
                                    SmartRouter.buildRoute(applicationContext, strLIZIZ).open();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(viewOnClickListenerC854030XVm.toString());
                                            sb.append(',');
                                            if (view2 != null) {
                                                simpleName = view2.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.FullFeedFragmentPanel$3", "com_ss_android_ugc_aweme_feed_panel_FullFeedFragmentPanel$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        } else {
                            LinearLayout linearLayout = this.a.j;
                            if (linearLayout != null) {
                                linearLayout.setVisibility(8);
                            }
                        }
                    }
                    FragmentActivity fragmentActivityLLLIL = this.a.LLLIL();
                    if (fragmentActivityLLLIL != null) {
                        C1970907h2.LIZ(fragmentActivityLLLIL).clearData();
                    }
                }
            });
        }
        this.mRefreshLayout.setEnableDeltaX(true);
        this.mISwipeRefresh = new C1018000cUN(this.mRefreshLayout);
        this.mViewPager.LJIIJ(new C1EY0() { // from class: X.0i4F
            public boolean a;
            public int b = -1;
            public int c = -1;

            @Override // X.C1EY0
            public final void LJLILLLLZI(int i) {
                C1231970i3U c1231970i3U = this.d;
                c1231970i3U.mSelectedAweme = c1231970i3U.mAdapter.getItem(i);
                EventBusWrapper.post(new C871930Y2i(10));
            }

            @Override // X.C1EY0
            public final boolean isEnabledFromBiz(int i) {
                ViewPagerOnPageSelectedOpt viewPagerOnPageSelectedOpt = ViewPagerOnPageSelectedOpt.LIZ;
                Aweme item = this.d.mAdapter.getItem(i);
                String eventType = this.d.getEventType();
                boolean zIsInMainPage = this.d.isInMainPage();
                viewPagerOnPageSelectedOpt.getClass();
                return ViewPagerOnPageSelectedOpt.LIZIZ(item, eventType, zIsInMainPage);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                C1231970i3U c1231970i3U = this.d;
                c1231970i3U.g = i;
                if (i == 1) {
                    this.a = false;
                } else {
                    if (i != 0) {
                        return;
                    }
                    if (this.b != c1231970i3U.mViewPager.getCurrentItem()) {
                        EventBusWrapper.post(new Object() { // from class: X.0i4H
                        });
                    }
                    this.b = this.d.mViewPager.getCurrentItem();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                int i2;
                Fragment fragment;
                int i3;
                if (!isEnabledFromBiz(i)) {
                    EventBusWrapper.post(new C871930Y2i(10));
                }
                C1231970i3U c1231970i3U = this.d;
                Aweme item = c1231970i3U.mAdapter.getItem(c1231970i3U.mViewPager.getCurrentItem());
                C202371140g c202371140g = C202371140g.LIZ;
                if (item != null && item.getAid() != null) {
                    int i4 = C202371140g.LIZJ;
                    if (i > i4) {
                        C202371140g.LIZIZ("video_slide", null);
                        C202371140g.LIZJ = i;
                    } else if (i + 1 == i4) {
                        C202371140g.LIZJ(c202371140g, "video_slide", 0L, null, 6);
                    } else {
                        C202371140g.LIZIZ.remove("video_slide");
                    }
                }
                C1231970i3U c1231970i3U2 = this.d;
                int i5 = this.c;
                c1231970i3U2.getClass();
                if (C0W45.LIZLLL() && (fragment = c1231970i3U2.getFragment()) != null && (fragment.getParentFragment() instanceof InterfaceC2209291BSa) && fragment.getParentFragment() != null && !C1975207hj.LIZ(item) && (i3 = C0W45.LIZ) < 6 && i > i5 && i3 <= 6) {
                    C0W45.LIZ = i3 + 1;
                }
                this.c = i;
                C1231970i3U c1231970i3U3 = this.d;
                if (i > c1231970i3U3.W && (i2 = c1231970i3U3.f3103X) < 50) {
                    int i6 = i2 + 1;
                    c1231970i3U3.f3103X = i6;
                    if (i6 == 50) {
                        EventBusWrapper.post(new Object() { // from class: X.0i4I
                        });
                    }
                }
                if (C1975207hj.LIZ(item)) {
                    EventBusWrapper.post(new Object() { // from class: X.0UE2
                    });
                }
                C1231970i3U c1231970i3U4 = this.d;
                c1231970i3U4.f = Math.max(c1231970i3U4.f, i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C1231970i3U c1231970i3U = this.d;
                if (!this.a) {
                    this.a = true;
                    c1231970i3U.getCurrentAweme();
                    final String eventType = this.d.getEventType();
                    this.d.getPageType();
                    final C1231970i3U c1231970i3U2 = this.d;
                    EventBusWrapper.post(new Object(eventType, c1231970i3U2) { // from class: X.0i4G
                        public final BaseListFragmentPanel LIZ;

                        {
                            Intrinsics.checkNotNullParameter(eventType, "mEventType");
                            this.LIZ = c1231970i3U2;
                        }
                    });
                }
            }
        });
        Task.callInBackground(new ACallableS414S0100000_27(this, 14));
        this.mAdapter.registerDataSetObserver(this.R);
        this.mLoadMoreLayout.LJIIIZ();
        LoadMoreFrameLayout loadMoreFrameLayout = this.mLoadMoreLayout;
        VerticalViewPager verticalViewPager = this.mViewPager;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.mRefreshLayout;
        loadMoreFrameLayout.c = verticalViewPager;
        loadMoreFrameLayout.d = feedSwipeRefreshLayout;
        loadMoreFrameLayout.setLabel("main_feed");
        this.mViewPager.setContentDescription(getContext().getString(R.string.__res_0x7f11b696));
        C215293197g c215293197g = C215293197g.LIZIZ;
        if (c215293197g.LJJIIJ().isEnable()) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZJ(c215293197g.LJJIIJ());
        }
        final DialogShowingManager dialogShowingManager = this.mDialogShowingManager;
        new DialogShowingManager.OnGuideShowingListener(this, dialogShowingManager) { // from class: X.13pN
            public final IBaseListFragmentPanel a;

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                this.a.hideSharePanelGuide();
            }

            {
                Intrinsics.checkNotNullParameter(this, "panel");
                Intrinsics.checkNotNullParameter(dialogShowingManager, "dialogShowingManager");
                this.a = this;
            }
        };
        if (LLLIL() != null) {
            this.Z = AbstractC21647719h2.Ql1(LLLIL());
            this.Z.ql1(AnonymousClass0857.LIZ(LLLIL(), getFragment()), new AObserverS257S0100000_27(this, 4));
        }
        String eventType = getEventType();
        new C1232180i3p();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        AutoRefreshType type = AutoRefreshType.NONE;
        Intrinsics.checkNotNullParameter(type, "type");
        C556160Lkp.LIZ.LJFF(C08CP.LIZ(new AObjectS297S0100000_4(this, 6)), new AObjectS161S0100000_23(this, 63));
        LLJZIJLIL(null);
        if (c1259950imc.LJ) {
            c1259950imc.LJI("full_feed_fragment_panel_view_created_duration", false);
        }
        if (WeakNetUISwitchABNew.LIZ()) {
            this.mQPlayVM.z.observe(getFragment(), new AObserverS257S0100000_27(this, 2));
        }
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List<Aweme> list, boolean z) {
        Aweme aweme;
        boolean z2;
        boolean z3;
        boolean z4;
        Aweme item;
        C938320aPr c938320aPr = C938320aPr.LIZIZ;
        c938320aPr.LIZLLL(36, list);
        if (!isViewValid()) {
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            if (abstractFeedAdapter != null && (item = abstractFeedAdapter.getItem(0)) != null) {
                item.setDeleteWhenLoadMoreOnRecommendPage(false);
            }
            CrashlyticsWrapper.log(4, "FeedFetchModel", "FullFeedFragmentPanel receive onLoadMoreResult,but invalid");
            return;
        }
        AdBitrateSetStrategy adBitrateSetStrategy = AdBitrateSetStrategy.LIZ;
        AdBitrateSetStrategy.LIZ(list);
        this.mISwipeRefresh.setRefreshing(false);
        this.mAdapter.f9770t = z;
        LLLZI(list);
        LoadMoreFrameLayout loadMoreFrameLayout = this.mLoadMoreLayout;
        boolean z5 = loadMoreFrameLayout.E;
        if (!z && !this.b) {
            LLLLJI();
            this.mLoadMoreLayout.LJIIJJI();
        } else {
            loadMoreFrameLayout.LJIIIZ();
        }
        if (this.p != -1) {
            LLLLLL(2, "success", list);
        }
        final Aweme item2 = this.mAdapter.getItem(this.mViewPager.getCurrentItem());
        if (item2 != null) {
            C435501fy.LIZ.getClass();
            if (C435501fy.LIZIZ || this.s) {
                ThreadPoolHelper.getIOExecutor().execute(new ARunnableS146S0200000_4(this, item2, 3));
            }
        }
        final int iLJIIL = C21629519e6.LJIIL(item2, list);
        if (this.q) {
            this.q = false;
        }
        int count = this.mAdapter.getCount();
        if (!list.isEmpty()) {
            aweme = list.get(0);
        } else {
            aweme = null;
        }
        if (aweme != null && aweme.isDeleteWhenLoadMoreOnRecommendPage() && AwemeShrinkExperiment.LIZIZ() && list.size() < count) {
            this.mIsDeleteAwemeLoadMore = true;
            aweme.setDeleteWhenLoadMoreOnRecommendPage(false);
        }
        if (this.mAdapter != null) {
            c938320aPr.LIZLLL(37, list);
        }
        LLLLLLLZIL(list, false);
        int count2 = this.mAdapter.getCount();
        if (count < count2 && list.size() >= count2) {
            LLLLLLL(list.subList(count, count2), true);
        } else if (C1020780cYr.LIZIZ && AwemeShrinkExperiment.LIZIZ()) {
            if (((Boolean) AwemeShrinkPreloadPlan.LIZ.getValue()).booleanValue()) {
                int iMin = Math.min(list.size(), C1020780cYr.LIZJ);
                if (iMin > 0) {
                    LLLLLLL(list.subList(list.size() - iMin, list.size()), true);
                }
            } else {
                LLLLLLL(list, false);
            }
        } else if (PlayerSettingCenter.getAddPreloadMediaForDefault()) {
            LLLLLLL(list, false);
        }
        if (!((ArrayList) this.g1).isEmpty()) {
            ArrayList arrayList = new ArrayList(this.g1);
            ((ArrayList) this.g1).clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Aweme aweme2 = (Aweme) pair.first;
                Integer num = (Integer) pair.second;
                String str = BaseListFragmentPanel.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pendingAddAwemeList insert aid:");
                sb.append(aweme2.getAid());
                sb.append(",pos:");
                sb.append(num);
                CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
                int iIntValue = num.intValue();
                try {
                    insertItem(aweme2, iIntValue);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insertItemAllowNextTimeOk insert success aid:");
                    sb2.append(aweme2.getAid());
                    sb2.append(",pos:");
                    sb2.append(iIntValue);
                    CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb2));
                } catch (InsertOutOfRangeException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.ful1", "insitallnextiok", "com/ss/android/ugc/aweme/common/presenter/InsertOutOfRangeException", ProfileManager.VERSION);
                    String str2 = BaseListFragmentPanel.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("insertItemAllowNextTimeOk insert fail,wait, aid:");
                    sb3.append(aweme2.getAid());
                    sb3.append(",pos:");
                    sb3.append(iIntValue);
                    CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb3));
                    ((ArrayList) this.g1).add(new Pair(aweme2, Integer.valueOf(iIntValue)));
                }
            }
        }
        C1232270i3y c1232270i3y = this.l;
        if (c1232270i3y != null && c1232270i3y.LIZ) {
            z2 = true;
            DmtStatusView statusViewSafely = getStatusViewSafely(false);
            if (statusViewSafely != null && statusViewSafely.isLoading()) {
                if (list.isEmpty()) {
                    LLLLLLZZ();
                } else {
                    ALog.i("FullFeedFragmentPanel", "异常兜底移除 loading");
                    this.P0 = true;
                    DmtStatusView statusViewSafely2 = getStatusViewSafely(true);
                    if (statusViewSafely2 != null) {
                        statusViewSafely2.setVisibility(8);
                        statusViewSafely2.reset();
                    }
                }
            }
        } else {
            z2 = false;
        }
        if (((Boolean) FixAutoChangeExp.LIZ.getValue()).booleanValue() && z5) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((!this.b || z3) && LLLIIIL() && this.k == 0 && LLLIIIIL() && !z2) {
            TimonTransmit.android_view_View_post(this.mViewPager, new Runnable() { // from class: X.07uF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    if (iLJIIL < this.c.mAdapter.getCount() - 1 && this.c.mViewPager != null && !CommonAdDataBaseUtils.LJJJ(item2)) {
                        if (this.c.mCurIndex == iLJIIL + 1 && AwemeShrinkExperiment.LIZIZ()) {
                            return;
                        }
                        C1231970i3U c1231970i3U = this.c;
                        c1231970i3U.mCurIndex = iLJIIL + 1;
                        c1231970i3U.mSetItem = true;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onLoadMoreResult, set mCurIndex to ");
                        sb4.append(this.c.mCurIndex);
                        CrashlyticsWrapper.log(3, "BaseListFragmentPanel", StringBuilderCache.release(sb4));
                        if (LoadMoreScrollOpt.LIZ()) {
                            C1231970i3U c1231970i3U2 = this.c;
                            c1231970i3U2.mViewPager.setCurrentItemWithDefaultVelocityOpt(c1231970i3U2.mCurIndex);
                        } else {
                            C1231970i3U c1231970i3U3 = this.c;
                            c1231970i3U3.mViewPager.setCurrentItemWithDefaultVelocity(c1231970i3U3.mCurIndex);
                        }
                    }
                }
            });
        }
        List<Aweme> items = this.mAdapter.getItems();
        if (this.k == 11 && !C1232350i46.LIZ.LJIIIIZZ()) {
            z4 = true;
            C13S7.LIZ(this.mPlaySceneID, getEventType(), items, true, true);
        } else {
            z4 = true;
        }
        if (ABManager.getInstance().getBooleanValue(z4, "is_preload_process_data", 31744, false)) {
            this.basePanelProxy.getClass();
            C1979107iM.LJJIIZ(list);
        }
        LiveOuterService.LLLLLLIL().LLLIILIL().LJIILIIL(getEventType(), LLLIIL(null, list));
        C215293197g.LIZIZ.LJJIL().LIZLLL();
        this.mFeedComponentsRoot.LJJLIIIJJI(list, z);
        AwemePaasTargetUtilsKt.call(new AObjectS195S0200000_27(this, list, 3));
        MLCommonService.instance().onLoadMoreResultBack(list, getEventType());
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x0683  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLLLL(java.util.List r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1231970i3U.LLLLL(java.util.List, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleBigDiggViewClick(MotionEvent motionEvent, IFeedViewHolder iFeedViewHolder, Aweme aweme) {
        super.handleBigDiggViewClick(motionEvent, iFeedViewHolder, aweme);
    }

    public void LLLLLILLIL(final AbstractFeedAdapter abstractFeedAdapter, final Handler handler, final int i) {
        if (i <= 0) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: X.0i3d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!C1654410t2q.LIZ) {
                    return;
                }
                AbstractFeedAdapter abstractFeedAdapter2 = abstractFeedAdapter;
                abstractFeedAdapter2.getClass();
                if (abstractFeedAdapter2.LJJLIIIJLJLI(0)) {
                    this.d.LLLLLILLIL(abstractFeedAdapter, handler, i - 1);
                }
            }
        }, 0L);
    }

    public final void LLLLLL(int i, String str, List list) throws JSONException {
        long j;
        boolean z;
        Aweme aweme;
        if (i != 0) {
            if (i == 2) {
                j = this.p;
                this.p = -1L;
            } else {
                return;
            }
        } else {
            j = this.o;
            this.o = -1L;
        }
        if (j != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("rt", i);
                jSONObject.put("start_ts", j);
                jSONObject.put("end_ts", jCurrentTimeMillis);
                jSONObject.put("failed_type", 2);
                if (list != null) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObject.put("result", z);
                jSONObject.put("duration", jCurrentTimeMillis - j);
                jSONObject.put("message", str);
                jSONObject.put("enter_from", getEnterFrom(true));
                if (list != null && !list.isEmpty() && (aweme = (Aweme) list.get(list.size() - 1)) != null) {
                    jSONObject.put("request_id", aweme.getRequestId());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.ful1", "rloaanires", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Json("feed_fetch_loading", jSONObject);
            }
            this.o = -1L;
        }
    }

    public static void LLJLILLLLZIIL(final C1231970i3U c1231970i3U, boolean z, int i, final int i2) {
        String str;
        HashMap<Boolean, String> map;
        if (c1231970i3U.mCheckLoadMoreListener != null) {
            if (z) {
                c1231970i3U.postDelayed(new Runnable() { // from class: X.07hO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1231970i3U c1231970i3U2 = this.b;
                        if (c1231970i3U2.mCheckLoadMoreListener != null && c1231970i3U2.mCurIndex < c1231970i3U2.mAdapter.getCount() - this.b.LLLIILIL()) {
                            C1231970i3U c1231970i3U3 = this.b;
                            if (c1231970i3U3.mCurIndex >= c1231970i3U3.mAdapter.getCount() - i2) {
                                this.b.mCheckLoadMoreListener.VE();
                            }
                        }
                    }
                }, i);
            }
            C1294080jff.LIZ.getClass();
            if (C1294080jff.LIZLLL && (map = C1294080jff.LJ) != null) {
                str = map.get(Boolean.valueOf(z));
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                C13U1.LIZ().LJJIIJZLJL(str);
            }
            SmartFeedLoadMoreService.getDebug();
        }
    }

    public final void LLLFZ(int i, String str, String str2, List list) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            Aweme awemeY01 = this.mStoryFeedViewModel.Y01(getAwemeByIndex(i2).getStoryWrappedAwemeId());
            if (LLJZ(awemeY01, list)) {
                deleteAwemeAtPosNew(i2, awemeY01);
                String eventType = getEventType();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder.appendParam("duplicate_id", awemeY01.getAid());
                eventMapBuilderNewBuilder.appendParam("duplicate_aweme_type", awemeY01.getSource());
                eventMapBuilderNewBuilder.appendParam("come_from", str);
                eventMapBuilderNewBuilder.appendParam("is_fast", 1);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_duplicate_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "deleteOldStoryAweme", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "0");
                if (TextUtils.equals(eventType, "homepage_familiar")) {
                    String strListToString = ListUtils.listToString(C21621719cq.LJI(awemeY01), Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (awemeY01.getSource() == 0) {
                        AwemeStatsApi.LIZIZ(strListToString);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> list, int i, int i2, final InterfaceC999670c0o interfaceC999670c0o) {
        ActivityResultCaller fragment = getFragment();
        if (fragment instanceof InterfaceC1972907hM) {
            return ((InterfaceC1972907hM) fragment).replaceItems(list, i, i2, new InterfaceC999670c0o() { // from class: X.0i3X
                @Override // X.InterfaceC999670c0o
                public final void onSuccess(List<? extends Aweme> list2) {
                    this.LIZIZ.LLLLLLLZIL(list2, false);
                    InterfaceC999670c0o interfaceC999670c0o2 = interfaceC999670c0o;
                    if (interfaceC999670c0o2 != null) {
                        interfaceC999670c0o2.onSuccess(list2);
                    }
                }

                @Override // X.InterfaceC999670c0o
                public final void LIZ(Exception exc, String str) {
                    InterfaceC999670c0o interfaceC999670c0o2 = interfaceC999670c0o;
                    if (interfaceC999670c0o2 != null) {
                        interfaceC999670c0o2.LIZ(exc, str);
                    }
                }
            });
        }
        if (interfaceC999670c0o != null) {
            interfaceC999670c0o.LIZ(null, "unsupported");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final ReplaceResult replaceItems(List<? extends Aweme> list, int i, int i2, final InterfaceC999670c0o interfaceC999670c0o, final boolean z) {
        ActivityResultCaller fragment = getFragment();
        if (fragment instanceof InterfaceC1972907hM) {
            return ((InterfaceC1972907hM) fragment).replaceItems(list, i, i2, new InterfaceC999670c0o() { // from class: X.0i3Y
                @Override // X.InterfaceC999670c0o
                public final void onSuccess(List<? extends Aweme> list2) {
                    this.LIZJ.LLLLLLLZIL(list2, z);
                    InterfaceC999670c0o interfaceC999670c0o2 = interfaceC999670c0o;
                    if (interfaceC999670c0o2 != null) {
                        interfaceC999670c0o2.onSuccess(list2);
                    }
                }

                @Override // X.InterfaceC999670c0o
                public final void LIZ(Exception exc, String str) {
                    InterfaceC999670c0o interfaceC999670c0o2 = interfaceC999670c0o;
                    if (interfaceC999670c0o2 != null) {
                        interfaceC999670c0o2.LIZ(exc, str);
                    }
                }
            });
        }
        if (interfaceC999670c0o != null) {
            interfaceC999670c0o.LIZ(null, "unsupported");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final ReplaceResult replaceItems(List<? extends Aweme> list, int i, int i2, final InterfaceC999670c0o interfaceC999670c0o, InterfaceC1973007hN interfaceC1973007hN) {
        ActivityResultCaller fragment = getFragment();
        if (fragment instanceof InterfaceC1972907hM) {
            return ((InterfaceC1972907hM) fragment).replaceItems(list, i, i2, new InterfaceC999670c0o() { // from class: X.0i3Z
                @Override // X.InterfaceC999670c0o
                public final void onSuccess(List<? extends Aweme> list2) {
                    this.LIZIZ.LLLLLLLZIL(list2, false);
                    InterfaceC999670c0o interfaceC999670c0o2 = interfaceC999670c0o;
                    if (interfaceC999670c0o2 != null) {
                        interfaceC999670c0o2.onSuccess(list2);
                    }
                }

                @Override // X.InterfaceC999670c0o
                public final void LIZ(Exception exc, String str) {
                    InterfaceC999670c0o interfaceC999670c0o2 = interfaceC999670c0o;
                    if (interfaceC999670c0o2 != null) {
                        interfaceC999670c0o2.LIZ(exc, str);
                    }
                }
            });
        }
        if (interfaceC999670c0o != null) {
            interfaceC999670c0o.LIZ(null, "unsupported");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater layoutInflater, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, InterfaceC1659530tB6 interfaceC1659530tB6, Fragment fragment, View.OnTouchListener onTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB interfaceC928600aAB) {
        ForwardSupportedFullFeedPagerAdapter forwardSupportedFullFeedPagerAdapter;
        if (isRecommendFeed() && ((Number) VideoSnapshotExp.LIZ.getValue()).intValue() > 0) {
            forwardSupportedFullFeedPagerAdapter = new VideoSnapshotAdapter(context, layoutInflater, interfaceC2238708j8, interfaceC1659530tB6, fragment, onTouchListener, baseFeedPageParams, interfaceC928600aAB);
        } else {
            forwardSupportedFullFeedPagerAdapter = new ForwardSupportedFullFeedPagerAdapter(context, layoutInflater, interfaceC2238708j8, interfaceC1659530tB6, fragment, onTouchListener, baseFeedPageParams, interfaceC928600aAB);
        }
        if (!isRecommendFeed() || !ViewHolderBootPreloadExp.LIZIZ().LJ()) {
            Handler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FullFeedFragmentPanel_createFeedPagerAdapter");
            LLLLLILLIL(forwardSupportedFullFeedPagerAdapter, transmitHandler, C1654410t2q.LIZ());
        }
        C20347314cm.LIZ(getEventType(), forwardSupportedFullFeedPagerAdapter);
        return forwardSupportedFullFeedPagerAdapter;
    }
}
