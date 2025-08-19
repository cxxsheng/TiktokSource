package X;

import O.O;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS541S0100000_13;
import Y.ACallableS104S0200000_4;
import Y.AContinuationS301S0200000_13;
import Y.AObjectS136S0000000_45;
import Y.AObjectS137S0000000_46;
import Y.AObjectS144S0100000_4;
import Y.AObjectS151S0100000_13;
import Y.AObjectS297S0100000_4;
import Y.AObjectS738S0100000_13;
import Y.AObserverS243S0100000_13;
import Y.ARunnableS152S0200000_13;
import Y.ARunnableS343S0100000_4;
import Y.ARunnableS349S0100000_13;
import Y.ARunnableS34S0101000_4;
import Y.ATListenerS620S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.gestureguide.GestureType;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoCommentExtKt;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentShowAB;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.DetailFeedPagerAdapter;
import com.ss.android.ugc.aweme.detail.ab.DetailFeedOptPageSelectAB;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedOftenWatchIndicatorView;
import com.ss.android.ugc.aweme.detail.ui.fragment.DetailBottomManagerFragment;
import com.ss.android.ugc.aweme.detail.widget.FakeCoverTransitionView;
import com.ss.android.ugc.aweme.detail.widget.HideReason;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.experiment.DetailADUpdateOpt;
import com.ss.android.ugc.aweme.experiment.DetailCommentInputPanelDelayOpt;
import com.ss.android.ugc.aweme.experiment.DetailFeedAdaptationOpt;
import com.ss.android.ugc.aweme.experiment.DetailLoadLatestSetting;
import com.ss.android.ugc.aweme.experiment.HpLazyLoadLaunchDrawableExp;
import com.ss.android.ugc.aweme.experiment.JankMethodOptAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.PreciseDetailEnterLiveOpt;
import com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.VideoDetailSeekBarPreload;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfig;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfigSetting;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.ForwardFeedPagerAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.adapter.ReversionForwardFeedDetailPagerAdapter;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom.SearchGuideHelper;
import com.ss.android.ugc.aweme.feed.digg.DiggAlienationResManager;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.experiment.MediumAndFilmAnchorOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.DetailLivePreviewStatus;
import com.ss.android.ugc.aweme.feed.model.PreviewEnterLiveEvent;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StreamUrlModel;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.ui.AwemeIntroInfoLayout;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.MainSeekBarDrawRegionAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.follow.presenter.RoomStruct;
import com.ss.android.ugc.aweme.following.videoqa.IVideoQAService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator;
import com.ss.android.ugc.aweme.jingxuan.core.api.DefaultJxAdaptation;
import com.ss.android.ugc.aweme.jingxuan.core.api.IJxAdaptation;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.XRtcUtils;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate;
import com.ss.android.ugc.aweme.rank.api.video.InnerFeedVideoDelegate;
import com.ss.android.ugc.aweme.rank.impl.search.warpper.SearchInFeedDelegateWrapper;
import com.ss.android.ugc.aweme.rank.impl.video.InnerFeedVideoDelegateImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailDataMonitor;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.ClickPreloadExp;
import com.ss.android.ugc.aweme.video.PreloadScene;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import com.ss.android.ugc.aweme.video.simcommon.bitrate.AdBitrateSetStrategy;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0LMC, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0LMC extends BaseListFragmentPanel implements InterfaceC2264711Ddq, C0XH9<Aweme>, C0Z31, InterfaceC1054920dRv, InterfaceC1668680tPr, InterfaceC559370Lq0 {
    public static final /* synthetic */ int y2 = 0;
    public volatile boolean A;
    public InterfaceC1351250l9s B;
    public View C;
    public final C1232340i45 C1;
    public DmtTextView D;
    public DmtTextView E;
    public View F;
    public DmtTextView G;
    public DmtTextView H;
    public String H0;
    public boolean H1;
    public C1679380th7 I;

    /* renamed from: J, reason: collision with root package name */
    public DmtTextView f1645J;
    public int K;
    public View L;
    public C0LNK L0;
    public boolean L1;
    public TextView M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public Aweme f1646O;
    public Aweme P;
    public boolean P0;
    public boolean P1;
    public C21629419e5 Q;
    public C2287341EYf R;
    public boolean S;
    public C0LP0 T;
    public InterfaceC545930LMm T1;
    public InterfaceC545910LMk U;
    public final C0LMY V;
    public int V0;
    public boolean V1;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public final List<String> f1647X;

    /* renamed from: Y, reason: collision with root package name */
    public InterfaceC555720Lk7 f1648Y;
    public boolean Z;
    public boolean a;
    public String b;
    public float b1;
    public boolean b2;
    public FakeCoverTransitionView c;
    public C0LMZ d;
    public InterfaceC545810LMa e;
    public final C0LNT f;
    public boolean g;
    public int g1;
    public boolean g2;
    public boolean h;
    public boolean i;
    public C0LN9 j;
    public final C0LMH k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1649m;
    public final C1979407iP n;
    public View o;
    public ViewGroup p;
    public boolean p1;
    public DetailFeedOftenWatchIndicatorView p2;
    public C0LMM q;
    public DetailBottomManagerFragment r;
    public C0LML s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1650t;
    public RunnableC547710LTi u;
    public boolean u1;
    public int u2;
    public InterfaceC546050LMy v;
    public boolean v1;
    public boolean v2;
    public InterfaceC928370a9o w;
    public boolean x;
    public boolean x1;
    public boolean x2;
    public InterfaceC546030LMw y;
    public int y1;
    public final HashSet<String> z;

    public void LLLLLJLJLL() {
    }

    public boolean LLLLLL(View view, View view2) {
        return false;
    }

    public boolean LLLZIL() {
        return !(this instanceof C2223308ge);
    }

    public void LLLZL(Aweme aweme) {
    }

    public void LLLZLL() {
    }

    public void LLLZLZ(int i) {
    }

    public void LLZL(PoiStruct poiStruct) {
    }

    @Override // X.InterfaceC1054920dRv
    public final AbstractC1054300dQv getPublishService() {
        return null;
    }

    @Override // X.InterfaceC1054920dRv
    public final Comment getReplyComment() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isAllowDeleteRecallAweme() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19891312lQ
    public final boolean isDetail() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onDiggInPinchingEvent(C546040LMx c546040LMx) {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public final void onPlayCompletedToShowSwipeUpGuide() {
    }

    @Override // X.InterfaceC1054920dRv
    public final BravoInputConfig vb() {
        return null;
    }

    @Override // X.InterfaceC559370Lq0
    public final FeedParam LIZIZ() {
        return this.param;
    }

    public C0LMT LLLLLJIL() {
        return C545850LMe.LIZIZ;
    }

    @Override // X.InterfaceC1668680tPr
    public final void Q80() {
        checkLoadLatest();
    }

    @Override // X.InterfaceC1054920dRv
    public final FeedParam h8() {
        return this.param;
    }

    @Override // X.InterfaceC559370Lq0
    public final Aweme LLILIL() {
        return LLLLIL();
    }

    public final String LLLJ() {
        return this.param.getAid();
    }

    public final String LLLLIIIILLL() {
        return this.param.getCid();
    }

    public final int LLLLIIL() {
        return this.param.getCommentListTab();
    }

    @Override // X.InterfaceC559370Lq0
    public final Aweme b2() {
        return LLLLL();
    }

    @Override // X.InterfaceC2264641Ddj
    public final LifecycleOwner getLifecycleOwner() {
        return getFragment();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final PreloadStrategyConfig getPreloadStrategyConfig() {
        return C136B.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC20128713ic
    public final String getTabName() {
        return this.param.getTabName();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC20128713ic
    public final String getTracker() {
        return this.param.getTracker();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final ViewGroup getViewRoot() {
        return (ViewGroup) this.o;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isViewHolderCacheEnable() {
        return LLLLZLLLI();
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailLoading() {
        this.L0.onBatchDetailLoading();
    }

    @Override // X.InterfaceC1054920dRv
    public final Object Em() {
        getFeedContext();
        return feedPlayerContext();
    }

    @Override // X.InterfaceC1054920dRv
    public final CommentRoot<?> LJIIJJI() {
        return C1050820dLJ.LIZ(getAweme());
    }

    public final boolean LLLIL() {
        if (!this.x1 && BravoCommentDetailFeedInputOptAB.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final List<Aweme> LLLJL() {
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && this.mViewPager != null) {
            return abstractFeedAdapter.getItems();
        }
        return null;
    }

    public final C0LML LLLLILI() {
        DetailBottomManagerFragment detailBottomManagerFragment;
        if (BravoCommentDetailFeedInputOptAB.LIZIZ() && (detailBottomManagerFragment = this.r) != null) {
            return detailBottomManagerFragment.f9334m;
        }
        return this.s;
    }

    public Boolean LLLZ() {
        return Boolean.valueOf(VideoDetailSeekBarPreload.LIZ());
    }

    @Override // X.InterfaceC2264641Ddj
    public final void back() {
        Activity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleAfterDeletion() {
        super.handleAfterDeletion();
        this.L0.handleAfterDetailItemDeletion();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUseReversionForward() {
        String from = getFrom();
        this.param.getVideoType();
        return C21629219e3.LIZJ(from);
    }

    public final void n() {
        if (checkIfShouldNotResumePlay()) {
            return;
        }
        super.tryResumePlayByOnResume(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDetach() {
        super.onDetach();
        C0LMM c0lmm = this.q;
        if (c0lmm != null) {
            c0lmm.LJ();
        }
    }

    public final boolean p() {
        return LLLLJ().LJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryPlayAfterDelete() {
        TimonTransmit.android_view_View_post(this.mViewPager, new ARunnableS343S0100000_4(this, 16));
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryResumePlay() {
        if (checkIfShouldNotResumePlay()) {
            return;
        }
        super.tryResumePlay();
    }

    private String LLLLIILL() {
        FeedParam feedParam = this.param;
        if (feedParam != null && feedParam.getRefId() != null) {
            return this.param.getRefId();
        }
        return "";
    }

    private Aweme LLLLIL() {
        VerticalViewPager verticalViewPager = this.mViewPager;
        if (verticalViewPager != null && this.mAdapter != null) {
            Aweme awemeLJJL = this.mAdapter.LJJL(verticalViewPager.getCurrentItem());
            if (C21629519e6.LJJLIIIJLJLI(awemeLJJL)) {
                return awemeLJJL;
            }
        }
        return null;
    }

    private FragmentActivity LLLLJI() {
        if (getActivity() instanceof FragmentActivity) {
            return (FragmentActivity) getActivity();
        }
        return null;
    }

    private void LLLLLZ() {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.ji__res_0x7f0a4142);
        if (viewStub == null) {
            return;
        }
        viewStub.inflate();
        this.f1645J = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.ji_);
    }

    private boolean LLLLZ() {
        if (this.param.getCommentUnvisible() == 1) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1116bc).show();
            return true;
        }
        return false;
    }

    private boolean LLLLZI() {
        FragmentActivity fragmentActivityLLLLJI = LLLLJI();
        if (fragmentActivityLLLLJI != null) {
            C2001707m0 c2001707m0LIZ = C1970907h2.LIZ(fragmentActivityLLLLJI);
            if (c2001707m0LIZ.Yk1(LLLJ()) && !c2001707m0LIZ.c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean LLLFF() {
        if (!C546060LMz.LIZIZ(this.param) && !p()) {
            return false;
        }
        return true;
    }

    public final boolean LLLFFI() {
        DetailBottomManagerFragment detailBottomManagerFragment;
        if (BravoCommentDetailFeedInputOptAB.LIZIZ() && (detailBottomManagerFragment = this.r) != null && detailBottomManagerFragment.f9334m != null) {
            return true;
        }
        return false;
    }

    public FrameLayout LLLLII() {
        return (FrameLayout) Nita.INSTANCE.getNitaView("DetailActOtherNitaView").getView(R.layout.__res_0x7f0d0b48, getActivity(), true);
    }

    public final C0LNK LLLLJ() {
        if (this.L0 == null) {
            this.L0 = (C0LNK) C551480LdH.LIZIZ(getFragment(), "DetailActivityExtHelper");
        }
        return this.L0;
    }

    public final Aweme LLLLL() {
        VerticalViewPager verticalViewPager;
        IFeedViewHolder curFeedViewHolderExcludeLive = getCurFeedViewHolderExcludeLive();
        if (curFeedViewHolderExcludeLive != null) {
            return curFeedViewHolderExcludeLive.getOriginalAweme();
        }
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && (verticalViewPager = this.mViewPager) != null) {
            return abstractFeedAdapter.LJJJJZI(verticalViewPager.getCurrentItem());
        }
        return null;
    }

    public final Aweme getAweme() {
        VerticalViewPager verticalViewPager;
        IFeedViewHolder curFeedViewHolderExcludeLive = getCurFeedViewHolderExcludeLive();
        if (curFeedViewHolderExcludeLive != null) {
            return curFeedViewHolderExcludeLive.getAweme();
        }
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && (verticalViewPager = this.mViewPager) != null) {
            return abstractFeedAdapter.getItem(verticalViewPager.getCurrentItem());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final int getBottomSpaceHeight() {
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            return 68;
        }
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return C14HE.LJIIIZ(AppMonitor.INSTANCE.getCurrentActivity());
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final PreloadScene getPreloadDirection() {
        if (((Boolean) ClickPreloadExp.LIZIZ.getValue()).booleanValue()) {
            if (this.mHasSlideOperation) {
                return super.getPreloadDirection();
            }
            return PreloadScene.Click;
        }
        return super.getPreloadDirection();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean handleCleanModeForImage() {
        boolean z;
        boolean zHandleCleanModeForImage = super.handleCleanModeForImage();
        C0LML c0lml = this.s;
        if (c0lml != null) {
            if (!zHandleCleanModeForImage && LLLLJ().LJJJJL()) {
                z = true;
            } else {
                z = false;
            }
            c0lml.pK(z);
        }
        return zHandleCleanModeForImage;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isAllowFeedRecall() {
        if (super.isAllowFeedRecall() && !FamiliarStoryFlowService.INSTANCE.isStoryFlowDetailPage(LLLLJI())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isNeedFilterLive() {
        if (this.L1) {
            return this.P1;
        }
        if (LLLLZLLLI()) {
            boolean zIsNeedFilterLive = super.isNeedFilterLive();
            this.P1 = zIsNeedFilterLive;
            this.L1 = true;
            return zIsNeedFilterLive;
        }
        return super.isNeedFilterLive();
    }

    @Override // X.InterfaceC2264641Ddj
    public final boolean lV0() {
        this.g = true;
        InterfaceC1969607gp interfaceC1969607gp = this.mPlayerController;
        if (interfaceC1969607gp != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIIZI();
        }
        VerticalViewPager viewPager = getViewPager();
        if (viewPager != null) {
            viewPager.setVisibility(4);
        }
        return true;
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        if (isViewValid() && !this.f1650t) {
            this.mISwipeRefresh.setRefreshing(true);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (isViewValid() && !this.f1650t) {
            this.mLoadMoreLayout.LJIIIIZZ();
        }
    }

    private void LLZ() {
        if (this.mAdapter.getCount() == 0) {
            if (LLLLJ().LJJIJLIJ()) {
                back();
                return;
            } else {
                showLoadEmpty();
                return;
            }
        }
        TimonTransmit.android_view_View_post(this.mViewPager, new ARunnableS343S0100000_4(this, 17));
    }

    public final boolean LLLFZ() {
        if (C1079290e5E.LIZIZ.LIZJ().LJJLJLI(getContext(), getCurrentAweme(), getEventType())) {
            this.mStoryFeedViewModel.UJ0(true);
            return true;
        }
        return false;
    }

    public final void LLLIIIIL() {
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() > 0) {
            if (getUserVisibleHint()) {
                stopPlayer();
            }
            this.mAdapter.setData(null);
            this.mAdapter.f9770t = false;
            EventBusWrapper.post(new C1681480tkV(this.param.getPageType(), null, this, this.param.getEventType()));
        }
    }

    public final void LLLLLLJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.el6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.epf);
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.cancelAnimation();
    }

    public final void LLLLLLLLL() {
        DetailBottomManagerFragment detailBottomManagerFragment;
        C0LML c0lml;
        C0LML c0lml2 = this.s;
        if (c0lml2 != null && c0lml2.getView() != null) {
            this.s.getView().setVisibility(4);
        }
        if (BravoCommentDetailFeedInputOptAB.LIZIZ() && (detailBottomManagerFragment = this.r) != null && (c0lml = detailBottomManagerFragment.f9334m) != null && c0lml.getView() != null) {
            this.r.f9334m.getView().setVisibility(4);
        }
    }

    public final boolean LLLLZLLLI() {
        boolean z;
        if (!this.v2) {
            if (VideoDetailLaunchOptAB.LIZIZ().LIZJ() && VideoDetailLaunchOptAB.LIZJ(getEventType())) {
                z = true;
            } else {
                z = false;
            }
            this.x2 = z;
            this.v2 = true;
        }
        return this.x2;
    }

    @Override // X.InterfaceC1054920dRv
    public final VideoCommentPageParam ZA() {
        String eventType;
        Aweme aweme = getAweme();
        if (!TextUtils.isEmpty(this.param.getJumpEnterFrom())) {
            eventType = this.param.getJumpEnterFrom();
        } else {
            eventType = getEventType();
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), eventType, getPageType(), CommentListScene.DETAIL_PAGE);
        videoCommentPageParam.setLocatePageType(1);
        return FeedCommentDialogParam.LIZ(getFragment(), this, aweme, videoCommentPageParam, null);
    }

    public final boolean c() {
        if (C833610WgG.LIZ().getBoolean("show_commerce_hybrid_swipe_guide", true) && this.param.isShowCommerceSwipeGesture() && this.mViewPager.getCurrentItem() != this.mAdapter.getCount() - 1 && TextUtils.equals("order_center_video", getEventType())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void checkLoadMore() {
        InterfaceC1968107ga interfaceC1968107ga;
        if (!isViewValid()) {
            return;
        }
        super.checkLoadMore();
        if (e()) {
            this.mLoadMoreLayout.LJIIJJI();
        } else if (a() && (interfaceC1968107ga = this.mCheckLoadMoreListener) != null) {
            interfaceC1968107ga.VE();
        }
    }

    public boolean e() {
        if (((Boolean) JankMethodOptAB.LIZ.getValue()).booleanValue()) {
            if (!this.mAdapter.f9770t && this.mCurIndex >= r2.getCount() - 3) {
                return true;
            }
            return false;
        }
        return !this.mAdapter.f9770t;
    }

    public final boolean f() {
        if (C833610WgG.LIZ().getBoolean("shouldShowHotVideoSwipeUpGuide", true) && this.param.isShouldShowSearchGuide() && this.mViewPager.getCurrentItem() != this.mAdapter.getCount() - 1 && C1IUN.LIZJ.d(getEventType())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1054920dRv
    public final boolean fB() {
        DetailBottomManagerFragment detailBottomManagerFragment = this.r;
        if ((detailBottomManagerFragment == null || detailBottomManagerFragment.l) && LLLLJ().LJJJJL() && !CommercializeFeedServiceImpl.LJJJJZI().LJJJJLL(getCurrentAweme(), getEventType())) {
            return true;
        }
        return false;
    }

    public void g() {
        boolean z;
        if (getEventType() != null && C1301950jsM.LIZ.LJII(getEventType()) && (TextUtils.equals("from_fanstong_self_refresh", getFrom()) || TextUtils.equals("from_fanstong_self_cache", getFrom()))) {
            z = false;
        } else {
            z = true;
        }
        LLLZI(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel
    public final String getScene() {
        if (getArguments().getBoolean("is_nearby_hometown", false)) {
            return "hometown";
        }
        String from = this.param.getFrom();
        if (TextUtils.equals(from, "from_map_mode")) {
            return "map_mode";
        }
        if (TextUtils.equals(from, "from_profile_self")) {
            return "from_profile_self";
        }
        return "";
    }

    public final void l() {
        if (this.r != null && getAweme() != null && !super.isAwemeLiveMode(getAweme()) && !MomentService.INSTANCE.LJJJI().LJI(getAweme())) {
            this.r.HH(getAweme(), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void resetCleanMode() {
        boolean z;
        super.resetCleanMode();
        C0LML c0lml = this.s;
        if (c0lml != null) {
            if (!isAwemeLiveMode(getCurrentAweme()) && LLLLJ().LJJJJL()) {
                z = true;
            } else {
                z = false;
            }
            c0lml.pK(z);
        }
    }

    public final void s() {
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() == 0) {
            if (getUserVisibleHint()) {
                stopPlayer();
            }
            EventBusWrapper.post(new C1681480tkV(this.param.getPageType(), null, this, this.param.getEventType()));
            if (!LLLLJ().LJJIJLIJ()) {
                showLoadEmpty();
            } else {
                back();
            }
        }
    }

    @Override // X.InterfaceC2264711Ddq, X.C0XH9
    public void showLoading() {
        if (!isViewValid()) {
            return;
        }
        C0LML c0lml = this.s;
        if (c0lml != null) {
            c0lml.N8();
        }
        DetailBottomManagerFragment detailBottomManagerFragment = this.r;
        if (detailBottomManagerFragment != null) {
            detailBottomManagerFragment.wV(true);
        }
        LLLLJ().LIZ(true);
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(0);
            statusViewSafely.showLoading();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0LMH] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0LMY] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.07iP] */
    public C0LMC() {
        super("");
        this.f = new C0LNT();
        this.g = false;
        this.h = false;
        this.i = false;
        this.k = new C0LNZ() { // from class: X.0LMH
            @Override // X.C0LNZ
            public final void LIZ(List<? extends Aweme> list) {
                Lazy lazy = DetailADUpdateOpt.LIZ;
                if (((Boolean) DetailADUpdateOpt.LIZ.getValue()).booleanValue()) {
                    this.LIZ.LLZILL(new ArrayList(list), false, true);
                } else {
                    AbstractFeedAdapter abstractFeedAdapter = this.LIZ.mAdapter;
                    if (abstractFeedAdapter == null) {
                        return;
                    }
                    abstractFeedAdapter.setData(list);
                }
            }
        };
        this.l = 0;
        this.f1649m = 0;
        this.n = new ViewPager.SimpleOnPageChangeListener() { // from class: X.07iP
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (this.a.getActivity() != null && this.a.getFragment().isAdded() && i == 0) {
                    C0LMC c0lmc = this.a;
                    Aweme item = c0lmc.mAdapter.getItem(c0lmc.mViewPager.getCurrentItem());
                    if (item == C2002107m4.al1((FragmentActivity) this.a.getActivity())) {
                        CrashlyticsWrapper.log(3, "DetailFragmentPanel", "same aweme, do not call AwemeChangeCallBack");
                    } else {
                        C2002107m4.cl1((FragmentActivity) this.a.getActivity(), item);
                    }
                }
            }
        };
        this.x = true;
        this.z = new HashSet<>();
        this.A = false;
        this.K = 0;
        this.N = false;
        this.f1646O = null;
        this.P = null;
        this.S = false;
        this.W = 0;
        this.f1647X = new ArrayList();
        this.Z = false;
        this.H0 = "";
        this.P0 = false;
        this.V0 = -1;
        this.b1 = -1.0f;
        this.g1 = 0;
        this.p1 = false;
        this.u1 = false;
        this.v1 = false;
        this.x1 = false;
        this.C1 = new C1232340i45();
        this.H1 = false;
        this.L1 = false;
        this.V1 = false;
        this.b2 = false;
        this.g2 = false;
        this.u2 = 0;
        this.v2 = false;
        this.V = new AbstractC545820LMb(this) { // from class: X.0LMY
            {
                super(this);
            }
        };
    }

    public boolean LLLILZLLLI() {
        boolean zOX;
        Activity activityP = getActivityP();
        if (!(activityP instanceof FragmentActivity)) {
            return false;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activityP;
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivity, getEventType());
        if (pinchViewModel != null) {
            zOX = pinchViewModel.OX();
        } else {
            zOX = false;
        }
        boolean z = ((C1399840mQF) ViewModelProviders.of(fragmentActivity).get(C1399840mQF.class)).b;
        boolean zLJIJ = IRelatedVideoService.Companion.get().LJIJ((FragmentActivity) getActivityP(), getEventType());
        if (!zOX && !z && !zLJIJ) {
            return false;
        }
        return true;
    }

    public final void LLLLLLLLLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.ij4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.w93);
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.pauseAnimation();
        lottieAnimationView.cancelAnimation();
        C1IUN c1iun = C1IUN.LIZJ;
        ItemMobParam itemMobParamR = c1iun.r();
        if (itemMobParamR == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParamR = new ItemMobParam();
        }
        c1iun.o(itemMobParamR, getCurrentAweme(), false);
    }

    public void LLLLLLZ() {
        if (!this.param.hasExclusivePoiWidget()) {
            DmtStatusView statusViewSafely = getStatusViewSafely(true);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setColorMode(1);
            builderCreateDefaultBuilder.getClass();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderCreateDefaultBuilder.LIZ);
            builder.desc(R.string.__res_0x7f11b48d);
            builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
            builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f1150e1);
            statusViewSafely.setBuilder(builderCreateDefaultBuilder);
            statusViewSafely.setForceDarkTheme(Boolean.TRUE);
        }
        LLLLJ().initStatusView(getStatusViewSafely(true));
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void checkLoadLatest() {
        if (!isViewValid() || !this.mAdapter.u) {
            return;
        }
        int i = 2;
        if (r(this.param)) {
            if (SettingsManager.getInstance().getBooleanValue("detail_new_pre_load_latest", true)) {
                if (!this.mPageChangeDown || this.N) {
                    int i2 = this.mCurIndex;
                    if (p()) {
                        i = LLLLJ().LJIIL().LIZ;
                    }
                    if (i2 > i) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else if (this.mCurIndex != 2) {
            return;
        }
        InterfaceC546050LMy interfaceC546050LMy = this.v;
        if (interfaceC546050LMy != null) {
            ((C1351240l9r) interfaceC546050LMy).wV();
        }
    }

    public final void j() {
        Activity activity = getActivity();
        IGoldBoosterDialog iGoldBoosterDialog = (IGoldBoosterDialog) AwemePaasTargetUtilsKt.call(new AObjectS136S0000000_45(6));
        C0WJ2 c0wj2 = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.GOLD_INTERACTION.getValue(), -1);
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode() && (activity instanceof FragmentActivity) && this.param.getCommentListTab() == 7) {
            String aid = this.param.getAid();
            String authorId = this.param.getAuthorId();
            if (!TextUtils.isEmpty(aid) && !TextUtils.isEmpty(authorId)) {
                if (iGoldBoosterDialog != null) {
                    iGoldBoosterDialog.mobTriggerEvent(null, c0wj2, false);
                }
                GoldInteractionDowngradeImpl.LIZ().showAwemeDeletePopup((FragmentActivity) activity, aid, authorId);
            } else {
                if (iGoldBoosterDialog == null) {
                    return;
                }
                iGoldBoosterDialog.mobShowFailureEvent("awemeId or authorId is null", c0wj2, false);
            }
        }
    }

    public final void k() {
        String string;
        if (this.param.isMyProfile()) {
            FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
            if (familiarStoryConfig != null) {
                string = familiarStoryConfig.LJ();
            } else {
                string = null;
            }
            if (TextUtils.isEmpty(string)) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1170a7);
            }
        } else {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11b77c);
        }
        DmtToast.makeNeutralToast(getContext(), string).show();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroy() {
        IDoubleRowFeedDelegate iDoubleRowFeedDelegateLIZJ;
        super.onDestroy();
        LLLLJ().LJJJJJ();
        if (TextUtils.equals("from_search_mix", getFrom())) {
            SearchInFeedDelegateWrapper.LIZJ().onDestroy();
        }
        if (TextUtils.equals("homepage_video_hotsoon", getFrom())) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InnerFeedVideoDelegate.class, false);
            if (serviceFromMap != null) {
                iDoubleRowFeedDelegateLIZJ = (IDoubleRowFeedDelegate) serviceFromMap;
            } else {
                iDoubleRowFeedDelegateLIZJ = InnerFeedVideoDelegateImpl.LIZJ();
            }
            iDoubleRowFeedDelegateLIZJ.onDestroy();
        }
        C0LN9 c0ln9 = this.j;
        if (c0ln9 != null) {
            c0ln9.close();
        }
        InterfaceC1296730jjw interfaceC1296730jjwLIZ = C0LNH.LIZ((FragmentActivity) getActivity());
        if (interfaceC1296730jjwLIZ != null) {
            interfaceC1296730jjwLIZ.removeOnPageChangeListener(this.n);
        }
        if (C675902de.LIZ && TextUtils.equals(this.param.getEventType(), "homepage_video_hotsoon")) {
            LiveOuterService.LLLLLLIL().LLJIJIL();
            C928130a9Q.LIZ.LJIJI(C927460a8L.LJFF, new C0LN7() { // from class: X.0LN0
            });
        }
        C0LMM c0lmm = this.q;
        if (c0lmm != null) {
            c0lmm.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroyView() {
        InterfaceC1969607gp interfaceC1969607gp;
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        super.onDestroyView();
        RunnableC547710LTi runnableC547710LTi = this.u;
        if (runnableC547710LTi != null) {
            runnableC547710LTi.LIZ();
            this.u = null;
        }
        try {
            if (TextUtils.equals("commerce_general", this.param.getFrom()) && (interfaceC1969607gp = this.mPlayerController) != null && (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
                c09drLJ.LLIIIL();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.pa.det5", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        StarListHelper.LIZIZ();
        C1679380th7 c1679380th7 = this.I;
        if (c1679380th7 != null) {
            c1679380th7.LIZIZ.onDestroy();
        }
        VideoCoverPreloader.LIZJ().LIZLLL(this.mPlaySceneID);
        C0LMZ c0lmz = this.d;
        if (c0lmz != null) {
            c0lmz.LIZ();
        }
        InterfaceC545810LMa interfaceC545810LMa = this.e;
        if (interfaceC545810LMa != null) {
            interfaceC545810LMa.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onPause() {
        IDoubleRowFeedDelegate iDoubleRowFeedDelegateLIZJ;
        super.onPause();
        View view = this.o;
        SearchGuideHelper searchGuideHelper = SearchGuideHelper.INSTANCE;
        if (view != null && (view instanceof ViewGroup)) {
            SearchGuideHelper.INSTANCE.getClass();
            C552100LeH c552100LeHLIZ = SearchGuideHelper.LIZ(view);
            if (c552100LeHLIZ != null) {
                c552100LeHLIZ.setInvalid(true);
            }
        }
        C0LMZ c0lmz = this.d;
        if (c0lmz != null) {
            c0lmz.onActivityPause();
        }
        if (TextUtils.equals("from_search_mix", getFrom())) {
            SearchInFeedDelegateWrapper.LIZJ().onPause();
        }
        if (TextUtils.equals("homepage_video_hotsoon", getFrom())) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InnerFeedVideoDelegate.class, false);
            if (serviceFromMap != null) {
                iDoubleRowFeedDelegateLIZJ = (IDoubleRowFeedDelegate) serviceFromMap;
            } else {
                iDoubleRowFeedDelegateLIZJ = InnerFeedVideoDelegateImpl.LIZJ();
            }
            iDoubleRowFeedDelegateLIZJ.onPause();
        }
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && C216100lg.LIZ) {
            abstractFeedAdapter.LJJIJLIJ();
        }
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        C0LML c0lml = this.s;
        if (c0lml != null) {
            c0lml.N8();
        }
        DetailBottomManagerFragment detailBottomManagerFragment = this.r;
        if (detailBottomManagerFragment != null) {
            detailBottomManagerFragment.wV(true);
        }
        LLLLJ().LIZ(true);
        if (p()) {
            LLLIIIIL();
            LLLLJ().onRefreshResult(new ArrayList());
        }
        C20123413hl.LJI(0, getEventType());
        if (!p()) {
            FeedParam feedParam = this.param;
            if (!feedParam.hasExclusivePoiWidget() && !feedParam.isFromPoiDou() && !feedParam.isFromPoiTradeDou() && !feedParam.isPoiCollectionVideoDetail() && !"homepage_fresh_subpage".equals(feedParam.getScene()) && !"friend_more".equals(feedParam.getFrom())) {
                return;
            }
        }
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(0);
            statusViewSafely.showEmpty();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public final boolean showSwipeUpGuide2() {
        ViewStub viewStub;
        boolean z = C833610WgG.LIZ().getBoolean("shouldShowDiscoveryGuide", true);
        if ("discovery".equals(getEventType()) && z) {
            C833610WgG.LIZ().edit().putBoolean("shouldShowDiscoveryGuide", false).apply();
            VerticalViewPager verticalViewPager = this.mViewPager;
            if (verticalViewPager != null) {
                verticalViewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LN4
                    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        C0LMC c0lmc = this.a;
                        if (i == c0lmc.mCurIndex) {
                            RunnableC547710LTi runnableC547710LTi = c0lmc.u;
                            if (runnableC547710LTi != null) {
                                float f2 = -i2;
                                View view = runnableC547710LTi.e;
                                if (view != null) {
                                    view.setTranslationY(f2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (c0lmc.u == null) {
                            return;
                        }
                        float screenHeight = UIUtils.getScreenHeight(c0lmc.getContext()) - i2;
                        View view2 = this.a.u.e;
                        if (view2 == null) {
                            return;
                        }
                        view2.setTranslationY(screenHeight);
                    }
                });
            }
            if (this.u == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.y_w_res_0x7f0aa513)) != null) {
                RunnableC547710LTi runnableC547710LTi = new RunnableC547710LTi(this.mViewPager, viewStub);
                this.u = runnableC547710LTi;
                runnableC547710LTi.b.postDelayed(runnableC547710LTi.l, 500L);
            }
            return true;
        }
        f();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.param.FeedParam r2 = r5.param
            boolean r0 = r5.p()
            r4 = 0
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getEventType()
            java.lang.String r0 = "discovery"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L61
            java.lang.String r1 = "rn_rank_list"
            java.lang.String r0 = r2.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L61
            boolean r0 = r2.isHotSpot()
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getFrom()
            java.lang.String r0 = "from_follow_often_watch"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getEventType()
            java.lang.String r0 = "compilation_play"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L61
            java.lang.String r0 = "compilation_recommend"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getEventType()
            java.lang.String r0 = "playlet"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L82
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.PlayletInnerPreloadOptExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L82
        L61:
            r0 = 1
        L62:
            r3 = 3
            if (r0 == 0) goto Lcc
            int r2 = r5.mCurIndex
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r5.mAdapter
            int r1 = r0.getCount()
            boolean r0 = r5.p()
            if (r0 == 0) goto L7d
            X.0LNK r0 = r5.LLLLJ()
            X.0M0H r0 = r0.LJIIL()
            int r3 = r0.LIZIZ
        L7d:
            int r1 = r1 - r3
            if (r2 < r1) goto L81
            r4 = 1
        L81:
            return r4
        L82:
            boolean r0 = r2.isFromPoiFEFeed()
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getFrom()
            java.lang.String r0 = "from_rec_large_card"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getFrom()
            java.lang.String r0 = "from_relation_list_card"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getFrom()
            java.lang.String r0 = "homepage_learn"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L61
            boolean r0 = X.C546060LMz.LIZIZ(r2)
            if (r0 != 0) goto L61
            java.lang.String r1 = "flash_mob_topboard"
            java.lang.String r0 = r2.getEventType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L61
            java.lang.String r1 = r2.getEventType()
            java.lang.String r0 = "_nearbyinnerbar"
            boolean r0 = r1.endsWith(r0)
            if (r0 != 0) goto L61
            r0 = 0
            goto L62
        Lcc:
            int r1 = r5.mCurIndex
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r5.mAdapter
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 != r0) goto Ld8
            r4 = 1
        Ld8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.a():boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x00a5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLZLI() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.LLZLI():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public boolean checkIfShouldNotResumePlay() {
        if (!isActive() || !this.x) {
            return true;
        }
        if ((getCurrentAweme() != null && getCurrentAweme().getAuthor() != null && getCurrentAweme().getAuthor().isBlock()) || LLLFZ() || PoiServiceImpl.LLJJJJLIIL().LLILIL()) {
            return true;
        }
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null && iPoiServiceLLJJJJLIIL.LLIZ()) {
            return true;
        }
        if (!MediumAndFilmAnchorOptimizeExperiment.LIZ() && DialogShowingManager.getInstance(getActivity()).getMovieAnchorDialogShowing()) {
            return true;
        }
        boolean questionAnchorDialogShowing = DialogShowingManager.getInstance(getActivity()).getQuestionAnchorDialogShowing();
        if (getCurrentAweme() != null) {
            if (questionAnchorDialogShowing) {
                IVideoQAService iVideoQAService = C550590Lbq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getCurrentAwemeId());
                sb.append(getCurrentAweme().getRequestId());
                if (iVideoQAService.LIZ(StringBuilderCache.release(sb))) {
                    return true;
                }
            }
        } else if (questionAnchorDialogShowing) {
            return true;
        }
        if (PoiServiceImpl.LLJJJJLIIL().LJLJJI(getCurrentAwemeId())) {
            return true;
        }
        Activity activity = getActivity();
        if (activity != null && BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LIZ(activity)) {
            return true;
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJJJJL(getContext())) {
            C1053000dOp.LJI("DetailPanel#checkIfShouldNotResumePlay: return");
            return true;
        }
        if (this.H1) {
            this.H1 = false;
            return true;
        }
        if (this.g || LLLLZI()) {
            return true;
        }
        String eventType = getEventType();
        FragmentActivity fragmentActivityLLLLJI = LLLLJI();
        if (fragmentActivityLLLLJI != null && SplashAdServices.getSplashAdService().LJJI(fragmentActivityLLLLJI, getCurrentAweme(), eventType, true)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017b  */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.onResume():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onPageSelected() {
        Aweme aweme;
        View view;
        InnerFeedVideoDelegate innerFeedVideoDelegateLIZJ;
        boolean z;
        InterfaceC1351250l9s interfaceC1351250l9s;
        ViewStub viewStub;
        int i;
        String str;
        int iIntValue;
        super.onPageSelected();
        Aweme currentAweme = getCurrentAweme();
        this.mSelectedAweme = currentAweme;
        this.f1649m = this.mCurIndex;
        if (NPreCreateV2AB.LJI() && this.mViewPager != null && this.mAdapter != null) {
            Context context = getContext();
            getFrom();
            getEventType();
            NitaOptInflate.LIZLLL(this.mViewPager.getCurrentItem(), context, this.mAdapter.getItems());
        }
        IFeedViewHolder curViewHolder = getCurViewHolder();
        this.q.LIZLLL(currentAweme);
        this.q.LJI(currentAweme, curViewHolder);
        C0LML c0lml = this.s;
        if (c0lml != null) {
            c0lml.dg();
        }
        if (TextUtils.equals(getEventType(), "homepage_familiar") && currentAweme != null && currentAweme.getAuthor() != null) {
            if (TextUtils.isEmpty(currentAweme.getRepostFromGroupId())) {
                str = "item";
            } else {
                str = UGCMonitor.TYPE_REPOST;
            }
            FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
            String str2 = familiarTabService.getRecommendReasonMap().get(currentAweme.getAuthorUid());
            Integer num = familiarTabService.getAwemeImprIdMap().get(currentAweme.getAid());
            RelationService relationService = RelationService.INSTANCE;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            relationService.mobFollowCardBind(new C19423610sB(iIntValue, currentAweme, "impression", str2, str));
            TrackerAttributionWrapper.LIZLLL("follow_card_lint", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "onPageSelected", "()V", "0");
        }
        LLZLI();
        LLLLLJLJLL();
        Aweme currentAweme2 = getCurrentAweme();
        if (TextUtils.equals("from_recent_update", getFrom())) {
            if (this.L != null) {
                if ((currentAweme2 != null && currentAweme2.getAwemeType() == 5000) || LLLIILIL(currentAweme2)) {
                    i = 8;
                } else {
                    i = 0;
                }
                this.L.setVisibility(i);
            }
            C414650G7o c414650G7oLJIIJJI = C985103mQ.LIZ.LJIJJLI().LJIIJJI(currentAweme2);
            int i2 = c414650G7oLJIIJJI.LIZIZ;
            int i3 = c414650G7oLJIIJJI.LIZJ;
            if (i2 <= 1) {
                DetailFeedOftenWatchIndicatorView detailFeedOftenWatchIndicatorView = this.p2;
                if (detailFeedOftenWatchIndicatorView != null) {
                    detailFeedOftenWatchIndicatorView.setVisibility(8);
                }
            } else {
                if (this.p2 == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.zae)) != null) {
                    this.p2 = (DetailFeedOftenWatchIndicatorView) viewStub.inflate();
                }
                DetailFeedOftenWatchIndicatorView detailFeedOftenWatchIndicatorView2 = this.p2;
                if (detailFeedOftenWatchIndicatorView2 != null) {
                    detailFeedOftenWatchIndicatorView2.setVisibility(0);
                    this.p2.LIZ(i2, i3);
                }
            }
            String str3 = c414650G7oLJIIJJI.LIZ;
            if (this.f1645J == null) {
                LLLLLZ();
            }
            this.f1645J.setText(str3);
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            if (abstractFeedAdapter != null && this.mCurrentPosition == abstractFeedAdapter.getCount() - 1 && !this.mAdapter.f9770t) {
                if (currentAweme2 != null && currentAweme2.getAwemeType() == 5000 && SettingsManager.getInstance().getBooleanValue("detail_often_watch_handle_bottom_view", true) && !this.P0) {
                    this.P0 = true;
                    if (this.M == null) {
                        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
                        this.M = textView;
                        textView.setGravity(17);
                    }
                    this.M.setText("");
                    this.mLoadMoreLayout.setLoadMoreEmptyView(this.M);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("most_visit_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "handleRecentUpdateSelect", "()V", "0");
            }
        } else if (LLLIILIL(currentAweme2)) {
            UIUtils.setViewVisibility(this.L, 8);
        } else {
            UIUtils.setViewVisibility(this.L, 0);
        }
        if (this.N) {
            setEnterMethodValue("slide");
            IFeedViewHolder curViewHolder2 = getCurViewHolder();
            if (curViewHolder2 != null) {
                curViewHolder2.setEnterMethodValue(getEnterMethodValue());
            }
        }
        C0LML c0lml2 = this.s;
        if (c0lml2 != null) {
            c0lml2.i3();
            this.s.SN();
        }
        StarListHelper.LIZIZ();
        C0LP0 c0lp0 = this.T;
        if (c0lp0 != null) {
            int i4 = this.mCurrentPosition;
            int itemCount = getItemCount();
            View view2 = ((C545840LMd) c0lp0).LIZ.f3259m;
            if (view2 != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.roi)).setText(String.format(Locale.getDefault(), "%d/%d ·共%d个视频", Integer.valueOf(i4 + 1), Integer.valueOf(itemCount), Integer.valueOf(itemCount)));
            }
        }
        if (TextUtils.equals(getFrom(), "from_chat") && (interfaceC1351250l9s = this.B) != null && (interfaceC1351250l9s instanceof ExtDetailChatOperator)) {
            ((ExtDetailChatOperator) interfaceC1351250l9s).setCurrentAwemePosition(this.mCurrentPosition);
            Boolean boolLJJIZ = LLLLJ().LJJIZ();
            if (this.f1645J == null && (boolLJJIZ == null || boolLJJIZ.booleanValue())) {
                LLLLLZ();
            }
            if (this.f1645J != null && (boolLJJIZ == null || boolLJJIZ.booleanValue())) {
                ((ExtDetailChatOperator) this.B).setTitle(this.mCurrentPosition, this.f1645J);
            }
        }
        if (getCurrentAweme() != null && getCurrentAweme().isLive()) {
            Room room = (Room) ModelXCastToKt.getFlexOriginInstance(getCurrentAweme().getLiveRoom());
            if (TTLiveService.getLiveService() != null && room != null && TTLiveService.getLiveService().isLiveTalkRoomFloatWindowShowing() && !TTLiveService.getLiveService().isEnteringLinkmicFloatWindowSameRoom(room.getRoomId())) {
                z = true;
            } else {
                z = false;
            }
            if (XRtcUtils.LIZIZ() || z) {
                postDelayed(new ARunnableS34S0101000_4(this.V0, this, 2), 300L);
            }
        }
        if (TextUtils.equals("from_search_mix", getFrom()) && currentAweme != null) {
            this.f.LIZ(this.mCurrentPosition, currentAweme);
            SearchInFeedDelegateWrapper.LIZJ().onViewHolderSelected(this.mCurrentPosition);
            C0LN6 c0ln6 = C0LN6.LIZ;
            AbstractFeedAdapter adapter = this.mAdapter;
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            C0LN6.LIZIZ = new WeakReference<>(adapter);
            C0LNT visibleManager = this.f;
            Intrinsics.checkNotNullParameter(visibleManager, "visibleManager");
            C0LN6.LIZJ = new WeakReference<>(visibleManager);
        }
        if (TextUtils.equals("homepage_video_hotsoon", getFrom()) && currentAweme != null) {
            this.f.LIZ(this.mCurrentPosition, currentAweme);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InnerFeedVideoDelegate.class, false);
            if (serviceFromMap != null) {
                innerFeedVideoDelegateLIZJ = (InnerFeedVideoDelegate) serviceFromMap;
            } else {
                innerFeedVideoDelegateLIZJ = InnerFeedVideoDelegateImpl.LIZJ();
            }
            innerFeedVideoDelegateLIZJ.LIZIZ();
            C0LN6 c0ln62 = C0LN6.LIZ;
            AbstractFeedAdapter adapter2 = this.mAdapter;
            Intrinsics.checkNotNullParameter(adapter2, "adapter");
            C0LN6.LIZIZ = new WeakReference<>(adapter2);
            C0LNT visibleManager2 = this.f;
            Intrinsics.checkNotNullParameter(visibleManager2, "visibleManager");
            C0LN6.LIZJ = new WeakReference<>(visibleManager2);
        }
        C0LN9 c0ln9 = this.j;
        if (c0ln9 != null) {
            c0ln9.onPageSelected(this.mCurrentPosition);
        }
        if (this.i && PreciseDetailEnterLiveOpt.INSTANCE.enablePrePullStream() && (aweme = this.mSelectedAweme) != null && !aweme.isLive() && (view = this.o) != null && this.i) {
            this.i = false;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.ConstBGInverse));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0220 A[EDGE_INSN: B:229:0x0220->B:92:0x0220 BREAK  A[LOOP:2: B:143:0x0393->B:154:0x03e2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131 A[PHI: r4
      0x0131: PHI (r4v5 boolean) = (r4v4 boolean), (r4v8 boolean) binds: [B:56:0x012d, B:23:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initPanel() {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.initPanel():void");
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
        this.f1650t = z;
    }

    @Override // X.InterfaceC1054920dRv
    public final void a9(int i) {
        this.y1 = i;
    }

    @Subscribe
    public void onDetailPreviewEnterLiveEvent(PreviewEnterLiveEvent previewEnterLiveEvent) {
        LLZLI();
    }

    public final void LLZLLLL(boolean z) {
        this.mFeedUIPlayListener.LJIIIZ = z;
    }

    @Override // X.InterfaceC559370Lq0
    public void onReplyInternalEvent(Object obj) throws JSONException {
        super.onInternalEvent((C21629419e5) obj);
    }

    @Subscribe
    public void onResumeVideoPlay(C1080450e76 c1080450e76) {
        resumePlay(getCurrentAweme());
    }

    public final Aweme LLLJIL(int i) {
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && this.mViewPager != null) {
            return abstractFeedAdapter.getItem(i);
        }
        return null;
    }

    public final void LLLLLLZZ(String str) {
        LLLLLZ();
        if (this.f1645J == null) {
            LLLLLZ();
        }
        this.f1645J.setText(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isFullScreenMode(Aweme aweme) {
        return LLLLJ().shouldHideComment(aweme);
    }

    @Subscribe
    public void onPrepareAwemePlayEvent(C546240LNr c546240LNr) {
        tryPlay(getCurrentAweme(), false, getCurViewHolder());
    }

    public void LLLF(View view) {
        this.p = (ViewGroup) view;
        this.q.LIZIZ(view, this.param, this.S);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_layout);
    }

    public final void LLLII(boolean z) {
        float f;
        if (this.r == null) {
            return;
        }
        boolean zFB = fB();
        C0LML c0lml = this.r.f9334m;
        if (c0lml != null) {
            c0lml.kB(z, zFB);
            if (!z && zFB) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            c0lml.rv(f);
        }
    }

    public final boolean LLLIILIL(Aweme aweme) {
        if ((aweme != null && aweme.isLive() && C215200lX.LIZ == 0) || PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIILL(getEventType())) {
            return true;
        }
        return false;
    }

    public void LLLLLLL(Aweme aweme) {
        C0LML c0lml = this.s;
        if (c0lml != null) {
            c0lml.ON(false);
        }
        if (LLLFFI()) {
            this.r.f9334m.ON(false);
        }
    }

    public boolean LLLLLZIL(ViewGroup viewGroup) {
        if (VideoDetailSeekBarPreload.LIZ() && Nita.INSTANCE.hasNitaView("DetailActOtherNitaView")) {
            return true;
        }
        return false;
    }

    public final void LLZLL(boolean z) {
        if (this.mAdapter.getItem(this.mCurIndex) == null) {
            return;
        }
        C0LML c0lml = this.s;
        if (c0lml != null) {
            c0lml.Sa(z);
        }
        if (LLLFFI()) {
            this.r.f9334m.Sa(z);
        }
    }

    public final void LLZZ(boolean z) {
        Iterator it = ((ArrayList) this.mControllerHolder.LIZ).iterator();
        while (it.hasNext()) {
            ((C1971507h8) it.next()).g = z;
        }
    }

    @Override // X.InterfaceC1668680tPr
    public final void Qh0(Aweme aweme) {
        if (this.U != null && aweme != null) {
            if (((ArrayList) this.f1647X).contains(aweme.getAid())) {
                this.U.LIZ(LLLLLILLIL(aweme));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void deleteItem(Object obj) throws JSONException {
        if (!(obj instanceof Aweme)) {
            return;
        }
        Aweme aweme = (Aweme) obj;
        if (TextUtils.isEmpty(aweme.getAid())) {
            return;
        }
        LLLIIIL(aweme.getAid());
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        System.currentTimeMillis();
        C0LN9 c0ln9LJIIJ = CommercializeFeedServiceImpl.LJJJJZI().LJIIJ(getFragment(), this.param);
        this.j = c0ln9LJIIJ;
        if (c0ln9LJIIJ != null) {
            c0ln9LJIIJ.LIZIZ(this.k);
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
    }

    @Subscribe
    public void onHalfChatRoomPauseResumeLive(C546020LMv c546020LMv) {
        Boolean bool;
        if (c546020LMv != null && C21621719cq.LJIILJJIL(getCurViewHolder()) && (bool = c546020LMv.LIZ) != null) {
            Task.call(new ACallableS104S0200000_4(this, bool, 9), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Subscribe
    public void onInterceptedResumePlayOnResume(C545880LMh c545880LMh) {
        if (getActivity() != null && getActivity().hashCode() == c545880LMh.LIZIZ) {
            this.H1 = !c545880LMh.LIZ;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onPrivateModelEvent(C1672530tW4 c1672530tW4) {
        C0LML c0lml;
        super.onPrivateModelEvent(c1672530tW4);
        if (c1672530tW4.LJ == 1 && (c0lml = this.s) != null && c0lml.getView() != null) {
            LLLLLLL(getCurrentAweme());
        }
        l();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onStoryAwemeExchangeEvent(C2081007yn c2081007yn) {
        DetailBottomManagerFragment detailBottomManagerFragment;
        super.onStoryAwemeExchangeEvent(c2081007yn);
        Aweme aweme = getAweme();
        if (aweme != null && getActivity() != null && (detailBottomManagerFragment = this.r) != null) {
            detailBottomManagerFragment.HH(aweme, false);
        }
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.mLoadMoreLayout.LJIIL();
        this.f1650t = false;
        this.a = false;
        C819590Vyk.LJ(AppContextManager.INSTANCE.getApplicationContext(), exc);
    }

    private boolean LLLIIII(Aweme aweme) {
        if (C21621719cq.LJIILIIL(aweme) || aweme.getAwemeType() == 5000 || aweme.getAwemeType() == 8000 || aweme.getAwemeType() == 115 || C1994307ko.Yk1(getContext()).isCommerceHybridPage()) {
            return true;
        }
        return false;
    }

    private void LLLIIIL(String str) throws JSONException {
        AbstractFeedAdapter abstractFeedAdapter;
        if (str != null && (abstractFeedAdapter = this.mAdapter) != null && abstractFeedAdapter.getItems() != null) {
            List<Aweme> items = this.mAdapter.getItems();
            for (int i = 0; i < items.size(); i++) {
                Aweme aweme = items.get(i);
                if (aweme != null && str.equals(aweme.getAid())) {
                    onItemDeleted(i);
                    LLZ();
                    return;
                }
            }
        }
    }

    public final boolean LLLLZIL(Aweme aweme) {
        if (!super.isAwemeLiveMode(aweme) && aweme.getAwemeType() != 5000 && aweme.getAwemeType() != 8000 && !C1994307ko.Yk1(getContext()).isCommerceHybridPage()) {
            return false;
        }
        return true;
    }

    public final void LLZLLIL(boolean z) {
        boolean z2;
        if (this.s != null) {
            Aweme currentAweme = getCurrentAweme();
            boolean z3 = true;
            if (currentAweme != null && (currentAweme.getAwemeType() == 5000 || currentAweme.getAwemeType() == 8000)) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zFB = fB();
            if (!z || z2 || !zFB) {
                z3 = false;
            }
            this.s.pK(z3);
            if (z3) {
                resetCleanMode();
            }
        }
    }

    public void LLZZZIL(List<Aweme> list) {
        int iLLLLIILLL = LLLLIILLL(list);
        if (iLLLLIILLL != -1 && iLLLLIILLL < this.mAdapter.getCount()) {
            if (this.mAdapter != null && this.mViewPager.getExpectedAdapterCount() != this.mAdapter.getCount()) {
                this.mAdapter.notifyDataSetChanged();
            }
            this.mViewPager.LJJIL(iLLLLIILLL, false);
            LLLZL((Aweme) ((ArrayList) list).get(iLLLLIILLL));
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailFailed(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.L0.onBatchDetailFailed(exc);
        C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f11540b);
        DmtStatusView statusViewSafely = getStatusViewSafely(false);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(8);
        }
        Activity activity = getActivity();
        if (activity != null) {
            PerfServiceImpl.LIZ().getRoutePageReportHelper("detail", activity).addDataFailedStage(activity, 1, "dataFailed");
        }
    }

    @Subscribe
    public void onCommentEvent(C1051100dLl c1051100dLl) {
        if (c1051100dLl != null && c1051100dLl.LIZ == 3) {
            Object[] objArr = (Object[]) c1051100dLl.LIZIZ;
            FeedParam feedParam = this.param;
            if (feedParam != null && objArr[1] != null) {
                IStarListApi iStarListApi = StarListHelper.LIZ;
                StarListHelper.LIZ(feedParam, getCurrentAweme(), new C20846816b9(3, this.param.getChallengeId(), "", getCurrentAweme().getAid(), getCurrentAweme().getAuthorUid(), ""));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onConfigurationChanged(Configuration configuration) {
        DetailBottomManagerFragment detailBottomManagerFragment;
        super.onConfigurationChanged(configuration);
        C0LML c0lml = this.s;
        if (c0lml != null) {
            PadBusinessFeedServiceImpl.LJIIZILJ().LJIIJJI(c0lml.getView(), configuration);
        }
        if (BravoCommentDetailFeedInputOptAB.LIZIZ() && (detailBottomManagerFragment = this.r) != null) {
            PadBusinessFeedServiceImpl.LJIIZILJ().LJIIJJI(detailBottomManagerFragment.getView(), configuration);
        }
    }

    @Subscribe
    public void onEvent(C545940LMn c545940LMn) {
        if (c545940LMn != null && c545940LMn.LIZ == getActivity().hashCode() && !this.A) {
            this.A = true;
            tryPlay(getCurrentAweme(), false, getCurViewHolder());
        }
    }

    @Subscribe
    public void onHideCommentInputFragmentEvent(C546000LMt c546000LMt) {
        DetailBottomManagerFragment detailBottomManagerFragment;
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (c546000LMt.LIZIZ != activity.hashCode()) {
            return;
        }
        if (c546000LMt.LIZ) {
            C0LML c0lml = this.s;
            if (c0lml != null) {
                c0lml.dismissAllowingStateLoss();
                this.s = null;
                return;
            }
            return;
        }
        Fragment fragment = getFragment();
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        g();
        if (C00D3.LIZ != 1 || (detailBottomManagerFragment = this.r) == null) {
            return;
        }
        detailBottomManagerFragment.HH(getAweme(), false);
    }

    @Subscribe
    public void onMaskLayerCancelFollowEvent(C2032507qy c2032507qy) {
        Aweme aweme;
        if (!TextUtils.equals(c2032507qy.LIZJ, getEventType()) || !((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(10))).booleanValue() || (aweme = c2032507qy.LIZ) == null) {
            return;
        }
        onCancelFollow(aweme, c2032507qy.LIZIZ, c2032507qy.LIZLLL);
    }

    @Subscribe
    public void onShowAdLayoutEvent(C545990LMs c545990LMs) {
        if (this.mAdapter.getItem(this.mCurIndex) != null && TextUtils.equals(c545990LMs.LIZIZ, this.mAdapter.getItem(this.mCurIndex).getAid())) {
            if (c545990LMs.LIZ) {
                LLZLL(true);
            } else {
                LLZLL(false);
            }
        }
    }

    @Subscribe
    public void onStarShareReportEvent(C0LND c0lnd) {
        if (c0lnd.LIZ == null && getCurrentAweme() == null) {
            return;
        }
        IStarListApi iStarListApi = StarListHelper.LIZ;
        StarListHelper.LIZ(this.param, getCurrentAweme(), new C20846816b9(2, this.param.getChallengeId(), "", c0lnd.LIZ.getAid(), c0lnd.LIZ.getAuthorUid(), ""));
    }

    @Subscribe
    public void onVideoProgressEvent(C0LMU c0lmu) {
        Aweme aweme = c0lmu.LIZ;
        if (aweme != null) {
            if (!C0LNQ.LIZ.LIZIZ(aweme.getAid()) && c0lmu.LIZIZ > 33.3d && ShareUtilImpl.LJJJLIIL().LJJIJLIJ(0)) {
                showShareGuide(0);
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
            }
        } else {
            C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f11540b);
        }
        this.f1650t = false;
    }

    public static List<Aweme> LLLIZZ(List<Aweme> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Aweme aweme : list) {
                if (aweme.isLive()) {
                    StreamUrlModel streamUrlModel = aweme.getStreamUrlModel();
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (Room.isValid(liveRoom) || (aweme.getRoom() != null && streamUrlModel != null && !TextUtils.isEmpty(streamUrlModel.id))) {
                        if (!Room.isValid(liveRoom)) {
                            RoomFeedCellStruct roomFeedCellStruct = new RoomFeedCellStruct();
                            roomFeedCellStruct.room = RoomStruct.fromAweme(aweme);
                            aweme.setRoomFeedCellStruct(roomFeedCellStruct);
                        }
                    }
                }
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void deleteItemWithSearchPosition(Object obj) throws JSONException {
        if (!(obj instanceof Aweme)) {
            return;
        }
        Aweme aweme = (Aweme) obj;
        if (TextUtils.isEmpty(aweme.getAid())) {
            return;
        }
        List<Aweme> items = this.mAdapter.getItems();
        int iIndexOf = items.indexOf(obj);
        if (iIndexOf != -1 && SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerOut()) {
            while (true) {
                iIndexOf++;
                if (iIndexOf >= items.size()) {
                    break;
                }
                items.get(iIndexOf).setSearchPosition(r1.getSearchPosition() - 1);
            }
        }
        LLLIIIL(aweme.getAid());
    }

    public final void m(AbstractFeedAdapter abstractFeedAdapter) {
        C0LMT c0lmtLLLLLJIL = LLLLLJIL();
        if (!c0lmtLLLLLJIL.LIZ) {
            return;
        }
        if (c0lmtLLLLLJIL instanceof C546010LMu) {
            abstractFeedAdapter.LJJLIIIJLJLI(0);
            return;
        }
        if (!(c0lmtLLLLLJIL instanceof C545860LMf)) {
            return;
        }
        String feedConfigType = ((C545860LMf) c0lmtLLLLLJIL).LIZIZ;
        Intrinsics.checkNotNullParameter(feedConfigType, "feedConfigType");
        for (Map.Entry<Integer, FeedTypeConfig> entry : abstractFeedAdapter.getFeedTypeConfigMap().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if (Intrinsics.areEqual(entry.getValue().LIZ(), feedConfigType)) {
                abstractFeedAdapter.LJJLIIIJLJLI(iIntValue);
                return;
            }
        }
    }

    @Subscribe
    public void onCommentDialogEvent(C1043940dAD c1043940dAD) {
        boolean z;
        boolean z2;
        Fragment fragment;
        DetailBottomManagerFragment detailBottomManagerFragment;
        Activity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            if (c1043940dAD.LIZJ != activity.hashCode()) {
                return;
            }
            if (c1043940dAD.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            setCommentDialogShowing(z);
            if (c1043940dAD.LIZ == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            handleCommentDialogShow(z2);
            if (c1043940dAD.LIZ != 1 && (fragment = getFragment()) != null && fragment.getUserVisibleHint()) {
                g();
                if (C00D3.LIZ == 1 && (detailBottomManagerFragment = this.r) != null) {
                    detailBottomManagerFragment.HH(getAweme(), false);
                }
            }
        }
    }

    @Subscribe
    public void onDeleteLivePreviewEvent(C0LNJ c0lnj) {
        if (!TextUtils.equals(getEventType(), c0lnj.LIZIZ) || c0lnj.LIZ == null) {
            return;
        }
        if ("draw".equals(c0lnj.LIZJ)) {
            Task<Void> taskDelay = Task.delay(500L);
            AContinuationS301S0200000_13 aContinuationS301S0200000_13 = new AContinuationS301S0200000_13(this, c0lnj, 5);
            Executor executor = Task.UI_THREAD_EXECUTOR;
            taskDelay.continueWith(aContinuationS301S0200000_13, executor);
            Task.delay(700L).continueWith(new AContinuationS301S0200000_13(this, c0lnj, 6), executor);
            return;
        }
        if (!"boost".equals(c0lnj.LIZJ) || c0lnj.LIZ == getCurrentAweme() || c0lnj.LIZ == null) {
            return;
        }
        feedDataContext().LJIIJ(c0lnj.LIZ.getAid(), "none");
    }

    @Subscribe
    public void onDuetSettingEvent(C545970LMq c545970LMq) {
        Aweme aweme;
        if (c545970LMq == null || (aweme = c545970LMq.LIZ) == null) {
            return;
        }
        for (Aweme aweme2 : this.mAdapter.getItems()) {
            if (aweme2.getAid().equals(aweme.getAid())) {
                aweme2.setDuetSetting(aweme.getDuetSetting());
                aweme2.setReactSetting(aweme.getReactSetting());
                aweme2.setItemShare(aweme.getItemShare());
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C411320Fxn c411320Fxn) {
        AlphaAnimation alphaAnimation;
        if (!TextUtils.equals(this.param.getEventType(), "poi_page")) {
            return;
        }
        IFeedViewHolder curViewHolder = getCurViewHolder();
        if (curViewHolder instanceof VideoViewHolder) {
            int i = c411320Fxn.LIZ;
            final ViewGroup viewGroup = ((VideoViewHolder) curViewHolder).B;
            if (viewGroup != null) {
                if (i == 1) {
                    alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0LMV
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            ViewGroup viewGroup2 = viewGroup;
                            if (viewGroup2 instanceof AwemeIntroInfoLayout) {
                                ((AwemeIntroInfoLayout) viewGroup2).setIntercept(true);
                            }
                        }
                    });
                } else {
                    alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0LMW
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            ViewGroup viewGroup2 = viewGroup;
                            if (viewGroup2 instanceof AwemeIntroInfoLayout) {
                                ((AwemeIntroInfoLayout) viewGroup2).setIntercept(false);
                            }
                        }
                    });
                }
                alphaAnimation.setFillAfter(true);
                alphaAnimation.setDuration(100L);
                viewGroup.startAnimation(alphaAnimation);
            }
        }
    }

    @Subscribe
    public void onHalfChatEvent(C08ES c08es) {
        Fragment fragment;
        if (c08es == null) {
            return;
        }
        if (JxVideoHolderDiffStructExp.LIZ(Boolean.FALSE, getEventType(), getTabName(), this.param.getGdLabel())) {
            return;
        }
        if (!C21621719cq.LJIILJJIL(getCurViewHolder()) || !(getActivity() instanceof AnonymousClass1463)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHalfChatEvent ");
            sb.append(c08es.LIZ);
            CrashlyticsWrapper.log(4, "DetailFragmentPanel", StringBuilderCache.release(sb));
            int i = c08es.LIZ;
            if (i == 0) {
                C0LML c0lml = this.s;
                if (c0lml != null) {
                    c0lml.dismissAllowingStateLoss();
                    this.s = null;
                    return;
                }
                return;
            }
            if (i != 3 || (fragment = getFragment()) == null || !fragment.getUserVisibleHint()) {
                return;
            }
            g();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onIMMessageRecalled(C0LRC c0lrc) {
        InterfaceC1351250l9s interfaceC1351250l9s;
        if (TextUtils.equals(this.param.getFrom(), "from_chat") && c0lrc != null && (interfaceC1351250l9s = this.B) != null && (interfaceC1351250l9s instanceof ExtDetailChatOperator) && c0lrc.LIZIZ == ((ExtDetailChatOperator) interfaceC1351250l9s).getCurrentShowIndex().longValue()) {
            this.g = true;
            ((PlayerControllerV2) this.mPlayerController).LJJIIZI();
            getViewPager().setVisibility(4);
            Activity activity = getActivity();
            DmtDialog.Builder builder = new DmtDialog.Builder(activity);
            builder.setTitle("消息已被撤回");
            builder.setPositiveButton("确认", new ACListenerS541S0100000_13(activity, 24));
            builder.create().showDmtDialog().setCancelable(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC19889612l9
    public final void onPlayCompletedToShowShareGuide(String str) {
        if (!isViewValid()) {
            return;
        }
        if (TextUtils.equals(this.b, str)) {
            this.g1++;
        } else {
            this.g1 = 1;
            this.b = str;
        }
        if (this.g1 == 2 && ShareUtilImpl.LJJJLIIL().LJJIJLIJ(0)) {
            if (!C0LNQ.LIZ.LIZIZ(str)) {
                showShareGuide(0);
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

    @Subscribe
    public void onSeekBarDragEvent(C545980LMr c545980LMr) {
        IFeedViewHolder curFeedViewHolderExcludeLive;
        if (this != c545980LMr.LIZJ || (curFeedViewHolderExcludeLive = getCurFeedViewHolderExcludeLive()) == null || c545980LMr.LIZIZ == null || curFeedViewHolderExcludeLive.getAweme() == null || !c545980LMr.LIZIZ.getAid().equals(curFeedViewHolderExcludeLive.getAweme().getAid())) {
            return;
        }
        if (curFeedViewHolderExcludeLive.getFeedVM() != null) {
            curFeedViewHolderExcludeLive.getFeedVM().R4.setValue(Boolean.valueOf(c545980LMr.LIZ));
        }
        C2287341EYf c2287341EYf = this.R;
        if (c2287341EYf != null) {
            c2287341EYf.LJII = c545980LMr.LIZ;
        }
    }

    public final boolean r(FeedParam feedParam) {
        if (!p() && !TextUtils.equals("from_follow_often_watch", feedParam.getFrom()) && !feedParam.isHotSpot() && !TextUtils.equals("from_recent_update", feedParam.getFrom()) && (feedParam.getVideoType() != 0 || (!TextUtils.equals(feedParam.getFrom(), "from_profile_other") && !TextUtils.equals(feedParam.getFrom(), "from_profile_self")))) {
            String eventType = feedParam.getEventType();
            if (!TextUtils.equals(eventType, "compilation_play") && !TextUtils.equals(eventType, "compilation_recommend") && !C546060LMz.LIZIZ(feedParam) && !"flash_mob_topboard".equals(feedParam.getEventType())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            g();
            if (getActivity() != null && getAweme() != null && getAweme().getAuthor() != null && getAweme().getAuthor().isBlock() && getAweme().getAuthor().getFollowStatus() == 0) {
                if (TextUtils.equals(getFrom(), "from_rec_large_card") || TextUtils.equals(getFrom(), "from_relation_list_card")) {
                    getActivity().finish();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final String tryPlay(Aweme aweme) {
        if (this.x) {
            Activity activity = getActivity();
            if ((activity == null || !BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LIZ(activity)) && !PoiServiceImpl.LLJJJJLIIL().LJLJJI(getCurrentAwemeId())) {
                View playButtonSafely = getPlayButtonSafely(false);
                if (playButtonSafely != null) {
                    playButtonSafely.setAlpha(0.0f);
                }
                return super.tryPlay(aweme);
            }
            return "24";
        }
        return "25";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0LMH] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0LMY] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.07iP] */
    public C0LMC(FeedParam feedParam) {
        super(feedParam);
        this.f = new C0LNT();
        this.g = false;
        this.h = false;
        this.i = false;
        this.k = new C0LNZ() { // from class: X.0LMH
            @Override // X.C0LNZ
            public final void LIZ(List<? extends Aweme> list) {
                Lazy lazy = DetailADUpdateOpt.LIZ;
                if (((Boolean) DetailADUpdateOpt.LIZ.getValue()).booleanValue()) {
                    this.LIZ.LLZILL(new ArrayList(list), false, true);
                } else {
                    AbstractFeedAdapter abstractFeedAdapter = this.LIZ.mAdapter;
                    if (abstractFeedAdapter == null) {
                        return;
                    }
                    abstractFeedAdapter.setData(list);
                }
            }
        };
        this.l = 0;
        this.f1649m = 0;
        this.n = new ViewPager.SimpleOnPageChangeListener() { // from class: X.07iP
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (this.a.getActivity() != null && this.a.getFragment().isAdded() && i == 0) {
                    C0LMC c0lmc = this.a;
                    Aweme item = c0lmc.mAdapter.getItem(c0lmc.mViewPager.getCurrentItem());
                    if (item == C2002107m4.al1((FragmentActivity) this.a.getActivity())) {
                        CrashlyticsWrapper.log(3, "DetailFragmentPanel", "same aweme, do not call AwemeChangeCallBack");
                    } else {
                        C2002107m4.cl1((FragmentActivity) this.a.getActivity(), item);
                    }
                }
            }
        };
        this.x = true;
        this.z = new HashSet<>();
        this.A = false;
        this.K = 0;
        this.N = false;
        this.f1646O = null;
        this.P = null;
        this.S = false;
        this.W = 0;
        this.f1647X = new ArrayList();
        this.Z = false;
        this.H0 = "";
        this.P0 = false;
        this.V0 = -1;
        this.b1 = -1.0f;
        this.g1 = 0;
        this.p1 = false;
        this.u1 = false;
        this.v1 = false;
        this.x1 = false;
        this.C1 = new C1232340i45();
        this.H1 = false;
        this.L1 = false;
        this.V1 = false;
        this.b2 = false;
        this.g2 = false;
        this.u2 = 0;
        this.v2 = false;
        this.V = new AbstractC545820LMb(this) { // from class: X.0LMY
            {
                super(this);
            }
        };
    }

    public int LLLLIILLL(List<Aweme> list) {
        Aweme aweme;
        if (!CollectionUtils.isEmpty(list)) {
            int index = this.param.getPoiFeedParam().getIndex();
            if (index > 0 && index < list.size() && (aweme = list.get(index)) != null && (TextUtils.equals(aweme.getAid(), LLLJ()) || StringUtils.equal(aweme.getRepostGroupId(), LLLJ()))) {
                return index;
            }
            if (LLLJ() == null) {
                EnsureManager.ensureNotReachHere(new Throwable(), "DetailFragmentPanelLocation: getAid() == null");
            }
            for (int i = 0; i < list.size(); i++) {
                Aweme aweme2 = list.get(i);
                if (aweme2 != null && (TextUtils.equals(aweme2.getAid(), LLLJ()) || StringUtils.equal(aweme2.getRepostGroupId(), LLLJ()))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getCurrentIndex:");
                    sb.append(i);
                    sb.append("  aid:");
                    sb.append(LLLJ());
                    CrashlyticsWrapper.log(4, "DetailFragmentPanel", StringBuilderCache.release(sb));
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    public List<Aweme> LLLLLIL(AbstractC1023460cdB abstractC1023460cdB) {
        InterfaceC1351250l9s interfaceC1351250l9s;
        AbstractC1023460cdB<Object, Object> abstractC1023460cdB2;
        List<Aweme> listLLLL = null;
        if (VideoDetailLaunchOptAB.LIZIZ().LIZ() && VideoDetailLaunchOptAB.LIZJ(getEventType())) {
            WeakReference<AbstractC1023460cdB<Object, Object>> weakReference = C0LPE.LIZIZ;
            if (weakReference != null) {
                abstractC1023460cdB2 = weakReference.get();
            } else {
                abstractC1023460cdB2 = null;
            }
            if (Intrinsics.areEqual(abstractC1023460cdB2, abstractC1023460cdB) && C0LPE.LIZ()) {
                try {
                    List<Aweme> list = C0LPE.LJFF;
                    C0LPE.LJFF = null;
                    listLLLL = list;
                } catch (Throwable th) {
                    C0LPE.LJFF = null;
                    throw th;
                }
            }
            String strLIZ = DetailDataMonitor.LIZ(listLLLL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DetailFragmentPanel, getOutAwemes 1 : ");
            sb.append(strLIZ);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb));
        }
        if (listLLLL == null) {
            listLLLL = LLLL(abstractC1023460cdB, getEventType());
            String strLIZ2 = DetailDataMonitor.LIZ(listLLLL);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DetailFragmentPanel, getOutAwemes 2 : ");
            sb2.append(strLIZ2);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb2));
        }
        if (listLLLL == null && (interfaceC1351250l9s = this.B) != null && (interfaceC1351250l9s instanceof C0LMX) && TextUtils.equals(getFrom(), "from_chat")) {
            List<Aweme> awemeList = ((C0LMX) this.B).getAwemeList();
            String strLIZ3 = DetailDataMonitor.LIZ(awemeList);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DetailFragmentPanel, getOutAwemes 3 : ");
            sb3.append(strLIZ3);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb3));
            return awemeList;
        }
        return listLLLL;
    }

    public final int LLLLLILLIL(Aweme aweme) {
        if (aweme != null && aweme.getAid() != null) {
            int i = 0;
            for (Aweme aweme2 : this.mAdapter.getItems()) {
                if (aweme2 != null) {
                    if (C21629519e6.LJJLIIIJLJLI(aweme2) && aweme2.getStoryGroup().getStoryIdList() != null) {
                        List<StoryIdStruct> storyIdList = aweme2.getStoryGroup().getStoryIdList();
                        for (int i2 = 0; i2 < storyIdList.size(); i2++) {
                            if (storyIdList.get(i2) != null) {
                                String storyId = storyIdList.get(i2).getStoryId();
                                if (aweme.getAid().equals(storyId)) {
                                    return i + 1;
                                }
                                if (((ArrayList) this.f1647X).contains(storyId)) {
                                    i++;
                                }
                            }
                        }
                    } else {
                        if (aweme.getAid().equals(aweme2.getAid())) {
                            return i + 1;
                        }
                        i++;
                    }
                }
            }
            if (i != 0) {
                return i;
            }
        }
        return 1;
    }

    public void LLLLLLLZIL(ViewGroup viewGroup) throws Throwable {
        boolean z;
        float f;
        int i = C14HE.LJIIL;
        if ((!C920003bv.LIZ.LJIIIIZZ) && this.param.isHotSpot()) {
            z = true;
        } else {
            z = false;
        }
        if (!this.param.hasExclusivePoiWidget()) {
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id._4i__res_0x7f0ac61e);
            if (LLLLLZIL(viewGroup) && this.param.isBasicSeekBar()) {
                FrameLayout frameLayoutLLLLII = LLLLII();
                if (frameLayoutLLLLII != null) {
                    ArrayList arrayList = new ArrayList(frameLayoutLLLLII.getChildCount());
                    for (int i2 = 0; i2 < frameLayoutLLLLII.getChildCount(); i2++) {
                        arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayoutLLLLII, i2));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(frameLayoutLLLLII);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        LLJZIJLIL((View) it.next(), viewGroup);
                    }
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b47, viewGroup, true);
            }
            CustomizedUISeekBar customizedUISeekBar = (CustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4i__res_0x7f0ac61d);
            if (customizedUISeekBar != null && ((Boolean) MainSeekBarDrawRegionAB.LIZ.getValue()).booleanValue()) {
                customizedUISeekBar.setTranslationZ(0.0f);
            }
            RoundImageView roundImageView = (RoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qer);
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ufd);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4i9_res_0x7f0ac61c);
            if (customizedUISeekBar != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) customizedUISeekBar.getLayoutParams();
                if (z) {
                    f = 61.0f;
                } else {
                    f = 48.0f;
                }
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customizedUISeekBar, marginLayoutParams);
                this.I = new C1679380th7(new C1671620tUb(customizedUISeekBar, linearLayout, roundImageView, viewGroup2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), this);
            }
        }
    }

    @Subscribe
    public void onAwemeDeleteEvent(DeleteAwemeEvent deleteAwemeEvent) throws JSONException {
        InterfaceC1964307fy interfaceC1964307fy;
        Aweme aweme;
        if (deleteAwemeEvent.LIZ != null && (TextUtils.equals(deleteAwemeEvent.LIZIZ, "homepage_mediumvideo") || TextUtils.equals(deleteAwemeEvent.LIZIZ, "homepage_hangout"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeleteAwemeEvent");
            sb.append(deleteAwemeEvent.LIZ.getAid());
            CrashlyticsWrapper.logExcludePoorDevice(4, "DetailFragmentPanel", StringBuilderCache.release(sb));
            AwemeService.LJIJI().LLIIIZ(deleteAwemeEvent.LIZ);
            feedMobContext().LJII(deleteAwemeEvent.LIZ.getAid());
        }
        if (TextUtils.equals(getEventType(), deleteAwemeEvent.LIZIZ)) {
            Aweme aweme2 = deleteAwemeEvent.LIZ;
            if (aweme2 != null && aweme2.isAd() && this.j != null) {
                onItemDeleted(this.mAdapter.getItems().indexOf(deleteAwemeEvent.LIZ));
                onPageSelected();
                return;
            }
            if (FamiliarTabService.INSTANCE.getLastReadDataManager().LIZ() && TextUtils.equals(deleteAwemeEvent.LIZIZ, "homepage_familiar") && (aweme = deleteAwemeEvent.LIZ) != null && !TextUtils.isEmpty(aweme.getStoryWrappedAwemeId()) && isCurStoryWrappedAweme()) {
                Aweme aweme3 = deleteAwemeEvent.LIZ;
                this.mStoryFeedViewModel.Sn(aweme3, aweme3.getStoryWrappedAwemeId(), new AObjectS738S0100000_13(this, 4), true);
                return;
            }
            Aweme aweme4 = deleteAwemeEvent.LIZ;
            if (aweme4 == null || (interfaceC1964307fy = this.mDeleteItemListener) == null || !interfaceC1964307fy.PU(aweme4)) {
                return;
            }
            onPageSelected();
        }
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailFailed(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        if (getArguments().getString("fromXiaoyiCard", "").equals("true")) {
            TimonTransmit.android_view_View_postDelayed(this.o, new Runnable() { // from class: X.07lT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNegativeToast(this.a.getContext(), R.string.__res_0x7f116154).show();
                    this.a.getActivity().finish();
                }
            }, 1000L);
        }
        try {
            String string = getActivity().getIntent().getExtras().getString("uri_string", "");
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam(Scene.SCENE_SERVICE, "detail_error");
            new StringBuilder();
            eventMapBuilder.appendParam("api_path", O.C(string, " error :", exc.getMessage()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("request_source_biz_empty", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "sendErrorEvent", "(Ljava/lang/Exception;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.pa.det5", "sendErrorEvent", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.L0.onDetailFailed(exc);
        C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f11540b);
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(0);
            statusViewSafely.showError();
        }
        Activity activity = getActivity();
        if (activity != null) {
            PerfServiceImpl.LIZ().getRoutePageReportHelper("detail", activity).addDataFailedStage(activity, 1, "dataFailed");
        }
    }

    @Subscribe
    public void onDislikeUserEvent(C1232390i4A c1232390i4A) {
        Aweme currentAweme;
        String str;
        int iIntValue;
        if (c1232390i4A != null && c1232390i4A.LIZ != null) {
            boolean z = false;
            if (TextUtils.equals(getEventType(), "homepage_familiar") && (currentAweme = getCurrentAweme()) != null && currentAweme.getAuthor() != null) {
                if (TextUtils.isEmpty(currentAweme.getRepostFromGroupId())) {
                    str = "item";
                } else {
                    str = UGCMonitor.TYPE_REPOST;
                }
                FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
                String str2 = familiarTabService.getRecommendReasonMap().get(currentAweme.getAuthorUid());
                Integer num = familiarTabService.getAwemeImprIdMap().get(currentAweme.getAid());
                RelationService relationService = RelationService.INSTANCE;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                relationService.mobFollowCardBind(new C19423610sB(iIntValue, currentAweme, "delete", str2, str));
                TrackerAttributionWrapper.LIZLLL("follow_card_lint", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "onDislikeUserEvent", "(Lcom/ss/android/ugc/aweme/feed/event/DislikeUserEvent;)V", "0");
            }
            if (getActivity() == null || getActivity().getIntent() == null || !getActivity().getIntent().getBooleanExtra("story_feed_can_show_btn", false)) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail panel dislike event remove flag = ");
            sb.append(z);
            CrashlyticsWrapper.log(4, "story_tab_data_rec", StringBuilderCache.release(sb));
            if (z) {
                String uid = c1232390i4A.LIZ.getUid();
                if (isViewValid() && !CollectionUtils.isEmpty(this.mAdapter.getItems())) {
                    if (C21621719cq.LJJIII(getCurViewHolder())) {
                        pauseCurrentPlayerWithListener();
                    }
                    if (this.mAdapter.LJJLIL(uid)) {
                        doUnSelect();
                        handleAfterDeletion();
                        invokeSelectCallback(this.mViewPager.getCurrentItem());
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C0LR7 c0lr7) {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            if (TextUtils.equals(currentAweme.getAid(), c0lr7.LIZ) && TextUtils.equals(this.param.getEventType(), "poi_page")) {
                PoiBizStruct poiBizStruct = currentAweme.getPoiBizStruct();
                if (poiBizStruct != null) {
                    poiBizStruct.setPoiAwemeTagRateStruct(null);
                }
            } else {
                return;
            }
        }
        IFeedViewHolder curViewHolder = getCurViewHolder();
        if (curViewHolder instanceof VideoViewHolder) {
            VideoViewHolder videoViewHolder = (VideoViewHolder) curViewHolder;
            FrameLayout frameLayout = videoViewHolder.C;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.t_c_res_0x7f0a8543).setVisibility(8);
            }
            ViewGroup viewGroup = videoViewHolder.B;
            if (viewGroup != null) {
                viewGroup.setAlpha(1.0f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onVideoPlayerEvent(C871930Y2i c871930Y2i) {
        super.onVideoPlayerEvent(c871930Y2i);
        if (c871930Y2i != null && c871930Y2i.LIZJ == 5 && getActivity() != null && getActivity().getIntent() != null && !Keva.getRepo("collection_popup_keva").getBoolean("collection_popup_showed", false) && !TextUtils.isEmpty(getActivity().getIntent().getStringExtra("increase_collection_count_yesterday"))) {
            Activity activity = getActivity();
            String stringExtra = getActivity().getIntent().getStringExtra("increase_collection_count_yesterday");
            if (activity != null) {
                DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                builder.setIcon(R.drawable.__res_0x7f08177d);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activity.getApplicationContext().getString(R.string.__res_0x7f1123d8));
                sb.append(" ");
                sb.append(stringExtra);
                sb.append(" ");
                sb.append(activity.getApplicationContext().getString(R.string.__res_0x7f1123d9));
                builder.setMessage(StringBuilderCache.release(sb));
                builder.setPositiveButton(R.string.__res_0x7f1123da, (DialogInterface.OnClickListener) null);
                builder.setLandscape(PadCommonServiceImpl.LIZJ().LIZIZ());
                builder.create().showDmtDialog();
                Keva.getRepo("collection_popup_keva").storeBoolean("collection_popup_showed", true);
            }
        }
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        C0LML c0lml = this.s;
        if (c0lml != null) {
            c0lml.N8();
        }
        DetailBottomManagerFragment detailBottomManagerFragment = this.r;
        if (detailBottomManagerFragment != null) {
            detailBottomManagerFragment.wV(true);
        }
        LLLLJ().LIZ(true);
        if (p()) {
            LLLIIIIL();
        }
        if (!p()) {
            FeedParam feedParam = this.param;
            if (!feedParam.hasExclusivePoiWidget() && !"click_push_douyin_select".equals(feedParam.getEventType()) && !"friend_more".equals(feedParam.getFrom()) && !TextUtils.equals("from_follow_often_watch", feedParam.getFrom()) && !TextUtils.equals("from_recent_update", feedParam.getFrom()) && !feedParam.isFromPoiTradeDou() && !"homepage_fresh_subpage".equals(feedParam.getScene()) && (feedParam.getFrom() == null || !"im_friend_recommend".equals(feedParam.getFrom()))) {
                return;
            }
        }
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(0);
            statusViewSafely.showError();
        }
    }

    @Override // X.InterfaceC2264641Ddj
    public final boolean E71(C0LO6 c0lo6) {
        Aweme aweme;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.mAdapter == null || getItemCount() <= 0) {
            return false;
        }
        if (c0lo6 instanceof C0LO7) {
            C0LO7 c0lo7 = (C0LO7) c0lo6;
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            if (abstractFeedAdapter == null) {
                return false;
            }
            List<Aweme> items = abstractFeedAdapter.getItems();
            List<String> list = c0lo7.LIZIZ;
            Aweme awemeLLLLIL = LLLLIL();
            if (awemeLLLLIL == null) {
                if (getCurrentAweme() != null) {
                    awemeLLLLIL = getCurrentAweme();
                } else {
                    awemeLLLLIL = new Aweme();
                }
            }
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    if (TextUtils.equals(awemeLLLLIL.getAid(), list.get(i))) {
                        doUnSelect();
                        if (this.mCurrentPosition == items.size() - 1) {
                            items.remove(this.mCurrentPosition);
                        } else {
                            setCurrentItem(this.mCurrentPosition + 1, true);
                            items.remove(this.mCurrentPosition - 1);
                        }
                        z3 = true;
                    } else {
                        i++;
                    }
                } else {
                    z3 = false;
                    break;
                }
            }
            boolean z4 = false;
            for (int i2 = 0; i2 < list.size(); i2++) {
                Iterator<Aweme> it = items.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (TextUtils.equals(it.next().getAid(), list.get(i2))) {
                        it.remove();
                        z4 = true;
                        break;
                    }
                }
            }
            if (z3 && !items.isEmpty()) {
                onPageSelected();
            }
            if (!z4 && !z3) {
                return false;
            }
        } else if (c0lo6 instanceof C0LO5) {
            C0LO5 c0lo5 = (C0LO5) c0lo6;
            AbstractFeedAdapter abstractFeedAdapter2 = this.mAdapter;
            if (abstractFeedAdapter2 == null) {
                return false;
            }
            Iterator<Aweme> it2 = abstractFeedAdapter2.getItems().iterator();
            if (getCurrentAweme() != null) {
                aweme = getCurrentAweme();
            } else {
                aweme = new Aweme();
            }
            if (TextUtils.equals(aweme.getAuthorUid(), c0lo5.LIZIZ)) {
                doUnSelect();
                setCurrentItem(this.mCurrentPosition + 1, true);
                z2 = false;
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            while (it2.hasNext()) {
                if (TextUtils.equals(it2.next().getAuthorUid(), c0lo5.LIZIZ)) {
                    it2.remove();
                    z2 = true;
                }
            }
            if (z && !this.mAdapter.getItems().isEmpty()) {
                onPageSelected();
            }
            if (!z2 && !z) {
                return false;
            }
        } else {
            if (!(c0lo6 instanceof C545870LMg)) {
                return false;
            }
            C545870LMg c545870LMg = (C545870LMg) c0lo6;
            LLLIIL(c545870LMg.LIZIZ, c545870LMg.LIZJ, null);
        }
        this.mAdapter.notifyDataSetChanged();
        s();
        this.L0.handleAfterDetailItemDeletion();
        return true;
    }

    public void LLLZI(boolean z) {
        DetailBottomManagerFragment detailBottomManagerFragment;
        boolean zLLLLZIL;
        boolean z2 = z;
        this.x1 = true;
        IJxAdaptation iJxAdaptationLJ = DefaultJxAdaptation.LJ();
        getEventType();
        getTabName();
        this.param.getGdLabel();
        iJxAdaptationLJ.LIZLLL();
        if (this.param.hasExclusivePoiWidget() || this.param.isCommerceHybridPage() || getActivity() == null || getActivity().isFinishing() || getFragment() == null) {
            return;
        }
        if (!Boolean.valueOf(LLLLJ().LJJJJL()).booleanValue()) {
            z2 = false;
        }
        if (Boolean.valueOf(LLLLJ().LJIJ()).booleanValue() && !LLLIL()) {
            DetailBottomManagerFragment detailBottomManagerFragment2 = this.r;
            if (detailBottomManagerFragment2 == null) {
                this.r = DetailBottomManagerFragment.uV(getFragment().getView(), getChildFragmentManager(), getParam(), this);
            } else {
                detailBottomManagerFragment2.vV(this, getChildFragmentManager());
            }
        }
        if (!BravoCommentDetailFeedInputOptAB.LIZIZ()) {
            CommentService.LIZ.getClass();
            this.s = CommentServiceImpl.LLLL().LJLLI(getFragment().getView(), getChildFragmentManager(), getEnterFrom(true), getPreviousPage(), this, new InterfaceC1052670dOI() { // from class: X.0LMQ
                @Override // X.InterfaceC1052670dOI
                public final void LIZ() {
                    DialogShowingManager dialogShowingManager = this.LIZ.mDialogShowingManager;
                    if (dialogShowingManager != null) {
                        dialogShowingManager.setCommentKeyBoardShowing(false);
                    }
                }

                @Override // X.InterfaceC1052670dOI
                public final void LIZIZ() {
                    DialogShowingManager dialogShowingManager = this.LIZ.mDialogShowingManager;
                    if (dialogShowingManager != null) {
                        dialogShowingManager.setCommentKeyBoardShowing(true);
                    }
                }
            }, z2, this.param.getEnterMethodValue());
            LLLLLLL(getCurrentAweme());
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (detailBottomManagerFragment = this.r) != null) {
            detailBottomManagerFragment.HH(currentAweme, false);
            if (C00D4.LIZ && (zLLLLZIL = LLLLZIL(currentAweme))) {
                LLLII(zLLLLZIL);
            }
        }
        if (C2319041FjH.LIZIZ.LJIIJ()) {
            ((C1655810t56) ViewModelProviders.of(getFragment()).get(C1655810t56.class)).Q.observe(getFragment(), new AObserverS243S0100000_13(this, 7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDislikeAwemeEvent(X.C1351460lAD r9) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.onDislikeAwemeEvent(X.0lAD):void");
    }

    @Subscribe
    public void onEvent(C1215880hdX c1215880hdX) throws JSONException {
        String str = c1215880hdX.LIZ;
        if (this.param.isFromPoiFEFeed() && TextUtils.equals(str, this.param.getReactSessionId())) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("play_state", c1215880hdX.LIZIZ);
                jSONObject2.put("current_time", c1215880hdX.LIZJ);
                jSONObject2.put("current_item_id", c1215880hdX.LIZLLL);
                jSONObject2.put("react_id", this.param.getReactSessionId());
                jSONObject.put("data", jSONObject2);
                jSONObject.put("eventName", "video_state_change");
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).notifyRnAndH5(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.pa.det5", "oe", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Subscribe
    public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg c1681590tkg) throws Throwable {
        FakeCoverTransitionView fakeCoverTransitionView;
        Aweme aweme;
        DetailBottomManagerFragment detailBottomManagerFragment;
        Bundle arguments;
        Activity activityP;
        if ((TextUtils.equals(this.param.getFrom(), "from_chat") || TextUtils.equals(this.param.getFrom(), "from_profile_other") || TextUtils.equals(this.param.getFrom(), "from_profile_self") || TextUtils.equals(this.param.getFrom(), "homepage_video_hotsoon") || TextUtils.equals(this.param.getFrom(), "homepage_follow") || (((arguments = getArguments()) != null && arguments.getBoolean("fake_cover_transition", false)) || ((activityP = getActivityP()) != null && activityP.getIntent() != null && activityP.getIntent().getBooleanExtra("fake_cover_transition", false)))) && (fakeCoverTransitionView = this.c) != null) {
            fakeCoverTransitionView.LIZIZ(HideReason.FIRST_FRAME);
        }
        if (!this.g2 && TextUtils.equals(this.param.getEnterMethodValue(), "click") && TextUtils.equals(this.param.extra.get("enter_detail_continue_video_play"), ProfileManager.VERSION)) {
            VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
            videoPlayEvent.LJJJJI(this.param);
            videoPlayEvent.LJJLJ = this.param.getEnterMethodValue();
            videoPlayEvent.LJJLIIIJJIZ = this.param.getPreviousPage();
            videoPlayEvent.LIZJ = this.param.getEnterFrom();
            videoPlayEvent.LJJIJL = this.param.getmImprId();
            videoPlayEvent.LJJJJJ(getCurrentAweme());
            C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
            InterfaceC1067450dm8 trackNode = getCurViewHolder().getTrackNode();
            c1067490dmC.getClass();
            videoPlayEvent.LJIJJ(C1067490dmC.LIZJ(trackNode), new String[0]);
            try {
                if (this.param.getTracker() != null && !this.param.getTracker().isEmpty()) {
                    JSONObject jSONObject = new JSONObject(this.param.getTracker());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        videoPlayEvent.LIZLLL(next, jSONObject.optString(next));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.pa.det5", "rviplmofirfra", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            try {
                videoPlayEvent.LIZIZ(BtmSDK.INSTANCE.createReportParams("c70244.d0", PageFinder.via(getFragment())));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.de.pa.det5", "rviplmofirfra", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
            }
            this.g2 = true;
            videoPlayEvent.post();
        }
        if (LLLZ().booleanValue() && !this.V1) {
            LLLLLLLZIL(this.p);
            this.V1 = true;
            TimonTransmit.android_view_View_post(this.p, new ARunnableS152S0200000_13(this, c1681590tkg, 4));
        }
        this.C1.LIZIZ(c1681590tkg.LIZ, c1681590tkg.LIZIZ, this.mPlaySceneID, getEventType());
        try {
            if (!this.b2) {
                Bundle arguments2 = getArguments();
                if (arguments2 != null && arguments2.getString("current_time") != null) {
                    long j = Long.parseLong(arguments2.getString("current_time"));
                    if (j > 0) {
                        feedPlayerContext().LJJIIZ(((j * 1000.0f) / feedPlayerContext().LJIIIIZZ()) * 100.0f);
                    }
                }
                this.b2 = true;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.de.pa.det5", "checkDuration", "java/lang/Exception", ProfileManager.VERSION);
        }
        HashMap<String, Integer> map = DetailCommentInputPanelDelayOpt.LIZ;
        if (DetailCommentInputPanelDelayOpt.LIZ(getEventType()) > 0 && (aweme = getAweme()) != null && getActivity() != null && (detailBottomManagerFragment = this.r) != null) {
            detailBottomManagerFragment.HH(aweme, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LLLILZ(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r11) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.LLLILZ(java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handleVideoEvent(C21629419e5 c21629419e5) throws JSONException {
        Aweme currentAweme;
        String str;
        PublishMobParam publishMobParam;
        HashMap<String, String> map;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1668730tPw commerceDelegate;
        int i = c21629419e5.LIZ;
        int iIntValue = 0;
        if (i != 0) {
            switch (i) {
                case 8:
                    if (!isViewValid()) {
                        return;
                    }
                    this.mViewPager.setCanTouch(false);
                    this.mRefreshLayout.setCanTouch(false);
                    IFeedViewHolder curViewHolder = getCurViewHolder();
                    if (curViewHolder != null) {
                        InterfaceC1668730tPw commerceDelegate2 = curViewHolder.getCommerceDelegate();
                        if (commerceDelegate2 != null) {
                            commerceDelegate2.LLLLII();
                        }
                        curViewHolder.openCleanMode(true);
                    }
                    IFeedViewHolder lastFeedViewHolder = getLastFeedViewHolder(this.mPageChangeDown);
                    if (lastFeedViewHolder != null && (commerceDelegate = lastFeedViewHolder.getCommerceDelegate()) != null) {
                        getChildFragmentManager();
                        if (curViewHolder != null) {
                            curViewHolder.getVideoPlayerView();
                        }
                        commerceDelegate.LLLLIL();
                        break;
                    }
                    break;
                case 9:
                    if (getCurFeedViewHolder() == null || !getCurFeedViewHolder().isInDislikeMode()) {
                        this.mViewPager.setCanTouch(true);
                        this.mRefreshLayout.setCanTouch(true);
                        IFeedViewHolder curViewHolder2 = getCurViewHolder();
                        if (curViewHolder2 != null) {
                            if (MomentService.INSTANCE.LJJJI().LJI(getAweme())) {
                                curViewHolder2.openCleanMode(true);
                            } else {
                                curViewHolder2.openCleanMode(false);
                            }
                        }
                        if (this.r != null && this.s != null && !super.isAwemeLiveMode(getAweme()) && !MomentService.INSTANCE.LJJJI().LJI(getAweme())) {
                            C547910LUc c547910LUc = this.r.o;
                            if (c547910LUc != null && (mutableLiveData = c547910LUc.j) != null) {
                                mutableLiveData.postValue(Boolean.TRUE);
                            }
                            this.s.LP(this.r.l);
                            break;
                        }
                    }
                    break;
                case 10:
                    Activity activity = getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                        break;
                    }
                    break;
                case 11:
                    if (!NetworkUtils.isNetworkAvailable(getContext())) {
                        DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
                        return;
                    }
                    IFeedViewHolder curFeedViewHolderExcludeLive = getCurFeedViewHolderExcludeLive();
                    Object obj = c21629419e5.LIZIZ;
                    if (obj instanceof PublishMobParam) {
                        publishMobParam = (PublishMobParam) obj;
                    } else {
                        publishMobParam = null;
                    }
                    if (curFeedViewHolderExcludeLive != null && curFeedViewHolderExcludeLive.getAweme() != null) {
                        C1289540jYL c1289540jYL = new C1289540jYL();
                        c1289540jYL.LIZIZ("enter_from", getEventType());
                        c1289540jYL.LIZIZ("author_id", curFeedViewHolderExcludeLive.getAweme().getAuthorUid());
                        if (!TextUtils.isEmpty(C16EO.LJJIFFI(curFeedViewHolderExcludeLive.getAweme()))) {
                            c1289540jYL.LIZIZ("poi_id", C16EO.LJJIFFI(curFeedViewHolderExcludeLive.getAweme()));
                        }
                        if (C16EO.LJJJJJ(getEventType())) {
                            c1289540jYL.LIZIZ("city_info", C16EO.LJI());
                            c1289540jYL.LIZIZ("distance_info", C16EO.LJIIIZ(curFeedViewHolderExcludeLive.getAweme()));
                            c1289540jYL.LIZIZ("poi_type", C16EO.LJJII(curFeedViewHolderExcludeLive.getAweme()));
                            c1289540jYL.LIZIZ("poi_channel", "");
                        }
                        MobClickHelper.onEvent(getContext(), UGCMonitor.EVENT_COMMENT, getEventType(), C16EO.LIZIZ(curFeedViewHolderExcludeLive.getAweme()), 0L, c1289540jYL.LIZJ());
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
                        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(curFeedViewHolderExcludeLive.getAweme()));
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        if (mapBuilder != null) {
                            LLLLJ().LJJLIIIJ(mapBuilder, UGCMonitor.EVENT_COMMENT);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(UGCMonitor.EVENT_COMMENT, mapBuilder, "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "mobDetailComment", "(Lcom/ss/android/ugc/aweme/feed/adapter/IFeedViewHolder;Lcom/ss/android/ugc/aweme/comment/param/PublishMobParam;)V", "0");
                        String eventType = getEventType();
                        if (publishMobParam != null) {
                            Aweme aweme = getAweme();
                            if (aweme != null && aweme.commentFeedOuterComment != null) {
                                publishMobParam.LJJLIIIJ = "inflow_quick_reply";
                            } else if (TextUtils.isEmpty(publishMobParam.LJII())) {
                                publishMobParam.LJJLIIIJ = "click_bottom_comment_tab";
                            }
                            publishMobParam.LJ = curFeedViewHolderExcludeLive.getAweme();
                            publishMobParam.LJIIJJI = eventType;
                            publishMobParam.LJIIZILJ = this.y1;
                            publishMobParam.LJJLIIIJJIZ = this.param.getFromGroupId();
                            publishMobParam.LJJLIL = this.param.getScene();
                            publishMobParam.LJJLIIIJLLLLLLLZ = getPreviousPage();
                            publishMobParam.LJJLIIJ = getPreviousPagePosition();
                            if ((C16EO.LJJJ(eventType) || C16EO.LJJJIL(eventType, this.param.getPreviousPage())) && (map = this.param.logExtra) != null) {
                                for (String str2 : map.keySet()) {
                                    publishMobParam.LJJZ.put(str2, map.get(str2));
                                }
                            }
                            HashMap<String, String> map2 = this.param.logExtra;
                            if (map2 != null) {
                                publishMobParam.LJJZ.put("sort_method", map2.get("sort_method"));
                            }
                            LLLLJ().LJJLIIIJ(publishMobParam.LJJZ, "post_comment");
                            break;
                        }
                    }
                    break;
                default:
                    if (i == 2) {
                        this.Q = c21629419e5;
                    }
                    super.handleVideoEvent(c21629419e5);
                    break;
            }
        } else {
            if (LLLLZI() || PoiServiceImpl.LLJJJJLIIL().LJLJJI(getCurrentAwemeId()) || PoiServiceImpl.LLJJJJLIIL().LLILIL()) {
                return;
            }
            String eventType2 = getEventType();
            FragmentActivity fragmentActivityLLLLJI = LLLLJI();
            if (fragmentActivityLLLLJI != null && SplashAdServices.getSplashAdService().LJJI(fragmentActivityLLLLJI, getCurrentAweme(), eventType2, false)) {
                return;
            }
            if (this.param.isEnableDetailActivityVideoCoverTransition() && !this.A) {
                return;
            } else {
                super.handleVideoEvent(c21629419e5);
            }
        }
        int i2 = c21629419e5.LIZ;
        if (TextUtils.equals(getEventType(), "homepage_familiar") && (currentAweme = getCurrentAweme()) != null && currentAweme.getAuthor() != null) {
            if (TextUtils.isEmpty(currentAweme.getRepostFromGroupId())) {
                str = "item";
            } else {
                str = UGCMonitor.TYPE_REPOST;
            }
            FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
            String str3 = familiarTabService.getRecommendReasonMap().get(currentAweme.getAuthorUid());
            Integer num = familiarTabService.getAwemeImprIdMap().get(currentAweme.getAid());
            if (i2 != 12) {
                if (i2 == 18 || i2 == 19) {
                    RelationService relationService = RelationService.INSTANCE;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    relationService.mobFollowCardBind(new C19423610sB(iIntValue, currentAweme, "enter_profile", str3, str));
                    TrackerAttributionWrapper.LIZLLL("follow_card_lint", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "mobFamiliarVideoEvent", "(I)V", "0");
                }
            } else {
                RelationService relationService2 = RelationService.INSTANCE;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                relationService2.mobFollowCardBind(new C19423610sB(iIntValue, currentAweme, "follow", str3, str));
                TrackerAttributionWrapper.LIZLLL("follow_card_lint", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel", "mobFamiliarVideoEvent", "(I)V", "0");
            }
        }
        LLLLJ().onInternalEvent(c21629419e5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026c  */
    @Override // X.InterfaceC2264711Ddq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDetailSuccess(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.onDetailSuccess(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public void LLJZIJLIL(View view, ViewGroup viewGroup) {
        viewGroup.addView(view);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handlePageChange(Aweme aweme, int i) {
        InterfaceC545910LMk interfaceC545910LMk = this.U;
        if (interfaceC545910LMk != null) {
            interfaceC545910LMk.LIZ(LLLLLILLIL(aweme));
        }
        super.handlePageChange(aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void setCurrentItem(int i, boolean z) {
        super.setCurrentItem(i, z);
        C0LML c0lml = this.s;
        if (c0lml != null) {
            c0lml.i3();
        }
    }

    public static void LLJLILLLLZIIL(C0LMC c0lmc, Aweme aweme) {
        if (aweme != null) {
            InterfaceC1964307fy interfaceC1964307fy = c0lmc.mDeleteItemListener;
            if (interfaceC1964307fy != null && interfaceC1964307fy.PU(aweme)) {
                c0lmc.onPageSelected();
                return;
            }
            return;
        }
        c0lmc.getClass();
    }

    @Override // X.InterfaceC2264641Ddj
    public final boolean hP(int i, List list) {
        if (this.mAdapter == null || list == null || ((CopyOnWriteArrayList) list).isEmpty()) {
            return false;
        }
        LLLIIL(0, i, list);
        this.mAdapter.notifyDataSetChanged();
        s();
        return true;
    }

    public final int LLL(int i, List list) {
        Aweme aweme;
        int iIndexOf;
        if (CollectionUtils.isEmpty(list)) {
            return -1;
        }
        List<Aweme> listLJJJLIIL = this.mAdapter.LJJJLIIL();
        if (CollectionUtils.isEmpty(listLJJJLIIL) || (aweme = listLJJJLIIL.get(this.mCurIndex)) == null || (iIndexOf = list.indexOf(aweme) - i) < 0) {
            return -1;
        }
        return iIndexOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void disposeCommentDialogParams(VideoCommentPageParam videoCommentPageParam, Aweme aweme) {
        if (((ISearchService) ServiceManagerExt.LIZIZ(ISearchService.class)).LLJJL() && aweme.isAwemeFromXiGua()) {
            C1052170dNU c1052170dNUNewBuilder = CommentListPanelConfig.newBuilder();
            c1052170dNUNewBuilder.LJ = false;
            c1052170dNUNewBuilder.LIZLLL = false;
            videoCommentPageParam.setOpenFromType(1);
            videoCommentPageParam.setForceHideKeyboard(true);
            videoCommentPageParam.setEnterMethod(this.param.getEnterMethodValue());
            videoCommentPageParam.setCommentListPanelConfig(c1052170dNUNewBuilder.LIZ());
            videoCommentPageParam.setForceOpenReply(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void disposeCommentDialogParamsConfig(C1072730due c1072730due, Aweme aweme) {
        if (((ISearchService) ServiceManagerExt.LIZIZ(ISearchService.class)).LLJJL() && aweme.isAwemeFromXiGua()) {
            c1072730due.LJFF.LIZJ = 1;
            C0LNF c0lnf = c1072730due.LIZLLL;
            c0lnf.LIZJ = false;
            c0lnf.LIZLLL = true;
            c0lnf.LJIIIZ = true;
            c0lnf.LJIIIIZZ = false;
            c1072730due.LJ.LJIJ = this.param.getEnterMethodValue();
        }
    }

    @Override // X.InterfaceC2264641Ddj
    public final boolean gA(int i, List list) {
        if (this.mAdapter == null || list == null || list.isEmpty() || i < 0 || i > this.mAdapter.getItems().size()) {
            return false;
        }
        this.mAdapter.getItems().addAll(i, list);
        this.mAdapter.notifyDataSetChanged();
        DmtStatusView statusViewSafely = getStatusViewSafely(false);
        if (statusViewSafely != null) {
            statusViewSafely.reset();
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onAttach(Activity activity, Fragment fragment) throws Exception {
        super.onAttach(activity, fragment);
        C0LNK c0lnkLLLLJ = LLLLJ();
        if (c0lnkLLLLJ != null) {
            c0lnkLLLLJ.zI0(this);
            c0lnkLLLLJ.gt(this.mFeedComponentsRoot);
        }
        if (activity instanceof FragmentActivity) {
            C2002107m4.Yk1((FragmentActivity) activity, fragment, new InterfaceC2137908Ja() { // from class: X.0LMS
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    C0LMC.LLJLLL(this.a, aweme);
                }
            });
        }
        C0LMM c0lmm = this.q;
        if (c0lmm != null) {
            c0lmm.LJ();
        }
        C0LMM searchBarViewHolder = SearchEntranceService.INSTANCE.getSearchBarViewHolder(getActivity());
        this.q = searchBarViewHolder;
        searchBarViewHolder.onAttach();
    }

    public final void h(ViewStub viewStub, boolean z) {
        View viewInflate;
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView;
        if (!c()) {
            return;
        }
        VerticalViewPager verticalViewPager = this.mViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.LJFF(new C0LN2(this));
        }
        if (!z) {
            postDelayed(new ARunnableS152S0200000_13(this, viewStub, 5), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            return;
        }
        if (getActivity() == null || viewStub == null || (viewInflate = viewStub.inflate()) == null || (duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.epf)) == null) {
            return;
        }
        duxGuestureGuideLottieAnimationView.LIZJ(GestureType.SwipeUp, DuxGuestureGuideLottieAnimationView.FromMode.Code);
        duxGuestureGuideLottieAnimationView.playAnimation();
        duxGuestureGuideLottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0LdD
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.LLLLLLJ();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewInflate, new ATListenerS620S0100000_13(this, 9));
        C833610WgG.LIZ().edit().putBoolean("show_commerce_hybrid_swipe_guide", false).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleAwemeDeleteChange(int r6, boolean r7) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r5.mAdapter
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getItem(r6)
            boolean r0 = r5.getUserVisibleHint()
            if (r0 == 0) goto L58
            r2 = 1
            if (r7 == 0) goto L4f
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "fix_detail_toast_setting"
            int r0 = r1.getIntValue(r0, r2)
            if (r0 != r2) goto L4f
            java.lang.String r3 = r5.LLLJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "allowAwemeChangeForFirstTime:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ",aid:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 4
            java.lang.String r1 = "DetailFragmentPanel"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L4f
            if (r4 == 0) goto L68
            java.lang.String r0 = r4.getAid()
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto L68
        L4f:
            android.app.Activity r0 = r5.getActivity()
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            X.C2002107m4.cl1(r0, r4)
        L58:
            java.lang.String r1 = "auto_expired_story"
            java.lang.String r0 = r4.getAid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L67
            r5.k()
        L67:
            return
        L68:
            java.lang.String r0 = "allowAwemeChangeForFirstTime->getAid is not null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r1, r0)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.handleAwemeDeleteChange(int, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List<Aweme> LLLL(AbstractC1023460cdB abstractC1023460cdB, String str) {
        if (abstractC1023460cdB instanceof C0LMX) {
            if ("poi_page".equalsIgnoreCase(str)) {
                List<Aweme> listLLLIZZ = LLLIZZ(((C0LMX) abstractC1023460cdB).getAwemeList());
                String strLIZ = DetailDataMonitor.LIZ(listLLLIZZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DetailFragmentPanel, getAwemeListFromBaseListModel 1 : ");
                sb.append(strLIZ);
                DetailDataMonitor.LIZJ(StringBuilderCache.release(sb));
                return listLLLIZZ;
            }
            List<Aweme> awemeList = ((C0LMX) abstractC1023460cdB).getAwemeList();
            String strLIZ2 = DetailDataMonitor.LIZ(awemeList);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DetailFragmentPanel, getAwemeListFromBaseListModel 2 : ");
            sb2.append(strLIZ2);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb2));
            return awemeList;
        }
        List<Aweme> items = null;
        if ("homepage_fresh".equalsIgnoreCase(str)) {
            if (abstractC1023460cdB != 0) {
                items = abstractC1023460cdB.getItems();
                if (AnonymousClass0362.LIZ().fullscreenShowLive(str)) {
                    items = LLLIZZ(items);
                }
            }
            String strLIZ3 = DetailDataMonitor.LIZ(items);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DetailFragmentPanel, getAwemeListFromBaseListModel 3 : ");
            sb3.append(strLIZ3);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb3));
            return items;
        }
        if ("playlet_center_page_stream".equalsIgnoreCase(str)) {
            String strLIZ4 = DetailDataMonitor.LIZ(null);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("DetailFragmentPanel, getAwemeListFromBaseListModel 4 : ");
            sb4.append(strLIZ4);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb4));
            return null;
        }
        if (abstractC1023460cdB != 0) {
            items = abstractC1023460cdB.getItems();
        }
        String strLIZ5 = DetailDataMonitor.LIZ(items);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("DetailFragmentPanel, getAwemeListFromBaseListModel 5 : ");
        sb5.append(strLIZ5);
        DetailDataMonitor.LIZJ(StringBuilderCache.release(sb5));
        return items;
    }

    public final void LLZZJLIL(float f, int i) {
        boolean z;
        Aweme item;
        float fMax;
        float fMax2;
        if (f != 0.0f) {
            int count = this.mAdapter.getCount();
            int i2 = this.mCurIndex;
            if (count > i2 + 1) {
                boolean z2 = false;
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                float f2 = f - 0.5f;
                Aweme item2 = this.mAdapter.getItem(i2);
                if (z) {
                    item = this.mAdapter.getItem(this.mCurIndex + 1);
                } else {
                    item = this.mAdapter.getItem(i);
                }
                if (item2 != null && item != null && item2.getAwemeType() != item.getAwemeType()) {
                    if (!LLLIIII(item2) && !LLLIIII(item)) {
                        return;
                    }
                    if (LLLIIII(item2)) {
                        if (z) {
                            fMax2 = Math.max(f2, 0.0f);
                        } else {
                            fMax2 = Math.max(0.5f - f, 0.0f);
                        }
                        if (C21621719cq.LJIILIIL(item2) && this.y != null) {
                            if (item2.detailLivePreviewStatus == DetailLivePreviewStatus.LIVE_PREVIEW) {
                                z2 = true;
                            }
                            if (!Boolean.valueOf(z2).booleanValue()) {
                                C1351240l9r c1351240l9r = ((C545830LMc) this.y).LIZ;
                                int i3 = C1351240l9r.S;
                                c1351240l9r.ZV(fMax2 * 2.0f);
                            }
                        }
                        C0LML c0lml = this.s;
                        if (c0lml == null) {
                            return;
                        }
                        c0lml.rv(fMax2 * 2.0f);
                        return;
                    }
                    if (!LLLIIII(item)) {
                        return;
                    }
                    if (z) {
                        fMax = Math.max(0.5f - f, 0.0f);
                    } else {
                        fMax = Math.max(f2, 0.0f);
                    }
                    if (C21621719cq.LJIILIIL(item) && this.y != null) {
                        if (item2.detailLivePreviewStatus == DetailLivePreviewStatus.LIVE_PREVIEW) {
                            z2 = true;
                        }
                        if (!Boolean.valueOf(z2).booleanValue()) {
                            C1351240l9r c1351240l9r2 = ((C545830LMc) this.y).LIZ;
                            int i4 = C1351240l9r.S;
                            c1351240l9r2.ZV(fMax * 2.0f);
                        }
                    }
                    C0LML c0lml2 = this.s;
                    if (c0lml2 == null) {
                        return;
                    }
                    c0lml2.rv(fMax * 2.0f);
                }
            }
        }
    }

    @Override // X.InterfaceC2264641Ddj
    public final boolean R8(int i, Aweme aweme) {
        boolean z = false;
        if (this.mAdapter == null || aweme == null) {
            return false;
        }
        int iMin = Math.min(getItemCount(), Math.max(0, i));
        if (this.mCurrentPosition == iMin) {
            z = true;
            doUnSelect();
            setCurrentItem(iMin, true);
        }
        if (TextUtils.equals(this.param.getFrom(), "from_chat") && (getAdapter() instanceof ReversionForwardFeedDetailPagerAdapter)) {
            ReversionForwardFeedDetailPagerAdapter reversionForwardFeedDetailPagerAdapter = (ReversionForwardFeedDetailPagerAdapter) getAdapter();
            Aweme aweme2 = reversionForwardFeedDetailPagerAdapter.f9778O.get(iMin);
            if (aweme2 != null) {
                reversionForwardFeedDetailPagerAdapter.f9778O.remove(iMin);
                Aweme aweme3 = new Aweme();
                aweme3.setAid(aweme2.getAid());
                aweme3.setAwemeType(aweme2.getAwemeType());
                aweme3.setFakeResponse(aweme2.isFakeResponse());
                aweme3.setProfileUid(aweme2.getProfileUid());
                aweme3.setProfileSecUid(aweme2.getProfileSecUid());
                aweme3.update(aweme2);
                aweme3.setForwardItem(aweme);
                reversionForwardFeedDetailPagerAdapter.f9778O.add(iMin, aweme3);
            }
        }
        getAdapter().getItems().remove(iMin);
        getAdapter().getItems().add(iMin, aweme);
        if (z) {
            onPageSelected();
        }
        this.mAdapter.notifyDataSetChanged();
        s();
        return true;
    }

    public final void i(ViewStub viewStub, boolean z) {
        View viewInflate;
        LottieAnimationView lottieAnimationView;
        if (!f()) {
            return;
        }
        VerticalViewPager verticalViewPager = this.mViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.LJFF(new C0LN3(this));
        }
        if (!z) {
            long searchGuideDelay = this.param.getSearchGuideDelay() * 1000;
            if (searchGuideDelay > 0) {
                postDelayed(new ARunnableS152S0200000_13(this, viewStub, 2), searchGuideDelay);
                return;
            }
        }
        if (getActivity() == null || viewStub == null || (viewInflate = viewStub.inflate()) == null || (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w93)) == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w94);
        String searchKeyword = this.param.getSearchKeyword();
        if (textView != null && searchKeyword != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewInflate, new ATListenerS620S0100000_13(this, 8));
            lottieAnimationView.setAnimation("detail_feed_search_guide_swipe_up.json");
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.playAnimation();
            textView.setText(searchKeyword);
            long searchGuideDuration = this.param.getSearchGuideDuration() * 1000;
            if (searchGuideDuration > 0) {
                postDelayed(new ARunnableS349S0100000_13(this, 2), searchGuideDuration);
            }
            C1IUN c1iun = C1IUN.LIZJ;
            ItemMobParam itemMobParamR = c1iun.r();
            if (itemMobParamR == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParamR = new ItemMobParam();
            }
            c1iun.o(itemMobParamR, getAweme(), true);
            C833610WgG.LIZ().edit().putBoolean("shouldShowHotVideoSwipeUpGuide", false).apply();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2) {
        int size;
        if (!isViewValid()) {
            return;
        }
        this.L0.onBatchDetailSuccess(list);
        DmtStatusView statusViewSafely = getStatusViewSafely(false);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(8);
        }
        this.mCurIndex = 0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(list.get(i2));
            list.set(i2, awemeLLIIIZ);
            if (awemeLLIIIZ != null && StringUtils.equal(awemeLLIIIZ.getAid(), LLLJ())) {
                i = i2;
            }
        }
        LLZILL(list, false, false);
        this.mCurIndex = i;
        DetailBottomManagerFragment detailBottomManagerFragment = this.r;
        if (detailBottomManagerFragment != null) {
            detailBottomManagerFragment.n = i;
        }
        this.mViewPager.LJJIL(i, false);
        TimonTransmit.android_view_View_post(this.mViewPager, new Runnable() { // from class: X.0LMP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0LML c0lml = this.a.s;
                if (c0lml != null) {
                    c0lml.SN();
                }
            }
        });
        Activity activity = getActivity();
        if (activity != null) {
            if (size > 0) {
                PerfServiceImpl.LIZ().getRoutePageReportHelper("detail", activity).addDataArrivedStage(activity);
            } else {
                PerfServiceImpl.LIZ().getRoutePageReportHelper("detail", activity).addDataFailedStage(activity, 1, "dataFailed");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1068720doB
    public final void onItemDeleteFailed(Exception exc, C0LNP c0lnp) throws Resources.NotFoundException {
        ApiException apiException;
        if (!isViewValid()) {
            return;
        }
        if (exc instanceof ApiServerException) {
            ApiException apiException2 = (ApiException) exc;
            if (apiException2.getErrorCode() == 2130) {
                C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f11b6fe);
                return;
            }
            if (apiException2.getErrorCode() != 2752) {
                return;
            }
            C819590Vyk.LJI(getContext(), exc, R.string.__res_0x7f1156af);
            MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("promote_layer_show");
            String eventType = getEventType();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            mobClickHelperV3$TrickEvent.LJ("enter_from", eventType, c8398039t);
            mobClickHelperV3$TrickEvent.LJ(MiPushMessage.KEY_CONTENT, "delete_fail", c8398039t);
            mobClickHelperV3$TrickEvent.LJ("group_id", LLLJ(), c8398039t);
            mobClickHelperV3$TrickEvent.post();
            return;
        }
        Throwable cause = exc.getCause();
        if ((cause instanceof ApiServerException) && (apiException = (ApiException) cause) != null && c0lnp != null && apiException.getErrorCode() == 3002534) {
            ActivityStack.getValidTopActivity();
            c0lnp.LIZIZ();
        }
        if (!TwiceVerifyManager.LIZIZ().LIZ(getActivity(), exc, new SingleObserver<String>() { // from class: X.07w1
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String str) throws JSONException {
                C0LMC c0lmc = this.a;
                C21629419e5 c21629419e5 = c0lmc.Q;
                if (c21629419e5 == null) {
                    return;
                }
                super/*com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel*/.handleVideoEvent(c21629419e5);
                this.a.Q = null;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                if (this.a.getActivity() != null) {
                    DmtToast.makeNeutralToast(this.a.getActivity(), R.string.__res_0x7f11232c).show();
                }
            }
        })) {
            C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f11232c);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1068720doB
    public final void onItemDeleteSuccess(String str, C0LNP c0lnp) throws JSONException {
        if (!isViewValid()) {
            return;
        }
        if ((!isStoryListItemDelete() || (!TextUtils.isEmpty(str) && str.startsWith("story_"))) && isViewValid()) {
            pauseCurrentPlayerWithListener();
            InterfaceC1964307fy interfaceC1964307fy = this.mDeleteItemListener;
            if (interfaceC1964307fy != null && interfaceC1964307fy.deleteItem(str)) {
                LLZ();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mDeleteItemListener.deleteItem ");
                sb.append(str);
                sb.append(" failed");
                CrashlyticsWrapper.log(6, "DeleteAweme", StringBuilderCache.release(sb));
                LLLIIIL(str);
            }
        }
        if ((c0lnp == null || !c0lnp.LIZ(ActivityStack.getValidTopActivity())) && (TextUtils.equals(getEventType(), "personal_homepage") || (TextUtils.equals(getEventType(), "close_friends_moment") && !str.startsWith("story_")))) {
            IExternalService.Companion.getOrDefault().infoService().uiKitService().showToast(getActivity(), R.string.__res_0x7f1123de);
        }
        super.onItemDeleteSuccess(str, c0lnp);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJLLL(X.C0LMC r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.LLJLLL(X.0LMC, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // X.C0XH9
    public void onLoadLatestResult(List<Aweme> list, boolean z) {
        final ?? r1;
        boolean z2;
        final int iLLL;
        int iIndexOf;
        if (!isViewValid()) {
            return;
        }
        if (p()) {
            z = LLLLJ().LIZJ();
        }
        this.v1 = true;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.mRefreshLayout;
        if (feedSwipeRefreshLayout != null) {
            boolean zIsRefreshing = feedSwipeRefreshLayout.isRefreshing();
            this.u1 = this.mRefreshLayout.isRefreshing();
            r1 = zIsRefreshing;
        } else {
            r1 = 0;
        }
        this.mISwipeRefresh.setRefreshing(false);
        this.mAdapter.u = z;
        final String from = this.param.getFrom();
        if (!z && !this.f1650t && !TextUtils.equals("from_mix_detail", from) && !TextUtils.equals("from_mix_video", from) && !TextUtils.equals("from_playlet_video", from) && !TextUtils.equals("trending_page", from) && !r(this.param)) {
            if (getUserVisibleHint()) {
                DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11226e).show();
                if (this.mViewPager.getCurrentItem() > 1) {
                    this.mViewPager.LJJIL(0, false);
                } else {
                    this.mViewPager.setCurrentItemWithDefaultVelocity(0);
                }
            }
        } else {
            if (this.f1650t && !CollectionUtils.isEmpty(list) && this.mAdapter.getCount() != list.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.mWillPageChangeByPreLoad = z2;
            if (!TextUtils.equals("from_rn_search", from) && !TextUtils.equals("from_visual_search_result", from)) {
                if (TextUtils.equals("from_chat", from) || TextUtils.equals("from_mix_detail", from) || TextUtils.equals("trending_page", from)) {
                    iLLL = LLL(1, list);
                } else if (TextUtils.equals("from_mix_video", from) || TextUtils.equals("from_playlet_video", from)) {
                    iLLL = LLL(r1, list);
                } else if (r(this.param)) {
                    iLLL = LLL(1, list);
                } else if (CollectionsKt___CollectionsKt.contains((ArrayList) DetailLoadLatestSetting.LIZJ.getValue(), from)) {
                    iLLL = LLL(r1, list);
                } else {
                    p();
                    iLLL = -1;
                }
            } else {
                iLLL = LLL(0, list);
            }
            boolean z3 = this.f1650t;
            LLZILL(list, true, false);
            if (p()) {
                LLLLJ().LJIILJJIL(list);
            }
            if (!r(this.param)) {
                z3 = this.f1650t;
            }
            if (!z3) {
                TimonTransmit.android_view_View_post(this.mViewPager, new Runnable() { // from class: X.0LMF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0LMC c0lmc = this.d;
                        if (c0lmc.mViewPager != null) {
                            c0lmc.mSetItem = true;
                            if (TextUtils.equals("from_mix_video", from) && !r1) {
                                this.d.mSetItem = false;
                            }
                            if (TextUtils.equals("from_playlet_video", from) && !r1) {
                                this.d.mSetItem = false;
                            }
                            if (TextUtils.equals("trending_page", from) && !r1) {
                                this.d.mSetItem = false;
                            }
                            if (TextUtils.equals("from_scrollable_video_diary", from)) {
                                this.d.mSetItem = false;
                            }
                            if (this.d.p()) {
                                this.d.mSetItem = false;
                            }
                            C0LMC c0lmc2 = this.d;
                            if (c0lmc2.r(c0lmc2.param) && SettingsManager.getInstance().getBooleanValue("detail_load_latest_update_slide", true)) {
                                this.d.N = true;
                            }
                            int i = iLLL;
                            if (i > 0) {
                                C0LMC c0lmc3 = this.d;
                                c0lmc3.mCurIndex = i;
                                c0lmc3.mViewPager.setCurrentItemWithDefaultVelocity(i);
                            } else {
                                C0LMC c0lmc4 = this.d;
                                c0lmc4.mCurIndex = 0;
                                c0lmc4.mViewPager.LJJIL(0, false);
                            }
                            this.d.N = false;
                        }
                    }
                });
            } else if (r(this.param) && SettingsManager.getInstance().getBooleanValue("detail_new_load_latest_fix_index", true) && !CollectionUtils.isEmpty(list)) {
                if (TextUtils.equals("from_chat", from)) {
                    iIndexOf = list.indexOf(this.mAdapter.LJJJLIIL().get(this.mCurIndex));
                } else {
                    iIndexOf = list.indexOf(getCurrentAweme());
                }
                this.mCurIndex = iIndexOf;
            }
        }
        this.f1650t = false;
        this.v1 = false;
        if (r(this.param)) {
            C554890Lim.LIZ(getFragment().getActivity()).a.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLoadMoreResult(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.onLoadMoreResult(java.util.List, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0436  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRefreshResult(java.util.List r12, boolean r13) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LMC.onRefreshResult(java.util.List, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        boolean zContains;
        boolean zBooleanValue;
        String strOptString;
        Intent intent;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        InterfaceC1296730jjw interfaceC1296730jjwLIZ;
        super.onViewCreated(view, bundle);
        String challengeId = "";
        C1693260u3V.LIZIZ.LJIIIIZZ("");
        VerticalViewPager verticalViewPager = this.mViewPager;
        String[] strArr = DetailFeedOptPageSelectAB.LIZ;
        String eventType = getEventType();
        if (eventType == null) {
            zContains = false;
        } else {
            zContains = ArraysKt___ArraysKt.contains((String[]) DetailFeedOptPageSelectAB.LIZIZ.getValue(), eventType);
        }
        verticalViewPager.t4 = zContains;
        EventBusWrapper.register(this);
        LLLF(view);
        boolean z5 = true;
        if (!NetworkUtils.isNetworkAvailable(getContext()) && !LLLLJ().LJJIJ()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        } else {
            FeedParam feedParam = this.param;
            String aid = feedParam.getAid();
            if ("chat".equals(feedParam.getEventType())) {
                aid = feedParam.getImRealAwemeId();
            }
            if (!C1093580eSH.LIZIZ.LIZIZ().LIZLLL(AwemeService.LJIJI().getAwemeById(aid), feedParam.getEventType())) {
                View view2 = this.o;
                if (view2 != null) {
                    this.c = (FakeCoverTransitionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.h6u);
                    C2038007rr c2038007rrLIZ = C2029707qW.LIZ(LLLLJI());
                    FakeCoverTransitionView fakeCoverTransitionView = this.c;
                    fakeCoverTransitionView.c = c2038007rrLIZ;
                    fakeCoverTransitionView.LIZ(this.param);
                }
                if (TTLiveService.getLiveService() != null) {
                    zBooleanValue = ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_detail_commerce_enable_cover", Boolean.TRUE)).booleanValue();
                } else {
                    zBooleanValue = true;
                }
                if (this.param.isCommerceHybridPage() && zBooleanValue) {
                    this.mInitBgImg.setVisibility(0);
                    try {
                        strOptString = new JSONObject(this.param.getPreloadData()).optString("init_bg_img", "");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.pa.det5", "incovcon2", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        strOptString = null;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (HpLazyLoadLaunchDrawableExp.LIZ()) {
                            this.mInitBgImg.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f08423d, ScalingUtils.ScaleType.CENTER_CROP);
                        }
                        FrescoHelper.bindImage(this.mInitBgImg, strOptString);
                    } else {
                        this.mInitBgImg.setBackgroundResource(R.drawable.__res_0x7f08423d);
                    }
                } else {
                    this.mInitBgImg.setVisibility(8);
                }
            }
            LLLLLLZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o, new ACListenerS50S0100000_13(this, 297));
            FeedParam feedParam2 = this.param;
            if (TextUtils.equals("from_follow_often_watch", feedParam2.getFrom()) || TextUtils.equals("from_chat", feedParam2.getFrom()) || TextUtils.equals("from_recent_update", feedParam2.getFrom())) {
                LLLLLZ();
            }
            this.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.f0v);
            g();
            LLLLJ().LJJIIJ(view, bundle);
            this.mISwipeRefresh = this.mRefreshLayout;
            this.mViewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LNy
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    C0LMC c0lmc = this.a;
                    c0lmc.l = i;
                    if (i == 0) {
                        c0lmc.setCalculateViewPager(false);
                        this.a.LLZLI();
                        if (this.a.isLiveMixAdaptEnable()) {
                            this.a.mViewPager.LJJJJIZL();
                            return;
                        }
                        return;
                    }
                    if (i != 1) {
                        return;
                    }
                    C0LMC c0lmc2 = this.a;
                    c0lmc2.V0 = -1;
                    c0lmc2.b1 = -1.0f;
                    c0lmc2.setCalculateViewPager(true);
                }

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    View view3;
                    List<? extends C0LUY> list;
                    int iIntValue;
                    EventBusWrapper.post(new C871930Y2i(10));
                    Boolean boolValueOf = Boolean.FALSE;
                    if (this.a.param.getSearchDragSwipeParam() != null) {
                        boolValueOf = Boolean.valueOf(this.a.param.getSearchDragSwipeParam().getEnable());
                    }
                    C0LMC c0lmc = this.a;
                    if (!c0lmc.isFirst) {
                        String from = c0lmc.param.getFrom();
                        if (TextUtils.equals(from, "from_follow_page") || TextUtils.equals("poi_grid_travel", from) || TextUtils.equals("poi_multi_colums", from) || TextUtils.equals(from, "from_familiar_tab") || TextUtils.equals(from, "from_nearby") || TextUtils.equals("poi_page", from) || TextUtils.equals("poi_grid_travel", from) || TextUtils.equals("poi_rate_list", from) || TextUtils.equals("poi_map", from) || TextUtils.equals("from_search_live", from) || TextUtils.equals("rn_rank_list", from)) {
                            Aweme awemeLLLLL = this.a.LLLLL();
                            String from2 = this.a.param.getFrom();
                            int videoType = this.a.param.getVideoType();
                            boolean zIsSearchInnerReRank = this.a.param.isSearchInnerReRank();
                            boolean zBooleanValue2 = boolValueOf.booleanValue();
                            String eventType2 = this.a.param.getEventType();
                            long jLJIIIIZZ = this.a.feedMobContext().LJIIIIZZ(C0Y1L.LIZIZ().LIZIZ);
                            Integer numValueOf = Integer.valueOf(this.a.param.getEnterFromHashCode());
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            C21629319e4.LIZLLL(awemeLLLLL, from2, videoType, zIsSearchInnerReRank, zBooleanValue2, eventType2, jLJIIIIZZ, true, Integer.valueOf(iIntValue), false, null);
                        }
                    }
                    C0LMC c0lmc2 = this.a;
                    if (!c0lmc2.isFirst) {
                        c0lmc2.LLLLJ().LJLIIL(this.a.LLLLL());
                    }
                    DetailBottomManagerFragment detailBottomManagerFragment = this.a.r;
                    if (detailBottomManagerFragment != null && (list = detailBottomManagerFragment.k) != null) {
                        Iterator<? extends C0LUY> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onPageSelected(i);
                        }
                    }
                    C0LMC c0lmc3 = this.a;
                    c0lmc3.z.add(c0lmc3.getCurrentAwemeId());
                    if (this.a.z.size() > 4 && (view3 = this.a.C) != null) {
                        TransitionManager.beginDelayedTransition((ViewGroup) view3.getParent());
                        this.a.C.setVisibility(8);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:87:0x0192  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x0199  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x01a3 A[PHI: r11
                  0x01a3: PHI (r11v3 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:62:0x00f7, B:64:0x00fd, B:79:0x0161, B:81:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageScrolled(int r13, float r14, int r15) throws android.content.res.Resources.NotFoundException {
                    /*
                        Method dump skipped, instructions count: 422
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C546310LNy.onPageScrolled(int, float, int):void");
                }
            });
            this.mViewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LN5
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    super.onPageScrollStateChanged(i);
                    if (i == 0 && this.a.param.isCommerceHybridPage()) {
                        IFeedViewHolder curFeedViewHolder = this.a.getCurFeedViewHolder();
                        if (curFeedViewHolder instanceof VideoViewHolder) {
                            ((VideoViewHolder) curFeedViewHolder).LJJJJI(0);
                        }
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    if (this.a.param.isCommerceHybridPage()) {
                        IFeedViewHolder curFeedViewHolder = this.a.getCurFeedViewHolder();
                        C0LMC c0lmc = this.a;
                        if (c0lmc.K == 0) {
                            c0lmc.K = c0lmc.mBottomSpace.getLayoutParams().height;
                        }
                        if (curFeedViewHolder instanceof VideoViewHolder) {
                            if (i == this.a.mViewPager.getCurrentItem()) {
                                C0LMC c0lmc2 = this.a;
                                ((VideoViewHolder) curFeedViewHolder).LJJJJI(i2 - (c0lmc2.K - c0lmc2.mBottomSpace.getLayoutParams().height));
                            } else {
                                C0LMC c0lmc3 = this.a;
                                ((VideoViewHolder) curFeedViewHolder).LJJJJI(((i2 + c0lmc3.K) - ScreenUtils.getScreenHeight(c0lmc3.getContext())) + ScreenUtils.getStatusBarHeight());
                            }
                        }
                    }
                }
            });
            if (this.param.getPoiFeedParam() != null && this.param.getPoiFeedParam().getFromPoiCityAweme()) {
                int poiCityAwemeListStyle = this.param.getPoiFeedParam().getPoiCityAwemeListStyle();
                if (poiCityAwemeListStyle == 1) {
                    View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id._4py_res_0x7f0ac729)).inflate();
                    this.C = viewInflate;
                    this.D = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ttw);
                    this.E = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.t_r_res_0x7f0a8552);
                    this.C.setVisibility(8);
                } else if (poiCityAwemeListStyle == 2) {
                    View viewInflate2 = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id._4pz_res_0x7f0ac72a)).inflate();
                    this.F = viewInflate2;
                    this.G = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.ttw);
                    this.H = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.F, R.id.t_r_res_0x7f0a8552);
                    this.F.setVisibility(8);
                }
            }
        }
        if (!LLLZ().booleanValue() && (view instanceof ViewGroup)) {
            LLLLLLLZIL((ViewGroup) view);
        }
        if (LLLLJ().LJIJ() && !LLLIL()) {
            DetailBottomManagerFragment detailBottomManagerFragment = this.r;
            if (detailBottomManagerFragment == null) {
                this.r = DetailBottomManagerFragment.uV(getFragment().getView(), getChildFragmentManager(), getParam(), this);
            } else {
                detailBottomManagerFragment.vV(this, getChildFragmentManager());
            }
        }
        this.mViewPager.LJFF(new C21629719e8(this));
        if ((getActivity() instanceof C0LNI) && (interfaceC1296730jjwLIZ = C0LNH.LIZ((FragmentActivity) getActivity())) != null) {
            interfaceC1296730jjwLIZ.addOnPageChangeListener(this.n);
        }
        VerticalViewPager verticalViewPager2 = this.mViewPager;
        Fragment fragment = getFragment();
        DialogShowingManager dialogShowingManager = this.mDialogShowingManager;
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        String eventType2 = getEventType();
        this.param.getFrom();
        C2287341EYf c2287341EYf = new C2287341EYf(verticalViewPager2, fragment, this, dialogShowingManager, abstractFeedAdapter, eventType2, new C0LOH() { // from class: X.0LMN
            @Override // X.C0LOH
            public final Boolean enable() {
                return this.LIZ.LLLLJ().LJJJJZI();
            }
        });
        this.R = c2287341EYf;
        c2287341EYf.LIZ();
        Activity activity = getActivity();
        C566400M3f c566400M3f = new C566400M3f(getActivity(), view, this.mViewPager, new C545920LMl(this));
        C0LNS c0lnsLIZ = C0M3V.LIZ(activity);
        if (c0lnsLIZ != null) {
            c0lnsLIZ.a = c566400M3f;
        }
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
        if (iCommerceNationalTaskServiceLJJIIJZLJL != null && iCommerceNationalTaskServiceLJJIIJZLJL.LJIL()) {
            if (!TextUtils.equals(this.param.getEventType(), "others_homepage") && !TextUtils.equals(this.param.getEventType(), "personal_homepage")) {
                z = false;
            } else {
                z = true;
            }
            if (!TextUtils.equals(this.param.getPreviousPage(), "light_mission_detail") && !iCommerceNationalTaskServiceLJJIIJZLJL.LJIIJ(this.param.getUid()) && !TextUtils.equals(this.param.getTabName(), "content_aggregation")) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z && z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!TextUtils.equals(this.param.getPreviousPage(), "light_mission_detail") && !TextUtils.equals(this.param.getEventType(), "challenge") && !TextUtils.equals(this.param.getEventType(), "task_platform")) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z3 || z4) {
                boolean zEquals = TextUtils.equals(this.param.getTabName(), "like");
                if (!z || !zEquals) {
                    if (!TextUtils.equals(this.param.getEventType(), "challenge") && !TextUtils.equals(this.param.getEventType(), "page_mission_list") && !TextUtils.equals(this.param.getEventType(), "task_platform")) {
                        str = "";
                    } else {
                        challengeId = this.param.getChallengeId();
                        str = MiPushMessage.KEY_TOPIC;
                    }
                    if (z) {
                        challengeId = this.param.getUid();
                        str = "profile";
                    }
                    if (TextUtils.isEmpty(challengeId) && iCommerceNationalTaskServiceLJJIIJZLJL.LIZLLL() != null) {
                        challengeId = iCommerceNationalTaskServiceLJJIIJZLJL.LIZLLL().getSecond();
                    }
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(challengeId)) {
                        if (!z || !TextUtils.equals(this.param.getTabName(), "content_aggregation")) {
                            z5 = false;
                        }
                        this.d = iCommerceNationalTaskServiceLJJIIJZLJL.LJIIZILJ(str, challengeId, z5);
                        QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(getFragment()).get(QPlayVM.class);
                        Fragment fragment2 = getFragment();
                        if (z || TextUtils.equals(str, MiPushMessage.KEY_TOPIC)) {
                            qPlayVM.f10002m.observe(fragment2, new AObserverS243S0100000_13(this, 8));
                        }
                        if (iCommerceNationalTaskServiceLJJIIJZLJL.LIZJ(str)) {
                            this.e = iCommerceNationalTaskServiceLJJIIJZLJL.LJIIIZ(str, challengeId);
                        }
                        if (TextUtils.equals(this.param.getEventType(), "challenge") || TextUtils.equals(this.param.getEventType(), "task_platform") || z || TextUtils.equals(this.param.getEventType(), "page_mission_list")) {
                            qPlayVM.p.observe(fragment2, new AObserverS243S0100000_13(this, 9));
                            if (this.e != null) {
                                qPlayVM.e.observe(fragment2, new AObserverS243S0100000_13(this, 10));
                            }
                            if (this.e != null) {
                                qPlayVM.f.observe(fragment2, new AObserverS243S0100000_13(this, 11));
                            }
                            qPlayVM.mPausePlay.observe(fragment2, new AObserverS243S0100000_13(this, 12));
                        }
                    }
                }
            }
        }
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new AObjectS297S0100000_4(this, 10)), new AObjectS144S0100000_4((Object) this, 291));
        Fragment fragment3 = getFragment();
        String eventType3 = getEventType();
        if (fragment3 != null && eventType3 != null) {
            CleanModeServiceImpl.LJJIIJ().observeNonHolderClean(fragment3, eventType3, new AObjectS151S0100000_13(this, 119));
            CleanModeServiceImpl.LJJIIJ().observeHolderClean(fragment3, eventType3, new AObjectS151S0100000_13(this, 120));
        }
        List<String> list = DetailFeedAdaptationOpt.LIZ;
        if (!DetailFeedAdaptationOpt.LIZ(getEventType()) && ((intent = getActivity().getIntent()) == null || !intent.getBooleanExtra("pre_handle_space", false))) {
            return;
        }
        View view3 = this.mTopSpace;
        if (view3 != null && view3.getLayoutParams() != null) {
            this.mTopSpace.getLayoutParams().height = C14HE.LJIIJJI();
        }
        BottomSpace bottomSpace = this.mBottomSpace;
        if (bottomSpace == null || bottomSpace.getLayoutParams() == null) {
            return;
        }
        this.mBottomSpace.getLayoutParams().height = C14HE.LJIJ;
    }

    public boolean onActivityResult(int i, int i2, Intent intent) {
        this.u2 = i;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleBigDiggViewClick(MotionEvent motionEvent, IFeedViewHolder iFeedViewHolder, Aweme aweme) {
        if (!this.param.isVideoFromDcd() && !getActivity().getIntent().getBooleanExtra("extra_sticker_feed_clean_mode", false)) {
            if (aweme.isAwemeFromXiGua()) {
                if (C1IUN.LIZJ.LLJJL()) {
                    super.handleBigDiggViewClick(motionEvent, iFeedViewHolder, aweme);
                    return;
                }
                return;
            }
            super.handleBigDiggViewClick(motionEvent, iFeedViewHolder, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final String tryPlay(Aweme aweme, boolean z, IFeedViewHolder iFeedViewHolder) {
        if (aweme == null) {
            CrashlyticsWrapper.log(6, "DetailFragmentPanel", "tryPlay-> aweme = null !");
            return "-1 aweme = null DetailFragmentPanel tryPlay";
        }
        if (TextUtils.equals("auto_expired_story", aweme.getAid())) {
            k();
        }
        if (this.param.isEnableDetailActivityVideoCoverTransition() && !this.A) {
            return "26";
        }
        return super.tryPlay(aweme, z, iFeedViewHolder);
    }

    public final void LLLIIL(int i, int i2, List<Aweme> list) {
        int itemCount = getItemCount();
        boolean z = false;
        int iMin = Math.min(itemCount, Math.max(0, i));
        int iMin2 = Math.min(itemCount, Math.max(iMin, i2));
        int i3 = this.mCurrentPosition;
        if (i3 >= iMin && i3 < iMin2) {
            z = true;
            doUnSelect();
            setCurrentItem(iMin, true);
        }
        getAdapter().getItems().subList(iMin, iMin2).clear();
        if (list != null) {
            getAdapter().getItems().addAll(iMin, list);
        }
        if (z) {
            onPageSelected();
        }
    }

    public final void LLZILL(List<Aweme> list, boolean z, boolean z2) {
        if (this.mAdapter != null && list != null) {
            C1027220cjF.LIZIZ().getECAwemeListModelListener().LIZ(list, z, this.param);
            AdBitrateSetStrategy adBitrateSetStrategy = AdBitrateSetStrategy.LIZ;
            AdBitrateSetStrategy.LIZ(list);
            int count = this.mAdapter.getCount();
            C0LN9 c0ln9 = this.j;
            if (c0ln9 != null && !z2) {
                c0ln9.LIZ(list, z);
            }
            this.mAdapter.setData(list);
            int count2 = this.mAdapter.getCount();
            this.L0.afterSetAdapterData(new C2002307m6(list, count2, count, z, z2, this.mPlaySceneID, getEventType()));
            LLLZZIL(list, count, z, count2);
            if (!list.isEmpty()) {
                this.W = 0;
                for (Aweme aweme : list) {
                    if (aweme != null) {
                        if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                            List<StoryIdStruct> storyIdList = aweme.getStoryGroup().getStoryIdList();
                            if (storyIdList != null) {
                                Iterator<StoryIdStruct> it = storyIdList.iterator();
                                while (it.hasNext()) {
                                    if (((ArrayList) this.f1647X).contains(it.next().getStoryId())) {
                                        this.W++;
                                    }
                                }
                            }
                        } else {
                            this.W++;
                        }
                    }
                }
            }
            LLLZZ(list, count, z, count2);
        }
    }

    public void LLLZZ(List list, int i, boolean z, int i2) {
        boolean z2;
        if (i < i2 && list != null && list.size() >= i2) {
            VideoCoverPreloader videoCoverPreloaderLIZJ = VideoCoverPreloader.LIZJ();
            List listSubList = list.subList(i, i2);
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            videoCoverPreloaderLIZJ.LIZ(getSimKitSceneID(), listSubList, z2);
        }
    }

    public void LLLZZIL(List list, int i, boolean z, int i2) {
        this.C1.LIZJ(this.mCurIndex, i, i2, this.mPlaySceneID, getEventType(), list, z);
    }

    public void o(List list, boolean z, boolean z2, boolean z3) {
        int i;
        Aweme aweme;
        View view;
        Aweme forwardItem;
        if (!z) {
            return;
        }
        if (NPreCreateV2AB.LJI()) {
            Context context = getContext();
            getFrom();
            getEventType();
            NitaOptInflate.LIZJ(this.mCurIndex, context, list);
        }
        LLZILL(list, false, false);
        if (p()) {
            LLLLJ().onRefreshResult(list);
        }
        if (list != null) {
            DiggAlienationResManager.LIZJ(getEventType(), list);
        }
        int i2 = this.mCurIndex;
        C20123413hl.LJI(list.size(), getEventType());
        if (i2 >= 0 && i2 < list.size() && (forwardItem = (Aweme) list.get(i2)) != null) {
            if (forwardItem.isForwardAweme() && forwardItem.getForwardItem() != null) {
                forwardItem = forwardItem.getForwardItem();
            }
            C20123413hl.LIZ(String.valueOf(forwardItem.getAwemeType()), getEventType(), "aweme_type");
            C20123413hl.LIZ(String.valueOf(i2), getEventType(), "cur_position");
        }
        C20123413hl.LJI(list.size(), getEventType());
        this.mAdapter.f9770t = z2;
        ArrayList<String> arrayList = DetailLoadLatestSetting.LIZ;
        if (CollectionsKt___CollectionsKt.contains((ArrayList) DetailLoadLatestSetting.LIZJ.getValue(), this.param.getFrom())) {
            this.mAdapter.u = z3;
        }
        this.mViewPager.setCurrentItem(this.mCurIndex);
        if (!this.i && C1217830hgg.LIZJ(this.param) && PreciseDetailEnterLiveOpt.INSTANCE.enablePrePullStream() && (i = this.mCurIndex) >= 0 && i < list.size() && (aweme = (Aweme) list.get(this.mCurIndex)) != null && aweme.isLive() && (view = this.o) != null) {
            this.i = true;
            view.setBackground(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LLLZIIL(final String str, final int i, final int i2, final Aweme aweme) {
        String eventType;
        String string;
        String strReplace;
        String eventType2;
        Long lValueOf;
        String string2;
        User author;
        String aid;
        Bundle arguments;
        AwemeStatistics statistics;
        if (getCurFeedViewHolder() == null && i2 < 3) {
            postDelayed(new Runnable() { // from class: X.0LMR
                @Override // java.lang.Runnable
                public final void run() {
                    C0LMC c0lmc = this.a;
                    Aweme aweme2 = aweme;
                    c0lmc.LLLZIIL(str, i, i2 + 1, aweme2);
                }
            }, 50L);
            return;
        }
        String collectUserIdStr = "";
        if (BravoCommentShowAB.LIZ()) {
            if (!TextUtils.isEmpty(getParam().getJumpEnterFrom())) {
                eventType2 = getParam().getJumpEnterFrom();
            } else {
                eventType2 = getEventType();
            }
            CommentListScene commentListScene = CommentListScene.DETAIL_PAGE;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                lValueOf = Long.valueOf(statistics.getCommentCount());
            } else {
                lValueOf = null;
            }
            C1072730due c1072730due = new C1072730due(commentListScene, NullableExtensionsKt.LIZIZ(lValueOf));
            c1072730due.LJFF.LIZIZ = eventType2;
            C0LNF c0lnf = c1072730due.LIZLLL;
            c0lnf.LJIIL = i;
            c0lnf.LJIILIIL = true;
            if (i <= 1) {
                if (Intrinsics.areEqual(getParam().extra.get("enter_from"), "is_comment_image_publish")) {
                    return;
                }
                C1072760duh c1072760duh = c1072730due.LJ;
                c1072760duh.LJJI = getParam().getCommentLabelTracking();
                c1072760duh.LJJIFFI = getParam().isCommentFromMe();
                c1072760duh.LJJII = getParam().isFanNumFiveThousands();
                c1072760duh.LJJIII = true;
                C0LNF c0lnf2 = c1072730due.LIZLLL;
                c0lnf2.LIZIZ = true;
                c0lnf2.LJIJJLI = getParam().getForceLoadReplyForCid();
                FeedParam feedParam = this.param;
                if (feedParam != null && feedParam.getCommentLabelType() != -1 && !TextUtils.isEmpty(this.param.getCommentLabelText())) {
                    C1072770dui c1072770dui = c1072730due.LJFF;
                    c1072770dui.LJIL = getParam().getCommentLabelText();
                    c1072770dui.LJIJJLI = getParam().getCommentLabelType();
                }
                if (Intrinsics.areEqual(getParam().extra.get("send_enter_comment_event_by_outer"), "true")) {
                    c1072730due.LJFF.LIZ(Boolean.TRUE, "send_enter_comment_event_by_outer");
                }
                String str2 = getParam().getLogExtra().get("account_type");
                if (str2 != null && str2.length() > 0) {
                    c1072730due.LJFF.LIZ(str2, "account_type");
                }
                String commentUriEnterMethod = getParam().getCommentUriEnterMethod();
                if (commentUriEnterMethod != null && commentUriEnterMethod.length() > 0) {
                    c1072730due.LJ.LJIJ = commentUriEnterMethod;
                }
                FeedCommentDialogParam.LIZJ(getFragment(), this, aweme, c1072730due, getPageType(), LLLLIIIILLL(), true);
                c1072730due.LIZLLL.LIZJ = this.param.isCommentForceOpenReply();
                String str3 = getParam().extra.get("im_group_share_to_comment");
                if (str3 != null && str3.length() > 0) {
                    c1072730due.LJFF.LIZ(str3, "im_group_share_to_comment");
                }
                Fragment fragment = getFragment();
                if (fragment != null && (arguments = fragment.getArguments()) != null) {
                    c1072730due.LJ.LJJIIJ = arguments.getString("uri_string", "");
                }
                BravoCommentConfig bravoCommentConfigLIZIZ = c1072730due.LIZIZ();
                C1058930dYO c1058930dYOLIZ = c1072730due.LJI.LIZ();
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    collectUserIdStr = aid;
                }
                String eventType3 = getEventType();
                if (aweme != null) {
                    author = aweme.getAuthor();
                } else {
                    author = null;
                }
                BravoConfig bravoConfig = new BravoConfig("0", collectUserIdStr, eventType3, author, aweme, c1058930dYOLIZ.LIZ, null, 64);
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJJIJIIJI(getActivity(), C1056220dU1.LIZ(bravoCommentConfigLIZIZ, aweme, bravoConfig, false));
                BravoCommentExtKt.LIZ(BravoComment.Companion.get().createCommentController(), getActivity(), bravoConfig, c1072730due.LIZIZ(), c1058930dYOLIZ);
                return;
            }
            if (i == 3) {
                if (this.param.getBrowseUserList() != null) {
                    collectUserIdStr = this.param.getBrowseUserList().toString();
                }
                c0lnf.LJIJ = collectUserIdStr;
                FeedCommentDialogParam.LIZJ(getFragment(), this, aweme, c1072730due, getPageType(), null, true);
                Activity activity = getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                C0LME.LIZ(activity, aweme, getEventType(), c1072730due);
                return;
            }
            if (i == 2) {
                if (this.param.getUserList() == null) {
                    string2 = "";
                } else {
                    string2 = this.param.getUserList().toString();
                }
                if (!TextUtils.isEmpty(string2)) {
                    Intrinsics.checkNotNull(string2);
                    collectUserIdStr = StringsKt__StringsJVMKt.replace$default(string2, " ", "", false, 4, (Object) null);
                } else {
                    FeedParam feedParam2 = this.param;
                    if (feedParam2 != null && feedParam2.getLikeUserList() != null) {
                        collectUserIdStr = this.param.getLikeUserList().toString();
                    }
                    if (!TextUtils.isEmpty(collectUserIdStr)) {
                        Intrinsics.checkNotNull(collectUserIdStr);
                        collectUserIdStr = StringsKt__StringsJVMKt.replace$default(collectUserIdStr, " ", "", false, 4, (Object) null);
                    }
                }
                c1072730due.LIZLLL.LJIILLIIL = collectUserIdStr;
                FeedCommentDialogParam.LIZJ(getFragment(), this, aweme, c1072730due, getPageType(), null, true);
                Activity activity2 = getActivity();
                Intrinsics.checkNotNullExpressionValue(activity2, "getActivity(...)");
                C0LME.LIZ(activity2, aweme, getEventType(), c1072730due);
                return;
            }
            if (i == 5) {
                c0lnf.LJIILL = str;
                c0lnf.LJIJI = LLLLIIIILLL();
                FeedCommentDialogParam.LIZJ(getFragment(), this, aweme, c1072730due, getPageType(), null, true);
                if (CommerceService.createICommerceServicebyMonsterPlugin(false).needShowProductCommentFragment(aweme) && this.param.getCommentDeleted() != 1) {
                    Activity activity3 = getActivity();
                    Intrinsics.checkNotNullExpressionValue(activity3, "getActivity(...)");
                    C0LME.LIZ(activity3, aweme, getEventType(), c1072730due);
                    return;
                }
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11162f).show();
                return;
            }
            if (i == 12) {
                if (this.param.getCollectUserIdStr() != null) {
                    collectUserIdStr = this.param.getCollectUserIdStr();
                }
                c0lnf.LJIIZILJ = collectUserIdStr;
                FeedCommentDialogParam.LIZJ(getFragment(), this, aweme, c1072730due, getPageType(), null, true);
                Activity activity4 = getActivity();
                Intrinsics.checkNotNullExpressionValue(activity4, "getActivity(...)");
                C0LME.LIZ(activity4, aweme, getEventType(), c1072730due);
                return;
            }
            c0lnf.LJIILL = str;
            FeedCommentDialogParam.LIZJ(getFragment(), this, aweme, c1072730due, getPageType(), null, true);
            Activity activity5 = getActivity();
            Intrinsics.checkNotNullExpressionValue(activity5, "getActivity(...)");
            C0LME.LIZ(activity5, aweme, getEventType(), c1072730due);
            return;
        }
        if (!TextUtils.isEmpty(this.param.getJumpEnterFrom())) {
            eventType = this.param.getJumpEnterFrom();
        } else {
            eventType = getEventType();
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), eventType, getPageType(), CommentListScene.DETAIL_PAGE);
        videoCommentPageParam.setLocatePageType(i);
        videoCommentPageParam.setCanShowTimeComment(true);
        if (i <= 1) {
            videoCommentPageParam.setLabelTracking(this.param.getCommentLabelTracking());
            videoCommentPageParam.setCommentFromMe(this.param.isCommentFromMe());
            videoCommentPageParam.setLocatePageType(1);
            videoCommentPageParam.setFanNumFiveThousands(this.param.isFanNumFiveThousands());
            videoCommentPageParam.setShowReplyWithInsert(true);
            videoCommentPageParam.setFirstOpenByAuto(true);
            videoCommentPageParam.setForceLoadReplyForCid(this.param.getForceLoadReplyForCid());
            FeedParam feedParam3 = this.param;
            if (feedParam3 != null && feedParam3.getCommentLabelType() != -1 && !TextUtils.isEmpty(this.param.getCommentLabelText())) {
                videoCommentPageParam.setLabelText(this.param.getCommentLabelText());
                videoCommentPageParam.setLabelType(this.param.getCommentLabelType());
            }
            if (TextUtils.equals(this.param.extra.get("send_enter_comment_event_by_outer"), "true")) {
                videoCommentPageParam.setExtra("send_enter_comment_event_by_outer", Boolean.TRUE);
            }
            String str4 = this.param.getLogExtra().get("account_type");
            if (!TextUtils.isEmpty(str4)) {
                videoCommentPageParam.setExtra("account_type", str4);
            }
            if (!TextUtils.isEmpty(this.param.getCommentUriEnterMethod())) {
                videoCommentPageParam.setEnterMethod(this.param.getCommentUriEnterMethod());
            }
            FeedCommentDialogParam.LIZ(getFragment(), this, aweme, videoCommentPageParam, LLLLIIIILLL());
            videoCommentPageParam.setForceOpenReply(this.param.isCommentForceOpenReply());
            if (TextUtils.equals(this.param.extra.get("enter_from"), "is_comment_image_publish")) {
                return;
            }
            String str5 = this.param.extra.get("im_group_share_to_comment");
            if (!TextUtils.isEmpty(str5)) {
                videoCommentPageParam.setExtra("im_group_share_to_comment", str5);
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                videoCommentPageParam.setUriStr(arguments2.getString("uri_string", ""));
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLIILZL(getActivity(), aweme, videoCommentPageParam);
            CommentServiceImpl.LLLL().LJJJJ(getActivity(), aweme, videoCommentPageParam);
            return;
        }
        if (i == 3) {
            if (this.param.getBrowseUserList() != null) {
                collectUserIdStr = this.param.getBrowseUserList().toString();
            }
            videoCommentPageParam.setInsertBrowseUserIds(collectUserIdStr);
            FeedCommentDialogParam.LIZ(getFragment(), this, aweme, videoCommentPageParam, null);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJ(getActivity(), aweme, videoCommentPageParam);
            return;
        }
        if (i == 2) {
            if (this.param.getUserList() == null) {
                string = "";
            } else {
                string = this.param.getUserList().toString();
            }
            if (!TextUtils.isEmpty(string)) {
                strReplace = string.replace(" ", "");
            } else {
                FeedParam feedParam4 = this.param;
                if (feedParam4 == null || feedParam4.getLikeUserList() == null) {
                    strReplace = "";
                } else {
                    strReplace = this.param.getLikeUserList().toString();
                }
                if (!TextUtils.isEmpty(strReplace)) {
                    strReplace = strReplace.replace(" ", "");
                }
            }
            videoCommentPageParam.setInsertLikeUserIds(strReplace);
            FeedCommentDialogParam.LIZ(getFragment(), this, aweme, videoCommentPageParam, null);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJ(getActivity(), aweme, videoCommentPageParam);
            return;
        }
        if (i == 5) {
            videoCommentPageParam.setInsertRefId(str);
            videoCommentPageParam.setInsertProductCids(LLLLIIIILLL());
            FeedCommentDialogParam.LIZ(getFragment(), this, aweme, videoCommentPageParam, null);
            if (CommerceService.createICommerceServicebyMonsterPlugin(false).needShowProductCommentFragment(aweme) && this.param.getCommentDeleted() != 1) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJJJJ(getActivity(), aweme, videoCommentPageParam);
                return;
            } else {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11162f).show();
                return;
            }
        }
        if (i == 12) {
            if (this.param.getCollectUserIdStr() != null) {
                collectUserIdStr = this.param.getCollectUserIdStr();
            }
            videoCommentPageParam.setCollectUserIds(collectUserIdStr);
            FeedCommentDialogParam.LIZ(getFragment(), this, aweme, videoCommentPageParam, null);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJ(getActivity(), aweme, videoCommentPageParam);
            return;
        }
        videoCommentPageParam.setInsertRefId(str);
        FeedCommentDialogParam.LIZ(getFragment(), this, aweme, videoCommentPageParam, null);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJJJ(getActivity(), aweme, videoCommentPageParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater layoutInflater, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, InterfaceC1659530tB6 interfaceC1659530tB6, Fragment fragment, View.OnTouchListener onTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB interfaceC928600aAB) {
        AbstractFeedAdapter forwardFeedPagerAdapter;
        AbstractFeedAdapter abstractFeedAdapterLIZIZ = LLLLJ().LIZIZ(context, layoutInflater, interfaceC2238708j8, interfaceC1659530tB6, fragment, onTouchListener, baseFeedPageParams, interfaceC928600aAB);
        if (abstractFeedAdapterLIZIZ != null) {
            m(abstractFeedAdapterLIZIZ);
            this.L0.afterCreateFeedPagerAdapter(abstractFeedAdapterLIZIZ);
            CrashlyticsWrapper.log(4, "DetailFragmentPanel", "AbstractFeedAdapter");
            return abstractFeedAdapterLIZIZ;
        }
        String from = getFrom();
        if (baseFeedPageParams.LJ() != null) {
            baseFeedPageParams.LJ().getVideoType();
        }
        if (C21629219e3.LIZJ(from)) {
            CrashlyticsWrapper.log(4, "DetailFragmentPanel", "ReversionForwardFeedDetailPagerAdapter");
            forwardFeedPagerAdapter = new ReversionForwardFeedDetailPagerAdapter(context, layoutInflater, interfaceC2238708j8, interfaceC1659530tB6, fragment, onTouchListener, baseFeedPageParams, interfaceC928600aAB);
            if (HtsFollowTwoColumnsAb.LIZ()) {
                forwardFeedPagerAdapter.C = true;
                forwardFeedPagerAdapter.D = VideoDetailLaunchOptAB.LIZ();
            }
            if (C215900le.LIZ && TextUtils.equals(getEventType(), "chat")) {
                forwardFeedPagerAdapter.C = true;
                forwardFeedPagerAdapter.D = VideoDetailLaunchOptAB.LIZ();
            }
        } else if (!C21629219e3.LIZ(getFrom()) && !this.param.getIsInMentionFeed()) {
            CrashlyticsWrapper.log(4, "DetailFragmentPanel", "DetailFeedPagerAdapter");
            forwardFeedPagerAdapter = new DetailFeedPagerAdapter(context, layoutInflater, interfaceC2238708j8, interfaceC1659530tB6, fragment, onTouchListener, baseFeedPageParams, interfaceC928600aAB);
            if (VideoDetailLaunchOptAB.LIZIZ().LJ() && VideoDetailLaunchOptAB.LIZJ(baseFeedPageParams.LIZIZ())) {
                forwardFeedPagerAdapter.C = true;
                forwardFeedPagerAdapter.D = VideoDetailLaunchOptAB.LIZ();
            }
        } else {
            CrashlyticsWrapper.log(4, "DetailFragmentPanel", "ForwardFeedPagerAdapter");
            forwardFeedPagerAdapter = new ForwardFeedPagerAdapter(context, layoutInflater, interfaceC2238708j8, interfaceC1659530tB6, fragment, onTouchListener, baseFeedPageParams, interfaceC928600aAB);
        }
        m(forwardFeedPagerAdapter);
        this.L0.afterCreateFeedPagerAdapter(forwardFeedPagerAdapter);
        return forwardFeedPagerAdapter;
    }
}
