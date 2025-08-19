package X;

import Y.ACListenerS43S0100000_6;
import Y.ACallableS2S1100000_6;
import Y.ACallableS393S0100000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS272S0200000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS116S0000000_22;
import Y.AObjectS295S0100000_2;
import Y.AObjectS325S0200000_6;
import Y.AObjectS8S0000100_22;
import Y.AObserverS239S0100000_6;
import Y.ARunnableS344S0100000_6;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.commonui.LIVE_DRAW_TOUCH_EVENT_OPT;
import com.bytedance.android.live.core.feature.RoomFeatureUtils;
import com.bytedance.android.live.core.feed.RealtimeFeatureApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.setting.LIVE_LOAD_MORE_INHIBITION;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.LiveRoomMemoryCacheOptUtils;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.PermissionGrantStatus;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IBcmSearchTrack;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel;
import com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate;
import com.bytedance.android.livehostapi.business.depend.rerank.WebcastReRankRoomConfig;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.behavior.LiveUserBehaviorComponent;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.LiveRoomAcceleratedHolder;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.connect.PlatformPlayerInnerDrawOptimizer;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.ForbidScrollEvent;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.preinflate.TetrisPreInflateTask;
import com.bytedance.android.livesdk.chatroom.relateinsert.RelateLiveInsertPresenter;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.roomtag.RoomTagRequest;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.chatroom.ui.LoadingDelayUtil;
import com.bytedance.android.livesdk.chatroom.utils.DrawToNextReason;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.chatroom.utils.LivePreLoadMoreStrategy;
import com.bytedance.android.livesdk.chatroom.utils.LiveSceneDisableProfilePagingUtil;
import com.bytedance.android.livesdk.chatroom.utils.PlayLayoutSeiCache;
import com.bytedance.android.livesdk.chatroom.utils.uhdLogin.UhdLoginManager;
import com.bytedance.android.livesdk.chatroom.widget.PixShakeHandleWidget;
import com.bytedance.android.livesdk.chatroom.wornhole.Wormhole;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.config.ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_DISABLE_SCREEN_ON;
import com.bytedance.android.livesdk.config.LIVE_ROOM_PARAMS_TRANSFER;
import com.bytedance.android.livesdk.config.LiveEnterPerformanceOpt;
import com.bytedance.android.livesdk.config.LiveInnerSlideStutterConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.dislike.LongPressGuideHelper;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.feedback.FeedbackManager;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.landscapeslide.LiveRoomOrientation;
import com.bytedance.android.livesdk.live.LiveInnerCommonController;
import com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveLogDataHelper;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.model.LoadMoreConfig;
import com.bytedance.android.livesdk.model.TabRequestOptHelper;
import com.bytedance.android.livesdk.monitor.AppBackgroundMonitor;
import com.bytedance.android.livesdk.overscroll.VerticalOverScrollBounceEffectDecorator;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdk.performance.fwatchdog.RenderFrameOptManager;
import com.bytedance.android.livesdk.player.LivePlayerMonitor;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.preinflate.LiveNitaViewInfo;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy;
import com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.LiveInflateUtil;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdk.widget.OnDispatchTouchListener;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.live.StackContext;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BlockTouchUpdateEvent;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewCleanScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewLandScapeUtils;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.bytedance.android.livesdkapi.eventbus.VSCameraChangeEvent;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEventKt;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.android.livesdkapi.feed.IPersonalizedContext;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.paramtransfer.utils.LiveEntranceTag;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.ISummerService;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.common.jato.views.JatoOptXmlCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Adf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C271440Adf extends C04YA implements InterfaceC282640Avj, InterfaceC1117404In, C04ZY, C04MR, InterfaceC1128304Ms, InterfaceC273800AhT, IReRankWebcastRoomFragmentPanel, C04OQ, OnDispatchTouchListener {
    public static final Cert I5 = TokenCert.with("bpea-live_liveroomfragment_get_network_type");
    public static int J5 = 0;
    public static boolean K5 = true;
    public static boolean L5 = false;
    public static boolean M5 = true;
    public static boolean N5 = true;
    public static String O5 = "";
    public final C277870Ao2 A;
    public boolean A4;
    public final C273910Ahe A5;
    public final C274210Ai8 B;
    public final LiveNetworkBroadcastReceiver B4;
    public final RunnableC272810Afs B5;
    public final List<Room> C;
    public final RunnableC272520AfP C1;
    public C1638706Na C2;
    public String C3;
    public final PublishSubject<Boolean> C4;
    public boolean C5;
    public Disposable D;
    public final PublishSubject<Boolean> D4;
    public final C272890Ag0 D5;
    public int E;
    public boolean E4;
    public boolean E5;
    public int F;
    public C271630Ady F4;
    public List<Long> F5;
    public int G;
    public C1439705dY G2;
    public RunnableC274000Ahn G3;
    public String G4;
    public final C272790Afq G5;
    public Long H;
    public final C279290AqK H0;
    public final LiveInnerFeedHelper H1;
    public C0B2A H2;
    public boolean H3;
    public String H4;
    public final C274260AiD H5;
    public Long I;
    public String I4;

    /* renamed from: J, reason: collision with root package name */
    public C0H23 f1348J;
    public String J4;
    public int K;
    public String K4;
    public final C275980Akz L;
    public String L0;
    public final ARunnableS344S0100000_6 L1;
    public String L4;
    public boolean M;
    public boolean M4;
    public final C272800Afr N;
    public String N4;

    /* renamed from: O, reason: collision with root package name */
    public boolean f1349O;
    public IRoomEnterExtensionMonitor O4;
    public final boolean P;
    public String P0;
    public final C275750Akc P1;
    public AbstractC272200Aet P2;
    public C276200AlL P3;
    public final TokenCert P4;
    public final C275430Ak6 Q;
    public final LiveInnerCommonController Q4;
    public C776440URb R;
    public final Wormhole R4;
    public C275360Ajz S;
    public int S4;
    public C275610AkO T;
    public final C274940AjJ T1;
    public InterfaceC273710AhK T2;
    public final C274550Aig T4;
    public C278300Aoj U;
    public final C272690Afg U4;
    public C275860Akn V;
    public int V0;
    public final C272460AfJ V1;
    public C274650Aiq V2;
    public C275840Akl V3;
    public int V4;
    public LiveInnerSlideStutterConfig W;
    public LivePlayerMonitor W4;

    /* renamed from: X, reason: collision with root package name */
    public long f1350X;
    public long X4;

    /* renamed from: Y, reason: collision with root package name */
    public long f1351Y;
    public String Y4;
    public long Z;
    public long Z4;
    public String a5;
    public final LiveUserBehaviorComponent b1;
    public final ARunnableS344S0100000_6 b2;
    public C275350Ajy b4;
    public boolean b5;
    public boolean c;
    public int c5;
    public boolean d;
    public LiveSwipeRefreshLayout d5;
    public boolean e;
    public boolean e5;
    public C274130Ai0 f;
    public long f5;
    public C275230Ajm g;
    public final IAiService g1;
    public C272260Aez g2;
    public int g5;
    public RecyclableWidgetManager h;
    public int h5;
    public String i5;
    public RelateLiveInsertPresenter j;
    public int j5;
    public InterfaceC278680ApL k;
    public C273680AhH k4;
    public InterfaceC275220Ajl k5;
    public Boolean l;
    public VerticalOverScrollBounceEffectDecorator l4;
    public float l5;

    /* renamed from: m, reason: collision with root package name */
    public int f1352m;
    public IAutoPageChangeManager m4;
    public float m5;
    public int n;
    public C274110Ahy n4;
    public int n5;
    public boolean o;
    public boolean o3;
    public C271680Ae3 o4;
    public boolean o5;
    public Boolean p;
    public boolean p1;
    public C272270Af0 p2;
    public C04ZS p4;
    public boolean p5;
    public boolean q;
    public boolean q4;
    public final boolean q5;
    public boolean r;
    public boolean r4;
    public final C18511076s r5;
    public C1454360nqB s;
    public boolean s4;
    public final String s5;

    /* renamed from: t, reason: collision with root package name */
    public final LiveRoomOrientation f1353t;
    public boolean t4;
    public final String t5;
    public boolean u;
    public final IHostBusiness u1;
    public C272250Aey u2;
    public LiveRoomListDataSource u4;
    public final String u5;
    public C279790Ar8 v;
    public String v1;
    public LiveVerticalViewPager v2;
    public C04OO v4;
    public String v5;
    public CompositeDisposable w;
    public C04K2 w4;
    public final RunnableC273920Ahf w5;
    public C281200AtP x;
    public final C1131604Nz x1;
    public ViewGroup x2;
    public DrawToNextReason x4;
    public final TransmitHandler x5;
    public PlayLayoutSeiCache y;
    public final RunnableC272350Af8 y1;
    public FrameLayout y2;
    public String y4;
    public final RunnableC274400AiR y5;
    public final C276250AlQ z;
    public boolean z4;
    public boolean z5;

    @Override // X.C04MR
    public final IAutoPageChangeManager Ns() {
        throw null;
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC282640Avj getRealAction() {
        return this;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/LiveRoomFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveRoomFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a215";
    }

    @Override // X.InterfaceC282640Avj
    public final Fragment self() {
        return this;
    }

    @Override // X.C04NO
    public final void tk() {
    }

    @Override // X.InterfaceC282640Avj
    public final C078C LLJLIL() {
        return this.R;
    }

    @Override // X.InterfaceC1117404In
    public final void Mg() {
        OV();
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC1121404Kb QG() {
        return this.j;
    }

    @Override // X.InterfaceC282640Avj
    public final boolean bM() {
        return this.d;
    }

    @Override // X.InterfaceC1117404In
    /* renamed from: do */
    public final int mo1do() {
        return this.S4;
    }

    @Override // X.InterfaceC282640Avj
    public final C04OO f7() {
        return this.v4;
    }

    @Override // X.InterfaceC282640Avj
    public final C04K2 g7() {
        return this.w4;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
    public final int getCurIndex() {
        return this.g5;
    }

    @Override // X.InterfaceC282640Avj
    public final int getCurrentPosition() {
        return this.g5;
    }

    @Override // X.InterfaceC282640Avj
    public final boolean isNestedOutside() {
        return this.c;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Ajm] */
    /* JADX WARN: Type inference failed for: r3v132 */
    /* JADX WARN: Type inference failed for: r3v133, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v171 */
    /* JADX WARN: Type inference failed for: r3v219 */
    /* JADX WARN: Type inference failed for: r3v228 */
    /* JADX WARN: Type inference failed for: r3v230 */
    public final void MV(final Bundle bundle) throws JSONException {
        long j;
        boolean z;
        long j2;
        ?? r3;
        String str;
        JSONObject jSONObject;
        C776440URb c776440URb;
        AbstractC272200Aet abstractC272200Aet;
        InterfaceC273710AhK interfaceC273710AhK;
        Room currentRoom;
        sW();
        C278480Ap1.LIZ(bundle);
        this.b5 = false;
        String strRelease = "";
        this.a5 = "";
        this.f = new C274130Ai0();
        this.g = new InterfaceC273640AhD() { // from class: X.0Ajm
            @Override // X.InterfaceC273640AhD
            public final boolean LIZ() {
                InterfaceC275220Ajl currentFragment;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                String idStr;
                LoadMoreConfig loadMoreConfig = LoadMoreConfig.INSTANCE;
                if (!loadMoreConfig.isEnableLoadMoreInhibitionDelay() || (currentFragment = this.LIZ.getCurrentFragment()) == null) {
                    return false;
                }
                if (currentFragment.getRealAction() != null && currentFragment.getRealAction().isRoomEnd()) {
                    this.LIZ.getClass();
                    C271440Adf.UV("RoomEnd");
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WIDGET_LOADED_STATE: p1:");
                sb.append(currentFragment.getRealAction().isP1WidgetLoaded());
                sb.append(" p2:");
                sb.append(currentFragment.getRealAction().isP2WidgetLoaded());
                sb.append(" All:");
                sb.append(currentFragment.getRealAction().isAllWidgetLoaded());
                loadMoreConfig.log(StringBuilderCache.release(sb));
                C274490Aia c274490Aia = C274490Aia.LIZ;
                if (c274490Aia.getValue().intValue() != 0) {
                    this.LIZ.getClass();
                    if (ServiceManager.getService(IFeatureService.class) != null) {
                        InterfaceC912590ZkM featureManager = ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager();
                        Map map = (Map) featureManager.getFeature("live_inner_predict_result_inner_first_room_slide", new HashMap());
                        if (!map.isEmpty()) {
                            Boolean bool = Boolean.FALSE;
                            featureManager.LJII(bool, "live_ai_load_more_inhibition_predict_result_empty");
                            if (currentFragment.getRealAction() != null && currentFragment.getRealAction().getCurRoom() != null) {
                                idStr = currentFragment.getRealAction().getCurRoom().getIdStr();
                            } else {
                                idStr = null;
                            }
                            if (TextUtils.equals(String.valueOf(map.get("room_id")), idStr)) {
                                Boolean bool2 = Boolean.TRUE;
                                featureManager.LJII(bool2, "live_ai_load_more_inhibition_predict_same_room");
                                featureManager.LJII(map.get("predict_probability"), "live_ai_load_more_inhibition_predict_will_slide_probability");
                                if (((Boolean) map.get("predict_value")).booleanValue()) {
                                    loadMoreConfig.log("PredictWillSlide");
                                    featureManager.LJII(bool2, "live_ai_load_more_inhibition_predict_will_slide");
                                } else {
                                    featureManager.LJII(bool, "live_ai_load_more_inhibition_predict_will_slide");
                                    featureManager.LJII(bool2, "live_load_more_inhibition_delay_type_4");
                                    if (loadMoreConfig.isLoadMoreInhibitionDelayNextRoom()) {
                                        loadMoreConfig.log("DelayNextRoom");
                                    }
                                }
                            } else {
                                loadMoreConfig.log("NotPreidctRoom");
                                featureManager.LJII(bool, "live_ai_load_more_inhibition_predict_same_room");
                                featureManager.removeFeature("live_ai_load_more_inhibition_predict_will_slide_probability");
                                featureManager.removeFeature("live_ai_load_more_inhibition_predict_will_slide");
                                featureManager.removeFeature("live_load_more_inhibition_delay_type_4");
                            }
                        } else {
                            featureManager.LJII(Boolean.TRUE, "live_ai_load_more_inhibition_predict_result_empty");
                            featureManager.removeFeature("live_ai_load_more_inhibition_predict_same_room");
                            featureManager.removeFeature("live_ai_load_more_inhibition_predict_will_slide_probability");
                            featureManager.removeFeature("live_ai_load_more_inhibition_predict_will_slide");
                            featureManager.removeFeature("live_load_more_inhibition_delay_type_4");
                        }
                        if (!currentFragment.getRealAction().isP1WidgetLoaded()) {
                            featureManager.LJII(Boolean.TRUE, "live_load_more_inhibition_delay_type_1");
                            if (loadMoreConfig.isLoadMoreInhibitionDelayP1Widget()) {
                                loadMoreConfig.log("DelayP1Widget");
                            }
                        } else {
                            featureManager.LJII(Boolean.FALSE, "live_load_more_inhibition_delay_type_1");
                        }
                        if (!currentFragment.getRealAction().isP2WidgetLoaded()) {
                            featureManager.LJII(Boolean.TRUE, "live_load_more_inhibition_delay_type_2");
                            if (loadMoreConfig.isLoadMoreInhibitionDelayP2Widget()) {
                                loadMoreConfig.log("DelayP2Widget");
                            }
                        } else {
                            featureManager.LJII(Boolean.FALSE, "live_load_more_inhibition_delay_type_2");
                        }
                        if (!currentFragment.getRealAction().isAllWidgetLoaded()) {
                            featureManager.LJII(Boolean.TRUE, "live_load_more_inhibition_delay_type_3");
                            if (loadMoreConfig.isLoadMoreInhibitionDelayAllWidget()) {
                                loadMoreConfig.log("DelayAllWidget");
                            }
                        } else {
                            featureManager.LJII(Boolean.FALSE, "live_load_more_inhibition_delay_type_3");
                        }
                        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                        if (iStrategyService != null && c274490Aia.getValue().intValue() == 2) {
                            if (((Boolean) iStrategyService.getFactor("load_more_inhibition", (String) Boolean.FALSE, true, true).getValue()).booleanValue()) {
                                C271440Adf.UV("DelayCallBack");
                                return true;
                            }
                            C271440Adf.UV("NormalCallBack");
                            return false;
                        }
                        if (c274490Aia.getValue().intValue() == 1) {
                            Boolean bool3 = Boolean.TRUE;
                            boolean zBooleanValue = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_result_empty", bool3)).booleanValue();
                            Boolean bool4 = Boolean.FALSE;
                            boolean zBooleanValue2 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_same_room", bool4)).booleanValue();
                            boolean zBooleanValue3 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_will_slide", bool3)).booleanValue();
                            if (!zBooleanValue && zBooleanValue2 && !zBooleanValue3) {
                                if (loadMoreConfig.isLoadMoreInhibitionDelayP1Widget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_1", bool4)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (loadMoreConfig.isLoadMoreInhibitionDelayP2Widget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_2", bool4)).booleanValue()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (loadMoreConfig.isLoadMoreInhibitionDelayAllWidget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_3", bool4)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (loadMoreConfig.isLoadMoreInhibitionDelayNextRoom() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_4", bool4)).booleanValue()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (!z2 && !z3 && !z4 && !z5) {
                                    C271440Adf.UV("NormalCallBack");
                                    return false;
                                }
                                C271440Adf.UV("DelayCallBack");
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                this.LIZ.getClass();
                if (loadMoreConfig.isLoadMoreInhibitionDelayP1Widget() && !currentFragment.getRealAction().isP1WidgetLoaded()) {
                    loadMoreConfig.log("DelayP1Widget");
                    C271440Adf.UV("DelayP1Widget");
                    return true;
                }
                if (loadMoreConfig.isLoadMoreInhibitionDelayP2Widget() && !currentFragment.getRealAction().isP2WidgetLoaded()) {
                    loadMoreConfig.log("DelayP2Widget");
                    C271440Adf.UV("DelayP2Widget");
                    return true;
                }
                if (loadMoreConfig.isLoadMoreInhibitionDelayAllWidget() && !currentFragment.getRealAction().isAllWidgetLoaded()) {
                    loadMoreConfig.log("DelayAllWidget");
                    C271440Adf.UV("DelayAllWidget");
                    return true;
                }
                C271440Adf.UV("NormalCallBack");
                return false;
            }

            @Override // X.InterfaceC273640AhD
            public final void onChange() throws NumberFormatException {
                AbstractC272200Aet abstractC272200Aet2;
                C271440Adf c271440Adf = this.LIZ;
                C274130Ai0 c274130Ai0 = c271440Adf.f;
                if (c274130Ai0 != null) {
                    c274130Ai0.A0(c271440Adf.P2);
                }
                C271440Adf c271440Adf2 = this.LIZ;
                int currentItem = c271440Adf2.g5;
                LiveVerticalViewPager liveVerticalViewPager = c271440Adf2.v2;
                if (liveVerticalViewPager != null) {
                    currentItem = liveVerticalViewPager.getCurrentItem();
                }
                LiveInnerFeedHelper liveInnerFeedHelper = this.LIZ.H1;
                liveInnerFeedHelper.getClass();
                liveInnerFeedHelper.LIZLLL = System.currentTimeMillis();
                liveInnerFeedHelper.LIZJ = 0L;
                liveInnerFeedHelper.LIZJ();
                this.LIZ.R4.LIZ(-1, currentItem);
                this.LIZ.R4.LIZJ(currentItem);
                this.LIZ.R4.LJIIJJI(currentItem);
                if (C277910Ao6.LIZ.getValue().booleanValue() && currentItem >= 0 && currentItem < this.LIZ.V2.getCount() && !this.LIZ.l.booleanValue()) {
                    ALogger.i("rtm_preload", "onChange preload");
                    C271440Adf c271440Adf3 = this.LIZ;
                    QmiHandler.removeCallbacks2(c271440Adf3.x5, c271440Adf3.C1);
                    C271440Adf c271440Adf4 = this.LIZ;
                    c271440Adf4.x5.postDelayed(c271440Adf4.C1, C274500Aib.LIZ.getValue().intValue());
                    this.LIZ.l = Boolean.TRUE;
                }
                if (C277920Ao7.LIZ.getValue().LIZ() && (abstractC272200Aet2 = this.LIZ.P2) != null && abstractC272200Aet2.LJJIIJ() != null) {
                    int size = this.LIZ.P2.LJJIIJ().size();
                    final C271440Adf c271440Adf5 = this.LIZ;
                    if (size > c271440Adf5.K) {
                        List<Room> listLJJIIJ = c271440Adf5.P2.LJJIIJ();
                        if (c271440Adf5.v2.getWatchedIndex() < listLJJIIJ.size()) {
                            int iIntValue = C275250Ajo.LIZ.getValue().intValue();
                            int size2 = listLJJIIJ.size();
                            if (c271440Adf5.v2.getWatchedIndex() + iIntValue <= size2) {
                                size2 = c271440Adf5.v2.getWatchedIndex() + iIntValue;
                            }
                            List<Room> listSubList = listLJJIIJ.subList(c271440Adf5.v2.getWatchedIndex(), size2);
                            ArrayList arrayList = new ArrayList();
                            Iterator<Room> it = listSubList.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Long.valueOf(it.next().getId()));
                            }
                            Disposable disposable = c271440Adf5.D;
                            if (disposable != null && !disposable.isDisposed()) {
                                c271440Adf5.D.dispose();
                            }
                            if (C275270Ajq.LIZ.getValue().booleanValue()) {
                                c271440Adf5.D = ((RoomTagRequest) LiveClient.get().getService(RoomTagRequest.class)).fetchRoomTagV4(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.01pJ
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // io.reactivex.functions.Consumer
                                    public final void accept(Object obj) {
                                        C271440Adf c271440Adf6 = c271440Adf5;
                                        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                                        int i = C271440Adf.J5;
                                        c271440Adf6.getClass();
                                        T t2 = c1430760nE7.data;
                                        if (t2 != 0 && ((C361601Lv) t2).LIZ() != null) {
                                            C271440Adf.AW(C361901Ly.LIZ(((C361601Lv) c1430760nE7.data).LIZ()));
                                        }
                                    }
                                }, new AConsumerS176S0000000_6(8));
                            } else {
                                c271440Adf5.D = ((RoomTagRequest) LiveClient.get().getService(RoomTagRequest.class)).fetchRoomTag(-1L, TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.01pK
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // io.reactivex.functions.Consumer
                                    public final void accept(Object obj) {
                                        C271440Adf c271440Adf6 = c271440Adf5;
                                        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                                        int i = C271440Adf.J5;
                                        c271440Adf6.getClass();
                                        T t2 = c1430760nE7.data;
                                        if (t2 != 0 && ((C361701Lw) t2).LIZ() != null) {
                                            C271440Adf.AW(((C361701Lw) c1430760nE7.data).LIZ());
                                        }
                                    }
                                }, new AConsumerS176S0000000_6(8));
                            }
                        }
                    }
                }
                AbstractC272200Aet abstractC272200Aet3 = this.LIZ.P2;
                if (abstractC272200Aet3 != null && abstractC272200Aet3.LJJIIJ() != null && this.LIZ.L.LIZIZ()) {
                    List<Room> listLJJIIJ2 = this.LIZ.P2.LJJIIJ();
                    if (this.LIZ.v2.getWatchedIndex() + 1 < listLJJIIJ2.size()) {
                        List<Room> list = listLJJIIJ2.subList(this.LIZ.v2.getWatchedIndex() + 1, listLJJIIJ2.size());
                        Lazy lazy = RoomFeatureUtils.LIZ;
                        Intrinsics.checkNotNullParameter(list, "list");
                        RoomFeatureUtils.LIZIZ(list, null);
                    }
                }
                C271440Adf c271440Adf6 = this.LIZ;
                c271440Adf6.K = c271440Adf6.P2.LJJIIJ().size();
                C275290Ajs c275290Ajs = C275290Ajs.LIZ;
                if (c275290Ajs.getValue().LIZ || C275330Ajw.LIZ.getValue().LJFF()) {
                    ((ArrayList) this.LIZ.C).clear();
                    int watchedIndex = this.LIZ.v2.getWatchedIndex() + 1;
                    int size3 = this.LIZ.P2.LJJIIJ().size();
                    int iMin = Math.min(size3, currentItem + 16);
                    if (watchedIndex > 0 && watchedIndex < size3 && watchedIndex < iMin) {
                        try {
                            C271440Adf c271440Adf7 = this.LIZ;
                            ((ArrayList) c271440Adf7.C).addAll(c271440Adf7.P2.LJJIIJ().subList(watchedIndex, iMin));
                            if (c275290Ajs.getValue().LIZ) {
                                this.LIZ.xV();
                            }
                            if (C275330Ajw.LIZ.getValue().LJFF()) {
                                this.LIZ.cW("load_more");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.LiveRoomFragment$21", "ocha", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                C271440Adf c271440Adf8 = this.LIZ;
                c271440Adf8.getClass();
                if (C275280Ajr.LIZ.getValue().booleanValue() && C1611380rvR.LIZIZ()) {
                    int currentItem2 = c271440Adf8.v2.getCurrentItem() + 1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateInnerWRDSPreloadNearRoom nextPosition=");
                    sb.append(currentItem2);
                    sb.append(" roomListSize=");
                    sb.append(c271440Adf8.P2.LJJIIJ().size());
                    ALogger.i("LiveRoomFragment", StringBuilderCache.release(sb));
                    if (currentItem2 < c271440Adf8.P2.LJJIIJ().size()) {
                        Bundle bundleLJIIJJI = c271440Adf8.P2.LJIIJJI(currentItem2);
                        ArrayList<String> stringArrayList = bundleLJIIJJI.getStringArrayList("live.intent.extra.DRAW_NEAR_UP_ROOM_ID_LIST");
                        ArrayList<String> stringArrayList2 = bundleLJIIJJI.getStringArrayList("live.intent.extra.DRAW_NEAR_DOWN_ROOM_ID_LIST");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateInnerWRDSPreloadNearRoom oldNearUpRoomIdList=");
                        sb2.append(stringArrayList);
                        sb2.append(", oldNearDownRoomIdList=");
                        sb2.append(stringArrayList2);
                        ALogger.i("LiveRoomFragment", StringBuilderCache.release(sb2));
                        if (stringArrayList != null && !stringArrayList.isEmpty() && (stringArrayList2 == null || stringArrayList2.isEmpty())) {
                            C275260Ajp c275260AjpLIZ = C275040AjT.LIZ(c271440Adf8.V2, c271440Adf8.P2, currentItem2, C1611380rvR.LJII());
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("updateInnerWRDSPreloadNearRoom newNearUpRoomIdList=");
                            sb3.append(c275260AjpLIZ.LIZ);
                            sb3.append(", newNearDownRoomIdList=");
                            sb3.append(c275260AjpLIZ.LIZIZ);
                            ALogger.i("LiveRoomFragment", StringBuilderCache.release(sb3));
                            bundleLJIIJJI.putStringArrayList("live.intent.extra.DRAW_NEAR_DOWN_ROOM_ID_LIST", c275260AjpLIZ.LIZIZ);
                        }
                    }
                }
                if (LiveInnerTabGuideManager.Companion.LIZ() != null) {
                    LiveInnerTabGuideManager.Companion.LIZ().al1();
                }
            }
        };
        String currentUserIdStr = (TTLiveSDKContext.getHostService() == null || ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() == null) ? "0" : ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr();
        if (UserIdCompat.CC.isValidUid(currentUserIdStr) && (currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom()) != null && currentRoom.getOwner() != null && UserIdCompat.CC.compareEqual(currentRoom.getOwner().getIdStr(), currentUserIdStr)) {
            if (currentRoom.getLiveRoomMode() == LiveRoomMode.Acquaintance.getValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), R.string.__res_0x7f11a4aa, 0));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), R.string.__res_0x7f11a4a1, 0));
            }
            this.H3 = true;
            BV(123, getString(R.string.__res_0x7f11a4a1));
            VV(currentRoom.getId(), String.valueOf(currentUserIdStr), "user_is_broadcasting");
            this.v4.exitRoom();
            ILivePlatformPlayer iLivePlatformPlayerFindRoomPlayer = LivePlatformPlayerManager.findRoomPlayer(currentRoom.getId(), false);
            if (iLivePlatformPlayerFindRoomPlayer == null || iLivePlatformPlayerFindRoomPlayer.player() == null) {
                return;
            }
            iLivePlatformPlayerFindRoomPlayer.player().stopAndRelease(null);
            return;
        }
        String string = bundle.getString("live.intent.extra.vs.VS_RECOMMEND_TYPE");
        String string2 = bundle.getString("live.intent.extra.vs.BOOST_TASK_ID");
        String string3 = bundle.getString("live.intent.extra.vs.EXTRA_INSERT_TASK_ID");
        String string4 = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE");
        String string5 = bundle.getString("live.intent.extra.EXTRA_ENTER_FEED_STYLE");
        this.Y4 = string5;
        long j3 = bundle.getLong("live.intent.extra.FROM_ROOM_ID", 0L);
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        boolean z2 = bundle.getBoolean("live.intent.extra.DISLIKE_ENABLED", false);
        this.P0 = string4;
        this.L0 = "";
        if (enterLiveExtra != null) {
            this.X4 = enterLiveExtra.getLong("live.intent.extra.ENTER_LIVE_TIME", 0L);
            this.P0 = enterLiveExtra.getString("enter_from_merge");
            this.L0 = enterLiveExtra.getString("enter_method");
        } else {
            enterLiveExtra = new Bundle();
        }
        if (enterLiveExtra.getBoolean("live.intent.extra.IS_MULTI", false)) {
            bundle.putBoolean("live.intent.extra.IS_MULTI", true);
        }
        if (enterLiveExtra.getInt("live.intent.extra.POSITION", 0) != 0) {
            bundle.putInt("live.intent.extra.POSITION", enterLiveExtra.getInt("live.intent.extra.POSITION", 0));
        }
        if (bundle.getInt("is_auto_enter", -1) != -1) {
            enterLiveExtra.putInt("is_auto_enter", bundle.getInt("is_auto_enter"));
        }
        if (bundle.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1) != -1) {
            enterLiveExtra.putInt("live.intent.extra.ENTER_LIVE_ORDER", bundle.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1));
        }
        if (TextUtils.isEmpty(bundle.getString("isInnerFromDrawer"))) {
            bundle.putString("isInnerFromDrawer", enterLiveExtra.getString("isInnerFromDrawer", ""));
        }
        if (bundle.getInt("from_drawer", 0) == 0) {
            bundle.putInt("from_drawer", enterLiveExtra.getInt("from_drawer", 0));
        }
        if (TextUtils.isEmpty(bundle.getString("origin_enter_from"))) {
            bundle.putString("origin_enter_from", enterLiveExtra.getString("origin_enter_from", ""));
        }
        if (TextUtils.isEmpty(bundle.getString("origin_enter_method"))) {
            bundle.putString("origin_enter_method", enterLiveExtra.getString("origin_enter_method", ""));
        }
        if (bundle.getBoolean("open_merge_drawer", false)) {
            enterLiveExtra.putBoolean("open_merge_drawer", true);
        }
        if (bundle.getLong("similar_room_id", 0L) != 0) {
            enterLiveExtra.putLong("similar_room_id", bundle.getLong("similar_room_id"));
        }
        PreviewLandScapeUtils previewLandScapeUtils = PreviewLandScapeUtils.INSTANCE;
        previewLandScapeUtils.clear(0L, false);
        if (bundle.getBoolean("extra_preview_lande_scape_enter")) {
            j = 0;
            previewLandScapeUtils.init(hashCode(), bundle.getLong("live.intent.extra.ROOM_ID", 0L));
            bundle.remove("extra_preview_lande_scape_enter");
            z = true;
        } else {
            j = 0;
            z = false;
        }
        PreviewCleanScreenUtils previewCleanScreenUtils = PreviewCleanScreenUtils.INSTANCE;
        previewCleanScreenUtils.clear(j, false);
        if (bundle.getBoolean("extra_preview_clean_screen_enter")) {
            previewCleanScreenUtils.init(hashCode(), bundle.getLong("live.intent.extra.ROOM_ID", j));
            bundle.remove("extra_preview_clean_screen_enter");
        }
        if (!enterLiveExtra.containsKey("enter_from_merge")) {
            enterLiveExtra.putString("enter_from_merge", bundle.getString("enter_from_merge"));
        }
        enterLiveExtra.putString("page_type", bundle.getString("page_type", ""));
        enterLiveExtra.putString("module_name", bundle.getString("module_name", ""));
        boolean z3 = bundle.getBoolean("is_from_match_room", false);
        this.t4 = z3;
        enterLiveExtra.putBoolean("is_from_match_room", z3);
        C278020AoH.LJIILL().LJIILJJIL = this.t4;
        enterLiveExtra.putString("live_cell_position", bundle.getString("live_cell_position"));
        enterLiveExtra.putString("extra_live_notice_video_room_info", bundle.getString("extra_live_notice_video_room_info"));
        enterLiveExtra.putString("reflow_version_id", bundle.getString("reflow_version_id"));
        if (!enterLiveExtra.containsKey("locallife_live_params")) {
            enterLiveExtra.putString("locallife_live_params", bundle.getString("locallife_live_params"));
        }
        if (!enterLiveExtra.containsKey("locallife_live_env_params")) {
            enterLiveExtra.putString("locallife_live_env_params", bundle.getString("locallife_live_env_params"));
        }
        this.A4 = enterLiveExtra.getBoolean("live.intent.extra.EXTRA_FLAG_FROM_NEW_AB_OF_BACK_PRE_ROOM", false);
        if (StringUtils.isEmpty(enterLiveExtra.getString("live.intent.extra.WINDOW_MODE", ""))) {
            enterLiveExtra.putString("live.intent.extra.WINDOW_MODE", bundle.getString("live.intent.extra.WINDOW_MODE", ""));
        }
        this.M4 = ("general_search".equals(this.P0) && "live_cover".equals(this.L0)) || LiveSceneDisableProfilePagingUtil.LIZ(this.P0, this.L0);
        String uidStrFromBundle = UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id");
        if (UserIdCompat.CC.isValidUid(uidStrFromBundle)) {
            enterLiveExtra.putString("anchor_id", uidStrFromBundle);
        }
        if (!TextUtils.isEmpty(bundle.getString("from_push_room_id", ""))) {
            enterLiveExtra.putString("from_push_room_id", bundle.getString("from_push_room_id"));
        }
        if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.REQUEST_ID", ""))) {
            enterLiveExtra.putString("request_id", bundle.getString("live.intent.extra.REQUEST_ID", ""));
        }
        if (TextUtils.isEmpty(bundle.getString("aggregate_banner_id"))) {
            bundle.putString("aggregate_banner_id", enterLiveExtra.getString("aggregate_banner_id", "0"));
        }
        if (TextUtils.isEmpty(bundle.getString("aggregate_column_title"))) {
            bundle.putString("aggregate_column_title", enterLiveExtra.getString("aggregate_column_title", ""));
        }
        if (!TextUtils.isEmpty(bundle.getString("livesdk_live_play_btm_id", ""))) {
            enterLiveExtra.putString("livesdk_live_play_btm_id", bundle.getString("livesdk_live_play_btm_id", ""));
        }
        if (enterLiveExtra.getBoolean("open_merge_drawer", false)) {
            bundle.putBoolean("open_merge_drawer", true);
            j2 = 0;
            enterLiveExtra.putLong("merge_enter_room_id", bundle.getLong("live.intent.extra.ROOM_ID", 0L));
            C275840Akl c275840Akl = this.V3;
            c275840Akl.e = true;
            c275840Akl.i = true;
            c275840Akl.g = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        } else {
            j2 = 0;
        }
        if (enterLiveExtra.getLong("similar_room_id", j2) != j2) {
            C275840Akl c275840Akl2 = this.V3;
            c275840Akl2.e = true;
            c275840Akl2.f = true;
        }
        if (!TextUtils.isEmpty(bundle.getString("pre_entry_chat_string", ""))) {
            enterLiveExtra.putString("pre_entry_chat_string", bundle.getString("pre_entry_chat_string", ""));
        }
        if (bundle.getLong("pre_entry_fast_emoji_id", -1L) > j2) {
            enterLiveExtra.putLong("pre_entry_fast_emoji_id", bundle.getLong("pre_entry_fast_emoji_id", -1L));
        }
        if (bundle.getBoolean("pre_entry_like_event", false)) {
            enterLiveExtra.putBoolean("pre_entry_like_event", bundle.getBoolean("pre_entry_like_event", false));
        }
        if (bundle.getBoolean("pre_entry_open_chat", false)) {
            enterLiveExtra.putBoolean("pre_entry_open_chat", bundle.getBoolean("pre_entry_open_chat", false));
        }
        if (bundle.getString("isInnerFromDrawer", "").equals("true")) {
            this.V3.r.postValue(Boolean.TRUE);
        }
        CommonEnterParamsData commonEnterParamsDataLIZ = C275890Akq.LIZ(getArguments());
        if (commonEnterParamsDataLIZ != null) {
            enterLiveExtra.putBundle("live.intent.extra.live_common_param", CommonEnterParamsData.LJ(commonEnterParamsDataLIZ.c));
        }
        getContext();
        aW(getArguments(), RoomParamsConsumeStage.ROOM_FRAGMENT_HANDLE_INTENT);
        String string6 = bundle.getString("enter_from_ad_type");
        if (!TextUtils.isEmpty(string6)) {
            enterLiveExtra.putString("enter_from_ad_type", string6);
        }
        C271630Ady c271630Ady = new C271630Ady();
        this.F4 = c271630Ady;
        if (TextUtils.isEmpty(string)) {
            string = "";
        }
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        c271630Ady.LIZLLL = string;
        C271630Ady c271630Ady2 = this.F4;
        if (TextUtils.isEmpty(string2)) {
            string2 = "";
        }
        c271630Ady2.getClass();
        Intrinsics.checkNotNullParameter(string2, "<set-?>");
        c271630Ady2.LJIIZILJ = string2;
        C271630Ady c271630Ady3 = this.F4;
        if (TextUtils.isEmpty(string3)) {
            string3 = "";
        }
        c271630Ady3.getClass();
        Intrinsics.checkNotNullParameter(string3, "<set-?>");
        c271630Ady3.LJ = string3;
        C271630Ady c271630Ady4 = this.F4;
        String str2 = TextUtils.isEmpty(this.P0) ? "" : this.P0;
        c271630Ady4.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c271630Ady4.LIZIZ = str2;
        C271630Ady c271630Ady5 = this.F4;
        String str3 = TextUtils.isEmpty(this.L0) ? "" : this.L0;
        c271630Ady5.getClass();
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c271630Ady5.LIZJ = str3;
        if (enterLiveExtra.containsKey("push_type")) {
            String string7 = enterLiveExtra.getString("push_type", "");
            C271630Ady c271630Ady6 = this.F4;
            c271630Ady6.getClass();
            Intrinsics.checkNotNullParameter(string7, "<set-?>");
            c271630Ady6.LJFF = string7;
        }
        if (enterLiveExtra.containsKey("live_video_types")) {
            this.F4.LJIIL = enterLiveExtra.getInt("live_video_types", 0);
        }
        String string8 = bundle.getString("live.intent.extra.VS_AWEME_VIDEO_ID");
        if (!TextUtils.isEmpty(string8)) {
            this.F4.LJII = string8;
        }
        if (bundle.containsKey("live.intent.extra.VS_IS_WATCHED_AWEME_VIDEO")) {
            this.F4.LJIIIIZZ = Integer.valueOf(bundle.getInt("live.intent.extra.VS_IS_WATCHED_AWEME_VIDEO"));
        }
        C274130Ai0 c274130Ai0 = this.f;
        if (c274130Ai0 != null) {
            c274130Ai0.w1(enterLiveExtra, String.valueOf(hashCode()));
        }
        this.e = "homepage_follow".equals(this.P0) || "drawer_follow".equals(this.P0);
        C277130Amq c277130AmqLIZ = C278110AoQ.LIZ(bundle, enterLiveExtra, this.P0, this.L0);
        boolean z4 = c277130AmqLIZ.LIZ;
        int i = c277130AmqLIZ.LIZIZ;
        String str4 = c277130AmqLIZ.LIZJ;
        if (C1930707aY.LIZ.getValue().booleanValue()) {
            Context context = getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFromMerge=");
            sb.append(this.P0);
            sb.append(" enterMethod=");
            sb.append(this.L0);
            C288880BDv.LIZ(context, StringBuilderCache.release(sb));
        }
        if (!z4) {
            i = -1;
        }
        this.V4 = i;
        enterLiveExtra.putBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", z4);
        enterLiveExtra.putInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", this.V4);
        enterLiveExtra.putString("live.intent.extra.PRE_ROOM_INNER_URL", str4);
        boolean z5 = bundle.getBoolean("live.intent.extra.IS_FROM_XTAB", false);
        enterLiveExtra.putBoolean("live.intent.extra.IS_FROM_XTAB", z5);
        int i2 = bundle.getInt("live.intent.extra.POSITION", 0);
        if (i2 < 0) {
            i2 = 0;
        }
        this.g5 = i2;
        this.E4 = C273780AhR.LIZ(this.L0);
        long[] longArray = bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
        enterLiveExtra.putLongArray("live.intent.extra.ENTER_ROOM_IDS", longArray);
        long[] longArray2 = bundle.getLongArray("live.intent.extra.LINK_USER_IDS");
        long[] longArray3 = bundle.getLongArray("live.intent.extra.JOINT_ANCHOR_IDS");
        int[] intArray = bundle.getIntArray("live.intent.extra.story.type.array");
        boolean[] booleanArray = bundle.getBooleanArray("live.intent.extra.PSEUDO_LIVING_STATUS");
        boolean zLJI = C277830Any.LJI(this.P0, this.L0);
        boolean z6 = bundle.getBoolean("live.intent.extra.IS_MULTI", false);
        String string9 = bundle.getString("live.intent.extra.sub_tab_unique_label", "");
        this.G4 = string9;
        enterLiveExtra.putString("live.intent.extra.sub_tab_unique_label", string9);
        int i3 = bundle.getInt("live.intent.extra.EXTRA_ENTER_MULTI_TAB_TYPE", -1);
        if (this.f1349O || ((c776440URb = this.R) != null && c776440URb.f6(EXTERNAL_CONFIG_TYPE.Gesture, "upDownScroll"))) {
            r3 = 0;
            this.P2 = new C272190Aes(bundle);
            fW(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
        } else {
            if (i3 != -1 && (interfaceC273710AhK = this.T2) != null && interfaceC273710AhK.LIZ() != null) {
                this.P2 = this.T2.LIZ();
                z4 = true;
            } else {
                if (this.A4 && (abstractC272200Aet = C278480Ap1.LIZ) != null) {
                    this.P2 = abstractC272200Aet;
                } else if (z4) {
                    this.P2 = C278210Aoa.LIZIZ(new C278220Aob(bundle, enterLiveExtra, this.P0, this.L0, c277130AmqLIZ, false, new InterfaceC274890AjE() { // from class: X.0Af9
                        @Override // X.InterfaceC274890AjE
                        public final void LIZ(AbstractC272200Aet abstractC272200Aet2) {
                            C271440Adf c271440Adf = this;
                            Bundle bundle2 = bundle;
                            int i4 = C271440Adf.J5;
                            c271440Adf.getClass();
                            if (abstractC272200Aet2 instanceof DrawRoomListProvider) {
                                DrawRoomListProvider drawRoomListProvider = (DrawRoomListProvider) abstractC272200Aet2;
                                if (drawRoomListProvider.i.size() > 0) {
                                    drawRoomListProvider.LJJJLL(bundle2, drawRoomListProvider.i.get(0));
                                }
                                C279290AqK retryLoadMoreManager = c271440Adf.H0;
                                Intrinsics.checkNotNullParameter(retryLoadMoreManager, "retryLoadMoreManager");
                                drawRoomListProvider.f = retryLoadMoreManager;
                            }
                        }
                    }, this.V3, null, this.H0, zLJI));
                } else if (z6) {
                    this.P2 = this.u4.getLiveRoomListProvider();
                    z4 = false;
                } else if (longArray != null && longArray.length >= 1) {
                    if (C273780AhR.LIZ(this.L0)) {
                        boolean zLIZJ = C277990AoE.LIZJ(getArguments());
                        if (longArray.length <= 0 || (zLIZJ && !C273520Ah1.LIZ.getValue().booleanValue())) {
                            this.P2 = new C272190Aes(bundle);
                            fW(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                            z4 = false;
                            r3 = 0;
                        }
                    }
                    long j4 = bundle.getLong("live.intent.extra.ROOM_ID");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    String string10 = bundle.getString("link_user_id");
                    String string11 = bundle.getString("joint_anchor_id");
                    long j5 = string10 != null ? Long.parseLong(string10) : 0L;
                    long j6 = string11 != null ? Long.parseLong(string11) : 0L;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    z4 = false;
                    for (int i4 = 0; i4 < longArray.length; i4++) {
                        if (!arrayList.contains(Long.valueOf(longArray[i4]))) {
                            arrayList.add(Long.valueOf(longArray[i4]));
                            if (booleanArray != null && i4 < booleanArray.length) {
                                arrayList4.add(Boolean.valueOf(booleanArray[i4]));
                            }
                            if (longArray2 != null && i4 < longArray2.length) {
                                if (longArray[i4] == j4) {
                                    arrayList2.add(Long.valueOf(j5));
                                } else {
                                    arrayList2.add(Long.valueOf(longArray2[i4]));
                                }
                            }
                            if (longArray3 != null && i4 < longArray3.length) {
                                if (longArray[i4] == j4) {
                                    arrayList3.add(Long.valueOf(j6));
                                } else {
                                    arrayList3.add(Long.valueOf(longArray3[i4]));
                                }
                            }
                            if (intArray != null && i4 < intArray.length) {
                                arrayList5.add(Integer.valueOf(intArray[i4]));
                            }
                        }
                    }
                    if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ()) {
                        this.P2 = new C279570Aqm(getLifecycle(), arrayList, arrayList5, arrayList4, bundle, arrayList2, arrayList3);
                        if (C274750Aj0.LIZ.getValue().booleanValue()) {
                            this.k = ((C279570Aqm) this.P2).q;
                        }
                    } else {
                        this.P2 = new C278660ApJ(getLifecycle(), arrayList, arrayList5, arrayList4, bundle, this.E4, arrayList2, arrayList3);
                        if (C274750Aj0.LIZ.getValue().booleanValue()) {
                            this.k = ((C278660ApJ) this.P2).f1363t;
                        }
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList.size()) {
                            i5 = i2;
                            break;
                        } else if (((Long) arrayList.get(i5)).longValue() == j4) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    fW(longArray);
                    i2 = i5;
                } else {
                    z4 = false;
                    if (!z5) {
                        this.P2 = new C272190Aes(bundle);
                        r3 = 0;
                        fW(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                    } else {
                        List<Room> arrayList6 = new ArrayList<>();
                        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                        if (XTabRoomCacheService.LJIILLIIL(this.G4)) {
                            XTabRoomCacheService xTabRoomCacheService = XTabRoomCacheService.INSTANCE;
                            String str5 = this.G4;
                            xTabRoomCacheService.getClass();
                            InterfaceC279550Aqk interfaceC279550AqkLJIILL = XTabRoomCacheService.LJIILL(str5);
                            arrayList6 = interfaceC279550AqkLJIILL.getRoomList();
                            interfaceC279550AqkLJIILL.setDraw(1);
                            interfaceC279550AqkLJIILL.setDrawRoomId(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                            interfaceC279550AqkLJIILL.LJIIIZ(UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
                        } else if (iHostBusiness != null && iHostBusiness.getTabliveUnbindLiveInitOpt()) {
                            XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
                            arrayList6 = xTabRoomCacheService2.getRoomList();
                            xTabRoomCacheService2.setDraw(1);
                            xTabRoomCacheService2.setDrawRoomId(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                            xTabRoomCacheService2.LJIIIZ(UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
                        } else {
                            InterfaceC2267101Dhh xTabRoomCacheService3 = TTLiveService.getLiveService().getXTabRoomCacheService();
                            if (xTabRoomCacheService3 != null) {
                                arrayList6 = xTabRoomCacheService3.getRoomList();
                                xTabRoomCacheService3.setDraw(1);
                                xTabRoomCacheService3.setDrawRoomId(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                xTabRoomCacheService3.LJIIIZ(UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
                            }
                        }
                        this.P2 = new DouyinXTabListProvider(bundle, arrayList6, this, this.G4, i2);
                    }
                }
                r3 = 0;
            }
            z6 = true;
            r3 = 0;
        }
        InterfaceC272740Afl interfaceC272740Afl = this.P2;
        if ((interfaceC272740Afl instanceof ILiveRoomPersonalizedBackup) && ((ILiveRoomPersonalizedBackup) interfaceC272740Afl).getPersonalizedContext() != null) {
            ((ILiveRoomPersonalizedBackup) this.P2).getPersonalizedContext().configPreviewLandscapeEnter(z);
            ((ILiveRoomPersonalizedBackup) this.P2).getPersonalizedContext().configCurrentContentCategory(getActivity(), this.g5);
            long jHashCode = hashCode();
            IPersonalizedContext personalizedContext = ((ILiveRoomPersonalizedBackup) this.P2).getPersonalizedContext();
            if (personalizedContext != null) {
                C277830Any.LJ.put(Long.valueOf(jHashCode), personalizedContext);
            }
        }
        if (this.c) {
            AbstractC272200Aet abstractC272200Aet2 = this.P2;
            if ((abstractC272200Aet2 instanceof DrawRoomListProvider) || (abstractC272200Aet2 instanceof C278660ApJ)) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("status", 1);
                    jSONObject2.put("enter_from_merge", this.P0);
                    jSONObject2.put("enter_method", this.L0);
                    jSONObject2.put("feed_url", str4);
                    jSONObject2.put("provider", this.P2.getClass().getSimpleName());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.liv18", "hint2", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                LiveTracingMonitor.LIZLLL("ttlive_nested_fragment_inner_draw", LiveTracingMonitor.EventModule.INNER_DRAW, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject3, null, jSONObject2);
            }
        }
        C273650AhE.LIZ.LIZ.clear();
        this.j = new RelateLiveInsertPresenter(this, bundle, this.P2);
        this.q4 = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", r3);
        this.s4 = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", r3);
        C278020AoH.LJIILL().LJI = this.s4;
        C278020AoH.LJIILL().LJIIIIZZ = 0L;
        if (ServiceManager.getService(IRoomModuleService.class) != null) {
            ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newLiveEndTabGuideManager(getArguments(), this, this.P2);
        }
        C278020AoH.LJIILL().LJIIJ = bundle.getInt("live.intent.extra.DRAWER_JUMP_FROM", r3);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(LiveShareLog.class);
        if (filter != null) {
            filter.remove("from_user_id");
            str = null;
            String string12 = bundle.getString("share_user_id", null);
            if (!TextUtils.isEmpty(string12)) {
                filter.put("from_user_id", string12);
            }
        } else {
            str = null;
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter2 instanceof C274770Aj2) {
            ((C274770Aj2) filter2).LJIILL = i2;
        }
        RV(enterLiveExtra, string4);
        LiveInnerCommonController liveInnerCommonController = this.Q4;
        String str6 = this.P0;
        String str7 = this.L0;
        AbstractC272200Aet abstractC272200Aet3 = this.P2;
        liveInnerCommonController.LIZIZ = str6;
        liveInnerCommonController.LIZJ = str7;
        liveInnerCommonController.LIZ().LIZIZ(str6, str7, abstractC272200Aet3, bundle);
        try {
            String string13 = bundle.getString("ecom_live_params", str);
            if (string13 != null && string13.length() > 0) {
                enterLiveExtra.putString("ecom_live_params", string13);
            }
            String string14 = enterLiveExtra.getString("ecom_live_params");
            if (!StringUtils.isEmpty(string14)) {
                jSONObject = new JSONObject(string14);
            } else {
                jSONObject = new JSONObject();
            }
            String string15 = bundle.getString("shop_guide_id", "");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("shop_guide_id", string15);
            if (!jSONObject.has("pass_through_log_data")) {
                jSONObject.put("pass_through_log_data", jSONObject4);
            } else if (jSONObject.optJSONObject("pass_through_log_data") != null && (jSONObject.optJSONObject("pass_through_log_data") instanceof JSONObject) && string15 != null && !string15.isEmpty()) {
                jSONObject.optJSONObject("pass_through_log_data").put("shop_guide_id", string15);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 0) {
                enterLiveExtra.putString("ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.liv18", "hint2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        String string16 = bundle.getString("extra_room_business_extra", "");
        if (this.P2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("providerType=");
            sb2.append(this.P2.LJJIJL());
            sb2.append(",enterFromMerge:");
            sb2.append(this.P0);
            sb2.append(",enterMethod=");
            sb2.append(this.L0);
            strRelease = StringBuilderCache.release(sb2);
        }
        LiveFeedMainMonitor.printFeedLog("inder_draw", "handleIntent", "", "", GV(), strRelease);
        tW(i2, z6, string4, string5, j3, z2, enterLiveExtra, z4, string16);
    }

    public final void RV(Bundle bundle, String str) throws JSONException {
        ILiveLogFilter filter;
        long j;
        Bundle bundle2;
        PV(getArguments());
        if (bundle != null) {
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if (filter2 != null) {
                filter2.remove("is_similar");
                filter2.remove("source");
                filter2.remove("enter_from");
                filter2.remove("enter_from_merge");
                filter2.remove("enter_from_ad_type");
                filter2.remove("video_id");
                filter2.remove("first_video_id");
                filter2.remove("superior_page_from");
                filter2.remove("push_type");
                filter2.remove("push_event");
                filter2.remove("item_type");
                filter2.remove("template_id");
                filter2.remove("active_tag");
                filter2.remove("instation_push_type");
                filter2.remove("from_room_id");
                filter2.remove("enter_method");
                filter2.remove("top_message_type");
                filter2.remove("card_id");
                filter2.remove("card_position");
                filter2.remove("is_other_channel");
                filter2.remove("search_id");
                filter2.remove("search_type");
                filter2.remove("tag_image_type");
                filter2.remove("is_game_data");
                filter2.remove("is_tag");
                filter2.remove("enter_from_game");
                filter2.remove("enter_type");
                filter2.remove("anchor_type");
                filter2.remove("live_reason");
                filter2.remove("video_point_type");
                filter2.remove("enter_room_operation_label");
                filter2.remove("is_repeat");
                filter2.remove("is_first_label");
                filter2.remove("is_second_label");
                filter2.remove("label_city");
                filter2.remove("is_self_shared");
                filter2.remove("magic3_comptype");
                filter2.remove("magic3_activityId");
                filter2.remove("magic3_source");
                filter2.remove("entrance_form");
                filter2.remove("vs_from_episode_id");
                filter2.remove("from_push_room_id");
                filter2.remove("reflow_version_id");
                filter2.remove("live_video_types");
                filter2.remove("program_id");
                filter2.remove("live.intent.extra.vs.VS_RECOMMEND_TYPE");
                filter2.remove("live.intent.extra.vs.BOOST_TASK_ID");
                filter2.remove("live.intent.extra.vs.EXTRA_INSERT_TASK_ID");
                filter2.remove("is_cache_bubble");
                filter2.remove("locallife_live_params");
                filter2.remove("is_cache_minimize");
                filter2.remove("reflow_version_id");
                filter2.remove("vs_app_theme");
                filter2.remove("is_follow_group");
                filter2.remove("is_from_ad");
                filter2.remove("module_name");
                filter2.remove("page_type");
                filter2.remove("search_type");
                filter2.remove("from_bottom_bar");
                filter2.remove("pos");
                filter2.remove("recent_room_ecom");
                filter2.remove("operation_banner_order");
                filter2.remove("operation_type");
                filter2.remove("with_out_room_id");
                filter2.remove("multi_live_style");
                filter2.remove("multi_live_id");
                filter2.remove("multi_live_click_num");
                filter2.remove("is_live_streaming");
                filter2.remove("streaming_layout");
                filter2.remove("to_anchor_id");
                filter2.remove("to_room_id");
                filter2.remove("to_room_name");
                filter2.remove("is_background");
                filter2.remove("aggr_room_type");
                filter2.remove("click_room_id");
                filter2.remove("is_follow_bubble");
                filter2.remove("entrance_room_id");
                filter2.remove("previous_page");
                filter2.remove("drawtab_page");
                filter2.remove("is_drawtab");
                if (getArguments().containsKey("live.intent.extra.ROOM_ID")) {
                    filter2.put("entrance_room_id", String.valueOf(getArguments().getLong("live.intent.extra.ROOM_ID")));
                }
                if (getArguments().containsKey("preview_stream_status")) {
                    filter2.put("preview_stream_status", getArguments().getString("preview_stream_status"));
                }
                boolean z = filter2 instanceof C274770Aj2;
                if (z) {
                    C274770Aj2 c274770Aj2 = (C274770Aj2) filter2;
                    c274770Aj2.LJIILLIIL.clear();
                    c274770Aj2.clearFirstRoomMap(false);
                    c274770Aj2.LJIJI.clear();
                } else {
                    z = false;
                }
                getContext();
                aW(getArguments(), RoomParamsConsumeStage.PRE_INIT_LOGGER);
                if (bundle.containsKey("locallife_live_params")) {
                    filter2.put("locallife_live_params", bundle.getString("locallife_live_params"));
                }
                if (bundle.containsKey("locallife_live_env_params")) {
                    filter2.put("locallife_live_env_params", bundle.getString("locallife_live_env_params"));
                }
                if (bundle.containsKey("previous_page")) {
                    filter2.put("previous_page", bundle.getString("previous_page"));
                }
                if (bundle.containsKey("with_out_room_id")) {
                    filter2.put("with_out_room_id", bundle.getBoolean("with_out_room_id") ? ProfileManager.VERSION : "0");
                }
                if (bundle.containsKey("module_name")) {
                    filter2.put("module_name", bundle.getString("module_name"));
                }
                if (bundle.containsKey("page_type")) {
                    filter2.put("page_type", bundle.getString("page_type"));
                }
                if (bundle.containsKey("reflow_version_id")) {
                    filter2.put("reflow_version_id", bundle.getString("reflow_version_id"));
                }
                if (bundle.containsKey("from_push_room_id")) {
                    filter2.put("from_push_room_id", bundle.getString("from_push_room_id"));
                }
                if (bundle.containsKey("paid_live_entrance_form")) {
                    filter2.put("entrance_form", bundle.getString("paid_live_entrance_form"));
                }
                if (bundle.containsKey("video_point_type")) {
                    filter2.put("video_point_type", bundle.getString("video_point_type"));
                }
                if (bundle.containsKey("operation_banner_order")) {
                    filter2.put("operation_banner_order", bundle.getString("operation_banner_order"));
                }
                if (bundle.containsKey("operation_type")) {
                    filter2.put("operation_type", bundle.getString("operation_type"));
                }
                if (bundle.containsKey("program_id")) {
                    filter2.put("program_id", bundle.getString("program_id"));
                }
                Bundle arguments = getArguments();
                if (arguments != null) {
                    if (arguments.containsKey("aggr_room_type")) {
                        filter2.put("aggr_room_type", arguments.getString("aggr_room_type"));
                    }
                    if (arguments.containsKey("multi_live_style")) {
                        int i = arguments.getInt("multi_live_style", 0);
                        filter2.put("multi_live_style", String.valueOf(i));
                        if (i == 1) {
                            filter2.put("multi_live_id", String.valueOf(arguments.getLong("multi_live_id", 0L)));
                            filter2.put("multi_live_click_num", String.valueOf(arguments.getInt("multi_live_click_num", 0)));
                        }
                    }
                    if (arguments.containsKey("live.intent.extra.vs.VS_RECOMMEND_TYPE")) {
                        filter2.put("vs_rec_type", getArguments().getString("live.intent.extra.vs.VS_RECOMMEND_TYPE"));
                    }
                    if (arguments.containsKey("live.intent.extra.vs.EXTRA_INSERT_TASK_ID")) {
                        filter2.put("vs_force_task_id", getArguments().getString("live.intent.extra.vs.EXTRA_INSERT_TASK_ID"));
                    }
                    if (arguments.containsKey("follow_group_id")) {
                        filter2.put("is_follow_group", ProfileManager.VERSION);
                    }
                    if (arguments.containsKey("live.intent.extra.vs.BOOST_TASK_ID")) {
                        filter2.put("vs_boost_task_id", getArguments().getString("live.intent.extra.vs.BOOST_TASK_ID", ""));
                    }
                    if (arguments.containsKey("is_from_ad")) {
                        filter2.put("is_from_ad", String.valueOf(arguments.getInt("is_from_ad", 0)));
                    }
                    if (arguments.containsKey("search_type")) {
                        filter2.put("search_type", arguments.getString("search_type", ""));
                    }
                    if (arguments.containsKey("is_live_streaming")) {
                        filter2.put("is_live_streaming", arguments.getString("is_live_streaming", ""));
                    }
                    if (arguments.containsKey("streaming_layout")) {
                        filter2.put("streaming_layout", arguments.getString("streaming_layout", ""));
                    }
                    if (arguments.containsKey("to_anchor_id")) {
                        filter2.put("to_anchor_id", arguments.getString("to_anchor_id", ""));
                    }
                    if (arguments.containsKey("to_room_id")) {
                        filter2.put("to_room_id", arguments.getString("to_room_id", ""));
                    }
                    if (arguments.containsKey("to_room_name")) {
                        filter2.put("to_room_name", arguments.getString("to_room_name", ""));
                    }
                    if (arguments.containsKey("live.intent.extra.drawtab_page") && this.p4.Yk1()) {
                        filter2.put("drawtab_page", arguments.getString("live.intent.extra.drawtab_page"));
                    }
                    if (arguments.getBoolean("live.intent.extra.is_multi_tab_container", false)) {
                        filter2.put("is_drawtab", ProfileManager.VERSION);
                    } else {
                        filter2.put("is_drawtab", "0");
                    }
                }
                if (z && getArguments() != null) {
                    C274770Aj2 c274770Aj22 = (C274770Aj2) filter2;
                    c274770Aj22.setChatAutoJoin(getArguments().getString("auto_join", null));
                    if ("friend_delegate".equals(getArguments().getString("user_distributxion_source", ""))) {
                        c274770Aj22.LJIIIZ("chat_guest");
                    } else {
                        c274770Aj22.LJIIIZ("");
                    }
                    c274770Aj22.setAutoLinkMic(getArguments().getString("auto_link_mic", null));
                    c274770Aj22.setAutoLinkMicFromSecUid(getArguments().getString("from_sec_uid", null));
                    c274770Aj22.setAutoLinkMicReplyAction(getArguments().getString("action", null));
                    c274770Aj22.LJIIIIZZ(getArguments().getString("from_user_id", null));
                    c274770Aj22.LJII(getArguments().getString("from_user_type", null));
                    c274770Aj22.setApplyType(getArguments().getInt("apply_type", -1));
                    c274770Aj22.setApplySource(getArguments().getString("apply_source", null));
                    c274770Aj22.setLinkMicFloatHint(getArguments().getString("link_mic_float_hint", null));
                    c274770Aj22.LJIIL(getArguments().getString("live.intent.extra.RELEVANT_LIVE_REQ_PARAMS", null));
                    c274770Aj22.setRelevantLiveEnterRoomExtraParams(getArguments().getString("live.intent.extra.RELEVANT_LIVE_EXTRA_PARAMS", null));
                }
                if (bundle.containsKey("enter_method")) {
                    String string = bundle.getString("enter_method", "");
                    filter2.put("enter_method", string);
                    if (z) {
                        if (!TextUtils.equals(C272970Ag8.LIZ(getArguments()), "jump_source_room_back")) {
                            ((C274770Aj2) filter2).LJIIJ(string);
                        } else {
                            ((C274770Aj2) filter2).LJIIJ("");
                        }
                        if ("connection_match_result".equals(string)) {
                            if (bundle.containsKey("room_tag")) {
                                ((C274770Aj2) filter2).LJIILIIL(bundle.getString("room_tag", ""));
                            } else {
                                ((C274770Aj2) filter2).LJIILIIL("");
                            }
                        }
                    }
                } else if (z) {
                    ((C274770Aj2) filter2).LJIIJ("");
                }
                if (bundle.containsKey("match_type")) {
                    String string2 = bundle.getString("match_type", "");
                    if (z) {
                        ((C274770Aj2) filter2).LJIIJJI(string2);
                    }
                } else if (z) {
                    ((C274770Aj2) filter2).LJIIJJI("");
                }
                if (bundle.containsKey("enter_from_merge")) {
                    filter2.put("enter_from_merge", bundle.getString("enter_from_merge", ""));
                }
                if (bundle.containsKey("enter_from_ad_type")) {
                    filter2.put("enter_from_ad_type", bundle.getString("enter_from_ad_type", ""));
                }
                if (bundle.containsKey("source")) {
                    String string3 = bundle.getString("source", "");
                    bundle.remove("source");
                    filter2.put("source", String.valueOf(string3));
                }
                if (bundle.containsKey("extra_live_notice_video_room_info")) {
                    String string4 = bundle.getString("extra_live_notice_video_room_info", "");
                    bundle.remove("extra_live_notice_video_room_info");
                    filter2.put("extra_live_notice_video_room_info", string4);
                }
                filter2.put("enter_from", str);
                if (bundle.containsKey("enter_from")) {
                    filter2.put("enter_from", bundle.getString("enter_from", ""));
                }
                if (bundle.containsKey("from_room_id")) {
                    long j2 = bundle.getLong("from_room_id", 0L);
                    bundle.remove("from_room_id");
                    filter2.put("from_room_id", String.valueOf(j2));
                }
                if (bundle.containsKey("live.intent.extra.VS_FROM_EPISODE_ID")) {
                    String string5 = bundle.getString("live.intent.extra.VS_FROM_EPISODE_ID", "");
                    bundle.remove("live.intent.extra.VS_FROM_EPISODE_ID");
                    filter2.put("vs_from_episode_id", string5);
                }
                if (bundle.containsKey("video_id")) {
                    long j3 = bundle.getLong("video_id", 0L);
                    String strValueOf = String.valueOf(j3);
                    if (j3 == 0) {
                        strValueOf = bundle.getString("video_id");
                    }
                    bundle.remove("video_id");
                    filter2.put("video_id", strValueOf);
                    filter2.put("first_video_id", strValueOf);
                    Bundle bundle3 = bundle.getBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG");
                    if (bundle3 == null) {
                        bundle3 = new Bundle();
                        bundle.putBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG", bundle3);
                    }
                    if (!TextUtils.isEmpty(strValueOf) && !bundle3.containsKey("video_id")) {
                        bundle3.putString("video_id", strValueOf);
                    }
                }
                if (bundle.containsKey("enter_room_operation_label")) {
                    String string6 = bundle.getString("enter_room_operation_label", "");
                    bundle.remove("enter_room_operation_label");
                    filter2.put("sub_info", string6);
                }
                if (bundle.containsKey("superior_page_from")) {
                    String string7 = bundle.getString("superior_page_from", "");
                    bundle.remove("superior_page_from");
                    filter2.put("superior_page_from", string7);
                }
                if (bundle.containsKey("push_type")) {
                    String string8 = bundle.getString("push_type", "");
                    bundle.remove("push_type");
                    filter2.put("push_type", string8);
                }
                if (bundle.containsKey("event_type")) {
                    String string9 = bundle.getString("event_type", "");
                    bundle.remove("event_type");
                    filter2.put("push_event", string9);
                }
                if (bundle.containsKey("item_type")) {
                    String string10 = bundle.getString("item_type", "");
                    bundle.remove("item_type");
                    filter2.put("item_type", string10);
                }
                if (bundle.containsKey("template_id")) {
                    String string11 = bundle.getString("template_id", "");
                    bundle.remove("template_id");
                    filter2.put("template_id", string11);
                }
                if (bundle.containsKey("active_tag")) {
                    String string12 = bundle.getString("active_tag", "");
                    bundle.remove("active_tag");
                    filter2.put("active_tag", string12);
                }
                if (bundle.containsKey("instation_push_type")) {
                    int i2 = bundle.getInt("instation_push_type", 0);
                    bundle.remove("instation_push_type");
                    filter2.put("instation_push_type", String.valueOf(i2));
                }
                if (bundle.containsKey("top_message_type")) {
                    String string13 = bundle.getString("top_message_type", "");
                    bundle.remove("top_message_type");
                    filter2.put("top_message_type", string13);
                }
                if (bundle.containsKey("previous_enter_from_merge") && !filter2.getMap().containsKey("previous_enter_from_merge")) {
                    String string14 = bundle.getString("previous_enter_from_merge");
                    bundle.remove("previous_enter_from_merge");
                    filter2.put("previous_enter_from_merge", string14);
                }
                if (bundle.containsKey("previous_enter_method") && !filter2.getMap().containsKey("previous_enter_method")) {
                    String string15 = bundle.getString("previous_enter_method");
                    bundle.remove("previous_enter_method");
                    filter2.put("previous_enter_method", string15);
                }
                if (bundle.containsKey("gd_label")) {
                    filter2.put("gd_label", bundle.getString("gd_label", ""));
                }
                if (bundle.containsKey("card_id")) {
                    filter2.put("card_id", bundle.getString("card_id"));
                }
                if (bundle.containsKey("card_position")) {
                    filter2.put("card_position", bundle.getString("card_position"));
                }
                if (bundle.containsKey("live_reason")) {
                    filter2.put("live_reason", bundle.getString("live_reason", ""));
                }
                if (bundle.containsKey("live_recommend_info")) {
                    filter2.put("live_recommend_info", bundle.getString("live_recommend_info", ""));
                }
                if (bundle.containsKey("challenge_page")) {
                    filter2.put("challenge_page", bundle.getString("challenge_page"));
                }
                if (bundle.containsKey("tag_id")) {
                    filter2.put("tag_id", bundle.getString("tag_id"));
                }
                if (bundle.containsKey("hotspot_title")) {
                    filter2.put("hotspot_title", bundle.getString("hotspot_title"));
                }
                if (getArguments() != null && getArguments().containsKey("search_id")) {
                    filter2.put("search_id", getArguments().getString("search_id"));
                }
                if (getArguments() != null && getArguments().containsKey("search_type")) {
                    filter2.put("search_type", getArguments().getString("search_type"));
                }
                if (bundle.containsKey("push_title")) {
                    filter2.put("push_title", bundle.getString("push_title", ""));
                }
                if (bundle.containsKey("push_content")) {
                    filter2.put("push_content", bundle.getString("push_content", ""));
                }
                if (bundle.containsKey("create_time_to_now")) {
                    filter2.put("create_time_to_now", bundle.getString("create_time_to_now", ""));
                }
                if (getArguments() != null && getArguments().getBoolean("enter_from_effect_ad", false)) {
                    filter2.put("is_other_channel", "effective_ad");
                }
                if (getArguments() != null && getArguments().getBoolean("enter_from_dou_plus", false)) {
                    filter2.put("is_other_channel", "dou_plus");
                }
                if (getArguments() != null && !TextUtils.isEmpty(getArguments().getString("search_params"))) {
                    filter2.put("search_params", getArguments().getString("search_params"));
                }
                if (getArguments() != null && getArguments().containsKey("enter_type")) {
                    filter2.put("enter_type", getArguments().getString("enter_type"));
                } else if (bundle.containsKey("enter_type")) {
                    filter2.put("enter_type", bundle.getString("enter_type"));
                }
                if (getArguments() != null && getArguments().containsKey("anchor_type")) {
                    filter2.put("anchor_type", getArguments().getString("anchor_type"));
                } else if (bundle.containsKey("anchor_type")) {
                    filter2.put("anchor_type", bundle.getString("anchor_type"));
                }
                if (getArguments() != null && getArguments().containsKey("enter_friend_source")) {
                    filter2.put("is_repeat", String.valueOf(getArguments().getInt("enter_friend_source")));
                }
                if (getArguments() != null && getArguments().containsKey("from_user_type")) {
                    filter2.put("from_user_type", getArguments().getString("from_user_type"));
                }
                if (getArguments() != null && getArguments().containsKey("is_cache_minimize")) {
                    filter2.put("is_cache_minimize", getArguments().getString("is_cache_minimize"));
                }
                if (getArguments() != null && getArguments().containsKey("from_user_id")) {
                    filter2.put("from_user_id", getArguments().getString("from_user_id"));
                }
                if (getArguments() != null && getArguments().containsKey("content_type")) {
                    filter2.put("content_type", getArguments().getString("content_type"));
                }
                if (getArguments() != null && getArguments().containsKey("token_form")) {
                    filter2.put("token_form", getArguments().getString("token_form"));
                }
                if (getArguments() != null && getArguments().containsKey("is_follow_bubble")) {
                    filter2.put("is_follow_bubble", getArguments().getString("is_follow_bubble", "0"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.FIRST_LABEL", ""))) {
                    filter2.put("is_first_label", bundle.getString("live.intent.extra.FIRST_LABEL"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.SECOND_LABEL", ""))) {
                    filter2.put("is_second_label", bundle.getString("live.intent.extra.SECOND_LABEL"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.LABEL_CITY", ""))) {
                    filter2.put("label_city", bundle.getString("live.intent.extra.LABEL_CITY"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.LABEL_RECOMMEND", ""))) {
                    filter2.put("is_self_shared", bundle.getString("live.intent.extra.LABEL_RECOMMEND", ""));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_MAGIC3_COMPTYPE", ""))) {
                    filter2.put("magic3_comptype", bundle.getString("live.intent.extra.EXTRA_MAGIC3_COMPTYPE"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_MAGIC3_ACTIVITYID", ""))) {
                    filter2.put("magic3_activityId", bundle.getString("live.intent.extra.EXTRA_MAGIC3_ACTIVITYID"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_MAGIC3_SOURCE", ""))) {
                    filter2.put("magic3_source", bundle.getString("live.intent.extra.EXTRA_MAGIC3_SOURCE"));
                }
                if (!StringUtils.isEmpty(bundle.getString("is_cache_bubble", ""))) {
                    filter2.put("is_cache_bubble", bundle.getString("is_cache_bubble"));
                }
                if (getArguments() != null && getArguments().containsKey("is_background")) {
                    filter2.put("is_background", ProfileManager.VERSION);
                }
                if (getArguments() != null) {
                    filter2.put("content_category", getArguments().getString("extra_content_category", "0"));
                }
                if (C273480Agx.LIZ.getValue().booleanValue() && z && !StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_PARAMS", ""))) {
                    try {
                        JSONObject jSONObject = new JSONObject(bundle.getString("live.intent.extra.EXTRA_PARAMS"));
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String strOptString = jSONObject.optString(next);
                            if (!StringUtils.isEmpty(next) && !StringUtils.isEmpty(strOptString)) {
                                ((C274770Aj2) filter2).putCommonParams(next, strOptString);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.liv18", "inlog1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (bundle.containsKey("live_video_types")) {
                    filter2.put("live_video_types", String.valueOf(bundle.getInt("live_video_types", 0)));
                }
                if (bundle.containsKey("live.intent.extra.EXTRA_FIRST_ROOM_LOG")) {
                    ((C274770Aj2) filter2).LJFF(bundle.getBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG"));
                }
                if (getArguments() != null && getArguments().containsKey("live.intent.extra.EXTRA_COMMON_LOG") && (bundle2 = getArguments().getBundle("live.intent.extra.EXTRA_COMMON_LOG")) != null) {
                    for (String str2 : bundle2.keySet()) {
                        ((C274770Aj2) filter2).putCommonParams(str2, String.valueOf(bundle2.get(str2)));
                    }
                }
                CommonEnterParamsData commonEnterParamsDataLIZ = C275890Akq.LIZ(getArguments());
                if (commonEnterParamsDataLIZ != null) {
                    C274770Aj2 c274770Aj23 = (C274770Aj2) filter2;
                    c274770Aj23.putMapIntoCommonParams(commonEnterParamsDataLIZ.LIZJ());
                    c274770Aj23.putMapIntoFirstRoomMap(commonEnterParamsDataLIZ.LIZ(), false);
                }
                getContext();
                aW(getArguments(), RoomParamsConsumeStage.POST_INIT_LOGGER);
                if (!LiveEnterPerformanceOpt.enableLoggerOpt()) {
                    filter2.put("vs_app_theme", C0DT5.LIZ());
                }
                AbstractC272200Aet abstractC272200Aet = this.P2;
                if ((abstractC272200Aet instanceof DouyinXTabListProvider) && abstractC272200Aet.LJIIJJI(this.g5) != null) {
                    String string16 = this.P2.LJIIJJI(this.g5).getString("is_similar");
                    if (!TextUtils.isEmpty(string16)) {
                        filter2.put("is_similar", string16);
                    }
                }
                C776440URb c776440URb = this.R;
                if (c776440URb != null && c776440URb.getCommonParams() != null && this.R.getCommonParams().size() > 0) {
                    ((C274770Aj2) filter2).LJIJI.putAll(this.R.getCommonParams());
                }
                if (LiveInnerIndependentManager.LIZJ(getActivity())) {
                    filter2.put("session_type", "aweme_live");
                } else {
                    filter2.put("session_type", "aweme");
                }
            }
            ILiveLogFilter filter3 = C2359291HGy.LIZLLL().getFilter(LiveEndPageLog.class);
            if (filter3 != null) {
                filter3.remove("order");
                filter3.remove("is_auto_play");
                filter3.remove("first_request_page");
                if (bundle.containsKey("live.intent.extra.LIVE_END_ORDER")) {
                    String string17 = bundle.getString("live.intent.extra.LIVE_END_ORDER", "");
                    bundle.remove("live.intent.extra.LIVE_END_ORDER");
                    filter3.put("order", string17);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_IS_AUTO_PLAY")) {
                    String string18 = bundle.getString("live.intent.extra.LIVE_END_IS_AUTO_PLAY", "");
                    bundle.remove("live.intent.extra.LIVE_END_IS_AUTO_PLAY");
                    filter3.put("is_auto_play", string18);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE")) {
                    String string19 = bundle.getString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "");
                    bundle.remove("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE");
                    filter3.put("first_request_page", string19);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_IS_INSERTED")) {
                    String string20 = bundle.getString("live.intent.extra.LIVE_END_IS_INSERTED", "");
                    bundle.remove("live.intent.extra.LIVE_END_IS_INSERTED");
                    filter3.put("is_inserted", string20);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_ANCHOR_ID")) {
                    String string21 = bundle.getString("live.intent.extra.LIVE_END_ANCHOR_ID", "");
                    bundle.remove("live.intent.extra.LIVE_END_ANCHOR_ID");
                    filter3.put("lifve_end_anchor_id", string21);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_ROOM_ID")) {
                    String string22 = bundle.getString("live.intent.extra.LIVE_END_ROOM_ID", "");
                    bundle.remove("live.intent.extra.LIVE_END_ROOM_ID");
                    filter3.put("live_end_room_id", string22);
                }
            }
            ILiveLogFilter filter4 = C2359291HGy.LIZLLL().getFilter(LiveDrawerLog.class);
            if (filter4 instanceof C274790Aj4) {
                if (getArguments() != null) {
                    j = getArguments().getLong("live.intent.extra.ROOM_ID");
                } else {
                    j = 0;
                }
                if (bundle.containsKey("live.intent.extra_drawer_log_extra")) {
                    filter4.getMap().putAll((Map) bundle.getSerializable("live.intent.extra_drawer_log_extra"));
                }
                C274790Aj4 c274790Aj4 = (C274790Aj4) filter4;
                LiveDrawerLog liveDrawerLog = c274790Aj4.LIZIZ;
                if (liveDrawerLog == null || liveDrawerLog.getRoomId() != j) {
                    c274790Aj4.LIZ.clear();
                }
            }
            ILiveLogFilter filter5 = C2359291HGy.LIZLLL().getFilter(LiveSearchLog.class);
            if (filter5 != null) {
                LiveSearchLog liveSearchLog = new LiveSearchLog();
                long[] longArray = bundle.getLongArray("live_drawer_search_room_id");
                if (longArray != null && longArray.length > 0) {
                    String[] stringArray = bundle.getStringArray("live_drawer_search_id");
                    if (bundle.containsKey("live_drawer_search_id")) {
                        bundle.remove("live_drawer_search_id");
                    }
                    String[] stringArray2 = bundle.getStringArray("live_drawer_search_result_id");
                    if (bundle.containsKey("live_drawer_search_result_id")) {
                        bundle.remove("live_drawer_search_result_id");
                    }
                    int i3 = 0;
                    while (i3 < longArray.length) {
                        String str3 = (stringArray == null || i3 >= stringArray.length) ? "" : stringArray[i3];
                        String str4 = (stringArray2 == null || i3 >= stringArray2.length) ? "" : stringArray2[i3];
                        liveSearchLog.getSearchIds().put(Long.valueOf(longArray[i3]), str3);
                        liveSearchLog.getSearchResultIds().put(Long.valueOf(longArray[i3]), str4);
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("search_id", str3);
                            jSONObject2.put("search_result_id", str4);
                            liveSearchLog.getSearchParamsMap().put(Long.valueOf(longArray[i3]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.liv18", "inlog1", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        i3++;
                    }
                } else {
                    filter5.getMap().clear();
                }
                Bundle arguments2 = getArguments();
                liveSearchLog.setSearchParams(arguments2 != null ? arguments2.getString("search_params") : null);
                Serializable serializable = getArguments() == null ? null : getArguments().getSerializable("live_effect_ad_log_extra_map");
                if (serializable instanceof HashMap) {
                    Object obj = ((HashMap) serializable).get("log_extra");
                    if (obj instanceof String) {
                        liveSearchLog.setLogExtra((String) obj);
                    }
                }
                filter5.setData(liveSearchLog);
                if (this.F4 != null) {
                    View view = getView();
                    String strLIZ = this.F4.LIZ();
                    String strLIZIZ = this.F4.LIZIZ();
                    String searchParams = liveSearchLog.getSearchParams();
                    IBcmSearchTrack iBcmSearchTrack = (IBcmSearchTrack) ServiceManager.getService(IBcmSearchTrack.class);
                    if (iBcmSearchTrack != null) {
                        iBcmSearchTrack.appendSearchParams(view, strLIZ, strLIZIZ, searchParams);
                    }
                }
            }
            if (!C273480Agx.LIZ.getValue().booleanValue() && (filter = C2359291HGy.LIZLLL().getFilter(C278280Aoh.class)) != null) {
                if (bundle.containsKey("live.intent.extra.EXTRA_PARAMS")) {
                    String string23 = bundle.getString("live.intent.extra.EXTRA_PARAMS");
                    try {
                        if (!C273500Agz.LIZ.getValue().booleanValue() || (string23 != null && !string23.isEmpty())) {
                            JSONObject jSONObject3 = new JSONObject(string23);
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String strOptString2 = jSONObject3.optString(next2);
                                if (!StringUtils.isEmpty(next2) && !StringUtils.isEmpty(strOptString2)) {
                                    if ("action_type".equals(next2)) {
                                        filter.remove("action_type");
                                        filter.put("action_type", strOptString2);
                                    }
                                    if ("game_tab".equals(next2)) {
                                        filter.remove("game_tab");
                                        filter.put("game_tab", strOptString2);
                                    }
                                    if ("first_game_live_tab".equals(next2)) {
                                        filter.remove("first_game_live_tab");
                                        filter.put("first_game_live_tab", strOptString2);
                                    }
                                    if ("second_game_live_tab".equals(next2)) {
                                        filter.remove("second_game_live_tab");
                                        filter.put("second_game_live_tab", strOptString2);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.liv18", "inlog1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                } else {
                    filter.getMap().clear();
                }
            }
        }
        if (getArguments() != null && getArguments().containsKey("sort_type")) {
            LiveLogDataHelper.inst().setKeyValueForRoom(getArguments().getLong("live.intent.extra.ROOM_ID"), "sort_type", getArguments().getString("sort_type"));
            getArguments().remove("sort_type");
        }
        if (bundle != null) {
            Object obj2 = new Object() { // from class: X.0AhS
            };
            if (bundle.containsKey("is_digg_task")) {
                bundle.getString("is_digg_task");
                if (bundle.containsKey("campaign_task_token")) {
                    bundle.getString("campaign_task_token");
                }
                if (bundle.containsKey("task_id")) {
                    bundle.getString("task_id");
                }
                if (bundle.containsKey("toast_text")) {
                    bundle.getString("toast_text");
                }
                if (bundle.containsKey("activity_id")) {
                    bundle.getString("activity_id");
                }
            }
            ILiveLogFilter filter6 = C2359291HGy.LIZLLL().getFilter(C273790AhS.class);
            if (filter6 != null) {
                filter6.setData(obj2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:345:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0292  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TV(java.lang.String r54, long r55, java.lang.String r57, android.os.Bundle r58, android.os.Bundle r59) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.TV(java.lang.String, long, java.lang.String, android.os.Bundle, android.os.Bundle):void");
    }

    @Override // X.InterfaceC282640Avj
    public final boolean LJJJJL() {
        return onBackPressed();
    }

    @Override // X.InterfaceC1117404In
    public final boolean PS() {
        return SV();
    }

    @Override // X.InterfaceC282640Avj
    public final void h7() {
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet != null) {
            abstractC272200Aet.LJJ();
        }
    }

    public final void rW() {
        QmiHandler.removeCallbacks2(this.x5, this.w5);
    }

    @Override // X.InterfaceC282640Avj
    public final String JU() {
        if (this.f != null) {
            return "";
        }
        return String.valueOf(hashCode());
    }

    @Override // X.InterfaceC282640Avj
    public final void forceSmoothExit() {
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            currentFragment.getRealAction().forceSmoothExit();
        }
    }

    @Override // X.InterfaceC1117404In
    public final void mI() {
        TimonTransmit.android_view_View_post(this.y2, new ARunnableS344S0100000_6(this, 11));
    }

    public final String HV() {
        Bundle enterLiveExtra;
        Bundle arguments = getArguments();
        if (arguments == null || (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(arguments)) == null) {
            return "";
        }
        return enterLiveExtra.getString("enter_from_merge", "");
    }

    @Override // X.InterfaceC1128304Ms
    public final void Hc() {
        int currentItem = this.v2.getCurrentItem();
        if (currentItem < 0) {
            return;
        }
        InterfaceC272740Afl interfaceC272740Afl = this.P2;
        if (interfaceC272740Afl instanceof InterfaceC1128504Mu) {
            ((InterfaceC1128504Mu) interfaceC272740Afl).LJIIJ(currentItem, 1);
        }
    }

    public final String IV() {
        Bundle enterLiveExtra;
        Bundle arguments = getArguments();
        if (arguments == null || (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(arguments)) == null) {
            return "";
        }
        return enterLiveExtra.getString("enter_method", "");
    }

    public final void NV() {
        C1439705dY c1439705dY = this.G2;
        if (c1439705dY != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(500L);
            c1439705dY.startAnimation(alphaAnimation);
            TimonTransmit.android_view_View_postDelayed(this.y2, new ARunnableS344S0100000_6(this, 7), 500L);
        }
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC275220Ajl getCurrentFragment() {
        LiveVerticalViewPager liveVerticalViewPager;
        C274650Aiq c274650Aiq = this.V2;
        if (c274650Aiq != null && c274650Aiq.getCount() != 0 && (liveVerticalViewPager = this.v2) != null) {
            return this.V2.LJJII(liveVerticalViewPager.getCurrentItem());
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C21694319oY.LJI().LIZ(getActivity());
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            iLiveCellularService.enterLiveDraw();
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void onUserLeaveHint() {
        if (getCurrentFragment() != null) {
            getCurrentFragment().getRealAction().onUserLeaveHint();
        }
    }

    public static void nW() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_draw_load_to_bottom", new C274780Aj3(), new RemoveStagingFlagLog(), Room.class);
    }

    public static void pW() {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            filter.remove("is_other_channel");
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(LiveAdLog.class);
        if (filter2 != null) {
            filter2.remove("is_other_channel");
            filter2.remove("IESLiveEffectAdTrackExtraServiceKey");
        }
        LiveAdLog.inst().clear();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
    public final List<FeedItem> B2() {
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet != null) {
            List<FeedItem> listB2 = abstractC272200Aet.B2();
            List<FeedItem> listLJJII = this.P2.LJJII();
            if (listLJJII != null && listLJJII.size() > 0 && listB2 != null) {
                ArrayList arrayList = new ArrayList(listB2);
                arrayList.addAll(listLJJII);
                return arrayList;
            }
            return this.P2.B2();
        }
        return null;
    }

    public final void CV() {
        C279790Ar8 c279790Ar8;
        int i;
        InterfaceC272740Afl interfaceC272740Afl = this.P2;
        if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC272870Afy) && (c279790Ar8 = this.v) != null) {
            InterfaceC272870Afy interfaceC272870Afy = (InterfaceC272870Afy) interfaceC272740Afl;
            if (c279790Ar8.cl1() > 0) {
                i = 1;
            } else {
                i = 0;
            }
            int iLJ = interfaceC272870Afy.LJ() + i;
            interfaceC272870Afy.LJIILLIIL();
            this.v2.setTouchInterceptListener(null);
            this.v2.setIsLandSlideEnable(false);
            this.g5 = iLJ;
            this.b4.i = iLJ;
            CompositeDisposable compositeDisposable = this.w;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
                this.w = null;
            }
            this.v = null;
        }
    }

    public final void EV0() {
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer == null) {
            return;
        }
        if (J5 <= 0) {
            iLiveUxTracer.setArgument("first_after_app_launch", Boolean.TRUE);
        }
        J5++;
        iLiveUxTracer.setArgument("slide_container_create", Boolean.TRUE);
    }

    public final int Hr() {
        boolean z;
        int iLIZ;
        int i = LivePreLoadMoreStrategy.LIZ;
        if (i > 0 && (i & 1) > 0 && (i & 4) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = LivePreLoadMoreStrategy.LIZJ;
            if (i2 <= 0) {
                return 2;
            }
            return i2;
        }
        C939360aRX value = CoreSettingKeys.LIVE_FEED_PRELOAD.getValue();
        if (value == null || (iLIZ = value.LIZ()) <= 0) {
            return 2;
        }
        return iLIZ;
    }

    public final InterfaceC275220Ajl JV() {
        LiveVerticalViewPager liveVerticalViewPager;
        int currentItem;
        C274650Aiq c274650Aiq = this.V2;
        if (c274650Aiq != null && c274650Aiq.getCount() != 0 && (liveVerticalViewPager = this.v2) != null && (currentItem = liveVerticalViewPager.getCurrentItem() + 1) >= 0 && currentItem < this.V2.getCount()) {
            return this.V2.LJJII(currentItem);
        }
        return null;
    }

    public final InterfaceC275220Ajl KV() {
        LiveVerticalViewPager liveVerticalViewPager;
        int currentItem;
        C274650Aiq c274650Aiq = this.V2;
        if (c274650Aiq != null && c274650Aiq.getCount() != 0 && (liveVerticalViewPager = this.v2) != null && liveVerticalViewPager.getCurrentItem() - 1 >= 0 && currentItem < this.V2.getCount()) {
            return this.V2.LJJII(currentItem);
        }
        return null;
    }

    public final void OV() {
        C1638706Na c1638706Na = this.C2;
        if (c1638706Na != null) {
            c1638706Na.LJ();
            TimonTransmit.android_view_View_postDelayed(this.y2, new Runnable() { // from class: X.0Af4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C271440Adf c271440Adf;
                    C1638706Na c1638706Na2;
                    if (this.a.isViewValid() && (c1638706Na2 = (c271440Adf = this.a).C2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c271440Adf.y2, c1638706Na2);
                        this.a.C2.LIZIZ();
                        this.a.C2 = null;
                    }
                }
            }, 320L);
        }
        C1774606qT.LIZIZ().LIZLLL();
        C271970AeW.LIZIZ = 0;
        C274600Ail.LJIIIZ();
        C276610Am0.LIZJ = false;
        C276610Am0.LIZLLL = null;
        FV(false);
    }

    @Override // X.InterfaceC282640Avj
    public final void Pn() throws JSONException {
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null && currentFragment.getFragment() != null) {
            currentFragment.getRealAction().initLogger(currentFragment.getFragment().getArguments());
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            RV(RoomBundleUtilsKt.getEnterLiveExtra(arguments), arguments.getString("live.intent.extra.ENTER_LIVE_SOURCE"));
        }
    }

    public final boolean SV() {
        C0B2A c0b2a;
        if (C278500Ap3.LIZ.getValue().LIZJ != 2 && C273510Ah0.LIZ.getValue().booleanValue() && (c0b2a = this.H2) != null && c0b2a.LIZ("draw")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
    public final String getEnterSource() {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String value = Mob.CC.getValue("enter_from_merge", filter);
        String value2 = Mob.CC.getValue("enter_method", filter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(value);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(value2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        Room currentRoom;
        HashMap map = new HashMap();
        map.put("business_id", this.N4);
        map.put("uni_key", Integer.valueOf(hashCode()));
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            map.put("room_id", Long.valueOf(currentRoom.getId()));
        }
        return map;
    }

    public final void jW() {
        C273910Ahe value = C273560Ah5.LIZ.getValue();
        if (value != null && value.LIZLLL()) {
            if (value.LJFF() == 0 || this.z5) {
                rW();
                this.x5.postDelayed(this.w5, value.LIZJ());
            }
        }
    }

    public final void mW() {
        String str = "end";
        if (C272560AfT.LIZJ(this.P0, this.L0, this.r)) {
            AbstractC272200Aet abstractC272200Aet = this.P2;
            if (abstractC272200Aet == null || abstractC272200Aet.LJJIFFI() == null || this.P2.LJJIFFI().hasMore) {
                str = "more";
            }
            lW(str);
            return;
        }
        lW("end");
    }

    @Override // X.C04ZY
    public final boolean onBackPressed() {
        if (ServiceManager.getService(IHostCommerceServiceLive.class) != null && ((IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class)).onBackPressed()) {
            return true;
        }
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null && currentFragment.getRealAction().onBackPressed()) {
            return true;
        }
        return SV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        C1638706Na c1638706Na = this.C2;
        if (c1638706Na != null) {
            c1638706Na.LIZIZ();
        }
        C21694319oY.LJI().LIZJ(getActivity());
        super.onStop();
        C274130Ai0 c274130Ai0 = this.f;
        C04O4.LIZLLL("onStop", false);
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            iLiveCellularService.exitLiveDraw();
        }
    }

    public final void zW() {
        LiveVerticalViewPager liveVerticalViewPager;
        if (this.G3 != null && (liveVerticalViewPager = this.v2) != null) {
            if (this.q4) {
                C1131604Nz c1131604Nz = this.x1;
                c1131604Nz.LIZJ = Boolean.FALSE;
                c1131604Nz.LIZLLL = "7";
                return;
            }
            TimonTransmit.android_view_View_post(liveVerticalViewPager, new ARunnableS344S0100000_6(this, 14));
            return;
        }
        C1131604Nz c1131604Nz2 = this.x1;
        if (c1131604Nz2 != null && !this.r4) {
            c1131604Nz2.LIZJ = Boolean.FALSE;
            c1131604Nz2.LIZLLL = "6";
        }
    }

    @Override // X.C04ZY
    public final void D0() {
        if (this.k5 instanceof LivePlayFragment) {
            if (C273490Agy.LIZ.getValue().booleanValue()) {
                ((LivePlayFragment) this.k5).notifyEndRoomByScroll();
            }
            LivePlayFragment livePlayFragment = (LivePlayFragment) this.k5;
            livePlayFragment.getRealAction();
            livePlayFragment.updateEnterRoomMonitor();
        }
        IRoomEnterExtensionMonitor iRoomEnterExtensionMonitor = this.O4;
        if (iRoomEnterExtensionMonitor != null) {
            iRoomEnterExtensionMonitor.clearExtraEnterRecord();
        }
        if (getActivity() != null && getActivity().getWindow() != null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()) instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow());
            LongPressGuideHelper.LIZIZ(viewGroup, new AObjectS295S0100000_2(viewGroup, 3));
        }
    }

    public final String GV() {
        String str = this.v1;
        if (str != null) {
            return str;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RoomFrag-");
            sb.append(hashCode());
            return StringBuilderCache.release(sb);
        }
        String strRelease = "";
        String string = arguments.getString("extra_enter_source_uniqueid", "");
        StringBuilder sb2 = StringBuilderCache.get();
        if (!TextUtils.isEmpty(string)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string);
            sb3.append("_");
            strRelease = StringBuilderCache.release(sb3);
        }
        sb2.append(strRelease);
        sb2.append("RoomFrag-");
        sb2.append(hashCode());
        String strRelease2 = StringBuilderCache.release(sb2);
        this.v1 = strRelease2;
        return strRelease2;
    }

    public final void sW() {
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZ("ttlive_room_exit", "resetViews cause to hide interaction");
            currentFragment.stopRoom("finalCleanUp");
        }
        try {
            this.v2.setAdapter(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.liv18", "res6vie", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C274650Aiq c274650Aiq = this.V2;
        if (c274650Aiq != null) {
            InterfaceC272740Afl interfaceC272740Afl = c274650Aiq.e;
            ((HashSet) ((AbstractC272200Aet) interfaceC272740Afl).a).remove(c274650Aiq.f);
            this.V2 = null;
            InterfaceC278680ApL interfaceC278680ApL = this.k;
            if (interfaceC278680ApL != null) {
                interfaceC278680ApL.LIZ(null);
            }
        }
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet != null) {
            abstractC272200Aet.release();
            this.P2 = null;
        }
        if (this.m4 != null) {
            this.m4 = null;
        }
    }

    public final boolean zV() {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        ILivePlayerClient iLivePlayerClientPlayer;
        if (C272560AfT.LIZ.LIZIZ() != 1 || !C272560AfT.LIZIZ.LIZJ() || this.g5 != 0 || (interfaceC275220AjlLJJII = this.V2.LJJII(0)) == null || interfaceC275220AjlLJJII.getRealAction() == null || (iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlLJJII.getRealAction().roomPlayerContext()) == null || (iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext.player()) == null) {
            return true;
        }
        return Boolean.TRUE.equals(iLivePlayerClientPlayer.getEventHub().getFirstFrame().getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void BW() {
        /*
            r5 = this;
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager r4 = r5.v2
            if (r4 == 0) goto L59
            boolean r0 = r5.o3
            r3 = 1
            if (r0 == 0) goto L74
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 == 0) goto L74
            X.0Ah6 r0 = X.C273570Ah6.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L74
        L1d:
            boolean r0 = r5.C5
            if (r0 != 0) goto L83
            com.bytedance.android.livesdk.config.FASTMATCH_OPTIMIZE_V2_ENABLE r0 = com.bytedance.android.livesdk.config.FASTMATCH_OPTIMIZE_V2_ENABLE.INSTANCE
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.config.LiveFastMatchOptV2Config r0 = (com.bytedance.android.livesdk.config.LiveFastMatchOptV2Config) r0
            boolean r0 = r0.slideOptEnable()
            if (r0 != 0) goto L53
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 == 0) goto L53
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r2 = r1.getFilter(r0)
            boolean r0 = r2 instanceof X.C274770Aj2
            if (r0 == 0) goto L65
            X.0Aj2 r2 = (X.C274770Aj2) r2
            java.lang.String r0 = r2.LIZJ
            java.lang.String r1 = "true"
            if (r0 == 0) goto L5a
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L5a
        L53:
            com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
        L56:
            r4.setEnabled(r3)
        L59:
            return
        L5a:
            java.lang.String r0 = r2.LJIIIZ
            if (r0 == 0) goto L65
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L65
            goto L53
        L65:
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
            boolean r0 = r0.isInteracting()
            if (r0 != 0) goto L83
            goto L53
        L74:
            boolean r0 = r5.o3
            if (r0 == 0) goto L1d
            boolean r0 = r5.u
            if (r0 != 0) goto L83
            boolean r0 = X.C279790Ar8.gl1()
            if (r0 == 0) goto L83
            goto L1d
        L83:
            r3 = 0
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.BW():void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        int iLJIIIZ;
        this.p1 = true;
        AbstractC272200Aet liveRoomListProvider = null;
        this.A.LJIIJJI(null);
        if (getActivity() != null && getActivity().isFinishing()) {
            if (this.P2 instanceof InterfaceC273830AhW) {
                int currentItem = this.v2.getCurrentItem();
                if (currentItem >= 0 && currentItem < this.P2.size()) {
                    long j = this.P2.LJIIJJI(currentItem).getLong("live.intent.extra.ROOM_ID", 0L);
                    if (j != 0) {
                        ((InterfaceC273830AhW) this.P2).LJIILL(j);
                    }
                }
            } else if (this.V4 == 0 && C274740Aiz.LIZ.getValue().intValue() == 1 && this.V4 == 0) {
                LiveRoomListDataSource liveRoomListDataSource = this.u4;
                if (liveRoomListDataSource != null && liveRoomListDataSource.getLiveRoomListProvider() != null) {
                    liveRoomListProvider = this.u4.getLiveRoomListProvider();
                }
                int currentItem2 = this.v2.getCurrentItem();
                if (currentItem2 > 0 && currentItem2 < this.P2.size() && liveRoomListProvider != null && (iLJIIIZ = liveRoomListProvider.LJIIIZ(this.P2.LJIIJJI(0))) >= 0) {
                    liveRoomListProvider.LJIJJLI(iLJIIIZ, this.P2.LJIJI(currentItem2));
                }
            }
        }
        super.onPause();
        C278020AoH.LJIILL().LJIJ(getActivity());
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService != null) {
            iLiveDouPlusService.onLivePagePause();
        }
        IHostBusiness iHostBusiness = this.u1;
        if (iHostBusiness != null && iHostBusiness.getReRankWebcastService() != null && this.u1.getReRankWebcastService().getDelegate() != null) {
            this.u1.getReRankWebcastService().getDelegate().onPause();
        }
        int i = C1155604Xf.LIZ;
        this.H1.LJ();
    }

    public final void vW() {
        if (!isActive()) {
            return;
        }
        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLIIJI().LIZIZ()) {
            if (!L5) {
                ToastUtil.systemToast(getContext(), R.string.__res_0x7f119793);
                L5 = true;
                return;
            }
            return;
        }
        InterfaceC273290Age interfaceC273290Age = (InterfaceC273290Age) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC273290Age.class);
        if (interfaceC273290Age != null) {
            if (C274560Aih.LIZ.getValue().booleanValue()) {
                if (M5) {
                    interfaceC273290Age.LIZIZ(getContext());
                    M5 = false;
                    return;
                }
                return;
            }
            if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS116S0000000_22(1))).booleanValue()) {
                if (!N5) {
                    return;
                }
                interfaceC273290Age.LIZ(getContext());
                N5 = false;
                return;
            }
            if (interfaceC273290Age.LIZJ()) {
                interfaceC273290Age.LIZ(getContext());
            } else {
                interfaceC273290Age.LIZIZ(getContext());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0016 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xV() throws org.json.JSONException {
        /*
            r12 = this;
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r12.C
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
            if (r0 == 0) goto L9
            return
        L9:
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>()
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r12.C
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r11 = r0.iterator()
        L16:
            boolean r0 = r11.hasNext()
            java.lang.String r5 = "1"
            java.lang.String r4 = "org/json/JSONException"
            java.lang.String r3 = "chdnsta"
            java.lang.String r2 = "c.b.a.li.ch.liv18"
            if (r0 == 0) goto La1
            java.lang.Object r1 = r11.next()
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            java.lang.String r9 = r1.getMultiStreamData()
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L16
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r10 = r1.getStreamUrl()
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"flv\\\""
            boolean r0 = r9.contains(r0)
            java.lang.String r1 = "flv"
            if (r0 != 0) goto L9f
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"lls\\\""
            boolean r0 = r9.contains(r0)
            if (r0 == 0) goto L94
            java.lang.String r8 = "lls"
        L4c:
            boolean r0 = android.text.TextUtils.equals(r8, r1)
            r7 = 0
            if (r0 == 0) goto L72
            if (r10 == 0) goto L72
            java.lang.String r0 = r10.getRtmpPullUrl()
            if (r0 == 0) goto L5f
            java.lang.String r7 = r10.getRtmpPullUrl()
        L5f:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L16
            java.lang.String r0 = "/"
            java.lang.String[] r1 = r7.split(r0)
            r0 = 2
            r0 = r1[r0]
            r6.put(r0)
            goto L16
        L72:
            com.bytedance.android.live.core.utils.rxutils.StreamDataUtil r0 = com.bytedance.android.live.core.utils.rxutils.StreamDataUtil.INSTANCE     // Catch: org.json.JSONException -> L8f
            org.json.JSONObject r1 = r0.getStreamDataObject(r9)     // Catch: org.json.JSONException -> L8f
            java.lang.String r0 = "data"
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: org.json.JSONException -> L8f
            java.lang.String r0 = "origin"
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: org.json.JSONException -> L8f
            java.lang.String r0 = "main"
            org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: org.json.JSONException -> L8f
            java.lang.String r7 = r0.optString(r8)     // Catch: org.json.JSONException -> L8f
            goto L5f
        L8f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            goto L5f
        L94:
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"hls\\\""
            boolean r0 = r9.contains(r0)
            if (r0 == 0) goto L9f
            java.lang.String r8 = "hls"
            goto L4c
        L9f:
            r8 = r1
            goto L4c
        La1:
            int r0 = r6.length()
            if (r0 <= 0) goto Lc3
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lbf
            r1.<init>()     // Catch: org.json.JSONException -> Lbf
            java.lang.String r0 = "hostList"
            r1.put(r0, r6)     // Catch: org.json.JSONException -> Lbf
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()     // Catch: org.json.JSONException -> Lbf
            if (r0 == 0) goto Lc3
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()     // Catch: org.json.JSONException -> Lbf
            r0.getConfigAndStrategyByKeyInt(r1)     // Catch: org.json.JSONException -> Lbf
            return
        Lbf:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.xV():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1117404In
    public final boolean dl() {
        IRoom curRoom;
        C776440URb c776440URb;
        C776440URb c776440URb2;
        String str = C1534205sn.LIZ;
        if (getCurrentFragment() != null && getCurrentFragment().getRealAction() != null) {
            curRoom = getCurrentFragment().getRealAction().getCurRoom();
        } else {
            curRoom = null;
        }
        if (curRoom != null && ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 1 && (LIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW.INSTANCE.getValue().booleanValue() || ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY.INSTANCE.getValue().booleanValue())) {
            return false;
        }
        if (!C272450AfI.LIZ(getCurrentFragment())) {
            getArguments();
            if (C285200Azr.LIZIZ(curRoom) && !C274600Ail.LJFF() && !ClearScreenHelper.LIZ() && ((c776440URb2 = this.R) == null || (c776440URb2.gc(EXTERNAL_CONFIG_TYPE.Gesture, "leftScroll", true) && this.R.gc(EXTERNAL_CONFIG_TYPE.Guide, "leftScrollGuide", true)))) {
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(getContext());
                if (sharedPrefHelperLIZIZ.LJFF("live.pref.SHOW_ENTRANCE_GUIDE", 1) == 2) {
                    sharedPrefHelperLIZIZ.LJIIIZ(3, "live.pref.SHOW_ENTRANCE_GUIDE");
                    sharedPrefHelperLIZIZ.LIZ();
                    if (C06XA.LIZ.getValue().booleanValue() && !this.f1349O && !LiveMultiTabHandler.LJIIIZ()) {
                        C1638706Na c1638706Na = this.C2;
                        if (c1638706Na != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.y2, c1638706Na);
                        }
                        Context context = getContext();
                        if (context != null) {
                            C1638706Na c1638706Na2 = new C1638706Na(context);
                            this.C2 = c1638706Na2;
                            c1638706Na2.LIZJ("ttlive_dy_drawer_hand_guide.json", "entranceguideimages");
                            this.C2.setDestText(C1621630sBy.LJJIII(R.string.__res_0x7f11af6b));
                            this.C2.LIZLLL();
                            this.C2.setClickable(false);
                            this.C2.setEnabled(false);
                            this.y2.addView(this.C2);
                            C1774606qT.LIZIZ().LIZ();
                            Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
                            if (currentRoom != null && currentRoom.author() != null) {
                                HashMap map = new HashMap();
                                map.put("room_id", String.valueOf(currentRoom.getId()));
                                map.put("anchor_id", currentRoom.author().getIdString());
                                C2359291HGy.LIZLLL().sendLog("livesdk_guide_draw_show", map, new Object[0]);
                            }
                            List<String> list = C276610Am0.LIZ;
                            ARunnableS344S0100000_6 aRunnableS344S0100000_6 = new ARunnableS344S0100000_6(this, 12);
                            C276610Am0.LIZJ = true;
                            C276610Am0.LIZLLL = aRunnableS344S0100000_6;
                        }
                    }
                    return true;
                }
            }
        }
        if (!C271970AeW.LIZ()) {
            C277940Ao9 c277940Ao9 = C277940Ao9.LIZ;
            if ((c277940Ao9.getValue() != null && c277940Ao9.getValue().size() > 0) || ((c776440URb = this.R) != null && c776440URb.f6(EXTERNAL_CONFIG_TYPE.Gesture, "upDownScroll"))) {
                return false;
            }
            C776440URb c776440URb3 = this.R;
            if ((c776440URb3 == null || !c776440URb3.f6(EXTERNAL_CONFIG_TYPE.Guide, "upDownScrollGuide")) && this.P2.size() > 1) {
                SharedPrefHelper sharedPrefHelperLIZIZ2 = SharedPrefHelper.LIZIZ(getContext());
                if (!sharedPrefHelperLIZIZ2.LJ("live.pref.SHOW_SCROLL_TIPS", true)) {
                    OV();
                    return false;
                }
                sharedPrefHelperLIZIZ2.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS");
                sharedPrefHelperLIZIZ2.LIZ();
                uW(SlideUpTipsTriggerSource.USER_CLOSE);
                return true;
            }
        }
        return false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AnchorMainPostOptUtils.clear();
        this.p1 = false;
        zW();
        IHostBusiness iHostBusiness = this.u1;
        if (iHostBusiness != null && iHostBusiness.getReRankWebcastService() != null && this.u1.getReRankWebcastService().getDelegate() != null) {
            this.u1.getReRankWebcastService().getDelegate().onResume();
        }
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
        this.z4 = false;
        if (((IRoomService) ServiceManager.getService(IRoomService.class)).obtainPermissionGrantStatus() != PermissionGrantStatus.GRANT_DONE) {
            TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(requireActivity().getWindow()), this.y1, 1000L);
        } else {
            ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(false);
        }
        if (NetworkUtils.LIZJ(getContext(), this.P4)) {
            vW();
        }
        final LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategyLIZ = this.Q4.LIZ();
        if (liveSlideUpTipsGuideStrategyLIZ != null) {
            liveSlideUpTipsGuideStrategyLIZ.LIZ = new AObjectS325S0200000_6(this, liveSlideUpTipsGuideStrategyLIZ, 0);
        }
        if (C274370AiO.LIZ()) {
            C274370AiO.LIZJ(0, this.H5);
        } else {
            C271970AeW.LIZIZ(HV(), this.P2, false, this.G5);
            if (this.g2 != null) {
                C274600Ail.LJIIJ(getActivity(), getArguments(), this.P2, false, this.g2, HV(), IV(), SlideUpTipsTriggerSource.RESUME_TRIGGER, new InterfaceC274590Aik() { // from class: X.0Ag9
                    @Override // X.InterfaceC274590Aik
                    public final boolean LIZ() {
                        InterfaceC273820AhV interfaceC273820AhV = liveSlideUpTipsGuideStrategyLIZ;
                        if (interfaceC273820AhV != null) {
                            return interfaceC273820AhV.LIZ();
                        }
                        return false;
                    }
                });
                this.g2 = null;
            }
        }
        C04O4.LIZLLL("onResume", true);
        if (this.d && C1126204Lx.LIZ.getValue().booleanValue() && C04MA.LIZ.getValue().LIZJ() && getArguments() != null) {
            C2273021DrF.b.attachToRoom("SmoothEnterFrameBitmap", new AObjectS8S0000100_22(getArguments().getLong("live.intent.extra.ROOM_ID", 0L), 0));
        }
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService != null && getView() != null) {
            iLiveDouPlusService.tryAddBackThirdAppBtn(getView().getRootView(), getArguments());
        }
        this.H1.LJIIIIZZ();
        LiveInnerIndependentManager.LJ(getArguments(), getCurrentFragment(), getActivity(), this.g5);
        if (C1184604dV.LIZ.getValue().LIZ()) {
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.04dU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveVerticalViewPager liveVerticalViewPager;
                    try {
                        if (this.a.getActivity() != null && this.a.getActivity().getWindow() != null && (liveVerticalViewPager = this.a.v2) != null && Build.VERSION.SDK_INT >= 29) {
                            Rect[] rectArrLIZIZ = C1184604dV.LIZ.getValue().LIZIZ(liveVerticalViewPager.getWidth(), this.a.v2.getHeight());
                            ArrayList arrayList = new ArrayList();
                            for (Rect rect : rectArrLIZIZ) {
                                arrayList.add(rect);
                            }
                            this.a.getActivity().getWindow().setSystemGestureExclusionRects(arrayList);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.LiveRoomFragment$19", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.076s] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Ahf] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0AiR] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Afs] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0Ag0] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Afq] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0AiD] */
    /* JADX WARN: Type inference failed for: r4v21, types: [X.0Af8] */
    /* JADX WARN: Type inference failed for: r4v22, types: [X.0AfP] */
    /* JADX WARN: Type inference failed for: r4v25, types: [X.0Akc] */
    /* JADX WARN: Type inference failed for: r4v26, types: [X.0AjJ] */
    /* JADX WARN: Type inference failed for: r4v27, types: [X.0AfJ] */
    /* JADX WARN: Type inference failed for: r4v38, types: [X.0Aig] */
    /* JADX WARN: Type inference failed for: r4v39, types: [X.0Afg] */
    public C271440Adf() {
        Boolean bool = Boolean.FALSE;
        this.l = bool;
        this.f1352m = -1;
        this.n = 0;
        this.o = false;
        this.p = bool;
        this.q = true;
        this.r = false;
        this.f1353t = new LiveRoomOrientation();
        this.u = false;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = new C276250AlQ();
        this.A = new C277870Ao2();
        this.B = new C274210Ai8(this);
        this.C = new ArrayList();
        this.D = null;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0L;
        this.I = 0L;
        this.K = 0;
        this.L = C275310Aju.LIZ.getValue();
        this.M = false;
        this.N = C273080AgJ.LIZ.getValue();
        this.f1349O = false;
        this.P = C273400Agp.LIZ.getValue().booleanValue();
        this.Q = new C275430Ak6();
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = null;
        this.f1350X = 0L;
        this.f1351Y = 0L;
        this.Z = 0L;
        this.H0 = new C279290AqK(this);
        this.V0 = 0;
        this.b1 = new LiveUserBehaviorComponent();
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        this.g1 = iAiService;
        if (iAiService != null) {
            iAiService.getHarService();
            iAiService.getOhrService();
        }
        LIVE_DRAW_TOUCH_EVENT_OPT.INSTANCE.getValue();
        this.u1 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        this.v1 = null;
        this.x1 = new C1131604Nz(bool, "", bool, "", bool);
        this.y1 = new Runnable() { // from class: X.0Af8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.p1 && ((IRoomService) ServiceManager.getService(IRoomService.class)).obtainPermissionGrantStatus() == PermissionGrantStatus.GRANT_SUCCESS) {
                    ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(false);
                }
            }
        };
        this.C1 = new Runnable() { // from class: X.0AfP
            public CallbackRunnable _d_p;
            public int a;

            @Override // java.lang.Runnable
            public final void run() {
                ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
                InterfaceC275220Ajl interfaceC275220AjlJV = this.b.JV();
                AbstractC272200Aet abstractC272200Aet = this.b.P2;
                if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null) {
                    C271440Adf c271440Adf = this.b;
                    if (c271440Adf.g5 < c271440Adf.P2.LJJIIJ().size()) {
                        this.b.P2.LJJIIJ().get(this.b.g5).getRoomId();
                    }
                }
                if (interfaceC275220AjlJV == null) {
                    int iIntValue = C04WF.LIZ.getValue().intValue();
                    int i = this.a;
                    if (i < iIntValue) {
                        this.a = i + 1;
                        this.b.x5.postDelayed(this, C274500Aib.LIZ.getValue().intValue() / 5);
                        return;
                    } else {
                        this.b.l = Boolean.FALSE;
                        return;
                    }
                }
                if (interfaceC275220AjlJV.getRealAction() == null || (iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlJV.getRealAction().roomPlayerContext()) == null || iLivePlatformPlayerRoomPlayerContext.player() == null) {
                    return;
                }
                if (iLivePlatformPlayerRoomPlayerContext.player().isPreloading() != null && iLivePlatformPlayerRoomPlayerContext.player().isPreloading().booleanValue()) {
                    return;
                }
                interfaceC275220AjlJV.getRealAction().preload();
                this.b.l = Boolean.FALSE;
            }
        };
        this.H1 = new LiveInnerFeedHelper();
        this.L1 = new ARunnableS344S0100000_6(this, 8);
        this.P1 = new ICheckLiveCallBack() { // from class: X.0Akc
            @Override // com.bytedance.android.livehostapi.business.ICheckLiveCallBack
            public final void LIZ(int i, LiveStatusPushEvent liveStatusPushEvent) {
                C271440Adf c271440Adf = this.LIZ;
                int i2 = C271440Adf.J5;
                c271440Adf.getClass();
                if (liveStatusPushEvent != null && liveStatusPushEvent.b == 5 && liveStatusPushEvent.c == 1) {
                    c271440Adf.kW(liveStatusPushEvent.a);
                    HashMap map = new HashMap();
                    map.put("room_id", String.valueOf(liveStatusPushEvent.a));
                    map.put("anchor_id", liveStatusPushEvent.LIZ());
                    map.put(PushMessageHelper.MESSAGE_TYPE, String.valueOf(i));
                    map.put("event_delay_ms", String.valueOf(System.currentTimeMillis() - liveStatusPushEvent.event_time_ms));
                    map.put("enter_from_merge", c271440Adf.HV());
                    map.put("enter_method", c271440Adf.IV());
                }
            }
        };
        this.T1 = new InterfaceC938700aQT() { // from class: X.0AjJ
            @Override // X.InterfaceC938700aQT
            public final void LIZ(C0AG6 c0ag6) {
                Long l;
                C271440Adf c271440Adf = this.LIZ;
                int i = C271440Adf.J5;
                c271440Adf.getClass();
                if (c0ag6.c.intValue() == 0 && c0ag6.d.intValue() == 1 && (l = c0ag6.b) != null) {
                    c271440Adf.kW(l.longValue());
                    c271440Adf.H1.getClass();
                    Task.callInBackground(new ACallableS393S0100000_6(c0ag6, 2));
                }
            }
        };
        this.V1 = new InterfaceC2257751DIk() { // from class: X.0AfJ
            @Override // X.InterfaceC2257751DIk
            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterFailure: ");
                sb.append("ws timeout");
                ALog.i("LiveRoomFragment", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2257751DIk
            public final void LIZIZ(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterSuccess: ");
                sb.append(z);
                ALog.i("LiveRoomFragment", StringBuilderCache.release(sb));
            }
        };
        this.b2 = new ARunnableS344S0100000_6(this, 9);
        this.C3 = "0";
        this.G3 = null;
        this.H3 = false;
        this.q4 = false;
        this.r4 = false;
        this.s4 = false;
        this.t4 = false;
        this.x4 = DrawToNextReason.OTHERS;
        this.y4 = "";
        this.z4 = false;
        this.A4 = false;
        this.B4 = new LiveNetworkBroadcastReceiver();
        this.C4 = PublishSubject.create();
        this.D4 = PublishSubject.create();
        this.E4 = false;
        this.H4 = null;
        this.I4 = null;
        this.J4 = null;
        this.K4 = null;
        this.L4 = null;
        this.N4 = "";
        this.P4 = TokenCert.with("bpea-live_enter_room_mobile_net_type");
        this.Q4 = new LiveInnerCommonController();
        this.R4 = new Wormhole();
        this.S4 = 0;
        this.T4 = new LiveNetworkBroadcastReceiver.OnNetworkChangeListener() { // from class: X.0Aig
            @Override // com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver.OnNetworkChangeListener
            public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
                ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
                ILivePlayerClient iLivePlayerClientPlayer;
                C271440Adf c271440Adf = this.LIZ;
                c271440Adf.getClass();
                InterfaceC275220Ajl currentFragment = c271440Adf.getCurrentFragment();
                if (currentFragment != null && currentFragment.getRealAction() != null && (iLivePlatformPlayerRoomPlayerContext = currentFragment.getRealAction().roomPlayerContext()) != null && (iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext.player()) != null && C274570Aii.LIZ.getValue().booleanValue() && networkType != NetworkUtils.NetworkType.WIFI && networkType != NetworkUtils.NetworkType.NONE && (iLivePlayerClientPlayer.getCurrentState() instanceof State.Background) && iLivePlayerClientPlayer.getLiveMode() != LiveMode.AUDIO) {
                    iLivePlayerClientPlayer.stop();
                    C2359291HGy.LIZLLL().sendLog("livesdk_background_networkchange_cut");
                }
                if (networkType == NetworkUtils.NetworkType.NONE) {
                    C18501076i.LIZ(1);
                }
                if (NetworkUtils.LIZJ(this.LIZ.getContext(), this.LIZ.P4)) {
                    this.LIZ.vW();
                    return;
                }
                if (!NetworkUtils.LJFF(this.LIZ.getContext())) {
                    return;
                }
                C271440Adf.M5 = true;
                C271440Adf.N5 = true;
                InterfaceC273290Age interfaceC273290Age = (InterfaceC273290Age) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC273290Age.class);
                if (!this.LIZ.isActive() || interfaceC273290Age == null || !interfaceC273290Age.isDialogShowing() || C274560Aih.LIZ.getValue().booleanValue()) {
                    return;
                }
                interfaceC273290Age.dismissDialog();
            }
        };
        this.U4 = new AnonymousClass0681() { // from class: X.0Afg
            @Override // X.AnonymousClass0681
            public final void onChange(ILiveRecordService.RecordStatus recordStatus) {
                boolean z;
                LiveVerticalViewPager liveVerticalViewPager = this.a.v2;
                if (liveVerticalViewPager != null) {
                    if (recordStatus != ILiveRecordService.RecordStatus.RECORDING) {
                        z = true;
                    } else {
                        z = false;
                    }
                    liveVerticalViewPager.setCanScrollByRecord(z);
                }
            }
        };
        this.V4 = -1;
        this.X4 = 0L;
        this.Z4 = 0L;
        this.b5 = false;
        this.c5 = 0;
        this.f5 = 0L;
        this.h5 = -1;
        this.j5 = -1;
        this.l5 = 0.05f;
        this.m5 = 0.95f;
        this.n5 = -1;
        this.p5 = false;
        this.q5 = C06EW.LIZ.getValue().booleanValue();
        this.r5 = new C06WK() { // from class: X.076s
            @Override // X.C06WK
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C06WK
            public final long LIZLLL() {
                return 0L;
            }

            @Override // X.C06WK
            public final boolean isGlobal() {
                return true;
            }

            @Override // X.C06WK
            public final ClearScreenConst$AnimType LJFF() {
                return ClearScreenConst$AnimType.None;
            }

            @Override // X.C06WK
            public final ClearScreenConst$InteractType getInteractType() {
                return ClearScreenConst$InteractType.SCROLL_CLEAR;
            }

            @Override // X.C06WK
            public final void LIZJ() {
                ALogger.i("ScrollClear", "onEnterClearEnd");
                C18510076r.LIZJ(true);
            }

            @Override // X.C06WK
            public final void LJ() {
                ALogger.i("ScrollClear", "onExitClearEnd");
                C18510076r.LIZJ(false);
                C271440Adf c271440Adf = this.LIZ;
                c271440Adf.getClass();
                C18510076r.LIZLLL(false, c271440Adf.getCurrentFragment());
            }

            @Override // X.C06WK
            public final boolean LIZIZ(C1552205vh c1552205vh) {
                C271440Adf c271440Adf = this.LIZ;
                c271440Adf.getClass();
                boolean zLIZIZ = C18510076r.LIZIZ(c271440Adf.getCurrentFragment());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept, clearBySlide=");
                sb.append(zLIZIZ);
                ALogger.i("ScrollClear", StringBuilderCache.release(sb));
                return zLIZIZ;
            }
        };
        this.s5 = "init";
        this.t5 = "part";
        this.u5 = "full";
        this.v5 = "init";
        this.w5 = new Runnable() { // from class: X.0Ahf
            public CallbackRunnable _d_p;
            public long a;
            public final Map<String, String> b = new HashMap();

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                List<Room> listLJJIIJ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.a >= this.c.A5.LJ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.c.A5.LJ() == 0 || z) {
                    if (this.c.H.longValue() == 0) {
                        this.c.H = Long.valueOf(System.currentTimeMillis());
                    }
                    ArrayList arrayList = new ArrayList(30);
                    AbstractC272200Aet abstractC272200Aet = this.c.P2;
                    if (abstractC272200Aet != null && (listLJJIIJ = abstractC272200Aet.LJJIIJ()) != null) {
                        ArrayList arrayList2 = new ArrayList(listLJJIIJ);
                        if (!Lists.isEmpty(arrayList2)) {
                            try {
                                int watchedIndex = this.c.v2.getWatchedIndex();
                                if (watchedIndex >= 0 && watchedIndex < arrayList2.size() - 1) {
                                    arrayList.addAll(arrayList2.subList(watchedIndex + 1, arrayList2.size()));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.LiveRoomFragment$35", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                    C271440Adf c271440Adf = this.c;
                    c271440Adf.E++;
                    this.a = jCurrentTimeMillis;
                    ((HashMap) this.b).put("use_ai_mode", Integer.toString(c271440Adf.A5.LJFF()));
                    ((HashMap) this.b).put("ai_bottom_mode", Integer.toString(this.c.A5.LIZ()));
                    ((HashMap) this.b).put("use_online_logic_enable", Boolean.toString(this.c.A5.LJI()));
                    ((HashMap) this.b).put("refresh_interval", Long.toString(this.c.A5.LJ()));
                    C2359291HGy.LIZLLL().sendLog("livesdk_inner_feed_explore", this.b, new C274780Aj3(), Room.class);
                    C271440Adf c271440Adf2 = this.c;
                    c271440Adf2.P3.Zk1(c271440Adf2.P0, c271440Adf2.L0, arrayList);
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveRoomFragment_<init>_mHandler");
        this.x5 = transmitHandler;
        this.y5 = new Runnable() { // from class: X.0AiR
            public CallbackRunnable _d_p;
            public final C274410AiS a;
            public int b;
            public long c;
            public final boolean d;

            /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r9 = this;
                    X.0Adf r0 = r9.e
                    X.0Aet r0 = r0.P2
                    boolean r0 = r0 instanceof X.InterfaceC1128504Mu
                    if (r0 != 0) goto L9
                    return
                L9:
                    boolean r0 = r9.d
                    r6 = 0
                    r5 = 1
                    if (r0 == 0) goto L47
                    java.util.Calendar r2 = java.util.Calendar.getInstance()
                    r0 = 11
                    int r0 = r2.get(r0)
                    int r1 = r0 * 60
                    r0 = 12
                    int r0 = r2.get(r0)
                    int r1 = r1 + r0
                    X.0AiS r0 = r9.a
                    java.util.List r0 = r0.LIZLLL()
                    java.lang.Object r0 = r0.get(r6)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    int r0 = r0.intValue()
                    if (r1 < r0) goto L47
                    X.0AiS r0 = r9.a
                    java.util.List r0 = r0.LIZLLL()
                    java.lang.Object r0 = r0.get(r5)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    int r0 = r0.intValue()
                    if (r1 > r0) goto L47
                    return
                L47:
                    java.lang.Class<com.bytedance.android.live.strategy.api.IStrategyService> r0 = com.bytedance.android.live.strategy.api.IStrategyService.class
                    com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.live.strategy.api.IStrategyService r4 = (com.bytedance.android.live.strategy.api.IStrategyService) r4
                    long r7 = java.lang.System.currentTimeMillis()
                    long r2 = X.C04OM.LIZ
                    long r0 = r9.c
                    long r0 = java.lang.Math.max(r2, r0)
                    long r7 = r7 - r0
                    X.0AiS r0 = r9.a
                    long r1 = r0.LJFF()
                    int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                    if (r0 >= 0) goto L70
                    X.0Adf r0 = r9.e
                    com.bytedance.android.livesdk.widget.LiveVerticalViewPager r0 = r0.v2
                    int r0 = r0.getCurrentItem()
                    if (r0 != 0) goto Laf
                L70:
                    X.0AiS r0 = r9.a
                    boolean r0 = r0.LIZJ()
                    if (r0 == 0) goto L82
                    X.0Adf r0 = r9.e
                    com.bytedance.android.livesdk.widget.LiveVerticalViewPager r0 = r0.v2
                    int r0 = r0.getCurrentItem()
                    if (r0 == 0) goto L9e
                L82:
                    if (r4 == 0) goto Laf
                    java.lang.Boolean r3 = java.lang.Boolean.FALSE
                    java.lang.String r2 = "inner_auto_load"
                    androidx.lifecycle.LiveData r0 = r4.getFactor(r2, r3, r5, r5)
                    if (r0 == 0) goto Laf
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    androidx.lifecycle.LiveData r0 = r4.getFactor(r2, r3, r6, r5)
                    java.lang.Object r0 = r0.getValue()
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto Laf
                L9e:
                    X.0Adf r0 = r9.e
                    r0.Hc()
                    long r0 = java.lang.System.currentTimeMillis()
                    r9.c = r0
                    int r0 = r9.b
                    int r0 = r0 + 1
                    r9.b = r0
                Laf:
                    X.0AiS r0 = r9.a
                    boolean r0 = r0.LJI()
                    if (r0 == 0) goto Lce
                    int r1 = r9.b
                    X.0AiS r0 = r9.a
                    int r0 = r0.LJ()
                    if (r1 > r0) goto Lce
                    X.0Adf r0 = r9.e
                    com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = r0.x5
                    X.0AiS r0 = r9.a
                    long r0 = r0.LJII()
                    r2.postDelayed(r9, r0)
                Lce:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC274400AiR.run():void");
            }

            {
                C274410AiS value = C273530Ah2.LIZ.getValue();
                this.a = value;
                boolean z = false;
                this.b = 0;
                this.c = 0L;
                if (value.LIZLLL() != null && value.LIZLLL().size() >= 2) {
                    z = true;
                }
                this.d = z;
            }
        };
        this.z5 = true;
        this.A5 = C273560Ah5.LIZ.getValue();
        this.B5 = new Runnable() { // from class: X.0Afs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C271440Adf c271440Adf = this.a;
                c271440Adf.z5 = true;
                c271440Adf.jW();
            }
        };
        this.C5 = false;
        this.D5 = new InterfaceC277070Amk() { // from class: X.0Ag0
            @Override // X.InterfaceC277070Amk
            public final void onChange() {
                C271440Adf c271440Adf = this.LIZ;
                int i = C271440Adf.J5;
                c271440Adf.BW();
            }
        };
        this.E5 = true;
        this.G5 = new InterfaceC273310Agg() { // from class: X.0Afq
            @Override // X.InterfaceC273310Agg
            public final void LIZ(boolean z) {
                if (z) {
                    this.LIZ.uW(SlideUpTipsTriggerSource.SLIDE_UP_V1);
                } else {
                    this.LIZ.OV();
                }
            }
        };
        this.H5 = new InterfaceC274360AiN() { // from class: X.0AiD
            @Override // X.InterfaceC274360AiN
            public final void LIZ(int i, boolean z) {
                Room room;
                C271440Adf c271440Adf = this.LIZ;
                int i2 = C271440Adf.J5;
                if (z) {
                    c271440Adf.getClass();
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119304);
                    C1439705dY c1439705dY = c271440Adf.G2;
                    if (c1439705dY != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c271440Adf.y2, c1439705dY);
                    }
                    Context context = c271440Adf.getContext();
                    if (context != null) {
                        C1439705dY c1439705dY2 = new C1439705dY(context);
                        c271440Adf.G2 = c1439705dY2;
                        c1439705dY2.setTips(strLJJIII);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c271440Adf.G2, new ACListenerS43S0100000_6(c271440Adf, 233));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 16;
                        c271440Adf.y2.addView(c271440Adf.G2, layoutParams);
                        C1774606qT.LIZIZ().LIZ();
                        AbstractC272200Aet abstractC272200Aet = c271440Adf.P2;
                        if (abstractC272200Aet != null) {
                            room = abstractC272200Aet.LJJIIJ().get(c271440Adf.g5);
                        } else {
                            room = null;
                        }
                        C274370AiO.LIZIZ(room, i);
                    }
                    c271440Adf.x5.postDelayed(new ARunnableS344S0100000_6(c271440Adf, 13), 5000L);
                    return;
                }
                c271440Adf.NV();
            }
        };
        new Object(this) { // from class: X.0AhG
        };
        LiveRoomAcceleratedHolder.LIZ();
        C2273021DrF.b.getGlobalLiveLifecycle(2).onEnter();
        EV0();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Room room;
        long j;
        IPerformanceManager iPerformanceManager;
        ObjectAnimator objectAnimator;
        C0BUY perfManagerExternal;
        C278300Aoj c278300Aoj;
        C651402Zh<Object, String> c651402Zh;
        String str;
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            LiveInitExecutorProxy.INSTANCE.ensureLazy("LiveRoomFragment.onDestroy");
        }
        this.h5 = -1;
        LiveInnerFeedHelper liveInnerFeedHelper = this.H1;
        QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILIIL);
        QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILJJIL);
        QmiHandler.removeCallbacks2(this.x5, this.b2);
        if (this.M) {
            this.M = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post event, has scrolled = ");
            sb.append(this.M);
            ALog.i("HandleInnerBackWidget", StringBuilderCache.release(sb));
            EventBus.getDefault().post(new C04QE());
        }
        long jHashCode = hashCode();
        Map<Long, IPersonalizedContext> map = C277830Any.LJ;
        if (map.containsKey(Long.valueOf(jHashCode))) {
            map.remove(Long.valueOf(jHashCode));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDestroy");
        sb2.append(getCurrentFragment());
        C04O4.LIZIZ(StringBuilderCache.release(sb2));
        LiveInnerIndependentManager.LJII(getActivity());
        C1557505wY.LIZ();
        int roomCount = LiveRoomNumberCounter.getRoomCount();
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
        if (iHostLiveLocalLife != null && (str = this.P0) != null) {
            iHostLiveLocalLife.notifyWatchedRoomCount(str, this.n + 1);
        }
        LiveRoomNumberCounter.resetRoomCount();
        ILiveBrightnessService iLiveBrightnessService = (ILiveBrightnessService) ServiceManager.getService(ILiveBrightnessService.class);
        if (iLiveBrightnessService != null) {
            iLiveBrightnessService.reset();
        }
        C21694319oY.LJI().LIZJ(getActivity());
        if (this.q5) {
            HashMap mapLJI = ClearScreenUtils.LJI();
            getClass();
            ClearScreenConst$InteractType clearScreenConst$InteractType = ClearScreenConst$InteractType.SCROLL_CLEAR;
            Object obj = mapLJI.get(clearScreenConst$InteractType);
            if (obj != null && obj.hashCode() == hashCode()) {
                C06WE c06we = C06WE.LIZ;
                getClass();
                c06we.LIZ(clearScreenConst$InteractType);
            }
        }
        if (C1611380rvR.LIZIZ()) {
            ((ConcurrentHashMap) C280520AsJ.LIZIZ).clear();
            ((ConcurrentHashMap) C280520AsJ.LIZJ).clear();
        }
        getContext();
        aW(getArguments(), RoomParamsConsumeStage.LIVEROOM_DESTROY);
        C273240AgZ.LIZ(70, getActivity());
        C276670Am6.LIZIZ().LJ();
        C1905007Rl.LIZ = false;
        C1905007Rl.LIZJ = false;
        C1905007Rl.LIZIZ = null;
        PreviewLandScapeUtils.INSTANCE.clear(hashCode(), false);
        PreviewCleanScreenUtils.INSTANCE.clear(hashCode(), false);
        QmiHandler.removeCallbacks2(this.x5, this.C1);
        Boolean bool = Boolean.FALSE;
        this.l = bool;
        C1454360nqB c1454360nqB = this.s;
        if (c1454360nqB != null) {
            c1454360nqB.LIZIZ();
        }
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null && currentFragment.getRealAction() != null) {
            room = (Room) currentFragment.getRealAction().getCurRoom();
        } else {
            room = null;
        }
        C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this.U4);
        C1713006gX.LIZLLL().LJ().release();
        C04N6.LIZ = false;
        this.R4.LJIIJ();
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null) {
            PlatformPlayerInnerDrawOptimizer.LIZ.detachInnerDraw();
            iLivePlatformPlayerService.effectHelper().release();
        }
        if (C917970Zt2.LJII.getValue().getSubmitRequestEnable()) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Atc
                @Override // java.lang.Runnable
                public final void run() {
                    int i = C271440Adf.J5;
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null) {
                        C1713006gX.LIZLLL().getClass();
                        if (LiveClient.get().getService(RealtimeFeatureApi.class) != null) {
                            C1713006gX.LIZLLL().getClass();
                            Observable<C941030aUE<Object>> observableSubmitFeatureRequest = ((RealtimeFeatureApi) LiveClient.get().getService(RealtimeFeatureApi.class)).submitFeatureRequest(iFeatureService.getRealtimeSequenceJson(2, null));
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            observableSubmitFeatureRequest.compose(new C945080aal()).subscribe(new AConsumerS176S0000000_6(11), new AConsumerS176S0000000_6(8));
                        }
                    }
                }
            });
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (this.o4 != null) {
            if (iFeatureService != null) {
                iFeatureService.getFeatureManager().LJIIJ(this.o4);
                if (iFeatureService.getFeatureManager() != null && this.n4 != null) {
                    iFeatureService.getFeatureManager().LIZJ(this.n4);
                    iFeatureService.getFeatureManager().LJIIJ(this.n4);
                }
            }
        } else if (iFeatureService != null) {
            if (iFeatureService.getFeatureManager() != null) {
                iFeatureService.getFeatureManager().LIZJ(this.n4);
                iFeatureService.getFeatureManager().LJIIJ(this.n4);
            }
        }
        QmiHandler.removeCallbacks2(this.x5, this.y5);
        IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService2 != null) {
            iFeatureService2.onLiveRoomFragmentDestroy();
        }
        super.onDestroy();
        IHostBusiness iHostBusiness = this.u1;
        if (iHostBusiness != null && iHostBusiness.getReRankWebcastService() != null && this.u1.getReRankWebcastService().getDelegate() != null) {
            this.u1.getReRankWebcastService().getDelegate().onDestroy();
        }
        if (!LiveRoomMemoryCacheOptUtils.LIZ() && (c651402Zh = C075U.LIZ().LIZ) != null) {
            synchronized (c651402Zh) {
                c651402Zh.LIZJ(-1);
            }
        }
        if (TTLiveService.getLiveService() != null && TTLiveSDKContext.getHostService() != null) {
            LiveInnerFeedHelper liveInnerFeedHelper2 = this.H1;
            liveInnerFeedHelper2.getClass();
            IHostCheckLive iHostCheckLiveLIZLLL = liveInnerFeedHelper2.LIZLLL();
            if (iHostCheckLiveLIZLLL != null) {
                iHostCheckLiveLIZLLL.unRegisterCallback("inner_draw");
            }
            LiveInnerFeedHelper liveInnerFeedHelper3 = this.H1;
            liveInnerFeedHelper3.getClass();
            IHostCheckLive iHostCheckLiveLIZLLL2 = liveInnerFeedHelper3.LIZLLL();
            if (iHostCheckLiveLIZLLL2 != null) {
                iHostCheckLiveLIZLLL2.LJJII("inner_feed");
            }
            rW();
            Lazy lazy = LiveBackRoomStackManager.LIZ;
            LiveBackRoomStackManager.LIZIZ(getActivity());
            if (ServiceManager.getService(IPushStreamService.class) != null) {
                ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).releaseRecordLiveStream();
            }
            if (ServiceManager.getService(ILiveSdkProjectModeService.class) != null) {
                ((ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class)).unRegisterUgDebugTools(getContext().getApplicationContext());
            }
            ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).removeInteractStateChangeListener(this.D5);
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("stream");
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onExitRoom();
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).stopTimerMonitor(hashCode());
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).release(hashCode());
            if (PlatformExpUtils.LIZIZ()) {
                ((ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class)).stop(hashCode());
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ != null) {
                interfaceC1621890sCOLIZ.LIZIZ();
            }
            ((IRoomStateService) ServiceManager.getService(IRoomStateService.class)).onExitRoom();
            if (ServiceManager.getService(IRoomService.class) != null) {
                ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).onRoomFragmentDestroy();
            }
            if (this.S != null) {
                this.S = null;
            }
            if (this.T != null) {
                this.T = null;
            }
            LiveInnerCommonController liveInnerCommonController = this.Q4;
            if (liveInnerCommonController != null) {
                liveInnerCommonController.LIZ().LJ("onDestroy");
            }
            C275860Akn c275860Akn = this.V;
            if (c275860Akn != null && c275860Akn.LIZ() && (c278300Aoj = this.U) != null) {
                c278300Aoj.LIZIZ = null;
                c278300Aoj.LIZJ = null;
                this.U = null;
            }
            RenderFrameOptManager.LIZ = 0;
            RenderFrameOptManager.LIZLLL = 0;
            IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
            if (iFloatWindowDegradeManager != null) {
                iFloatWindowDegradeManager.clear();
            }
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null && (perfManagerExternal = iLinkServiceExternal.getPerfManagerExternal()) != null) {
                perfManagerExternal.release();
            }
            RelateLiveInsertPresenter relateLiveInsertPresenter = this.j;
            if (relateLiveInsertPresenter != null) {
                relateLiveInsertPresenter.dispose();
            }
            C935310aL0.LIZ();
            if (!C935310aL0.LIZ) {
                C935310aL0.LIZ().getClass();
                C935310aL0.LIZIZ();
            }
            int strategy = WidgetFrameworkOptHelper.getStrategy();
            if (strategy == 0) {
                WidgetFrameworkOptHelper.LJI(this.n5);
            } else if (strategy == 1) {
                WidgetFrameworkOptHelper.stopFWatchDog();
            } else if (strategy == 2) {
                C274470AiY.LIZIZ();
            } else if (strategy == 3) {
                WidgetFrameworkOptHelper.stopFWatchDog();
            }
            AbstractC272200Aet abstractC272200Aet = this.P2;
            if (abstractC272200Aet instanceof DrawRoomListProvider) {
                ((DrawRoomListProvider) abstractC272200Aet).LJJLIIIJ();
            }
            CV();
            ActivityLifeObserver.getInstance().unregister(C273740AhN.LIZ);
            if (C273470Agw.LIZ.getValue().booleanValue() || (!this.z4 && getActivity() != null && !getActivity().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED))) {
                sW();
                LiveRoomListDataSource liveRoomListDataSource = this.u4;
                if (liveRoomListDataSource != null) {
                    liveRoomListDataSource.LIZ = null;
                }
                C278480Ap1.LIZ = null;
            } else {
                final FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.0Aeo
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (activity.isFinishing() && event.equals(Lifecycle.Event.ON_DESTROY)) {
                                this.b.sW();
                                LiveRoomListDataSource liveRoomListDataSource2 = this.b.u4;
                                if (liveRoomListDataSource2 != null) {
                                    liveRoomListDataSource2.LIZ = null;
                                }
                                C278480Ap1.LIZ = null;
                            }
                        }
                    });
                }
            }
            if (this.H3) {
                this.H3 = false;
            } else {
                Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
                if (currentRoom == null || room == null || currentRoom.getId() == room.getId()) {
                    ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).setCurrentRoom(null);
                }
            }
            if (!this.r || !LiveMultiTabOptConfig.LJI.getValue().LJ()) {
                C187O.LIZJ().LIZIZ();
            }
            ((LiveRoomCacheManager) ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).roomCacheManager()).LIZ();
            if (ServiceManager.getService(IRoomModuleService.class) != null && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomBackendUtils() != null) {
                ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomBackendUtils().clearApiStartTimestamp();
            }
            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).unregisterPushPermissionGuideTrigger();
            C279290AqK c279290AqK = this.H0;
            QmiHandler.removeMessages2(c279290AqK.e, 10086);
            c279290AqK.b = 0;
            c279290AqK.d = null;
            c279290AqK.c = false;
            if (UserIdCompat.CC.isValidUid(this.C3)) {
                this.C3 = "0";
            }
            if ((getActivity() instanceof InterfaceC273840AhX) && !this.z4) {
                ((InterfaceC273840AhX) getActivity()).LIZ();
            }
            C277260An3.LIZ();
            this.B4.unBind();
            this.B4.removeChangeListener(this.T4);
            C275350Ajy c275350Ajy = this.b4;
            if (c275350Ajy != null) {
                c275350Ajy.b = null;
                this.b4 = null;
                this.G3 = null;
            }
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), null);
            C274600Ail.LJIIIIZZ();
            C0B2A c0b2a = this.H2;
            if (c0b2a != null && (objectAnimator = c0b2a.LJI) != null) {
                objectAnimator.cancel();
                c0b2a.LJI.removeAllListeners();
            }
            C276610Am0.LIZJ = false;
            C276610Am0.LIZLLL = null;
            LiveAdLog.inst().clear();
            AnonymousClass0798.LIZIZ = null;
            AnonymousClass0798.LIZJ = null;
            if (C787200Unb.LIZ() && ServiceManager.getService(IDSLManagerService.class) != null) {
                ((IDSLManagerService) ServiceManager.getService(IDSLManagerService.class)).onClear();
            }
            IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
            if (iPublicScreenService != null) {
                iPublicScreenService.destroyAll();
            }
            IRoomEnterExtensionMonitor iRoomEnterExtensionMonitor = this.O4;
            if (iRoomEnterExtensionMonitor != null) {
                iRoomEnterExtensionMonitor.clearExtraEnterRecord();
            }
            this.q = false;
            this.p = bool;
            this.o = false;
            IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (XTabRoomCacheService.LJIILLIIL(this.G4)) {
                XTabRoomCacheService xTabRoomCacheService = XTabRoomCacheService.INSTANCE;
                String str2 = this.G4;
                xTabRoomCacheService.getClass();
                InterfaceC279550Aqk interfaceC279550AqkLJIILL = XTabRoomCacheService.LJIILL(str2);
                interfaceC279550AqkLJIILL.setDraw(0);
                interfaceC279550AqkLJIILL.setDrawRoomId(0L);
                interfaceC279550AqkLJIILL.LJIIIZ("0");
            } else if (iHostBusiness2 != null && iHostBusiness2.getTabliveUnbindLiveInitOpt()) {
                XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
                xTabRoomCacheService2.setDraw(0);
                xTabRoomCacheService2.setDrawRoomId(0L);
                XTabRoomCacheService.LJ = "0";
            } else {
                InterfaceC2267101Dhh xTabRoomCacheService3 = TTLiveService.getLiveService().getXTabRoomCacheService();
                if (xTabRoomCacheService3 != null) {
                    xTabRoomCacheService3.setDraw(0);
                    xTabRoomCacheService3.setDrawRoomId(0L);
                    xTabRoomCacheService3.LJIIIZ("0");
                }
            }
            C1869207Dr.LIZLLL();
            if (C1869207Dr.LIZ) {
                C1869207Dr.LIZ = false;
                HashMap map2 = (HashMap) C1869407Dt.LIZ;
                map2.remove("ecom_retain_data");
                map2.remove("ad_reward_retain_data");
            }
            LiveTracingMonitor.LIZ();
            C277790Anu.LIZIZ().LIZIZ = null;
            C277790Anu.LIZIZ().LIZJ = null;
            C0H23 c0h23 = this.f1348J;
            if (c0h23 != null) {
                c0h23.LIZ();
            }
            this.f1348J = null;
            HashMap map3 = new HashMap();
            map3.put("watch_room_numbers", String.valueOf(roomCount));
            if (roomCount < 2) {
                j = -1;
            } else {
                j = C274760Aj1.LIZ / (roomCount - 1);
            }
            map3.put("avg_scroll_duration", String.valueOf(j));
            List<Long> list = C274760Aj1.LIZIZ;
            map3.put("avg_room_duration", String.valueOf(CollectionsKt___CollectionsKt.sumOfLong(list) / Math.max(1, ((ArrayList) list).size())));
            map3.put("median_room_duration", String.valueOf(C274760Aj1.LIZJ()));
            map3.put("max_room_duration", String.valueOf(CollectionsKt___CollectionsKt.maxOrNull((Iterable) list)));
            map3.put("min_room_duration", String.valueOf(CollectionsKt___CollectionsKt.minOrNull((Iterable) list)));
            map3.put("total_inner_duration", String.valueOf(CollectionsKt___CollectionsKt.sumOfLong(list)));
            map3.put("fast_scroll_correct_rate", String.valueOf(C274760Aj1.LIZIZ(C917970Zt2.LJIIL.getValue().intValue(), C273340Agj.LIZ.getValue().intValue())));
            map3.put("check_alive_times", String.valueOf(this.E));
            map3.put("effective_times", String.valueOf(this.F));
            map3.put("first_effective_interval", String.valueOf(this.I));
            map3.put("replace_room_numbers", String.valueOf(this.G));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_check_alive_monitor", map3, C274780Aj3.class);
            ((ArrayList) list).clear();
            ((ArrayList) C274760Aj1.LIZJ).clear();
            C274760Aj1.LIZ = 0L;
            Disposable disposable = this.D;
            if (disposable != null && !disposable.isDisposed()) {
                this.D.dispose();
            }
            this.D = null;
            C279220AqD.LIZ().LIZIZ(null);
            UhdLoginManager.LIZ();
            C2273021DrF.b.getGlobalLiveLifecycle(2).onExit();
            ((LinkedHashMap) C1143804Sr.LIZ).clear();
            C1143804Sr.LIZIZ = false;
            ((LinkedHashMap) C04WL.LIZ).clear();
            C04WL.LIZIZ = false;
            ((LinkedHashMap) C1141604Rv.LIZ).clear();
            C1141604Rv.LIZIZ = false;
            ((LinkedHashMap) C1141804Rx.LIZ).clear();
            C1141804Rx.LIZIZ = false;
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            if (iLiveDouPlusService != null) {
                iLiveDouPlusService.onLivePagePause();
            }
            if (LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ()) {
                JatoOptDrawableCache.clearDrawableCache();
            }
            if (C461801kD.LIZ.booleanValue()) {
                ((ConcurrentHashMap) C461801kD.LIZIZ).clear();
            }
            C277860Ao1 c277860Ao1 = this.A.LJIILJJIL;
            c277860Ao1.LJFF = "";
            c277860Ao1.LIZIZ = "";
            c277860Ao1.LIZJ = "";
            c277860Ao1.LIZLLL = "";
            c277860Ao1.LJ = "";
            ViewPools.INSTANCE.forceRelease();
            if (C04L2.LIZ.getValue().booleanValue()) {
                ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).dismissAllWebDialogs(getActivity());
            }
            int i = C1155604Xf.LIZ;
            if (this.z.LIZJ() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                iPerformanceManager.removeNetworkObserver(this.B);
            }
            C1131504Ny.LIZLLL(this.x1);
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void jA(C04OO c04oo) {
        this.v4 = c04oo;
    }

    @Override // com.bytedance.android.livesdk.widget.OnDispatchTouchListener
    public void onDispatchEvent(MotionEvent motionEvent) {
        int i = C1155604Xf.LIZ;
    }

    @Override // X.InterfaceC282640Avj
    public final void rw(C273730AhM c273730AhM) {
        this.T2 = c273730AhM;
    }

    @Override // X.InterfaceC282640Avj
    public final void setNestedOutside(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC1117404In
    public final void Cg(String str) {
        this.C3 = str;
        this.v4.exitRoom();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
    public final JSONArray RM(long j) {
        return C461801kD.LIZ(j);
    }

    @Override // X.InterfaceC1117404In
    public final void e1(boolean z) {
        this.C5 = z;
        BW();
    }

    @Override // X.InterfaceC282640Avj
    public final void nc(final C04K2 c04k2) {
        this.w4 = new C04K2() { // from class: X.04K3
            @Override // X.C04K2
            public final /* synthetic */ void LJIILIIL() {
            }

            @Override // X.C04K2
            public final void LJFF() {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJFF();
                }
            }

            @Override // X.C04K2
            public final void LJI() {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJI();
                }
            }

            @Override // X.C04K2
            public final void LJII() {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJII();
                }
            }

            @Override // X.C04K2
            public final void LJIIIIZZ() {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIIIIZZ();
                }
            }

            @Override // X.C04K2
            public final void LJIIJJI() {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIIJJI();
                }
            }

            @Override // X.C04K2
            public final void LIZ(long j) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LIZ(j);
                }
            }

            @Override // X.C04K2
            public final void LIZLLL(boolean z) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LIZLLL(z);
                }
            }

            @Override // X.C04K2
            public final void LJIILL(long j) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIILL(j);
                }
            }

            @Override // X.C04K2
            public final void LJIILLIIL(Boolean bool) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIILLIIL(bool);
                }
            }

            @Override // X.C04K2
            public final void LJIIZILJ(String str) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIIZILJ(str);
                }
            }

            @Override // X.C04K2
            public final void LJIJ(Room room) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIJ(room);
                }
            }

            @Override // X.C04K2
            public final void onConfigurationChanged(Configuration configuration) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.onConfigurationChanged(configuration);
                }
            }

            @Override // X.C04K2
            public void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.onDispatchLiveRoomHostEvent(liveRoomHostEvent);
                }
            }

            @Override // X.C04K2
            public final void LJIJI(Room room) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIJI(room);
                }
                C271440Adf c271440Adf = this.LIZIZ;
                AbstractC272200Aet abstractC272200Aet = c271440Adf.P2;
                if (abstractC272200Aet != null && c271440Adf.p4 != null && abstractC272200Aet.LJIJI(c271440Adf.g5) != null) {
                    C271440Adf c271440Adf2 = this.LIZIZ;
                    if (c271440Adf2.P2.LJIJI(c271440Adf2.g5).replaceExtra != null) {
                        C271440Adf c271440Adf3 = this.LIZIZ;
                        if (c271440Adf3.P2.LJIJI(c271440Adf3.g5).replaceExtra.LIZIZ) {
                            this.LIZIZ.p4.b.setValue(Boolean.TRUE);
                            C271440Adf c271440Adf4 = this.LIZIZ;
                            c271440Adf4.P2.LJIJI(c271440Adf4.g5).replaceExtra.LIZIZ = false;
                        }
                    }
                }
            }

            @Override // X.C04K2
            public final void LIZIZ(int i, String str) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LIZIZ(i, str);
                }
            }

            @Override // X.C04K2
            public final void LIZJ(int i, String str) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LIZJ(i, str);
                }
            }

            @Override // X.C04K2
            public final void LJ(int i, String str) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJ(i, str);
                }
            }

            @Override // X.C04K2
            public final void LJIIIZ(View view, View view2) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIIIZ(view, view2);
                }
            }

            @Override // X.C04K2
            public final void LJIIJ(String str, String str2) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIIJ(str, str2);
                }
            }

            @Override // X.C04K2
            public final void LJIILJJIL(long j, EndReason endReason) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIILJJIL(j, endReason);
                }
            }

            @Override // X.C04K2
            public final void LJIJJ(long j, EndReason endReason) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIJJ(j, endReason);
                }
            }

            @Override // X.C04K2
            public final void LJIIL(boolean z, View view, View view2, View view3) {
                C04K2 c04k22 = c04k2;
                if (c04k22 != null) {
                    c04k22.LJIIL(z, view, view2, view3);
                }
            }
        };
    }

    @Override // X.InterfaceC282640Avj
    public final void tN(Room room) {
        AbstractC272200Aet abstractC272200Aet;
        if (room != null && (abstractC272200Aet = this.P2) != null) {
            abstractC272200Aet.LJJIZ(room.getId());
        }
    }

    @Override // X.InterfaceC273800AhT
    public final void AJ(C279300AqL c279300AqL) {
        InterfaceC272740Afl interfaceC272740Afl = this.P2;
        if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC273300Agf)) {
            ((InterfaceC273300Agf) interfaceC272740Afl).LJIILJJIL(c279300AqL);
        }
        wW(LoadMoreTrigger.DO_RETRY_LOAD_TRIGGER.getSource(), true);
    }

    public final void gW(InterfaceC275220Ajl interfaceC275220Ajl) {
        Fragment fragment = interfaceC275220Ajl.getFragment();
        if (fragment == null) {
            return;
        }
        Bundle arguments = fragment.getArguments();
        Bundle arguments2 = getArguments();
        if (arguments != null && arguments2 != null) {
            arguments.putInt("live.intent.extra.EXTRA_VR_GYRO_STATUS", arguments2.getInt("live.intent.extra.EXTRA_VR_GYRO_STATUS", -1));
        }
    }

    public final void oW(long j) {
        if (C273210AgW.LIZ.LIZ && j > 0) {
            C273210AgW.LIZ(true);
            this.x5.postDelayed(new Runnable() { // from class: X.0Afv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C273210AgW.LIZ(false);
                }
            }, j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        try {
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).reportMemoryWhenEnterLivePage(this, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.liv18", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        boolean z = false;
        if (getArguments() != null && getArguments().getBoolean("enter_from_dou_plus", false)) {
            z = true;
        }
        bundle.putBoolean("enter_from_dou_plus", z);
    }

    @Override // X.InterfaceC1117404In
    public final void playNext(boolean z) {
        if (this.v2.getCurrentItem() >= this.V2.getCount() - 1) {
            return;
        }
        LiveVerticalViewPager liveVerticalViewPager = this.v2;
        liveVerticalViewPager.LJJII(liveVerticalViewPager.getCurrentItem() + 1, true);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            currentFragment.getRealAction().setUserVisibleHint(z);
        }
    }

    public static void AV(Bundle bundle) {
        String pullStreamData = RoomBundleUtilsKt.getPullStreamData(bundle);
        String pullShareStreamUrl = RoomBundleUtilsKt.getPullShareStreamUrl(bundle);
        String string = bundle.getString("live.intent.extra.PULL_DEFAULT_RESOLUTION");
        String string2 = bundle.getString("live.intent.extra.PULL_STREAM_URL");
        String string3 = bundle.getString("live.intent.extra.PULL_SDK_PARAMS");
        if (!TextUtils.isEmpty(pullShareStreamUrl)) {
            pullStreamData = pullShareStreamUrl;
        }
        if ((!TextUtils.isEmpty(pullStreamData) && !TextUtils.isEmpty(string)) || (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3))) {
            bundle.putBoolean("live.intent.extra.EXTRA_LIVE_HAS_STREAM_ADDR", true);
        }
    }

    @Override // X.InterfaceC1117404In
    public final void Bi(FeedItem feedItem) {
        AbstractC272200Aet abstractC272200Aet;
        if (!this.c && (abstractC272200Aet = this.P2) != null && abstractC272200Aet.size() > 1) {
            if (feedItem.type == 22) {
                this.P2.LJJIJLIJ(feedItem);
                return;
            }
            if (feedItem.needLogWhenRemove && !TextUtils.isEmpty(feedItem.getFeedbackId())) {
                this.x4 = DrawToNextReason.FEEDBACK;
                this.y4 = feedItem.getFeedbackId();
                feedItem.needLogWhenRemove = false;
            }
            this.P2.LJJIL(feedItem);
        }
    }

    public final void FV(boolean z) {
        boolean z2;
        LiveVerticalViewPager liveVerticalViewPager;
        VerticalOverScrollBounceEffectDecorator verticalOverScrollBounceEffectDecorator = this.l4;
        if (verticalOverScrollBounceEffectDecorator != null) {
            if (z) {
                verticalOverScrollBounceEffectDecorator.setRefreshEnable(false);
            } else {
                if (this.e5 && (liveVerticalViewPager = this.v2) != null && liveVerticalViewPager.getCurrentItem() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                verticalOverScrollBounceEffectDecorator.setRefreshEnable(z2);
            }
        }
        LiveSwipeRefreshLayout liveSwipeRefreshLayout = this.d5;
        if (liveSwipeRefreshLayout != null) {
            if (z) {
                liveSwipeRefreshLayout.setEnabled(false);
            } else {
                liveSwipeRefreshLayout.setEnabled(false);
            }
        }
    }

    public final void fW(long... jArr) {
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            Room room = C273650AhE.LIZ.LIZ.get(j);
            if (room != null) {
                arrayList.add(room);
            }
        }
        if (Lists.isEmpty(arrayList)) {
            return;
        }
        this.P2.LJIJJ(arrayList);
        this.u4.LIZ = this.P2;
    }

    public final long getRoomId(Bundle bundle) throws NumberFormatException {
        long j = 0;
        if (bundle.getLong("live.intent.extra.ROOM_ID", 0L) > 0) {
            return bundle.getLong("live.intent.extra.ROOM_ID");
        }
        if (TextUtils.isEmpty(bundle.getString("live.intent.extra.ROOM_ID", ""))) {
            return 0L;
        }
        try {
            j = Long.parseLong(bundle.getString("live.intent.extra.ROOM_ID"));
            return j;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.liv18", "groid", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return j;
        }
    }

    public final void hW(int i) {
        IHostBusiness iHostBusiness;
        if (C273100AgL.LIZ.getValue().booleanValue() && (iHostBusiness = this.u1) != null && iHostBusiness.getReRankWebcastService() != null && this.u1.getReRankWebcastService().getDelegate() != null) {
            this.u1.getReRankWebcastService().getDelegate().onRecordAttachedViewHolder(i);
        }
    }

    @Override // X.C04OQ
    public final IRoom uF(int i) {
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null && this.P2.LJJIIJ().size() > i && i >= 0) {
            return this.P2.LJJIIJ().get(i);
        }
        return null;
    }

    public final void wV(InterfaceC275220Ajl interfaceC275220Ajl) {
        if (interfaceC275220Ajl != null && interfaceC275220Ajl.getFragment() != null && interfaceC275220Ajl.getFragment().getArguments() != null) {
            interfaceC275220Ajl.getFragment().getArguments().putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", this.f5);
            interfaceC275220Ajl.getFragment().getArguments().putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_slide");
        }
    }

    public final void yW(int i) {
        if (this.v2 == null) {
            return;
        }
        int iLIZJ = this.N.LIZJ();
        boolean zLIZIZ = this.N.LIZIZ();
        boolean zLJ = this.N.LJ();
        if (i == 0 && !zLIZIZ) {
            if (zLJ) {
                ToastUtil.bottomToastBySdk("已完成加载,下滑切换直播间。", 1000);
            }
        } else {
            if (iLIZJ > 0) {
                LiveVerticalViewPager liveVerticalViewPager = this.v2;
                liveVerticalViewPager.M = false;
                liveVerticalViewPager.p4 = iLIZJ;
                liveVerticalViewPager.LJJIII(i + 1, true, false, 0);
                liveVerticalViewPager.p4 = 0;
                return;
            }
            this.v2.LJJII(i + 1, true);
        }
    }

    public final void ZV(int i) {
        int size;
        long jIndexOf;
        if (getActivity() != null) {
            getActivity().getIntent().putExtra("has_page_slide", true);
        }
        if (!(getActivity() instanceof InterfaceC273810AhU)) {
            return;
        }
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet instanceof C278660ApJ) {
            size = abstractC272200Aet.size();
            jIndexOf = ((C278660ApJ) this.P2).LJJJI(i);
        } else {
            if (abstractC272200Aet.LJJIIJ() != null) {
                size = this.P2.LJJIIJ().size();
            } else {
                size = 0;
            }
            if (this.P2.LJJIIJ() != null) {
                jIndexOf = this.P2.LJJIIJ().indexOf(Integer.valueOf(i));
            } else {
                jIndexOf = 0;
            }
        }
        if (i >= 0 && size > i && jIndexOf != 0 && (getActivity() instanceof InterfaceC273810AhU)) {
            ((InterfaceC273810AhU) getActivity()).LIZ();
        }
    }

    public final void cW(String str) {
        if (C275330Ajw.LIZ.getValue().LJII()) {
            Task.callInBackground(new ACallableS2S1100000_6(this, str, 0));
            return;
        }
        if (TextUtils.equals(this.L0, "live_cover") && TextUtils.equals(this.P0, "homepage_follow")) {
            return;
        }
        LiveInnerFeedHelper liveInnerFeedHelper = this.H1;
        C275750Akc callBack = this.P1;
        liveInnerFeedHelper.getClass();
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!liveInnerFeedHelper.LJI) {
            liveInnerFeedHelper.LJI = true;
            IHostCheckLive iHostCheckLiveLIZLLL = liveInnerFeedHelper.LIZLLL();
            if (iHostCheckLiveLIZLLL != null) {
                iHostCheckLiveLIZLLL.registerCallback("inner_draw", callBack);
            }
        }
        QmiHandler.removeCallbacks2(this.x5, this.L1);
        this.x5.postDelayed(this.L1, r5.getValue().getHttpRequestDelayTime() * 1000);
    }

    @Override // X.InterfaceC282640Avj
    public final void gi(String str) {
        List<Room> listLJJIIJ;
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet == null || this.v2 == null || (listLJJIIJ = abstractC272200Aet.LJJIIJ()) == null) {
            return;
        }
        if (listLJJIIJ.size() > 0 && listLJJIIJ.get(0) != null && TextUtils.equals(listLJJIIJ.get(0).getIdStr(), str)) {
            this.v2.setCurrentItem(0);
            return;
        }
        for (int i = 0; i < listLJJIIJ.size(); i++) {
            if (listLJJIIJ.get(i) != null && TextUtils.equals(listLJJIIJ.get(0).getIdStr(), str)) {
                this.v2.setCurrentItem(i);
                return;
            }
        }
    }

    public final void kW(final long j) {
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null) {
            final AtomicInteger atomicInteger = new AtomicInteger(-1);
            ArrayList arrayList = new ArrayList(this.P2.LJJIIJ());
            Observable.fromIterable(arrayList).filter(new Predicate() { // from class: X.0Afh
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    C271440Adf c271440Adf = this.a;
                    AtomicInteger atomicInteger2 = atomicInteger;
                    long j2 = j;
                    int i = C271440Adf.J5;
                    c271440Adf.getClass();
                    atomicInteger2.getAndIncrement();
                    if (((Room) obj).getId() == j2 && atomicInteger2.get() > c271440Adf.g5) {
                        return true;
                    }
                    return false;
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS272S0200000_6(this, arrayList, 11), new AConsumerS176S0000000_6(8));
        }
    }

    public final void lW(String showType) {
        int count;
        int currentItem;
        long jLIZJ;
        C274650Aiq c274650Aiq = this.V2;
        if (c274650Aiq != null) {
            count = c274650Aiq.getCount();
        } else {
            count = 0;
        }
        LiveVerticalViewPager liveVerticalViewPager = this.v2;
        if (liveVerticalViewPager != null) {
            currentItem = liveVerticalViewPager.getCurrentItem();
        } else {
            currentItem = -1;
        }
        C277840Anz c277840Anz = C277830Any.LIZ;
        Intrinsics.checkNotNullParameter(showType, "showType");
        C277830Any.LIZJ = showType;
        InterfaceC272740Afl interfaceC272740Afl = this.P2;
        if ((interfaceC272740Afl instanceof ILiveRoomPersonalizedBackup) && ((ILiveRoomPersonalizedBackup) interfaceC272740Afl).getPersonalizedContext() != null) {
            jLIZJ = ((ILiveRoomPersonalizedBackup) this.P2).getPersonalizedContext().LIZJ();
        } else {
            jLIZJ = -1;
        }
        C277830Any.LJIIJJI(count, jLIZJ, showType, currentItem, this.mStatusActive, this.V0);
        int i = C1155604Xf.LIZ;
    }

    @Override // X.InterfaceC1117404In
    public final void oS(Room room) {
        if (C284470Ayg.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInteractionLayerShow, roomId: ");
            sb.append(room.getId());
            C284470Ayg.LJI(StringBuilderCache.release(sb));
            C274650Aiq c274650Aiq = this.V2;
            if (c274650Aiq != null) {
                int count = c274650Aiq.getCount();
                int i = this.g5 + 1;
                if (i < count) {
                    this.j5 = i;
                    InterfaceC275220Ajl interfaceC275220AjlLJJII = this.V2.LJJII(i);
                    if (interfaceC275220AjlLJJII != null) {
                        C284470Ayg.LJI("start prefetch room");
                        this.j5 = -1;
                        interfaceC275220AjlLJJII.getRealAction().preFetchRoomInfo(false);
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC282640Avj
    public final void stopRoom(String str) {
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            if (!TextUtils.equals(str, "previewLiveMixScrollPART") && !TextUtils.equals(str, "previewLiveMixScrollCONTINUE") && !TextUtils.equals(str, "previewLiveMixScrollFULL")) {
                currentFragment.stopRoom(str);
                return;
            }
            switch (str.hashCode()) {
                case -786553476:
                    if (str.equals("previewLiveMixScrollCONTINUE") && TextUtils.equals(this.v5, this.t5)) {
                        this.v5 = this.u5;
                        currentFragment.stopRoom(str);
                        break;
                    }
                    break;
                case -611330588:
                    if (str.equals("previewLiveMixScrollFULL") && TextUtils.equals(this.v5, this.s5)) {
                        this.v5 = this.u5;
                        currentFragment.stopRoom(str);
                        break;
                    }
                    break;
                case -611051704:
                    if (str.equals("previewLiveMixScrollPART") && TextUtils.equals(this.v5, this.s5)) {
                        this.v5 = this.t5;
                        currentFragment.stopRoom(str);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uW(com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource r5) {
        /*
            r4 = this;
            X.06XA r0 = X.C06XA.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lf
            return
        Lf:
            X.06Na r1 = r4.C2
            if (r1 == 0) goto L18
            android.widget.FrameLayout r0 = r4.y2
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r0, r1)
        L18:
            android.content.Context r1 = r4.getContext()
            if (r1 == 0) goto Lbb
            boolean r0 = X.C274600Ail.LJ()
            if (r0 == 0) goto Lda
            X.06Nd r2 = new X.06Nd
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager r0 = r4.v2
            r2.<init>(r1, r0)
            android.content.Context r1 = X.C1621630sBy.LJI()
            r0 = 1096810496(0x41600000, float:14.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r2.LJFF(r0)
            r0 = -1
            r2.setRepeatCount(r0)
            X.0AiF r0 = new X.0AiF
            r0.<init>()
            r2.setAnimatorListener(r0)
            r4.C2 = r2
        L47:
            boolean r0 = X.C274600Ail.LJ()
            java.lang.String r2 = "images/"
            if (r0 == 0) goto Ld1
            X.06Na r1 = r4.C2
            java.lang.String r0 = "Gesture_SlideUp_Op_No_Fade_Out.json"
            r1.LIZJ(r0, r2)
        L56:
            X.06Na r1 = r4.C2
            r0 = 2131865454(0x7f11af6e, float:1.9364894E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setDestText(r0)
            com.bytedance.android.livesdk.live.LiveInnerCommonController r0 = r4.Q4
            com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy r3 = r0.LIZ()
            com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource r0 = com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource.STRATEGY_TRIGGER
            if (r5 != r0) goto Lbe
            X.09mk r0 = r3.LJIILJJIL
            r2 = 0
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.d
        L73:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lbe
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C274600Ail.LJII
            if (r0 == 0) goto L82
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r0, r2)
            X.C274600Ail.LJII = r2
        L82:
            X.06Na r1 = r4.C2
            X.09mk r0 = r3.LJIILJJIL
            if (r0 == 0) goto L8a
            java.lang.String r2 = r0.d
        L8a:
            r1.setDestText(r2)
        L8d:
            X.06Na r0 = r4.C2
            r0.LIZLLL()
            X.06Na r1 = r4.C2
            X.0Afn r0 = new X.0Afn
            r0.<init>()
            r1.setClickListener(r0)
            android.widget.FrameLayout r1 = r4.y2
            X.06Na r0 = r4.C2
            r1.addView(r0)
            X.06qT r0 = X.C1774606qT.LIZIZ()
            r0.LIZ()
            java.lang.String r1 = r4.HV()
            java.lang.String r0 = r4.IV()
            X.C274600Ail.LJII(r1, r0, r5)
            r0 = 1
            r4.b5 = r0
            r4.FV(r0)
        Lbb:
            return
        Lbc:
            r0 = r2
            goto L73
        Lbe:
            boolean r0 = X.C274600Ail.LJ()
            if (r0 == 0) goto L8d
            X.06Na r1 = r4.C2
            r0 = 2131865456(0x7f11af70, float:1.9364898E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setDestText(r0)
            goto L8d
        Ld1:
            X.06Na r1 = r4.C2
            java.lang.String r0 = "Gesture_SlideUp.json"
            r1.LIZJ(r0, r2)
            goto L56
        Lda:
            X.06Na r0 = new X.06Na
            r0.<init>(r1)
            r4.C2 = r0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.uW(com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void AW(Map map) {
        InterfaceC912590ZkM featureManager;
        C461801kD.LIZIZ(map);
        if (ServiceManager.getService(IFeatureService.class) != null && (featureManager = ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager()) != null) {
            LongSparseArray longSparseArray = (LongSparseArray) featureManager.getFeature("live_room_type", new LongSparseArray());
            LongSparseArray longSparseArray2 = (LongSparseArray) featureManager.getFeature("room_tag_array_level1", new LongSparseArray());
            LongSparseArray longSparseArray3 = (LongSparseArray) featureManager.getFeature("room_tag_array_level2", new LongSparseArray());
            LongSparseArray longSparseArray4 = (LongSparseArray) featureManager.getFeature("room_tag_array_level3", new LongSparseArray());
            for (Map.Entry entry : map.entrySet()) {
                ArrayList arrayList = new ArrayList();
                if (((C361801Lx) entry.getValue()).LIZ() != null) {
                    for (C01M0 c01m0 : ((C361801Lx) entry.getValue()).LIZ()) {
                        arrayList.add(Long.valueOf(c01m0.LIZJ()));
                        String strValueOf = String.valueOf(c01m0.LIZ());
                        strValueOf.getClass();
                        switch (strValueOf.hashCode()) {
                            case 49:
                                if (strValueOf.equals(ProfileManager.VERSION)) {
                                    longSparseArray2.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                if (strValueOf.equals("2")) {
                                    longSparseArray3.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                            case 51:
                                if (strValueOf.equals("3")) {
                                    longSparseArray4.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                longSparseArray.put(((Long) entry.getKey()).longValue(), TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
            }
            FeatureType featureType = FeatureType.MONITOR;
            featureManager.LJIILL("live_room_type", longSparseArray, featureType);
            featureManager.LJIILL("room_tag_array_level1", longSparseArray2, featureType);
            featureManager.LJIILL("room_tag_array_level2", longSparseArray3, featureType);
            featureManager.LJIILL("room_tag_array_level3", longSparseArray4, featureType);
        }
    }

    public static void PV(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        pW();
        if (!C278020AoH.LJIILL().LJIIJ(bundle.getLong("live.intent.extra.ROOM_ID"), bundle)) {
            return;
        }
        boolean z = bundle.getBoolean("enter_from_effect_ad", false);
        boolean z2 = bundle.getBoolean("enter_from_dou_plus", false);
        Serializable serializable = bundle.getSerializable("live_effect_ad_log_extra_map");
        Serializable serializable2 = bundle.getSerializable("live_douplus_log_extra");
        if (serializable instanceof HashMap) {
            HashMap map = (HashMap) serializable;
            LiveAdLog.inst().setIesKey(C277080Aml.LIZJ((String) map.get("log_extra"), (String) map.get("value")));
            LiveAdLog.inst().setAdExtraData(C277080Aml.LIZIZ(map));
            LiveAdLog.inst().setIsOtherChannel((String) map.get("is_other_channel"));
            LiveAdLog.inst().setAdId((String) map.get("ad_id"));
        }
        if (serializable2 instanceof HashMap) {
            HashMap map2 = (HashMap) serializable2;
            LiveAdLog.inst().setIesKey(C277080Aml.LIZJ((String) map2.get("log_extra"), (String) map2.get("value")));
            LiveAdLog.inst().setAdExtraData(C277080Aml.LIZIZ(map2));
            LiveAdLog.inst().setIsOtherChannel((String) map2.get("is_other_channel"));
            LiveAdLog.inst().setAdId((String) map2.get("ad_id"));
        }
        String string = bundle.getString("IESLiveEffectAdTrackExtraServiceKey");
        if (!TextUtils.isEmpty(string)) {
            LiveAdLog.inst().setIesKey(string);
        }
        String string2 = bundle.getString("enter_from_ad_type");
        if (!TextUtils.isEmpty(string2)) {
            LiveAdLog.inst().setIsEnterFromAdType(string2);
        }
        String string3 = bundle.getString("ad_enter_method");
        if (!TextUtils.isEmpty(string3)) {
            LiveAdLog.inst().setAdEnterMethod(string3);
        }
        if (z) {
            LiveAdLog.inst().setIsOtherChannel("effective_ad");
        } else if (z2) {
            LiveAdLog.inst().setIsOtherChannel("dou_plus");
        }
        String string4 = bundle.getString("is_other_channel");
        if (!TextUtils.isEmpty(string4)) {
            LiveAdLog.inst().setIsOtherChannel(string4);
        }
        boolean z3 = bundle.getBoolean("is_ad_coin", false);
        String string5 = bundle.getString("extra_adx_coin_task_info");
        LiveAdLog.inst().setAdxCoinLiveRoom(z3);
        LiveAdLog.inst().setAdxCoinTaskInfo(string5);
    }

    public static void UV(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        HashMap map = new HashMap();
        map.put("delay_status", str);
        C274490Aia c274490Aia = C274490Aia.LIZ;
        if (c274490Aia.getValue().intValue() != 0 && ServiceManager.getService(IFeatureService.class) != null) {
            InterfaceC912590ZkM featureManager = ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager();
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) featureManager.getFeature("ai_engine_ready", bool)).booleanValue();
            Boolean bool2 = Boolean.TRUE;
            boolean zBooleanValue2 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_result_empty", bool2)).booleanValue();
            boolean zBooleanValue3 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_same_room", bool)).booleanValue();
            boolean zBooleanValue4 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_will_slide", bool2)).booleanValue();
            LoadMoreConfig loadMoreConfig = LoadMoreConfig.INSTANCE;
            if (loadMoreConfig.isLoadMoreInhibitionDelayP1Widget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_1", bool)).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (loadMoreConfig.isLoadMoreInhibitionDelayP2Widget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_2", bool)).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (loadMoreConfig.isLoadMoreInhibitionDelayAllWidget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_3", bool)).booleanValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (loadMoreConfig.isLoadMoreInhibitionDelayNextRoom() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_4", bool)).booleanValue()) {
                z4 = true;
            } else {
                z4 = false;
            }
            String str2 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("ai_engine_ready", obj);
            if (!zBooleanValue2) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("predict_result_empty", obj2);
            if (!zBooleanValue3) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("is_same_room", obj3);
            if (!zBooleanValue4) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("will_slide", obj4);
            if (!z) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            map.put("delay_type_1", obj5);
            if (!z2) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            map.put("delay_type_2", obj6);
            if (!z3) {
                obj7 = "0";
            } else {
                obj7 = ProfileManager.VERSION;
            }
            map.put("delay_type_3", obj7);
            if (!z4) {
                str2 = "0";
            }
            map.put("delay_type_4", str2);
            map.put("live_load_more_inhibition_setting", LIVE_LOAD_MORE_INHIBITION.INSTANCE.getValue().toString());
            map.put("live_ai_load_more_inhibition_setting", c274490Aia.getValue().toString());
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_load_more_inhibition", map, C274780Aj3.class, Room.class);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00d1 -> B:31:0x007d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dW(int r11) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.dW(int):void");
    }

    @Override // X.InterfaceC282640Avj
    public final void e7(String str) throws JSONException {
        Bundle arguments;
        LiveRoomState curState;
        LiveRoomState liveRoomState;
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        C776440URb c776440URb = this.R;
        if (c776440URb != null && c776440URb.Yb()) {
            if (currentFragment != null) {
                currentFragment.startRoom();
                return;
            } else {
                zW();
                return;
            }
        }
        if (currentFragment == null) {
            return;
        }
        if (currentFragment.getRealAction() != null && ((curState = currentFragment.getRealAction().getCurState()) == (liveRoomState = LiveRoomState.LIVE_STARTED) || curState == LiveRoomState.DETACHED)) {
            currentFragment.getRealAction().initLogger(currentFragment.getFragment().getArguments());
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                RV(RoomBundleUtilsKt.getEnterLiveExtra(arguments2), arguments2.getString("live.intent.extra.ENTER_LIVE_SOURCE"));
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter != null) {
                    filter.put("action_type", str);
                }
                C271630Ady c271630Ady = this.F4;
                if (c271630Ady != null) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c271630Ady.LJI = str;
                }
                if (curState == liveRoomState) {
                    return;
                }
            }
        }
        if (this.q4) {
            this.q4 = false;
            zW();
            return;
        }
        if (C273450Agu.LIZ.getValue().booleanValue() && (arguments = currentFragment.getFragment().getArguments()) != null && arguments.getBoolean("enter_from_detail_live")) {
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(arguments);
            if (enterLiveExtra != null) {
                String string = enterLiveExtra.getString("enter_method");
                if (!TextUtils.isEmpty(string)) {
                    filter2.put("enter_method", string);
                }
            }
        }
        if (TextUtils.equals(str, "click")) {
            currentFragment.startRoom();
            return;
        }
        C275350Ajy c275350Ajy = this.b4;
        if (c275350Ajy == null) {
            return;
        }
        if (C273490Agy.LIZ.getValue().booleanValue() && (currentFragment instanceof LivePlayFragment)) {
            LivePlayFragment livePlayFragment = (LivePlayFragment) currentFragment;
            if (livePlayFragment.getRoomSession() != null) {
                livePlayFragment.getRoomSession().LLIIIILZ = true;
            }
        }
        if (c275350Ajy.LJIIL()) {
            currentFragment.getRealAction().onSelected(true);
        }
        c275350Ajy.LIZJ(c275350Ajy.i, currentFragment, 0L);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z;
        int i;
        OverScrollFooterView overScrollFooterView;
        boolean z2;
        C0B2A c0b2a;
        C0B2A c0b2a2;
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        if (context == null) {
            context = C1621630sBy.LJI();
        }
        if (context != null) {
            this.o3 = OrientationUtils.LJIIJ(context, configuration);
        } else {
            if (configuration.orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            this.o3 = z;
        }
        LiveVerticalViewPager liveVerticalViewPager = this.v2;
        if (liveVerticalViewPager != null) {
            liveVerticalViewPager.setIsPortrait(!this.o3);
        }
        BW();
        if (this.x2 != null && (c0b2a2 = this.H2) != null) {
            c0b2a2.LJIIIZ(this.o3);
        }
        if (C274600Ail.LJ()) {
            OV();
        }
        FV(this.o3);
        if (getActivity() != null && (c0b2a = this.H2) != null) {
            c0b2a.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(getActivity()), configuration);
        }
        C04K2 c04k2 = this.w4;
        if (c04k2 != null) {
            c04k2.onConfigurationChanged(configuration);
        }
        if (configuration.orientation == 2) {
            i = 1;
        } else {
            i = 0;
        }
        C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
        if (c281190AtOLIZLLL != null) {
            c281190AtOLIZLLL.e = i;
        }
        if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
            this.u = false;
            if (configuration.orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            LiveInnerFeedHelper liveInnerFeedHelper = this.H1;
            liveInnerFeedHelper.LJFF = z2;
            if (z2) {
                QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILIIL);
                QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILJJIL);
                if (!this.o5) {
                    InterfaceC272740Afl interfaceC272740Afl = this.P2;
                    if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC272870Afy)) {
                        InterfaceC272870Afy interfaceC272870Afy = (InterfaceC272870Afy) interfaceC272740Afl;
                        if (C279790Ar8.Zk1(HV(), IV())) {
                            Pair<C279790Ar8, Disposable> pairDl1 = C279790Ar8.dl1(interfaceC272870Afy, new InterfaceC279540Aqj() { // from class: X.0Aex
                                @Override // X.InterfaceC279540Aqj
                                public final int getCurrentIndex() {
                                    return this.LIZ.v2.getCurrentItem();
                                }

                                @Override // X.InterfaceC279540Aqj
                                public final long LIZIZ() {
                                    RoomContext roomContextVo1 = RoomContext.vo1();
                                    if (roomContextVo1 != null) {
                                        return roomContextVo1.getRoom().getValue().getRoomId();
                                    }
                                    return -1000L;
                                }
                            });
                            C279790Ar8 first = pairDl1.getFirst();
                            this.v = first;
                            Disposable disposableSubscribe = first.fl1().onValueChanged().subscribe(new AConsumerS94S0100000_6(this, 302));
                            interfaceC272870Afy.LIZLLL(this.v2.getCurrentItem(), this.v);
                            LiveVerticalViewPager viewPager = this.v2;
                            C279790Ar8 c279790Ar8 = this.v;
                            c279790Ar8.getClass();
                            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                            viewPager.setTouchInterceptListener(new C277800Anv(viewPager, c279790Ar8));
                            this.v2.setIsLandSlideEnable(true);
                            CompositeDisposable compositeDisposable = new CompositeDisposable();
                            this.w = compositeDisposable;
                            compositeDisposable.add(pairDl1.getSecond());
                            this.w.add(disposableSubscribe);
                        }
                    }
                }
            } else {
                liveInnerFeedHelper.LJIIIIZZ();
            }
            CV();
        }
        VerticalOverScrollBounceEffectDecorator verticalOverScrollBounceEffectDecorator = this.l4;
        C274880AjD c274880AjD = C272560AfT.LIZ;
        if (verticalOverScrollBounceEffectDecorator != null) {
            View footerView = verticalOverScrollBounceEffectDecorator.getFooterView();
            if ((footerView instanceof OverScrollFooterView) && (overScrollFooterView = (OverScrollFooterView) footerView) != null) {
                overScrollFooterView.setLoading(false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) throws JSONException {
        View view;
        long j;
        Bundle enterLiveExtra;
        super.onActivityCreated(bundle);
        int strategy = WidgetFrameworkOptHelper.getStrategy();
        if (strategy == 0) {
            this.n5 = WidgetFrameworkOptHelper.LJFF();
        } else if (strategy == 1) {
            WidgetFrameworkOptHelper.LJFF();
        } else if (strategy == 2) {
            C274470AiY.LIZ();
        } else if (strategy == 3) {
            WidgetFrameworkOptHelper.LJFF();
        }
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).setIsAnchor(false);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).setIsLive(false);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).startTimerMonitor(hashCode());
        if (PlatformExpUtils.LIZIZ()) {
            ((ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class)).launch(hashCode());
        }
        ClearScreenUtils.LJIIZILJ(false);
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().setSoftInputMode(48);
            int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = getArguments().getInt("live.intent.extra.SCREEN_ORIENTATION", OrientationUtils.LIZIZ());
            if (PadConfigUtils.LIZJ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(getActivity(), iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation);
            }
            if (getArguments() != null && getActivity() != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(getArguments())) != null && (enterLiveExtra.getInt("live.intent.extra.ITEM_TYPE", -1) == 14 || enterLiveExtra.getInt("live.intent.extra.ITEM_TYPE", -1) == 15)) {
                iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(getActivity());
            }
            boolean zLJ = OrientationUtils.LJ(iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation);
            this.o3 = zLJ;
            LiveVerticalViewPager liveVerticalViewPager = this.v2;
            if (liveVerticalViewPager != null) {
                liveVerticalViewPager.setIsPortrait(!zLJ);
            }
            BW();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getActivity().getWindow(), 128);
            new C280640AsV(getActivity());
        }
        if (bundle != null && getArguments() != null) {
            getArguments().putBoolean("enter_from_dou_plus", bundle.getBoolean("enter_from_dou_plus", false));
        }
        MV(getArguments());
        this.H1.LJII(this.P0, this.L0);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("is_from_longer_video_horizontal", this.o5);
        bundle2.putString("enter_method", this.L0);
        bundle2.putString("enter_from_merge", this.P0);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onEnterRoom(bundle2);
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet instanceof DrawRoomListProvider) {
            LiveInnerFeedHelper liveInnerFeedHelper = this.H1;
            DrawRoomListProvider listProvider = (DrawRoomListProvider) abstractC272200Aet;
            liveInnerFeedHelper.getClass();
            Intrinsics.checkNotNullParameter(listProvider, "listProvider");
            liveInnerFeedHelper.LJIIIZ = listProvider;
        }
        if (!this.e && (this.P2 instanceof DrawRoomListProvider)) {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (iFeatureService != null && iStrategyService != null && iFeatureService.getFeatureManager() != null) {
                String str = (String) iStrategyService.getFactor("feed_refresh_eventlist", "", true, true).getValue();
                int iIntValue = ((Integer) iStrategyService.getFactor("feed_refresh_duration", (String) 30000, false, true).getValue()).intValue();
                if (str != null) {
                    this.n4 = new C274110Ahy(this, str, iIntValue);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    iFeatureService.getFeatureManager().LJIIL(str, this.n4);
                    iFeatureService.getFeatureManager().LJIILLIIL(this.n4, arrayList);
                }
            }
        }
        if (this.H2 != null) {
            if (getArguments() != null) {
                j = getArguments().getLong("live.intent.extra.ROOM_ID");
            } else {
                j = 0;
            }
            this.H2.LIZLLL(j);
        }
        if (ServiceManager.getService(ILiveSdkProjectModeService.class) != null) {
            ((ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class)).initUgDebugTools(getContext().getApplicationContext(), getArguments());
        }
        if (ServiceManager.getService(IRoomStateService.class) != null) {
            ((IRoomStateService) ServiceManager.getService(IRoomStateService.class)).onEnterRoom(getContext());
        }
        if (C1126204Lx.LIZ.getValue().booleanValue()) {
            IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
            if (iAcceleratedService != null) {
                iAcceleratedService.getGlobalLiveLifecycle(1).onExit();
            }
        } else {
            if (C04SD.LIZ("widget_preload") && C274420AiT.LIZ.getValue().booleanValue()) {
                if (ServiceManager.getService(ISummerService.class) != null) {
                    ALogger.i("BDLog", "LiveRoomFragment Async cancelTask");
                    ((ISummerService) ServiceManager.getService(ISummerService.class)).cancelTask(1);
                } else {
                    ALogger.e("BDLog", "LiveRoomFragment Async cancelTask failed");
                }
            }
            if (C274430AiU.LIZ.getValue().booleanValue()) {
                if (ServiceManager.getService(ISummerService.class) != null) {
                    ALogger.i("BDLog", "LiveRoomFragment Sync cancelTask");
                    ((ISummerService) ServiceManager.getService(ISummerService.class)).cancelTask(2);
                } else {
                    ALogger.e("BDLog", "LiveRoomFragment Sync cancelTask failed");
                }
            }
            if (C04SD.LIZ("assets_preload") && C273460Agv.LIZ.getValue().booleanValue()) {
                if (ServiceManager.getService(ISummerService.class) != null) {
                    ALogger.i("BDLog", "LiveRoomFragment Sync cancelTask");
                    ((ISummerService) ServiceManager.getService(ISummerService.class)).cancelTask(4);
                } else {
                    ALogger.e("BDLog", "LiveRoomFragment Sync cancelTask failed");
                }
            }
        }
        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).registerPushPermissionGuideTrigger(this);
        if (!C04OR.LIZ.getValue().LJI) {
            this.h = RecyclableWidgetManager.GV(this, getView());
            this.h.load(new PixShakeHandleWidget());
        }
        if (this.M4) {
            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).setSearchScrollPagingEnabled(getActivity(), false);
        }
        if (C273420Agr.LIZ.getValue().booleanValue() && (view = getView()) != null) {
            C1614630s0g.LIZ(view.getRootView());
        }
        this.x = new C281200AtP();
        this.S = new C275360Ajz();
        C275860Akn c275860Akn = this.V;
        if (c275860Akn != null && c275860Akn.LIZ()) {
            C278300Aoj c278300Aoj = new C278300Aoj();
            this.U = c278300Aoj;
            c278300Aoj.LIZIZ = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            c278300Aoj.LIZJ = new C278370Aoq(c278300Aoj.LIZIZ);
        }
        C279790Ar8.hl1(this);
        if (!this.o5) {
            C279800Ar9.Zk1(this, getArguments(), this.f1353t, new C273700AhJ());
        }
        C281230AtS.LLFFF(getActivity());
        if (ServiceManager.getService(IRoomService.class) != null) {
            ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).onRoomFragmentCreate(getContext());
        }
    }

    @Override // X.InterfaceC1117404In
    public final void Y6(C285720B1r c285720B1r) {
        Bundle bundleLIZ;
        int i;
        boolean z;
        this.R4.LIZIZ(-1);
        c285720B1r.LIZLLL.putLong("live.intent.extra.ENTER_LIVE_TIME", this.X4);
        c285720B1r.LIZLLL.putString("live.intent.extra.WINDOW_MODE", "full_screen");
        c285720B1r.LIZLLL.putBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", c285720B1r.LJ);
        if (c285720B1r.LJ && C278500Ap3.LIZ.getValue().LIZ()) {
            Lazy lazy = LiveBackRoomStackManager.LIZ;
            bundleLIZ = C072Y.LIZIZ(LiveBackRoomStackManager.LIZLLL(getActivity()).LIZ(), c285720B1r.LIZ, c285720B1r.LIZIZ, c285720B1r.LIZLLL);
        } else {
            getContext();
            bundleLIZ = C072Y.LIZ(c285720B1r.LIZ, c285720B1r.LIZIZ, c285720B1r.LIZLLL);
        }
        bundleLIZ.putString("extra_live_enter_room_handle_schema", c285720B1r.LIZLLL.getString("extra_live_enter_room_handle_schema"));
        Bundle bundle = bundleLIZ.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        int iLIZIZ = 0;
        if (!C278500Ap3.LIZ.getValue().LIZ()) {
            if (bundle != null && getArguments() != null) {
                bundle.putBoolean("live.intent.extra.IS_MULTI", getArguments().getBoolean("live.intent.extra.IS_MULTI", false));
                bundle.putInt("live.intent.extra.POSITION", this.v2.getCurrentItem());
            }
            Bundle bundle2 = c285720B1r.LIZLLL;
            if (bundle2 != null) {
                z = bundle2.getBoolean("live.intent.extra.EXTRA_FLAG_FROM_NEW_AB_OF_BACK_PRE_ROOM");
            } else {
                z = false;
            }
            if (!c285720B1r.LJ && this.v2.getAdapter().getCount() > 1) {
                C278480Ap1.LIZ = this.P2;
            } else if (!z) {
                C278480Ap1.LIZ = null;
            }
        }
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        bundleLIZ.putInt("orientation", c285720B1r.LIZLLL.getInt("orientation", 0));
        if (currentFragment != null && currentFragment.getFragment() != null) {
            long j = currentFragment.getFragment().getArguments().getLong("live.intent.extra.ROOM_ID", 0L);
            if (j != 0) {
                bundleLIZ.putLong("live.intent.extra.FROM_ROOM_ID", j);
            }
            Object obj = currentFragment.getFragment().getArguments().get("live.intent.extra.USER_ID");
            if (obj != null && bundleLIZ.get("live.intent.extra.USER_ID") == null) {
                bundleLIZ.putString("live.intent.extra.USER_ID", String.valueOf(obj));
            }
            bundleLIZ.putString("enter_live_from_page", currentFragment.getFragment().getArguments().getString("enter_live_from_page"));
        }
        this.z4 = true;
        Bundle bundle3 = c285720B1r.LIZLLL;
        if (c285720B1r.LJII) {
            bundleLIZ.putBoolean("live.intent.extra.FORCE_NEW_ACTIVITY_WHEN_JUMP_ROOM", true);
        }
        long j2 = bundle3.getLong("live.intent.extra.latest_watch_time", 0L);
        if (j2 != 0) {
            bundleLIZ.putLong("live.intent.extra.latest_watch_time", j2);
            bundle3.remove("live.intent.extra.latest_watch_time");
        }
        if (bundle3.getBoolean("is_mic_room_refresh", false)) {
            bundleLIZ.putBoolean("is_mic_room_refresh", true);
        }
        if (bundle3.getBoolean("mic_room_block", false)) {
            bundleLIZ.putBoolean("mic_room_block", true);
        }
        if (bundle3.getBoolean("live.intent.extra.IS_LOYAL_AUDIENCE", false)) {
            bundleLIZ.putBoolean("live.intent.extra.IS_LOYAL_AUDIENCE", true);
        }
        if (bundle3.getBoolean("from_mic_room", false)) {
            bundleLIZ.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
        }
        long j3 = bundle3.getLong("mic_room_pre_pull_room_id", 0L);
        if (j3 != 0) {
            bundleLIZ.putLong("mic_room_pre_pull_room_id", j3);
        }
        String pullStreamData = RoomBundleUtilsKt.getPullStreamData(bundle3);
        if (pullStreamData != null) {
            bundleLIZ.putString("live.intent.extra.PULL_STREAM_DATA", pullStreamData);
        }
        if (bundle3.containsKey("live.intent.extra.story.type.array")) {
            bundleLIZ.putIntArray("live.intent.extra.story.type.array", bundle3.getIntArray("live.intent.extra.story.type.array"));
        }
        if (bundle3.containsKey("click_red_packet_from_preview")) {
            bundleLIZ.putBoolean("click_red_packet_from_preview", bundle3.getBoolean("click_red_packet_from_preview", false));
        }
        if (bundle3.containsKey("click_red_packet_from_preview_id")) {
            bundleLIZ.putLong("click_red_packet_from_preview_id", bundle3.getLong("click_red_packet_from_preview_id", 0L));
        }
        if (bundle3.containsKey("click_lottery_from_preview")) {
            bundleLIZ.putBoolean("click_lottery_from_preview", bundle3.getBoolean("click_lottery_from_preview", false));
        }
        if (bundle3.containsKey("preview_lottery_id")) {
            bundleLIZ.putLong("preview_lottery_id", bundle3.getLong("preview_lottery_id", 1L));
        }
        if (!c285720B1r.LJ) {
            C276910AmU.LIZ(bundleLIZ, getArguments());
            bundleLIZ.putLongArray("live.intent.extra.ENTER_ROOM_IDS", bundle3.getLongArray("live.intent.extra.ENTER_ROOM_IDS"));
            bundleLIZ.putString("extra_live_new_room_back_source", c285720B1r.LJIIIIZZ);
        } else {
            bundleLIZ.putString("extra_live_new_room_back_source", "jump_source_room_back");
        }
        boolean z2 = bundle3.getBoolean("finish_current_activity", false);
        if (z2) {
            bundleLIZ.putBoolean("finish_current_activity", z2);
        }
        bundleLIZ.putAll(C072Y.LJ(bundle3));
        int i2 = bundleLIZ.getInt("live.intent.extra.ITEM_TYPE", -1);
        if (i2 != 15 && i2 != 14 && i2 != 16) {
            if (VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getFixedReplayJump() && i2 == 25) {
                if (getResources().getConfiguration() != null) {
                    i = getResources().getConfiguration().orientation;
                } else {
                    i = 1;
                }
                bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", OrientationUtils.LIZJ(i, false));
            } else {
                bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", OrientationUtils.LIZIZ());
            }
        }
        bundleLIZ.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_inner");
        bundleLIZ.remove("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM");
        bundleLIZ.remove("live.intent.extra.EXTRA_LIVE_SCHEMA_ENTER_REQUEST_PULL");
        if (bundle3.get("previous_page") != null) {
            bundleLIZ.putString("previous_page", bundle3.getString("previous_page"));
        }
        if (bundle3.get("auto_link_mic") != null) {
            bundleLIZ.putString("auto_link_mic", bundle3.getString("auto_link_mic"));
        }
        if (bundle3.get("action") != null) {
            bundleLIZ.putString("action", bundle3.getString("action"));
        }
        if (bundle3.get("from_user_id") != null) {
            bundleLIZ.putString("from_user_id", bundle3.getString("from_user_id"));
        }
        if (bundle3.get("content_type") != null) {
            bundleLIZ.putString("content_type", bundle3.getString("content_type"));
        }
        if (bundle3.get("token_form") != null) {
            bundleLIZ.putString("token_form", bundle3.getString("token_form"));
        }
        if (bundle3.get("from_user_type") != null) {
            bundleLIZ.putString("from_user_type", bundle3.getString("from_user_type"));
        }
        if (bundle3.get("apply_type") != null) {
            bundleLIZ.putInt("apply_type", bundle3.getInt("apply_type"));
        }
        if (bundle3.get("action") != null) {
            bundleLIZ.putString("action", bundle3.getString("action"));
        }
        if (bundle3.get("apply_source") != null) {
            bundleLIZ.putString("apply_source", bundle3.getString("apply_source"));
        }
        if (bundle3.get("live.intent.extra.LIVE_JUMP_EXTRA") != null) {
            bundleLIZ.putString("live.intent.extra.LIVE_JUMP_EXTRA", bundle3.getString("live.intent.extra.LIVE_JUMP_EXTRA"));
        }
        if (bundle3.getBoolean("live.intent.extra.FORCE_JUMP", false)) {
            bundleLIZ.putBoolean("live.intent.extra.FORCE_JUMP", true);
        }
        if (bundle3.getString("im_channel_invite_id") != null) {
            bundleLIZ.putString("im_channel_invite_id", bundle3.getString("im_channel_invite_id"));
        }
        if (C286110B3e.LIZ() && bundle3.getInt("live.intent.extra.SCREEN_ORIENTATION", -1) != -1) {
            bundleLIZ.putBoolean("live.intent.extra.is_game_live", bundle3.getBoolean("live.intent.extra.is_game_live"));
            bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", bundle3.getInt("live.intent.extra.SCREEN_ORIENTATION"));
        } else if (C286110B3e.LIZ() && RoomContext.vo1() != null) {
            boolean zBooleanValue = RoomContext.vo1().LJJJJZI().getValue().booleanValue();
            bundleLIZ.putBoolean("live.intent.extra.is_game_live", false);
            bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", zBooleanValue ? 1 : 0);
        }
        int i3 = bundle3.getInt("live.intent.extra.EXTRA_VS_CAMERA_STYLE", -1);
        if (RoomContext.vo1() != null && i3 != -1) {
            VS_ROOM_DRAWER_CONFIG vs_room_drawer_config = VS_ROOM_DRAWER_CONFIG.INSTANCE;
            if (vs_room_drawer_config.getValue().getEnableLandJump()) {
                if (getActivity() != null && vs_room_drawer_config.getValue().getFixedAutoSwitchOrientation()) {
                    iLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(getActivity());
                }
                if (RoomContext.vo1().LJJJJZI().getValue().booleanValue() || i3 != 1) {
                    iLIZIZ = OrientationUtils.LIZIZ();
                }
                bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", iLIZIZ);
            }
        }
        if (LIVE_ROOM_PARAMS_TRANSFER.INSTANCE.getValue().booleanValue() && ServiceManager.getService(IMiddlewareRoomService.class) != null) {
            HashSet hashSet = new HashSet();
            hashSet.add(LiveEntranceTag.TAG_JUMP_IN_ROOM);
            ((IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class)).configRoomParamsProducer(Long.valueOf(c285720B1r.LIZ), hashSet, bundleLIZ);
        }
        if (!TextUtils.isEmpty(c285720B1r.LJIIIZ)) {
            bundleLIZ.putString("source_btm_token", c285720B1r.LJIIIZ);
        }
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startLive(getContext(), c285720B1r.LIZ, bundleLIZ);
        if (this.s4 && getActivity() != null) {
            getActivity().finish();
            C187O.LIZJ().LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v100, types: [X.0Af0] */
    /* JADX WARN: Type inference failed for: r0v98, types: [X.0Aez] */
    /* JADX WARN: Type inference failed for: r0v99, types: [X.0Aey] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0Ae3] */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws NumberFormatException {
        boolean z;
        C1131604Nz c1131604Nz = this.x1;
        if (c1131604Nz != null) {
            c1131604Nz.LIZ = Boolean.TRUE;
            c1131604Nz.LJFF = HV();
            this.x1.LJ = IV();
        }
        ExternalFunctionInjectorService.setIsBroadcast(false);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).startLoadStallMonitor(getRoomId(getArguments()));
        if (AnchorPerformanceConfig.open() && ServiceManager.getService(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).setIsAnchor(false);
        }
        AnchorMainPostOptUtils.clear();
        long roomId = getRoomId(getArguments());
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.startMkStallMonitor(roomId);
        }
        this.Z4 = System.currentTimeMillis();
        C1905007Rl.LIZ = true;
        C1905007Rl.LIZJ = false;
        C1905007Rl.LIZIZ = new CompletableSubject();
        int iIntValue = C273330Agi.LIZ.getValue().intValue();
        if (iIntValue > 0) {
            C1156904Xs.LIZ(iIntValue);
        }
        if (this.q5) {
            C06WE.LIZ.LIZIZ(this.r5);
        }
        C273230AgY c273230AgY = C273240AgZ.LIZ;
        C273240AgZ.LIZ(c273230AgY.LIZIZ, getActivity());
        long j = c273230AgY.LIZJ;
        if (j > 0) {
            this.x5.postDelayed(new Runnable() { // from class: X.0AfG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C273240AgZ.LIZ(70, this.a.getActivity());
                }
            }, j);
        }
        C273260Agb value = C273320Agh.LIZ.getValue();
        LoadingDelayUtil.init(value.LIZ, value.LIZIZ);
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.StartLivePlay;
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        getContext();
        c1132004Od.getClass();
        getLifecycle();
        getContext();
        getLifecycle();
        if (getArguments().getLong("live.intent.extra.EXTRA_LIVE_ROOM_FRAGMENT_CREATE", 0L) == 0) {
            getArguments().putLong("live.intent.extra.EXTRA_LIVE_ROOM_FRAGMENT_CREATE", this.Z4);
        }
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(null);
        Bundle arguments = getArguments();
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            iFeatureService.onLiveRoomFragmentCreate(arguments);
        }
        C273030AgE value2 = LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue();
        if (value2.LIZIZ()) {
            JatoOptXmlCache.expandXmlArraySize(getResources(), value2.LIZJ());
        }
        int iIntValue2 = C273350Agk.LIZ.getValue().intValue();
        if (iIntValue2 > 0) {
            boolean z2 = C18CQ.LIZ;
            C275410Ak4.LIZIZ(true);
            this.x5.postDelayed(new Runnable() { // from class: X.0Afm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z3 = C18CQ.LIZ;
                    C275410Ak4.LIZIZ(false);
                }
            }, iIntValue2);
        }
        oW(C273210AgW.LIZ.LIZIZ);
        ALogger.d("LiveBlockJitUtil", "requestBlockJitCompile when enter room");
        if (C1126204Lx.LIZ.getValue().booleanValue() && C04MA.LIZ.getValue().LIZIZ()) {
            FragmentActivity context = getActivity();
            Intrinsics.checkNotNullParameter(context, "context");
            C2273021DrF c2273021DrF = C2273021DrF.b;
            LiveRoomAcceleratedHolder.LIZ = c2273021DrF.attachToRoom(2, context, R.layout.__res_0x7f0d3bd0, "LivePlayFragment");
            LiveRoomAcceleratedHolder.LIZIZ = c2273021DrF.attachToRoom(2, "DouyinLoadingLayout", new ALambdaS834S0100000_3(context, 70));
        }
        getArguments();
        map.put("time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        map.put("location", "live detail after super oncreate");
        if (new SSettingKey<Boolean>() { // from class: X.0Agt
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && TTLiveService.getLiveService() == null) {
            z = true;
        } else {
            z = false;
        }
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            LiveInitExecutorProxy liveInitExecutorProxy = LiveInitExecutorProxy.INSTANCE;
            liveInitExecutorProxy.doInitActionFromBack("LiveRoomFragment");
            liveInitExecutorProxy.ensureLazy("LiveRoomFragment.onCreate");
        }
        if (TTLiveSDKContext.getHostService() != null && !z) {
            C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).put("event_page", "live_detail");
            this.W4 = new LivePlayerMonitor();
            getArguments();
            if (getArguments() != null) {
                this.o5 = getArguments().getBoolean("extra_longer_video_with_live", false);
                this.f1349O = getArguments().getBoolean("extra_enter_from_preview_live_mix", false);
            }
            this.p5 = C273410Agq.LIZ.getValue().booleanValue();
            this.u4 = LiveRoomListDataSource.LIZIZ;
            ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).registerInteractStateChangeListener(this.D5);
            C276200AlL c276200AlL = (C276200AlL) ViewModelProviders.of(this, new C0BMB()).get(C276200AlL.class);
            this.P3 = c276200AlL;
            c276200AlL.d.observe(this, new AObserverS239S0100000_6(this, 3));
            C275840Akl c275840Akl = (C275840Akl) ViewModelProviders.of(getActivity()).get(C275840Akl.class);
            this.V3 = c275840Akl;
            c275840Akl.Yk1(getActivity());
            this.V3.b.observe(getActivity(), new AObserverS239S0100000_6(this, 4));
            this.V3.a.observe(getActivity(), new AObserverS239S0100000_6(this, 5));
            InterfaceC442770HHs interfaceC442770HHsDnsOptimizer = LivePlayer.playerService().dnsOptimizer();
            if (interfaceC442770HHsDnsOptimizer != null) {
                interfaceC442770HHsDnsOptimizer.sync();
            }
            if (this.v4 == null) {
                this.v4 = new C04OO() { // from class: X.0AgP
                    @Override // X.C04OO
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.C04OO
                    public final /* synthetic */ boolean LIZIZ(long j2) {
                        return false;
                    }

                    @Override // X.C04OO
                    public final /* synthetic */ boolean LIZJ(String str, boolean z3) {
                        return false;
                    }

                    @Override // X.C04OO
                    public final void exitRoom() {
                        IHostPerformanceHelper iHostPerformanceHelperLJII;
                        FragmentActivity activity = this.LIZ.getActivity();
                        if (this.LIZ.f1349O) {
                            C278020AoH.LJIILL().LIZ(this.LIZ.getActivity());
                            if (ServiceManager.getService(IHostBusiness.class) != null) {
                                ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).callRemoveRoom("empty");
                            }
                        } else if (activity != null) {
                            activity.finish();
                        }
                        C273130AgO c273130AgO = C273590Ah8.LIZIZ;
                        if (c273130AgO.LIZ) {
                            ALogger.i("LiveBufferUtil", "exit room buffer数量恢复");
                            Context context2 = this.LIZ.getContext();
                            int i = c273130AgO.LIZJ;
                            Intrinsics.checkNotNullParameter(context2, "context");
                            C273590Ah8.LIZ.submit(new RunnableC273170AgS(context2, i));
                        }
                        if (C273360Agl.LIZ.getValue().LIZ) {
                            ALogger.i("LiveAnimDelay", "close animation delay when exitting room");
                            C04QB hostService = TTLiveSDKContext.getHostService();
                            if (hostService != null && (iHostPerformanceHelperLJII = ((C1486070ofK) hostService).LJII()) != null) {
                                iHostPerformanceHelperLJII.closeAnimDelay();
                            }
                        }
                        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                        if (iStrategyService != null) {
                            iStrategyService.releaseCache();
                        }
                    }
                };
            }
            if (this.w4 == null) {
                this.w4 = new C04K2() { // from class: X.0Awe
                    @Override // X.C04K2
                    public final void LIZ(long j2) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LIZIZ(int i, String str) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LIZJ(int i, String str) {
                    }

                    @Override // X.C04K2
                    public final void LIZLLL(boolean z3) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJ(int i, String str) {
                    }

                    @Override // X.C04K2
                    public final void LJFF() {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJI() {
                    }

                    @Override // X.C04K2
                    public final void LJII() {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIIJ(String str, String str2) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIIJJI() {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIILIIL() {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIILJJIL(long j2, EndReason endReason) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIILL(long j2) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIILLIIL(Boolean bool) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIIZILJ(String str) {
                    }

                    @Override // X.C04K2
                    public final void LJIJ(Room room) {
                    }

                    @Override // X.C04K2
                    public final void LJIJI(Room room) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIJJ(long j2, EndReason endReason) {
                    }

                    @Override // X.C04K2
                    public final void onConfigurationChanged(Configuration configuration) {
                    }

                    @Override // X.C04K2
                    public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                        C282610Avg.LIZ(this, liveRoomHostEvent);
                    }

                    @Override // X.C04K2
                    public final void LJIIIIZZ() {
                        this.LIZ.getClass();
                    }

                    @Override // X.C04K2
                    public final void LJIIIZ(View view, View view2) {
                        if (!C1503405np.LIZIZ || !C1503405np.LIZJ) {
                            C1503405np.LIZIZ(this.LIZ.getActivity());
                        }
                    }

                    @Override // X.C04K2
                    public final void LJIIL(boolean z3, View view, View view2, View view3) {
                        Window window;
                        FragmentActivity activity = this.LIZ.getActivity();
                        if (activity == null || (window = activity.getWindow()) == null) {
                            return;
                        }
                        if (z3) {
                            if (C1503405np.LIZIZ && C1503405np.LIZJ) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                                return;
                            } else {
                                if (!DigHoleScreenUtil.LIZIZ(activity, z3, false)) {
                                    return;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                                return;
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(activity.getWindow(), 1024, 1024);
                    }
                };
            }
            if (C273360Agl.LIZ.getValue().LIZ) {
                ALogger.i("LiveAnimDelay", "open animation delay when entering room");
                C273180AgT.LIZ();
            }
            C273130AgO c273130AgO = C273590Ah8.LIZIZ;
            if (c273130AgO.LIZ) {
                ALogger.i("LiveBufferUtil", "enter room buffer调优");
                Context context2 = getContext();
                int i = c273130AgO.LIZIZ;
                Intrinsics.checkNotNullParameter(context2, "context");
                C273590Ah8.LIZ.submit(new RunnableC273170AgS(context2, i));
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null && ServiceManager.getService(IRoomModuleService.class) != null) {
                IRoomEnterExtensionMonitor iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newRoomEnterExtensionMonitor(arguments2.getString("live.intent.extra.MONITOR_SESSION", String.valueOf(System.currentTimeMillis())));
                this.O4 = iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor;
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                compositeDisposable.add(Single.fromCallable(new ACallableS393S0100000_6(iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(compositeDisposable, 301)));
            }
            this.B4.bind(getContext(), I5);
            this.B4.addChangeListener(this.T4, I5);
            if (((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLIIJI().LIZLLL()) {
                M5 = true;
                N5 = true;
            }
            C278020AoH.LJIILL().LJIILLIIL(getActivity(), getArguments());
            HashMap map2 = new HashMap();
            map2.put("page_name", C271440Adf.class.getName());
            LiveTraceLogger.inst().LIZIZ("ttlive_page", map2);
            C1774606qT.LIZIZ().getClass();
            C07F3.LIZLLL().getClass();
            C07F3.LJII = 0;
            C1774606qT.LIZLLL = 0;
            this.g2 = new InterfaceC274340AiL() { // from class: X.0Aez
                @Override // X.InterfaceC274340AiL
                public final void LIZ(boolean z3, SlideUpTipsTriggerSource slideUpTipsTriggerSource) {
                    C271440Adf c271440Adf = this.LIZ;
                    int i2 = C271440Adf.J5;
                    if (z3) {
                        c271440Adf.uW(slideUpTipsTriggerSource);
                        if (C274600Ail.LIZIZ() > 0) {
                            c271440Adf.x5.postDelayed(new ARunnableS344S0100000_6(c271440Adf, 6), C274600Ail.LIZIZ() * 1000);
                            return;
                        }
                        return;
                    }
                    c271440Adf.OV();
                }
            };
            this.u2 = new InterfaceC274340AiL() { // from class: X.0Aey
                @Override // X.InterfaceC274340AiL
                public final void LIZ(boolean z3, SlideUpTipsTriggerSource slideUpTipsTriggerSource) {
                    C271440Adf c271440Adf = this.LIZ;
                    int i2 = C271440Adf.J5;
                    if (z3) {
                        c271440Adf.uW(slideUpTipsTriggerSource);
                        long jLIZLLL = C274600Ail.LIZLLL(c271440Adf.P0, c271440Adf.L0);
                        if (jLIZLLL > 0) {
                            c271440Adf.x5.postDelayed(new ARunnableS344S0100000_6(c271440Adf, 6), jLIZLLL * 1000);
                            return;
                        }
                        return;
                    }
                    c271440Adf.OV();
                }
            };
            this.p2 = new InterfaceC274340AiL() { // from class: X.0Af0
                @Override // X.InterfaceC274340AiL
                public final void LIZ(boolean z3, SlideUpTipsTriggerSource slideUpTipsTriggerSource) {
                    C271440Adf c271440Adf = this.LIZ;
                    int i2 = C271440Adf.J5;
                    if (z3) {
                        c271440Adf.uW(slideUpTipsTriggerSource);
                        if (C274600Ail.LIZIZ() > 0) {
                            c271440Adf.x5.postDelayed(new ARunnableS344S0100000_6(c271440Adf, 6), C274600Ail.LIZIZ() * 1000);
                            return;
                        }
                        return;
                    }
                    c271440Adf.OV();
                }
            };
            C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this.U4);
            registerRxBus(ClearScreenEvent.class, new AConsumerS94S0100000_6(this, 316));
            registerRxBus(VSCameraChangeEvent.class, new AConsumerS94S0100000_6(this, 319));
            registerRxBus(C276240AlP.class, new AConsumerS94S0100000_6(this, 321));
            registerRxBus(C1530205s9.class, new AConsumerS94S0100000_6(this, 323));
            if (C278500Ap3.LIZ.getValue().LIZ()) {
                registerRxBus(C273860AhZ.class, new AConsumerS94S0100000_6(this, 324));
            }
            registerRxBus(C275940Akv.class, new AConsumerS94S0100000_6(this, 325));
            registerRxBus(C275910Aks.class, new AConsumerS94S0100000_6(this, 300));
            registerRxBus(ForbidScrollEvent.class, new AConsumerS94S0100000_6(this, 304));
            registerRxBus(C274530Aie.class, new AConsumerS94S0100000_6(this, 305));
            registerRxBus(BlockTouchUpdateEvent.class, new AConsumerS94S0100000_6(this, 306));
            registerRxBus(C1135704Po.class, new AConsumerS94S0100000_6(this, 307));
            registerRxBus(C275920Akt.class, new AConsumerS94S0100000_6(this, 313));
            registerRxBus(C273850AhY.class, new AConsumerS94S0100000_6(this, 314));
            C183P.LIZLLL("LiveFeedBackManager", C183P.LIZIZ(this, null).LIZ(FeedbackManager.class));
            C279640Aqt.LIZIZ(this);
            C20804016Mh c20804016Mh = (C20804016Mh) C183P.LIZIZ(this, null).LIZ(C20804016Mh.class);
            c20804016Mh.getClass();
            c20804016Mh.j = this;
            C183Q.LIZ("LiveAntiAddictionManager", c20804016Mh);
            C273960Ahj.LIZ().bl1(this);
            LiveInnerTabGuideManager.Companion.LIZIZ(this, null);
            C04O4.LIZLLL("onCreate", true);
            if (!AppBackgroundMonitor.LIZ) {
                AppBackgroundMonitor.LIZ = true;
                Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
                C1887107Ko.LIZ().LIZ((InterfaceC1269100j1N) AppBackgroundMonitor.LIZIZ.getValue());
            }
            ActivityLifeObserver.getInstance().register(C273740AhN.LIZ);
            if (!C04TD.LIZ.getValue().booleanValue() && !C04TC.LIZ.getValue().booleanValue()) {
                getArguments().putBoolean("is_liveRoomFragment", true);
                ((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZJ(getRoomId(getArguments()), getArguments());
            }
            C273910Ahe c273910Ahe = this.A5;
            if (c273910Ahe != null && c273910Ahe.LIZLLL() && this.A5.LJFF() != 0 && C911510Zic.LIZ.getValue().getEnable() && C273750AhO.LIZ.getValue().LIZLLL()) {
                final IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                final Long lValueOf = Long.valueOf(C273750AhO.LIZ.getValue().LIZ());
                final long jLIZJ = this.A5.LIZJ();
                final long jLIZIZ = this.A5.LIZIZ();
                final int iLJFF = this.A5.LJFF();
                final int iLIZ = this.A5.LIZ();
                final boolean zLJI = this.A5.LJI();
                final boolean[] zArr = {false, false};
                final long[] jArr = {-1};
                final int[] iArr = {2};
                if (iFeatureService2 != null) {
                    if (this.o4 == null) {
                        this.o4 = new InterfaceC912780Zkf() { // from class: X.0Ae3
                            @Override // X.InterfaceC912780Zkf
                            public final void LIZJ(Object obj, String str) {
                                if ("will_quit_room".equals(str)) {
                                    long jLongValue = ((Long) iFeatureService2.getFeatureManager().getFeature("will_quit_room_id", 0L)).longValue();
                                    C271440Adf c271440Adf = this.k;
                                    c271440Adf.z5 = false;
                                    if (jLongValue != jArr[0]) {
                                        c271440Adf.rW();
                                        if (zLJI) {
                                            C271440Adf c271440Adf2 = this.k;
                                            QmiHandler.removeCallbacks2(c271440Adf2.x5, c271440Adf2.B5);
                                            ALogger.e("LAI-feedOpt", "60s后发送mRefreshQuitRoomTimer");
                                            C271440Adf c271440Adf3 = this.k;
                                            c271440Adf3.x5.postDelayed(c271440Adf3.B5, lValueOf.longValue() * 1000);
                                        }
                                    }
                                    int i2 = iLJFF;
                                    if (i2 == 2) {
                                        long jIntValue = jLIZJ / ((Integer) iFeatureService2.getFeatureManager().getFeature("will_quit_room_sec", 10000)).intValue();
                                        Boolean bool = (Boolean) obj;
                                        if (bool.booleanValue()) {
                                            if (iLIZ != 2) {
                                                if (jLongValue != 0 && jLongValue == jArr[0]) {
                                                    boolean[] zArr2 = zArr;
                                                    if (!zArr2[1] || zArr2[0]) {
                                                        this.k.rW();
                                                        C271440Adf c271440Adf4 = this.k;
                                                        c271440Adf4.x5.postDelayed(c271440Adf4.w5, jLIZIZ);
                                                        iArr[0] = 3;
                                                    }
                                                } else if (jLongValue != jArr[0]) {
                                                    this.k.rW();
                                                    C271440Adf c271440Adf5 = this.k;
                                                    c271440Adf5.x5.postDelayed(c271440Adf5.w5, jLIZIZ);
                                                    iArr[0] = 3;
                                                }
                                            } else {
                                                this.k.rW();
                                                C271440Adf c271440Adf6 = this.k;
                                                c271440Adf6.x5.postDelayed(c271440Adf6.w5, jLIZIZ);
                                                iArr[0] = 3;
                                            }
                                        } else if (iLIZ != 1) {
                                            if (iArr[0] % (jIntValue + 1) == 1) {
                                                C271440Adf c271440Adf7 = this.k;
                                                c271440Adf7.x5.postDelayed(c271440Adf7.w5, jLIZIZ);
                                                iArr[0] = 2;
                                            }
                                            int[] iArr2 = iArr;
                                            iArr2[0] = iArr2[0] + 1;
                                        }
                                        boolean[] zArr3 = zArr;
                                        if (zArr3[0] && zArr3[1] && bool.booleanValue()) {
                                            zArr[0] = false;
                                        } else {
                                            boolean[] zArr4 = zArr;
                                            zArr4[0] = zArr4[1];
                                        }
                                        zArr[1] = bool.booleanValue();
                                        if (jLongValue != jArr[0]) {
                                            zArr[0] = false;
                                        }
                                    } else if (i2 == 1 && ((Boolean) obj).booleanValue()) {
                                        this.k.rW();
                                        C271440Adf c271440Adf8 = this.k;
                                        c271440Adf8.x5.postDelayed(c271440Adf8.w5, jLIZIZ);
                                    }
                                    jArr[0] = jLongValue;
                                }
                            }
                        };
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("will_quit_room");
                    iFeatureService2.getFeatureManager().LJIILLIIL(this.o4, arrayList);
                }
            }
            C273530Ah2 c273530Ah2 = C273530Ah2.LIZ;
            if (c273530Ah2.getValue().LIZ()) {
                this.x5.postDelayed(this.y5, c273530Ah2.getValue().LIZIZ());
            }
            C1454360nqB c1454360nqBLIZ = C275130Ajc.LIZ();
            this.s = c1454360nqBLIZ;
            if (c1454360nqBLIZ != null) {
                c1454360nqBLIZ.LIZ(getActivity());
            }
            C277790Anu.LIZIZ().LIZIZ = new InterfaceC277780Ant() { // from class: X.0Ajj
                @Override // X.InterfaceC277780Ant
                public final int getNetQuality() {
                    String str;
                    if (this.LIZ.P) {
                        if (ServiceManager.getService(IFeatureService.class) == null || ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager() == null) {
                            return -1;
                        }
                        return ((Integer) ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager().getFeature("net_quality", -1)).intValue();
                    }
                    Map<String, String> nQEParams = ((IMiddlewareHostApp) ServiceManager.getService(IHostApp.class)).getNQEParams();
                    if (nQEParams == null || (str = nQEParams.get("net_effective_connection_type")) == null) {
                        return -1;
                    }
                    return Integer.parseInt(str);
                }
            };
            C277790Anu.LIZIZ().LIZJ = new InterfaceC276940AmX() { // from class: X.0Aj5
                @Override // X.InterfaceC276940AmX
                public final int LIZ() {
                    if (this.LIZ.P) {
                        if (ServiceManager.getService(IFeatureService.class) == null || ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager() == null) {
                            return -1;
                        }
                        return ((Integer) ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager().getFeature("downstream_throughput_kbps", -1)).intValue();
                    }
                    return C909560ZfT.LIZ().optInt("downstream_throughput_kbps", -1);
                }
            };
            C0H23 c0h23 = new C0H23(getActivity());
            this.f1348J = c0h23;
            c0h23.LIZIZ(new C0H24() { // from class: X.0AsG
                @Override // X.C0H24
                public final void onScreenOn() {
                }

                @Override // X.C0H24
                public final void LIZ() throws NumberFormatException {
                    AudienceVideoResolutionManager.LJIILJJIL(false, false, null);
                }

                @Override // X.C0H24
                public final void onScreenOff() throws NumberFormatException {
                    AudienceVideoResolutionManager.LJIILJJIL(true, false, null);
                }
            });
            Lazy lazy2 = TetrisPreInflateTask.LIZ;
            TetrisPreInflateTask.LIZ(getActivity());
            if (TabRequestOptHelper.canRequestTabForEnterRoom()) {
                ((IHostFeed) ServiceManager.getService(IHostFeed.class)).requestTabApi();
            }
            TabRequestOptHelper.hasEnteredRoomForSession = true;
            this.p4 = (C04ZS) ViewModelProviders.of(getActivity()).get(C04ZS.class);
            this.V = C275870Ako.LIZ.getValue();
            this.W = LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT.INSTANCE.getValue();
            this.T = C274440AiV.LIZ.getValue();
            float fLIZLLL = C273550Ah4.LIZ.getValue().LIZLLL();
            if (fLIZLLL > 0.0f) {
                this.l5 = fLIZLLL;
                this.m5 = 1.0f - fLIZLLL;
            }
            C1131604Nz c1131604Nz2 = this.x1;
            if (c1131604Nz2 != null) {
                c1131604Nz2.LIZIZ = Boolean.TRUE;
                return;
            }
            return;
        }
        ALogger.e("LiveRoomFragment", "livesdk not Initialized");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // X.InterfaceC1117404In
    public final void enableViewPagerCache(long j, String str) {
        C275150Aje.LIZ(this.v2, str, j);
    }

    @Override // X.InterfaceC282640Avj
    public final void d7(C776450URc c776450URc, String str) {
        if (this.R == null) {
            C776440URb c776440URb = new C776440URb(str, str);
            this.R = c776440URb;
            c776440URb.LIZJ = c776450URc;
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(consumer);
    }

    public static void aW(Bundle bundle, RoomParamsConsumeStage roomParamsConsumeStage) {
        if (ServiceManager.getService(IRoomModuleService.class) != null && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomParamsConsumeManager() != null) {
            ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomParamsConsumeManager().notifyConsumeParams(bundle, roomParamsConsumeStage, null);
        }
    }

    public final void BV(int i, String str) {
        if (this.W4 != null) {
            if (((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom() != null) {
                this.W4.LJ = 0;
            }
            this.W4.LJIL(new C919870Zw6(i, str, -1L));
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void H8(long j, ExternalRoomExitReason externalRoomExitReason) {
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet != null && abstractC272200Aet.size() > 1) {
            this.P2.LJJIZ(j);
        }
        if (externalRoomExitReason == ExternalRoomExitReason.USER_PROACTIVE_LEAVE) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null) {
                iHostBusiness.onDislikeRoom(j);
            }
            this.x4 = DrawToNextReason.DISLIKE;
        }
    }

    public static void vV(Bundle bundle, Map map) {
        if (bundle.getBoolean("paid_room", false)) {
            ((HashMap) map).put("is_paidlive", ProfileManager.VERSION);
        } else {
            ((HashMap) map).put("is_paidlive", "0");
        }
        if (bundle.containsKey("paid_room_try_duration")) {
            ((HashMap) map).put("try_duration", String.valueOf(bundle.getInt("paid_room_try_duration", 0)));
        }
        if (bundle.getBoolean("subscribe_room", false)) {
            ((HashMap) map).put("is_member_live", ProfileManager.VERSION);
        } else {
            ((HashMap) map).put("is_member_live", "0");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void YV(int i, String str) {
        IRoom iRoomUF;
        C04K2 c04k2;
        C04K2 c04k22;
        C04K2 c04k23;
        C776440URb c776440URb = this.R;
        if (c776440URb != null && c776440URb.Yb() && (iRoomUF = uF(i)) != null && iRoomUF.getIdStr() != null) {
            String idStr = iRoomUF.getIdStr();
            switch (str.hashCode()) {
                case -607339958:
                    if (str.equals("pageSelected") && (c04k23 = this.w4) != null) {
                        c04k23.LIZIZ(i, idStr);
                        break;
                    }
                    break;
                case 417766094:
                    if (str.equals("scrollEnd") && (c04k22 = this.w4) != null) {
                        c04k22.LJ(i, idStr);
                        break;
                    }
                    break;
                case 2054366613:
                    if (str.equals("scrollStart") && (c04k2 = this.w4) != null) {
                        c04k2.LIZJ(i, idStr);
                        break;
                    }
                    break;
            }
        }
    }

    public final void uV(Bundle bundle, Room room) {
        boolean z;
        if (room != null && room.paidLiveData != null) {
            if ((room.isPaidRoom() || room.isPaidSubscribeRoom()) && bundle != null) {
                bundle.putBoolean("paid_room", room.isPaidRoom());
                bundle.putBoolean("subscribe_room", room.isPaidSubscribeRoom());
                if (room.paidLiveData.viewRight != 0) {
                    z = true;
                } else {
                    z = false;
                }
                bundle.putBoolean("watch_paidlive_status", z);
                if (room.paidLiveData.getSubscribeRoomWatchStatus() != null) {
                    bundle.putString("watch_member_live_status", room.paidLiveData.getSubscribeRoomWatchStatus());
                }
                if (room.paidLiveData.needRefreshStream().longValue() != 1) {
                    return;
                }
                C07P7 c07p7PaidLiveUtils = ((InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class)).paidLiveUtils();
                if (c07p7PaidLiveUtils != null) {
                    bundle.putLong("extra_paid_remain_temp_watch_time", c07p7PaidLiveUtils.LJIIIIZZ(room));
                }
                bundle.putLong("paid_keep_alive_time", room.paidLiveData.getKeepAliveTime().longValue());
            }
        }
    }

    public final void EV(int i, String str) {
        String strRelease;
        boolean z;
        boolean z2;
        String strGV = GV();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index=");
        sb.append(i);
        sb.append(",trigger:");
        sb.append(str);
        sb.append(",listprovider:");
        if (this.P2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.P2.LJJIJL());
            sb2.append(this.P2.hashCode());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        LiveFeedMainMonitor.printFeedLog("feed", "doLoadMore", "", "", strGV, StringBuilderCache.release(sb));
        if (C272560AfT.LIZJ(this.P0, this.L0, this.r)) {
            InterfaceC272740Afl interfaceC272740Afl = this.P2;
            if (interfaceC272740Afl instanceof ILoadMore) {
                ((ILoadMore) interfaceC272740Afl).setLoadMoreCallback(new C271760AeB(this));
            }
        }
        C279790Ar8 c279790Ar8 = this.v;
        boolean z3 = false;
        if (c279790Ar8 != null && c279790Ar8.el1().getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.P2 instanceof InterfaceC272870Afy;
        if ((C279790Ar8.gl1() || z) && z4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C286110B3e.LIZ() && this.o3 && z4) {
            z3 = true;
        }
        if (!z2 && !z3) {
            if (this.A.LIZIZ() && this.A.LJFF(i, this.P2)) {
                this.A.LJII(i);
            } else {
                this.P2.LJJIJ(i);
            }
        } else {
            ((InterfaceC272870Afy) this.P2).LIZ(i);
        }
        this.V0 = 1;
    }

    public final void eW(int i, InterfaceC275220Ajl interfaceC275220Ajl) {
        List<Room> listLJJIIJ;
        C284470Ayg.LJI("start pre enter room request on page selected");
        if (C04LR.LIZ.getValue().LIZJ() && interfaceC275220Ajl.getFragment() != null) {
            if (this.Q4.LIZIZ(interfaceC275220Ajl, this.i5)) {
                interfaceC275220Ajl.getFragment().getArguments().putString("live.intent.extra.ENTER_TYPE", this.i5);
            } else {
                interfaceC275220Ajl.getFragment().getArguments().putString("live.intent.extra.ENTER_TYPE", "draw");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new updatePreEnterInfo position=");
            sb.append(i);
            sb.append(" enterType=");
            sb.append(interfaceC275220Ajl.getFragment().getArguments().getString("live.intent.extra.ENTER_TYPE"));
            ALogger.d("BackendTask:", StringBuilderCache.release(sb));
            AbstractC272200Aet abstractC272200Aet = this.P2;
            if (abstractC272200Aet != null) {
                listLJJIIJ = abstractC272200Aet.LJJIIJ();
            } else {
                listLJJIIJ = null;
            }
            if (!C311760C3v.LIZ(listLJJIIJ) && i >= 0 && i < listLJJIIJ.size()) {
                Room room = listLJJIIJ.get(i);
                if (!TextUtils.isEmpty(room.liveReason)) {
                    Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(interfaceC275220Ajl.getFragment().getArguments());
                    if (enterLiveExtra != null) {
                        enterLiveExtra.putString("live_reason", room.liveReason);
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putString("live_reason", room.liveReason);
                        interfaceC275220Ajl.getFragment().getArguments().putBundle("live_reason", bundle);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("new updatePreEnterInfo position=");
                    sb2.append(i);
                    sb2.append(" liveReason=");
                    sb2.append(room.liveReason);
                    ALogger.d("BackendTask:", StringBuilderCache.release(sb2));
                }
            }
        }
        interfaceC275220Ajl.getRealAction().preEnterRoom();
        interfaceC275220Ajl.getRealAction().preBackendRoom();
        AbstractC272200Aet abstractC272200Aet2 = this.P2;
        if ((abstractC272200Aet2 instanceof DrawRoomListProvider) && ((DrawRoomListProvider) abstractC272200Aet2).LJJL(i)) {
            nW();
        }
    }

    public final void wW(String str, boolean z) {
        boolean zAl1;
        C279790Ar8 c279790Ar8;
        int currentItem;
        boolean zAl12;
        int personalizedUnreadCount;
        C279790Ar8 c279790Ar82;
        InterfaceC272740Afl interfaceC272740Afl = this.P2;
        if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC273300Agf)) {
            ((InterfaceC273300Agf) interfaceC272740Afl).LJIIL(z);
        }
        int currentItem2 = this.v2.getCurrentItem();
        if (currentItem2 < 0) {
            return;
        }
        int personalizedUnreadCount2 = 0;
        if (C273540Ah3.LIZ.getValue().LJII()) {
            LiveVerticalViewPager liveVerticalViewPager = this.v2;
            if (liveVerticalViewPager != null && (currentItem = liveVerticalViewPager.getCurrentItem()) >= 0) {
                int iLIZLLL = C275180Ajh.LIZLLL();
                if (LiveLandscapeSlideConfig.isSettingExtEnable() && (c279790Ar82 = this.v) != null) {
                    zAl12 = c279790Ar82.al1(iLIZLLL);
                } else {
                    zAl12 = false;
                }
                InterfaceC272740Afl interfaceC272740Afl2 = this.P2;
                if (interfaceC272740Afl2 instanceof ILiveRoomPersonalizedBackup) {
                    personalizedUnreadCount = ((ILiveRoomPersonalizedBackup) interfaceC272740Afl2).getPersonalizedUnreadCount();
                } else {
                    personalizedUnreadCount = 0;
                }
                C274650Aiq c274650Aiq = this.V2;
                if ((c274650Aiq != null && (c274650Aiq.getCount() - personalizedUnreadCount) - currentItem <= iLIZLLL) || zAl12) {
                    EV(currentItem, str);
                    jW();
                    HashMap map = new HashMap();
                    map.put("loadmore_type", "smart_loadmore");
                    map.put("status", ProfileManager.VERSION);
                    C2359291HGy.LIZLLL().sendLog("livesdk_inner_feed_loadmore", map, new C274780Aj3(), Room.class);
                    return;
                }
                return;
            }
            return;
        }
        int iHr = Hr();
        if (LiveLandscapeSlideConfig.isSettingExtEnable() && (c279790Ar8 = this.v) != null) {
            zAl1 = c279790Ar8.al1(iHr);
        } else {
            zAl1 = false;
        }
        InterfaceC272740Afl interfaceC272740Afl3 = this.P2;
        if (interfaceC272740Afl3 instanceof ILiveRoomPersonalizedBackup) {
            personalizedUnreadCount2 = ((ILiveRoomPersonalizedBackup) interfaceC272740Afl3).getPersonalizedUnreadCount();
        }
        if (this.z.LIZ.LIZ()) {
            C274650Aiq c274650Aiq2 = this.V2;
            if ((c274650Aiq2 != null && this.z.LIZ((c274650Aiq2.getCount() - personalizedUnreadCount2) - currentItem2, Hr(), str)) || zAl1) {
                EV(currentItem2, str);
                jW();
                return;
            }
            return;
        }
        C274650Aiq c274650Aiq3 = this.V2;
        if ((c274650Aiq3 == null || (c274650Aiq3.getCount() - personalizedUnreadCount2) - currentItem2 > Hr()) && !zAl1) {
            return;
        }
        EV(currentItem2, str);
        jW();
    }

    @Override // X.InterfaceC282640Avj
    public final void G6(Bundle bundle, Bundle bundle2) {
        Room room;
        VSCameraInfo vSCameraInfoLJIILJJIL;
        int iLIZ;
        Episode episodeKr;
        if (getArguments() != null && this.v2 != null && this.P2 != null) {
            if (getArguments().getLongArray("live.intent.extra.ENTER_ROOM_IDS") != null || (this.P2 instanceof DouyinXTabListProvider)) {
                getArguments().putInt("live.intent.extra.POSITION", this.v2.getCurrentItem());
            }
            if (getCurrentFragment() != null && getCurrentFragment().getFragment() != null && getCurrentFragment().getFragment().getArguments() != null) {
                if (this.P2 instanceof ILiveRoomPersonalizedBackup) {
                    bundle.putString("extra_content_category", getCurrentFragment().getFragment().getArguments().getString("extra_content_category", "0"));
                }
                boolean z = true;
                int i = getCurrentFragment().getFragment().getArguments().getInt("live.intent.extra.ITEM_TYPE", 1);
                boolean z2 = false;
                if (i != 1 && i != 15 && i != 14) {
                    if (i == 16 && (getCurrentFragment() instanceof InterfaceC273720AhL) && (episodeKr = ((InterfaceC273720AhL) getCurrentFragment()).kr()) != null) {
                        StackContext stackContext = new StackContext();
                        stackContext.setRoom(null);
                        stackContext.setActivityHashCode(getActivity().hashCode());
                        if (getResources().getConfiguration().orientation != 1) {
                            z = false;
                        }
                        stackContext.setPortrait(z);
                        Lazy lazy = LiveBackRoomStackManager.LIZ;
                        LiveBackRoomStackManager.LIZLLL(getActivity()).LIZJ(ArgumentsBuilder.LIZ(getArguments(), episodeKr), bundle, stackContext);
                        return;
                    }
                    return;
                }
                if (getCurrentFragment() == null || getCurrentFragment().getRealAction() == null || (room = (Room) getCurrentFragment().getRealAction().getCurRoom()) == null) {
                    return;
                }
                Bundle bundleLIZIZ = ArgumentsBuilder.LIZIZ(getArguments(), room);
                StackContext stackContext2 = new StackContext();
                stackContext2.setRoom(room);
                if (getResources().getConfiguration().orientation != 1) {
                    z = false;
                }
                stackContext2.setPortrait(z);
                stackContext2.setActivityHashCode(getActivity().hashCode());
                RoomContext roomContextVo1 = RoomContext.vo1();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("liveroomFragment saveBackRoomInfo  roomId= ");
                sb.append(room.getId());
                ALogger.i("PreviewMergeEnterObserver_", StringBuilderCache.release(sb));
                bundleLIZIZ.remove("MERGE_WIDGET_ENTER_BUNDLE");
                bundleLIZIZ.remove("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY");
                if (roomContextVo1 != null && C1756906nc.LJIIJJI() != null && C1884107Jk.LIZIZ(room) && (vSCameraInfoLJIILJJIL = C1756906nc.LJIIJJI().LJIILJJIL(roomContextVo1.getCameraId().getValue().longValue(), room)) != null) {
                    long j = vSCameraInfoLJIILJJIL.cameraId;
                    long matchId = vSCameraInfoLJIILJJIL.getMatchId();
                    if (roomContextVo1.Tn1()) {
                        iLIZ = C18470075d.LIZ(vSCameraInfoLJIILJJIL);
                    } else {
                        iLIZ = -1;
                    }
                    VSJumpCameraEventKt.applyCamera(bundleLIZIZ, j, matchId, iLIZ);
                }
                if (bundle2 != null) {
                    z2 = bundle2.getBoolean("is_click_more_live_to_live_tab_save", false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("saveBackRoomInfo canExtraSave = ");
                    sb2.append(z2);
                    ALogger.i("LiveRoomFragment", StringBuilderCache.release(sb2));
                    if (C1756906nc.LJIIJJI() != null && C1884107Jk.LIZIZ(room)) {
                        bundleLIZIZ.putAll(bundle2);
                        long j2 = bundleLIZIZ.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID", 0L);
                        VSCameraInfo vSCameraInfoLJIILJJIL2 = C1756906nc.LJIIJJI().LJIILJJIL(j2, room);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Save Camera Info, cameraId:");
                        sb3.append(j2);
                        ALogger.i("LiveRoomFragment", StringBuilderCache.release(sb3));
                        if (vSCameraInfoLJIILJJIL2 != null) {
                            IImageModel iImageModel = vSCameraInfoLJIILJJIL2.cover;
                            if (iImageModel instanceof ImageModel) {
                                bundleLIZIZ.putParcelable("pre_room_user_avatar", (ImageModel) iImageModel);
                            }
                        }
                    }
                }
                Lazy lazy2 = LiveBackRoomStackManager.LIZ;
                LiveBackRoomStackManager.LIZLLL(getActivity()).LIZJ(bundleLIZIZ, bundle, stackContext2);
                if (!z2) {
                    return;
                }
                LiveMultiTabHandler liveMultiTabHandler = LiveMultiTabHandler.LIZ;
                LiveMultiTabHandler.LJIILL(bundleLIZIZ, stackContext2, getActivity());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x03de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C271440Adf XV(long r19, android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.XV(long, android.os.Bundle):X.0Adf");
    }

    public final void VV(long j, String str, String str2) {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || filter.getMap() == null || filter.getMap().get("enter_method") == null || getArguments() == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (!UserIdCompat.CC.isValidUid(str)) {
            str = UserIdCompat.CC.readUidStrFromBundle(arguments, "live.intent.extra.USER_ID");
        }
        String string = arguments.getString("livesdk_live_push_status", "");
        if (j == 0) {
            j = arguments.getLong("live.intent.extra.ROOM_ID", 0L);
        }
        if (filter.getMap().get("enter_method") != null && TextUtils.equals(filter.getMap().get("enter_method").toString(), "push")) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("anchor_id", str);
            extraObtain.put("anchor_status", str2);
            extraObtain.put("room_id", String.valueOf(j));
            extraObtain.put("push_lookup_status", string);
            iLiveLoggerLIZLLL.sendLog("livesdk_push_error", extraObtain.map(), new Object[0]);
        }
    }

    @Override // X.InterfaceC1117404In
    public final void gK(Room room, Long l, Long l2) {
        long id;
        AbstractC272200Aet abstractC272200Aet;
        String str;
        OfficialChannelInfo officialChannelInfo;
        if (room == null) {
            return;
        }
        if (ServiceManager.getService(IMicRoomService.class) != null && ((IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)).isMicRoom(room) && !((IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)).isLoyalAudience() && (officialChannelInfo = room.officialChannelInfo) != null) {
            id = officialChannelInfo.backupRoomId;
        } else {
            id = room.getId();
        }
        enableViewPagerCache(id, "dislike");
        C04OO c04oo = this.v4;
        if (c04oo != null && c04oo.LIZIZ(id)) {
            if (this.w4 != null) {
                this.w4.LJIIZILJ(room.getIdStr());
                return;
            }
            return;
        }
        if (!this.c && (abstractC272200Aet = this.P2) != null && abstractC272200Aet.size() > 1) {
            if (C2359291HGy.LIZLLL().getFilter(C274780Aj3.class) != null && C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type") != null) {
                str = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type");
            } else {
                str = "";
            }
            this.P2.LJJIZ(id);
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null) {
                if (C04PS.LIZ.getValue().LIZ()) {
                    iHostBusiness.showLiveDisLikePopView(room, getContext(), HV(), IV(), "2", l, l2, str);
                }
                iHostBusiness.onDislikeRoom(id);
            }
        }
        this.x4 = DrawToNextReason.DISLIKE;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        LiveVerticalViewPager liveVerticalViewPager;
        String string;
        LiveVerticalViewPager liveVerticalViewPager2;
        LiveVerticalViewPager liveVerticalViewPager3;
        View viewLIZIZ = LiveInflateUtil.LIZIZ("LiveRoomFragment", LiveNitaViewInfo.TTLIVE_FRAGMENT_LIVE_ROOM, getActivity(), viewGroup);
        LiveVerticalViewPager viewPager = (LiveVerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.viewpager);
        this.v2 = viewPager;
        LiveInnerFeedHelper liveInnerFeedHelper = this.H1;
        liveInnerFeedHelper.getClass();
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        liveInnerFeedHelper.LJIIJ = viewPager;
        this.v2.setNestedOutSide(this.c);
        if (this.f1349O && C273430Ags.LIZ.getValue().booleanValue() && (liveVerticalViewPager3 = this.v2) != null) {
            liveVerticalViewPager3.setCanScroll(false);
        }
        C776440URb c776440URb = this.R;
        if (c776440URb != null && c776440URb.f6(EXTERNAL_CONFIG_TYPE.Gesture, "upDownScroll") && (liveVerticalViewPager2 = this.v2) != null) {
            liveVerticalViewPager2.setCanScroll(false);
        }
        if (C278480Ap1.LIZJ()) {
            this.x2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.bky);
            this.H2 = new C0B2A(getContext(), getLifecycle(), this.x2);
        }
        this.y2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.container);
        if (!LIVE_END_PAGE_DISABLE_SCREEN_ON.INSTANCE.getValue().booleanValue()) {
            this.y2.setKeepScreenOn(true);
        }
        if (getArguments() != null) {
            this.d = getArguments().getBoolean("enter_preview_smooth", false);
            this.r = getArguments().getBoolean("live.intent.extra.is_multi_tab_container", false);
            Bundle bundleLIZ = C276370Alc.LIZ(getArguments());
            if (bundleLIZ == null) {
                string = "0";
            } else {
                string = bundleLIZ.getString("last_room_live_matrix_id", "0");
            }
            if (string.equals("0")) {
                string = getArguments().getString("last_room_live_matrix_id", "0");
            }
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
            if (filter != null && (filter instanceof C921690Zz2)) {
                ((C921690Zz2) filter).LJIIJ = Long.parseLong(string);
            }
        }
        if (this.d) {
            this.y2.setBackgroundColor(0);
        } else {
            this.y2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06123a));
        }
        LiveSwipeRefreshLayout liveSwipeRefreshLayout = (LiveSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zlz);
        this.d5 = liveSwipeRefreshLayout;
        LiveVerticalViewPager liveVerticalViewPager4 = this.v2;
        FrameLayout frameLayout = this.y2;
        liveSwipeRefreshLayout.E = liveVerticalViewPager4;
        liveSwipeRefreshLayout.F = frameLayout;
        if (C273960Ahj.LIZ() != null) {
            C273960Ahj.LIZ().e = this.v2;
        }
        C276330AlY value = C274100Ahx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.LJ()) {
            C279220AqD.LIZ().LIZIZ(this.v2);
        }
        if (Build.VERSION.SDK_INT >= 31 && C04O6.LIZJ() && (liveVerticalViewPager = this.v2) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zLJIIIIZZ = liveVerticalViewPager.LJIIIIZZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceEdgeEffectGlow 耗时:");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb.append(" result:");
            sb.append(zLJIIIIZZ);
            ALogger.d("LiveRoomFragment", StringBuilderCache.release(sb));
            if (!zLJIIIIZZ) {
                SafetyGuard.ensureNotReachHere(new Throwable("forceEdgeEffectGlow false"), "forceEdgeEffectGlow false");
            }
        }
        ILiveBrightnessService iLiveBrightnessService = (ILiveBrightnessService) ServiceManager.getService(ILiveBrightnessService.class);
        if (iLiveBrightnessService != null) {
            iLiveBrightnessService.autoBrightnessSet(getActivity(), this.c);
        }
        IHostBusiness iHostBusiness = this.u1;
        if (iHostBusiness != null && iHostBusiness.getReRankWebcastService() != null && this.u1.getReRankWebcastService().getDelegate() != null) {
            IWebcastReRankDelegate delegate = this.u1.getReRankWebcastService().getDelegate();
            Boolean enable = C461801kD.LIZ;
            Intrinsics.checkNotNullExpressionValue(enable, "enable");
            delegate.initPanel(this, new WebcastReRankRoomConfig(enable.booleanValue(), new C279720Ar1()));
        }
        return viewLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x045e A[PHI: r13
      0x045e: PHI (r13v4 com.bytedance.android.livesdkapi.depend.model.live.Room) = 
      (r13v2 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r13v1 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r13v1 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r13v1 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r13v6 com.bytedance.android.livesdkapi.depend.model.live.Room)
     binds: [B:163:0x044e, B:145:0x03d7, B:147:0x03dd, B:149:0x03eb, B:151:0x03f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void WV(java.lang.String r40, android.os.Bundle r41, int r42) {
        /*
            Method dump skipped, instructions count: 1722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.WV(java.lang.String, android.os.Bundle, int):void");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
    public final void replaceFeedItems(int i, List<? extends FeedItem> list, List<? extends FeedItem> list2, final InterfaceC272720Afj interfaceC272720Afj) {
        AbstractC272200Aet abstractC272200Aet = this.P2;
        if (abstractC272200Aet != null) {
            abstractC272200Aet.LJJJ(this.g5, i, list, list2, new InterfaceC279390AqU() { // from class: X.0Aem
                @Override // X.InterfaceC279390AqU
                public final void LIZIZ() {
                    C274650Aiq c274650Aiq = this.LIZIZ.V2;
                    if (c274650Aiq != null) {
                        int count = c274650Aiq.getCount();
                        C271440Adf c271440Adf = this.LIZIZ;
                        int i2 = c271440Adf.g5 + 1;
                        if (i2 < count) {
                            c271440Adf.j5 = i2;
                            InterfaceC275220Ajl interfaceC275220AjlLJJII = c271440Adf.V2.LJJII(i2);
                            if (interfaceC275220AjlLJJII != null) {
                                this.LIZIZ.j5 = -1;
                                interfaceC275220AjlLJJII.getRealAction().preFetchRoomInfo(false);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC279390AqU
                public final void LIZ(String str) {
                    interfaceC272720Afj.LIZ(str);
                }

                @Override // X.InterfaceC279390AqU
                public final void onFail(String str) {
                    interfaceC272720Afj.onFail(str);
                }

                @Override // X.InterfaceC279390AqU
                public final void onSuccess(List<FeedItem> list3) {
                    interfaceC272720Afj.onSuccess(list3);
                }
            });
        }
    }

    @Override // X.InterfaceC1117404In
    public final void JM(FeedItem feedItem, Room room, Bundle bundle, Long l) {
        if (!this.c && this.P2 != null && !this.V3.Zk1(l.longValue())) {
            if (feedItem.type == 22) {
                this.P2.LJJIIJZLJL(feedItem, room, bundle, this.b4.i + 1);
            } else {
                this.P2.LJJIIZ(feedItem, room, bundle, l);
            }
        }
    }

    @Override // X.InterfaceC1117404In
    public final void H5(FeedItem feedItem, Room room, Bundle bundle, Long l, int i, Function1<Boolean, Unit> function1) {
        if (!this.c && this.P2 != null && !this.V3.Zk1(l.longValue()) && feedItem != null && feedItem.type == 100001 && this.v == null && this.b4.i < i && i <= this.P2.size()) {
            this.P2.LJJIIZI(feedItem, room, bundle, i, function1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025c  */
    /* JADX WARN: Type inference failed for: r0v112, types: [X.0AhH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tW(int r25, boolean r26, java.lang.String r27, java.lang.String r28, long r29, boolean r31, android.os.Bundle r32, boolean r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271440Adf.tW(int, boolean, java.lang.String, java.lang.String, long, boolean, android.os.Bundle, boolean, java.lang.String):void");
    }
}
