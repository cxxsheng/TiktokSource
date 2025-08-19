package com.bytedance.android.livesdk;

import O.O;
import X.AbstractC212611182c;
import X.C04OK;
import X.C04QB;
import X.C04QS;
import X.C06R2;
import X.C06Z7;
import X.C0E5W;
import X.C1408500meD;
import X.C1408510meE;
import X.C1449550niQ;
import X.C1453700np7;
import X.C1486000ofD;
import X.C1486070ofK;
import X.C1487450ohY;
import X.C14CX;
import X.C14NB;
import X.C1614210s00;
import X.C1720606hl;
import X.C1775106qY;
import X.C17PQ;
import X.C19849712ei;
import X.C1G94;
import X.C1G97;
import X.C1GJ2;
import X.C1GJ8;
import X.C1GJA;
import X.C1GJB;
import X.C1GJV;
import X.C2237211Caa;
import X.C2273031DrG;
import X.C2361391HPa;
import X.C2388441IVb;
import X.C442650HHg;
import X.C468020IGv;
import X.C624702Pa;
import X.C624802Pb;
import X.C653540PdV;
import X.C931440aEl;
import X.C936090aMG;
import X.C936120aMJ;
import X.C936140aML;
import X.C936150aMM;
import X.C936190aMQ;
import X.C936230aMU;
import X.C936400aMl;
import X.C936900aNZ;
import X.C936980aNh;
import X.C937400aON;
import X.InterfaceC1239440iFX;
import X.InterfaceC1241640iJ5;
import X.InterfaceC1269100j1N;
import X.InterfaceC1486080ofL;
import X.InterfaceC1951407dt;
import X.InterfaceC442770HHs;
import X.InterfaceC910710ZhK;
import X.InterfaceC921090Zy4;
import X.InterfaceC936180aMP;
import X.InterfaceC936920aNb;
import X.InterfaceC937410aOO;
import X.InterfaceC944590aZy;
import X.RunnableC2257271DGo;
import Y.ACallableS229S0000000_50;
import Y.AObjectS52S0000000_50;
import Y.ARunnableS171S0000000_50;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.MultiLinkInitializer;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.commonui.LIVE_ENABLE_PLAYER_DROP_FRAME;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.SDKLauncher;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ScreenShotUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.gson.FeedItemTypeAdapter;
import com.bytedance.android.live.gson.RoomTypeAdapter;
import com.bytedance.android.live.initialize.IWTORepeatableTask;
import com.bytedance.android.live.initialize.LiveWTO;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.api.IWTOLogger;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.model.BlackList;
import com.bytedance.android.live.network.model.IBlackList;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.LiveSdkInitHelper;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.LoggerDependHolder;
import com.bytedance.android.livesdk.browse.LiveBrowserService;
import com.bytedance.android.livesdk.chatroom.detail.LiveRoomDurationRetrieveLogger;
import com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.ISmoothResolutionService;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.IFloatWindowManager;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowManager;
import com.bytedance.android.livesdk.init.ProtoDecoderInjectTask;
import com.bytedance.android.livesdk.init.SDKServiceInitTask;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.player.dropframe.IDropFrameService;
import com.bytedance.android.livesdk.player.roisr.IRoiSrService;
import com.bytedance.android.livesdk.player.stratege.ILivePlayerStrategyService;
import com.bytedance.android.livesdk.provideservices.LiveServiceApiImpl;
import com.bytedance.android.livesdk.provideservices.WidgetLiveServiceImpl;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.skin.SkinPreloader;
import com.bytedance.android.livesdk.urge.ExternalGiftService;
import com.bytedance.android.livesdkapi.IPlayerStrategyService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.init.LiveInitializeSettingConfig;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.link.LiveDynamicLayoutInit;
import com.bytedance.android.livesdkapi.performance.IPowerPerfManager;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientPool;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ISummerService;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.android.livesdkapi.wto.IWTOManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.inflater.PriorityAsyncLayoutInflater;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class TTLiveSDKContext {
    public static C04QB sHostServiceWrapper;
    public static final ConcurrentHashMap<Class, Object> sServices = new ConcurrentHashMap<>();
    public static C1G97 sSDKInitListener = null;
    public static List<String> moduleList = Arrays.asList("livehybridimpl", "livesdk", "livektvimpl", "livevs", "livereplay", "livefeed", "interactivityimpl", "roomimpl", "dynamicstrategyimpl", "dslserviceimpl", "livebroadcastintegration", "toolbarserviceimpl", "multilinkintegration", "revenueintegration", "experienceplatform");
    public static List<String> postRegister = Arrays.asList("interactivityimpl");

    public static void idleInit() {
    }

    public static /* synthetic */ LiveBrowserService lambda$semisugar$$init$$0() {
        return new LiveBrowserService();
    }

    public static /* synthetic */ C1449550niQ lambda$semisugar$$init$$1() {
        return new C1449550niQ();
    }

    public static /* synthetic */ LiveActionHandlerImpl lambda$semisugar$$init$$2() {
        return new LiveActionHandlerImpl();
    }

    public static boolean needCatchInitException() {
        return false;
    }

    public static void protoInit() {
    }

    public static C04QB getHostService() {
        return sHostServiceWrapper;
    }

    public static void initBrightnessService() {
        safeNewEmptyInstance("com.bytedance.android.livesdk.chatroom.brightness.LiveBrightnessService");
    }

    public static void initModelX() {
        MultiLinkInitializer.INSTANCE.getClass();
    }

    public static void onBootFinish() {
        ALogger.i("ttlive_init", "onBootFinish run");
    }

    public static void reportAnchorApplicationExitInfo() {
        InterfaceC944590aZy interfaceC944590aZy = NewBroadcastMonitor.LIZIZ;
        if (interfaceC944590aZy != null) {
            interfaceC944590aZy.o6();
        }
    }

    public static String getLiveHostDomain() {
        return ((IHostNetwork) ServiceManager.getService(IHostNetwork.class)).getHostDomain();
    }

    public static ILiveService getLiveService() {
        return (ILiveService) getServiceInternal(ILiveService.class);
    }

    public static void initHotRoomLogService() {
        if (LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING().LIZ) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.performance.HotRoomCollectLogService");
        }
    }

    public static void initI18nPackage() {
        C2361391HPa.LIZIZ().LIZLLL(Locale.CHINA);
    }

    public static void initResolutionService() {
        if (!ServiceManager.LJFF(IResolutionService.class)) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.chatroom.resolution.newresolution.ResolutionService");
        }
    }

    public static void initStrategyService() {
        if (!ServiceManager.LJFF(IStrategyService.class)) {
            safeNewEmptyInstance("com.bytedance.android.live.impl.StrategyService");
        }
    }

    public static /* synthetic */ void lambda$initialize$0() {
        new ProtoDecoderInjectTask().run();
    }

    public static void delayStrategyService() {
        IStrategyService iStrategyService;
        if (LiveFlavorUtils.isDouyin && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null) {
            iStrategyService.init();
        }
    }

    public static void inLib() {
        RoomTypeAdapter roomTypeAdapter = new RoomTypeAdapter();
        GsonBuilder gsonBuilder = C0E5W.LIZ;
        gsonBuilder.registerTypeAdapter(Room.class, roomTypeAdapter);
        gsonBuilder.registerTypeAdapter(FeedItem.class, new FeedItemTypeAdapter());
    }

    public static void initAiService() {
        if (LiveInitSettingKeys.get_LIVE_AI_CONFIG().getEnable()) {
            safeNewEmptyInstance("com.bytedance.android.live.ai.impl.AiService");
            IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
            if (iAiService != null) {
                iAiService.preInit();
            }
        }
    }

    public static void initLiveIO() {
        InterfaceC442770HHs interfaceC442770HHsDnsOptimizer = LivePlayer.playerService().dnsOptimizer();
        if (interfaceC442770HHsDnsOptimizer != null) {
            interfaceC442770HHsDnsOptimizer.sync();
            interfaceC442770HHsDnsOptimizer.LIZJ();
        }
    }

    public static void initLivePlayer() {
        safeNewEmptyInstance("com.bytedance.android.live.platformplayer.service.LivePlatformPlayerService");
        ServiceManager.registerService(ILivePlayerClientPool.class, LivePlayerClientPool.INSTANCE);
        ServiceManager.registerService(C06Z7.class, new C1720606hl());
    }

    public static void initLivePlayerStrategyService() {
        if (LiveInitSettingKeys.get_LIVE_PLAYER_STRATEGY_SWITCH()) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.player.stratege.LivePlayerStrategyService");
            ILivePlayerStrategyService iLivePlayerStrategyService = (ILivePlayerStrategyService) ServiceManager.getService(ILivePlayerStrategyService.class);
            if (iLivePlayerStrategyService != null) {
                iLivePlayerStrategyService.start();
            }
        }
    }

    public static void initNewVideoInnerFloatManager() {
        ILiveService liveService = getLiveService();
        if (liveService != null) {
            liveService.getVideoFloatManager();
        }
        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
        ServiceManager.registerService(IFloatWindowManager.class, C04OK.LIZ());
    }

    public static void initPlayerStrategyService() {
        if (!ServiceManager.LJFF(IPlayerStrategyService.class)) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService");
        }
        IPlayerStrategyService iPlayerStrategyService = (IPlayerStrategyService) ServiceManager.getService(IPlayerStrategyService.class);
        if (iPlayerStrategyService != null) {
            iPlayerStrategyService.start();
        }
    }

    public static void initRoiSrService() {
        if (LiveInitSettingKeys.get_LIVE_ROI_SR_ENABLE()) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl");
            IRoiSrService iRoiSrService = (IRoiSrService) ServiceManager.getService(IRoiSrService.class);
            if (iRoiSrService != null) {
                iRoiSrService.init();
            }
        }
    }

    public static void initSmoothResolutionService() {
        safeNewEmptyInstance("com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.SmoothResolutionServiceImpl");
        ISmoothResolutionService iSmoothResolutionService = (ISmoothResolutionService) ServiceManager.getService(ISmoothResolutionService.class);
        if (iSmoothResolutionService != null) {
            iSmoothResolutionService.init();
        }
    }

    public static Boolean showUserCellularEnable() {
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            return Boolean.valueOf(iLiveCellularService.showUserCellularEnable());
        }
        return Boolean.FALSE;
    }

    public static void switchToCellularNetwork() {
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            iLiveCellularService.LJIJ();
            iLiveCellularService.LLIL(2);
        }
    }

    public static void switchToDefaultNetwork() {
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            iLiveCellularService.LJJIIJZLJL();
            iLiveCellularService.LLIL(0);
        }
    }

    public static void initDropFrameService() {
        if (LIVE_ENABLE_PLAYER_DROP_FRAME.INSTANCE.getValue().intValue() > 0) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.player.dropframe.DropFrameServiceImpl");
            IDropFrameService iDropFrameService = (IDropFrameService) ServiceManager.getService(IDropFrameService.class);
            if (iDropFrameService != null) {
                iDropFrameService.init();
            }
        }
    }

    public static void initGiftResource() {
        getLiveService().initGiftResourceManager(((C1486070ofK) getHostService()).LIZIZ().context());
        Observable.create(new ObservableOnSubscribe() { // from class: X.1GJR
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                TTLiveSDKContext.lambda$initGiftResource$3(observableEmitter);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe();
    }

    public static void initHookForAlphaVideoSurfaceView() {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i == 30 || i == 31 || i == 32) && LiveFlavorUtils.isDouyin) {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.SurfaceViewHacker").getDeclaredMethod("initHook", new Class[0]);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.TTLiveSDKContext", "initHookForAlphaVideoSurfaceView", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void delayInit() {
        ALogger.i("ttlive_init", "delayInit run");
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        if (!liveInitAssistant.optimizeConfig().getSdkLaunchTaskOpt() || LiveSdkInitHelper.isEnableLauncherOpt()) {
            long jLaunchTaskDelayTime = LiveInitSettingKeys.launchTaskDelayTime();
            if (jLaunchTaskDelayTime == 0) {
                C1486000ofD.LIZ.launch(true);
            } else if (jLaunchTaskDelayTime > 0) {
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.14Qm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task.callInBackground(new Callable<Boolean>() { // from class: X.14Qn
                            @Override // java.util.concurrent.Callable
                            public final Boolean call() {
                                C1486000ofD.LIZ.launch(true);
                                return Boolean.TRUE;
                            }
                        });
                    }
                }, jLaunchTaskDelayTime);
            }
        }
        getHostService();
        liveInitAssistant.getClass();
        if (!LiveInitAssistant.LJII.LIZ) {
            delayStrategyService();
        }
    }

    public static void initStreamStrategyOptimizer() {
        IPullStreamService iPullStreamService;
        InterfaceC910710ZhK streamStrategyOptimizer;
        if (LiveInitSettingKeys.get_LIVE_STREAM_STRATEGY_OPTIMIZER() == 1 && (iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class)) != null && (streamStrategyOptimizer = iPullStreamService.getStreamStrategyOptimizer()) != null) {
            PlayerFeatureConfig playerFeatureConfig = (PlayerFeatureConfig) LivePlayer.playerService().getConfig(PlayerFeatureConfig.class);
            if (playerFeatureConfig != null) {
                if (playerFeatureConfig.getEnablePreConnect()) {
                    int iLoadLibrary = iPullStreamService.loadLibrary(4, "ttquic", C936400aMl.class.getClassLoader());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load libttquic.so result: ");
                    sb.append(iLoadLibrary);
                    ALogger.i("TTLiveSDKContext::initStreamStrategyOptimizer", StringBuilderCache.release(sb));
                } else {
                    ALogger.i("TTLiveSDKContext::initStreamStrategyOptimizer", "libttquic.so not going to be loaded");
                }
            }
            ((C936400aMl) streamStrategyOptimizer).LIZ();
        }
    }

    public static void reportDeviceTotalMemory() {
        try {
            if (C1408510meE.LIZ.getValue().booleanValue()) {
                ((ActivityManager) ((C1486070ofK) getHostService()).LIZIZ().context().getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
                String strValueOf = String.valueOf(r0.totalMem / 1.07374182E9f);
                HashMap map = new HashMap();
                map.put("total_memory_GB", strValueOf);
                Npth.addTags(map);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.TTLiveSDKContext", "reportDeviceTotalMemory", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void startHighPriorityTask() {
        AbsTask absTaskLIZIZ;
        int i;
        int i2;
        ALogger.i("ttlive_init", "startHighPriorityTask run");
        SDKLauncher sDKLauncher = C1486000ofD.LIZ;
        AbsTask absTaskLIZIZ2 = sDKLauncher.LIZIZ(0);
        if (absTaskLIZIZ2 != null && absTaskLIZIZ2.isIDLE()) {
            absTaskLIZIZ2.start();
        }
        AbsTask absTaskLIZIZ3 = sDKLauncher.LIZIZ(4);
        if (absTaskLIZIZ3 != null && absTaskLIZIZ3.isIDLE()) {
            absTaskLIZIZ3.start();
        }
        List<C936090aMG> listNoDelayTaskTimeInfos = LiveInitSettingKeys.noDelayTaskTimeInfos();
        if (listNoDelayTaskTimeInfos != null && !listNoDelayTaskTimeInfos.isEmpty()) {
            int i3 = Calendar.getInstance().get(11);
            for (C936090aMG c936090aMG : listNoDelayTaskTimeInfos) {
                if (c936090aMG != null && (absTaskLIZIZ = sDKLauncher.LIZIZ(c936090aMG.LIZ)) != null && absTaskLIZIZ.isIDLE() && (i = c936090aMG.LIZIZ) < (i2 = c936090aMG.LIZJ) && i3 >= i && i3 < i2) {
                    launchTask(sDKLauncher, absTaskLIZIZ);
                }
            }
        }
    }

    public static void setHostServiceWrapper(C04QB c04qb) {
        sHostServiceWrapper = c04qb;
    }

    public static void setSDKInitListener(C1G97 c1g97) {
        sSDKInitListener = c1g97;
    }

    public static <T> T getService(Class<T> cls) {
        return (T) sServices.get(cls);
    }

    public static <T> T getServiceInternal(Class<T> cls) {
        return (T) sServices.get(cls);
    }

    public static /* synthetic */ void lambda$initGiftResource$3(ObservableEmitter observableEmitter) {
        getLiveService().syncGiftList();
    }

    public static void notifySDKInitProcess(float f) {
        C1G97 c1g97 = sSDKInitListener;
        if (c1g97 != null) {
            c1g97.getClass();
            InterfaceC1239440iFX interfaceC1239440iFX = Live.initPeriodListener;
            if (interfaceC1239440iFX != null) {
                interfaceC1239440iFX.LIZ(f);
            }
        }
    }

    public static boolean preInitialize(InterfaceC1486080ofL interfaceC1486080ofL) {
        sHostServiceWrapper = getIHostServiceWrapper(interfaceC1486080ofL);
        preInitComponents(interfaceC1486080ofL);
        return true;
    }

    public static void reportWatchingTag(final IHostApp iHostApp) {
        iHostApp.registerLiveLifeCycleListener(new InterfaceC1269100j1N() { // from class: X.0aEm
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                boolean z;
                FragmentManager supportFragmentManager;
                try {
                    List<Class> allLiveActivity = iHostApp.getAllLiveActivity();
                    boolean z2 = true;
                    if (allLiveActivity != null) {
                        Iterator<Class> it = allLiveActivity.iterator();
                        while (it.hasNext()) {
                            if (it.next().isInstance(activity)) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                    C931440aEl.LIZJ(z);
                    if (!z || !(activity instanceof FragmentActivity) || (supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager()) == null) {
                        z2 = false;
                    } else {
                        Iterator<Fragment> it2 = supportFragmentManager.getFragments().iterator();
                        while (it2.hasNext()) {
                            if (it2.next() instanceof InterfaceC282640Avj) {
                                break;
                            }
                        }
                        z2 = false;
                    }
                    C931440aEl.LJ(z2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.TTLiveSDKContext$8", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) {
                if (z && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper() && !z2 && !C931460aEn.LIZ) {
                    C931460aEn.LIZ = true;
                }
            }
        });
    }

    public static void userAccessStatus(int i) {
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            iLiveCellularService.LJIILJJIL(i);
        }
    }

    public static C04QB getIHostServiceWrapper(InterfaceC1486080ofL interfaceC1486080ofL) {
        C04QB c04qb = sHostServiceWrapper;
        if (c04qb != null) {
            return c04qb;
        }
        synchronized (TTLiveSDKContext.class) {
            C04QB c04qb2 = sHostServiceWrapper;
            if (c04qb2 != null) {
                return c04qb2;
            }
            C1486070ofK c1486070ofK = new C1486070ofK(interfaceC1486080ofL);
            sHostServiceWrapper = c1486070ofK;
            return c1486070ofK;
        }
    }

    public static void initHeadsetService(Context context) {
        if (LiveInitSettingKeys.get_LIVE_HEADSET_SWITCH() > 0) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.headset.HeadsetServiceImpl");
            InterfaceC921090Zy4 interfaceC921090Zy4 = (InterfaceC921090Zy4) ServiceManager.getService(InterfaceC921090Zy4.class);
            if (interfaceC921090Zy4 != null) {
                interfaceC921090Zy4.init(context);
                interfaceC921090Zy4.startListenHeadSetChange();
            }
        }
    }

    public static void initHostService(final InterfaceC1486080ofL interfaceC1486080ofL) {
        InterfaceC937410aOO interfaceC937410aOO = new InterfaceC937410aOO() { // from class: X.1GJH
            @Override // X.InterfaceC937410aOO
            public final <T> T LIZ(Class<T> cls) {
                if (cls == InterfaceC936960aNf.class) {
                    return (T) interfaceC1486080ofL.monitor();
                }
                return (T) TTLiveSDKContext.getService(cls);
            }
        };
        synchronized (C937400aON.class) {
            C937400aON.LIZ = interfaceC937410aOO;
        }
        sHostServiceWrapper = getIHostServiceWrapper(interfaceC1486080ofL);
    }

    public static boolean isLocalTest(C04QB c04qb) {
        if (c04qb == null || !"test".equals(((C1486070ofK) c04qb).LIZIZ().getChannel())) {
            return false;
        }
        return true;
    }

    public static void safeNewEmptyInstance(String str) {
        try {
            C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.TTLiveSDKContext", "safneempins1", "java/lang/Exception", ProfileManager.VERSION);
            handleComponentInitException(O.C("safeNewEmptyInstance ", str), e);
        }
    }

    public static void triggerByActivity(int i) {
        ISummerService iSummerService = (ISummerService) ServiceManager.getService(ISummerService.class);
        if (iSummerService != null) {
            iSummerService.onHostTriggerByActivity();
            iSummerService.setLiveTheme(i);
        }
    }

    public static void initLiveMiddleLayer(InterfaceC1486080ofL interfaceC1486080ofL) {
        new C936140aML();
        C936230aMU c936230aMU = new C936230aMU();
        C936120aMJ c936120aMJ = new C936120aMJ(new InterfaceC936180aMP() { // from class: X.1GJW
        }, c936230aMU, new C04QS(), new C936900aNZ(), new C936190aMQ(), new C936150aMM());
        if (!C936980aNh.LIZIZ) {
            C936980aNh.LIZ = c936120aMJ;
            C936980aNh.LIZIZ = true;
        }
    }

    public static void preInitComponents(InterfaceC1486080ofL interfaceC1486080ofL) {
        safeCallStaticMethod("com.bytedance.android.live.misc.LiveService$$livefeed", "registerService", new Object[0]);
        ServiceManager.LJIIIIZZ(ILiveBrowserService.class, new ACallableS229S0000000_50(0));
        ServiceManager.LJIIIIZZ(InterfaceC1241640iJ5.class, new ACallableS229S0000000_50(1));
        ServiceManager.LJIIIIZZ(IBaseLiveActionHandler.class, new ACallableS229S0000000_50(2));
    }

    public static void triggerSummer(int i) {
        ISummerService iSummerService = (ISummerService) ServiceManager.getService(ISummerService.class);
        if (iSummerService != null) {
            iSummerService.onHostTrigger();
            iSummerService.setLiveTheme(i);
        }
        IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
        if (iAcceleratedService != null) {
            C2273031DrG globalLiveLifecycle = iAcceleratedService.getGlobalLiveLifecycle(1);
            if (globalLiveLifecycle != null) {
                globalLiveLifecycle.onEnter();
            }
            iAcceleratedService.setLiveTheme(i);
        }
    }

    public static boolean tryInitialize(InterfaceC1486080ofL interfaceC1486080ofL) {
        if (needCatchInitException()) {
            try {
                return initialize(interfaceC1486080ofL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.TTLiveSDKContext", "tryInitialize", "java/lang/Throwable", ProfileManager.VERSION);
                LiveTraceLogger.inst().getClass();
                AbstractC212611182c.LJFF("ttlive_init", th);
                throw th;
            }
        }
        return initialize(interfaceC1486080ofL);
    }

    public static void initFeatureService(boolean z) {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("feature_service_init_duration");
        if (LiveInitSettingKeys.get_LIVE_FEATURE_CONFIG().getEnable()) {
            if (!ServiceManager.LJFF(IFeatureService.class)) {
                safeNewEmptyInstance("com.bytedance.android.live.impl.FeatureService");
            }
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null) {
                iFeatureService.init(z, new AObjectS52S0000000_50(0));
                GlobalHandler.LIZIZ().postDelayed(new RunnableC2257271DGo(iFeatureService), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
        liveInitAssistant.markTimeEnd("feature_service_init_duration");
    }

    public static boolean initialize(final InterfaceC1486080ofL interfaceC1486080ofL) {
        boolean zEnableInitServiceOpt;
        boolean z;
        IBlackList iBlackList;
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("livesdk_initialize_duration");
        notifySDKInitProcess(0.3f);
        ALogger.i("ttlive_init", "initialize run");
        LiveInitializeSettingConfig liveInitializeSettingConfigOptimizeConfig = liveInitAssistant.optimizeConfig();
        int threadPoolSize = liveInitializeSettingConfigOptimizeConfig.getThreadPoolSize();
        if (liveInitAssistant.getInitExecutor() != null) {
            threadPoolSize = liveInitAssistant.getInitThreadSize();
        }
        LiveWTO liveWTO = LiveWTO.INSTANCE;
        liveWTO.configJatoOpt(new SSettingKey<Boolean>() { // from class: X.0OoO
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue());
        liveWTO.configThreadPoolSize(liveInitializeSettingConfigOptimizeConfig.getThreadPoolSize());
        liveWTO.configIoThreadPoolSize(liveInitializeSettingConfigOptimizeConfig.getIoThreadPoolSize());
        liveWTO.configInitExecutor(liveInitAssistant.getInitExecutor());
        liveWTO.configLogger(new IWTOLogger() { // from class: X.1DjR
            @Override // com.bytedance.android.live.initialize.api.IWTOLogger
            public final void i(String str, String str2) {
                ALogger.i(str, str2);
            }

            @Override // com.bytedance.android.live.initialize.api.IWTOLogger
            public final void e(String str, String str2, Throwable th) {
                ALogger.e(str, str2, th);
            }
        });
        InterfaceC937410aOO interfaceC937410aOO = new InterfaceC937410aOO() { // from class: X.1GJG
            @Override // X.InterfaceC937410aOO
            public final <T> T LIZ(Class<T> cls) {
                if (cls == InterfaceC936960aNf.class) {
                    return (T) interfaceC1486080ofL.monitor();
                }
                return (T) TTLiveSDKContext.getService(cls);
            }
        };
        synchronized (C937400aON.class) {
            C937400aON.LIZ = interfaceC937410aOO;
        }
        C1G94.LIZJ = System.currentTimeMillis();
        sHostServiceWrapper = getIHostServiceWrapper(interfaceC1486080ofL);
        C04QB sHostServiceWrapper2 = sHostServiceWrapper;
        Intrinsics.checkNotNullParameter(sHostServiceWrapper2, "sHostServiceWrapper");
        try {
            zEnableInitServiceOpt = ((C1486070ofK) sHostServiceWrapper2).LIZLLL().LLIIJI().enableInitServiceOpt();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv638", "enainseropt", "java/lang/Throwable", ProfileManager.VERSION);
            zEnableInitServiceOpt = false;
        }
        if (liveInitializeSettingConfigOptimizeConfig.getSdkLaunchTaskOpt() && threadPoolSize > 1) {
            z = true;
        } else {
            z = false;
        }
        initComponents(interfaceC1486080ofL, z);
        C1GJA c1gja = C1GJB.LIZ;
        C1GJ8 c1gj8 = new C1GJ8();
        new StringBuilder();
        c1gj8.LIZ = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((C1486070ofK) getHostService()).LIZIZ().context()).getPath(), File.separator, "live_kv");
        c1gj8.LIZLLL = false;
        c1gj8.LJ = new C1GJ2() { // from class: X.182e
            @Override // X.C1GJ2
            public final void onLog(int i, String str) {
                LIZIZ(i, str);
            }

            @Override // X.C1GJ2
            public final void LIZ(String str, Throwable th2) {
                LIZIZ(3, str);
                LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                StackTraceElement[] stackTrace = th2.getStackTrace();
                liveTraceLoggerInst.getClass();
                AbstractC212611182c.LJIILJJIL(stackTrace, 6);
            }

            public final void LIZIZ(int i, String str) {
                if (i != 1) {
                    if (i != 2) {
                        LiveTraceLogger.inst().getClass();
                        AbstractC212611182c.LIZLLL("SuperKV", str);
                        return;
                    } else {
                        LiveTraceLogger.inst().getClass();
                        AbstractC212611182c.LJIILL("SuperKV", str);
                        return;
                    }
                }
                LiveTraceLogger.inst().getClass();
                AbstractC212611182c.LJIIJ("SuperKV", str);
            }
        };
        c1gj8.LIZ();
        ServiceManager.registerService(ILiveService.class, new LiveServiceApiImpl());
        ServiceManager.registerService(IWTOManager.class, new IWTOManager() { // from class: X.14Y5
            @Override // com.bytedance.android.livesdkapi.wto.IWTOManager
            public final void cancelRepeatableTask(IWTORepeatableTask iWTORepeatableTask) {
                LiveWTO.INSTANCE.cancelRepeatableTask(iWTORepeatableTask);
            }

            @Override // com.bytedance.android.livesdkapi.wto.IWTOManager
            public final void commitRepeatableTask(IWTORepeatableTask iWTORepeatableTask) {
                LiveWTO.INSTANCE.commitRepeatableTask(iWTORepeatableTask);
            }
        });
        ServiceManager.registerService(IPowerPerfManager.class, new C14CX());
        C1G94.LIZLLL = System.currentTimeMillis();
        if (!z) {
            SDKServiceInitTask sDKServiceInitTask = new SDKServiceInitTask(interfaceC1486080ofL);
            SDKLauncher sDKLauncher = C1486000ofD.LIZ;
            sDKLauncher.LJ(0, sDKServiceInitTask);
            if (!LiveSdkInitHelper.isEnableLauncherOpt()) {
                LiveInitAssistant.INSTANCE.listenTaskExecute(sDKLauncher);
                sDKLauncher.launch(true);
                notifySDKInitProcess(0.9f);
            } else {
                startHighPriorityTask();
                LiveInitAssistant liveInitAssistant2 = LiveInitAssistant.INSTANCE;
                if (LiveInitAssistant.LJI.LIZIZ() && LiveInitAssistant.LJI.LIZJ()) {
                    liveInitAssistant2.listenTaskExecute(sDKLauncher);
                }
            }
        }
        ((INetworkService) ServiceManager.getService(INetworkService.class)).setEnsureProtoDecodersInjected(new ARunnableS171S0000000_50(0));
        C1G94.LJ = System.currentTimeMillis();
        if (zEnableInitServiceOpt) {
            try {
                iBlackList = new IBlackList() { // from class: X.1GJL
                    @Override // com.bytedance.android.live.network.model.IBlackList
                    public final List<String> getBlackList() {
                        return (List) C631920Ojj.LIZ.getValue();
                    }
                };
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.TTLiveSDKContext", "ini", "java/lang/Exception", ProfileManager.VERSION);
                iBlackList = new IBlackList() { // from class: X.1GJM
                    @Override // com.bytedance.android.live.network.model.IBlackList
                    public final List<String> getBlackList() {
                        return (List) C631920Ojj.LIZ.getValue();
                    }
                };
            }
        } else {
            iBlackList = new IBlackList() { // from class: X.1GJN
                @Override // com.bytedance.android.live.network.model.IBlackList
                public final List<String> getBlackList() {
                    return (List) C631920Ojj.LIZ.getValue();
                }
            };
        }
        BlackList.setBlackList(iBlackList);
        LiveInitSettingKeys.get_LIVE_SETTINGS_MONITOR();
        if (LiveInitSettingKeys.get_LIVE_LOGSDK_CONFIG().LIZ()) {
            LiveInitSettingKeys.get_LIVE_LOGSDK_CONFIG();
            C1614210s00.LIZ();
            List<String> _live_log_sdk_spm_black_list = LiveInitSettingKeys.get_LIVE_LOG_SDK_SPM_BLACK_LIST();
            if (_live_log_sdk_spm_black_list != null) {
                C1614210s00.LIZ.addAll(_live_log_sdk_spm_black_list);
            }
        }
        C19849712ei.LIZLLL().LJ = new C1GJV(interfaceC1486080ofL.appContext().getServerDeviceId());
        C17PQ.LIZ.LIZ();
        ScopeManager.LIZ.registerModule(C1453700np7.LIZIZ);
        int i = C1775106qY.LIZ;
        initModelX();
        try {
            Npth.registerSdk(1729, String.valueOf(C468020IGv.LIZ));
            C931440aEl.LIZLLL(false);
            C931440aEl.LJ(false);
            C931440aEl.LIZJ(false);
            reportWatchingTag(((C1486070ofK) getHostService()).LJFF());
            GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.1GJD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IHostContext iHostContextLIZIZ;
                    TTLiveSDKContext.reportDeviceTotalMemory();
                    TTLiveSDKContext.reportAnchorApplicationExitInfo();
                    C04QB hostService = TTLiveSDKContext.getHostService();
                    if (hostService != null && (iHostContextLIZIZ = ((C1486070ofK) hostService).LIZIZ()) != null) {
                        C2376591Htu.LIZIZ(iHostContextLIZIZ.context());
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            PriorityAsyncLayoutInflater.setIgnoreInflateAfterContextDestroy(C1408500meD.LIZ.getValue().booleanValue());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.TTLiveSDKContext", "ini", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LoggerDependHolder.setLoggerDepend(new C06R2());
        TraceMonitor.LJFF(new C2237211Caa());
        ScreenShotUtils.LIZ = new InterfaceC1951407dt() { // from class: X.1GJS
            @Override // X.InterfaceC1951407dt
            public final ILivePlayerClient currentClient() {
                return LivePlatformPlayerManager.getCurrentClient();
            }
        };
        if (interfaceC1486080ofL.appContext() != null && interfaceC1486080ofL.appContext().context() != null) {
            C1487450ohY.LIZ(interfaceC1486080ofL.appContext().context(), LiveInitSettingKeys.get_LIVE_AUDIO_AND_VIDEO_PRIVACY_CONFIG());
        } else {
            ALogger.e("TTLiveSDKContext", "PrivacyFacade init failed; host context is null");
        }
        initHookForAlphaVideoSurfaceView();
        initNewVideoInnerFloatManager();
        LiveRoomDurationRetrieveLogger.LJ();
        ServiceManager.registerService(IWidgetLiveService.class, new WidgetLiveServiceImpl());
        C653540PdV.LIZ = true;
        LiveInitAssistant.INSTANCE.markTimeEnd("livesdk_initialize_duration");
        LiveDynamicLayoutInit.INSTANCE.initLiveDynamicLayout();
        return true;
    }

    public static <T> void registerService(Class<T> cls, T t2) {
        sServices.put(cls, t2);
    }

    public static <T> void unRegisterService(Class<T> cls, T t2) {
        sServices.remove(cls, t2);
    }

    public static void safeNewInstance(String str, Object... objArr) {
        try {
            C624702Pa.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.TTLiveSDKContext", "safeNewInstance", "java/lang/Exception", ProfileManager.VERSION);
            handleComponentInitException(O.C("safeNewInstance ", str), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable] */
    public static void handleComponentInitException(String str, Exception exc) {
        boolean z = exc instanceof InvocationTargetException;
        Exception targetException = exc;
        if (z) {
            targetException = ((InvocationTargetException) exc).getTargetException();
        }
        ALogger.e("TTLiveSDKContext", str, targetException);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTLiveSDKContext");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.ensureNotReachHere(targetException, strRelease);
        }
    }

    public static void safeNewEmptyInstanceWithDummy(String str, String str2) {
        try {
            C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.TTLiveSDKContext", "safeNewEmptyInstanceWithDummy", "java/lang/Exception", ProfileManager.VERSION);
            try {
                C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.TTLiveSDKContext", "safeNewEmptyInstanceWithDummy", "java/lang/Exception", ProfileManager.VERSION);
                handleComponentInitException(O.C("safeNewEmptyInstanceWithDummy ", str, ", ", str2), e2);
            }
        }
    }

    public static void launchTask(SDKLauncher sDKLauncher, AbsTask absTask) {
        AbsTask absTaskLIZIZ;
        List<Integer> preTasks = absTask.getPreTasks();
        if (preTasks != null && !preTasks.isEmpty()) {
            for (Integer num : preTasks) {
                if (num != null && num.intValue() != 0 && num.intValue() != 4 && (absTaskLIZIZ = sDKLauncher.LIZIZ(num.intValue())) != null && absTaskLIZIZ.isIDLE()) {
                    launchTask(sDKLauncher, absTaskLIZIZ);
                }
            }
        }
        if (absTask.isIDLE()) {
            absTask.start();
        }
    }

    public static void initComponents(InterfaceC1486080ofL interfaceC1486080ofL, boolean z) {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("livesdk_component_init_duration");
        ALogger.i("ttlive_init", "initComponents");
        inLib();
        if (liveInitAssistant.getEnablePreInit()) {
            preInitComponents(interfaceC1486080ofL);
        }
        if (z) {
            liveInitAssistant.markInfo("enable_multi_thread_schedule", "true");
            LiveWTO liveWTO = LiveWTO.INSTANCE;
            liveInitAssistant.listenTaskExecute(liveWTO);
            safeNewEmptyInstance("com.bytedance.android.livesdk.chatroom.AudienceSDKServiceImpl");
            safeNewEmptyInstanceWithDummy("com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceImpl", "com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceDummy");
            safeNewInstance("com.bytedance.android.live.network.impl.NetWorkService", new C624802Pb(IHostNetwork.class, interfaceC1486080ofL.network()));
            liveWTO.triggerWTOPeriodTaskExecute(WTOExecutePeriod.LAUNCH.INSTANCE, true);
        } else {
            safeNewEmptyInstance("com.bytedance.android.livesdk.chatroom.AudienceSDKServiceImpl");
            safeNewEmptyInstanceWithDummy("com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceImpl", "com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceDummy");
            safeNewInstance("com.bytedance.android.live.network.impl.NetWorkService", new C624802Pb(IHostNetwork.class, interfaceC1486080ofL.network()));
            for (String str : moduleList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("com.bytedance.android.live.misc.LiveService$$");
                sb.append(str);
                safeCallStaticMethod(StringBuilderCache.release(sb), "registerService", new Object[0]);
            }
            initLiveMiddleLayer(interfaceC1486080ofL);
            initLivePlayer();
            notifySDKInitProcess(0.6f);
        }
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJFF.LIZ() || !ServiceManager.LJFF(IBaseLiveActionHandler.class)) {
            safeNewEmptyInstance("com.bytedance.android.livesdk.schema.LiveActionHandlerImpl");
        }
        safeNewEmptyInstance("com.bytedance.android.live.livepullstream.PullStreamService");
        safeNewEmptyInstance("com.bytedance.android.livesdk.module.LiveSDKService");
        safeNewEmptyInstance("com.bytedance.android.live.multilink.impl.InteractService");
        safeNewEmptyInstance("com.bytedance.android.live.revlink.impl.RevLinkService");
        safeNewEmptyInstance("com.bytedance.android.live.livelink.LiveLinkService");
        safeNewEmptyInstance("com.bytedance.live.livelink.kmp.impl.core.instance.AndroidLiveLinkService");
        safeNewEmptyInstance("com.bytedance.android.live.layer.livelink.LiveRevLinkLayerService");
        safeNewEmptyInstance("com.bytedance.android.live.livepkaudience.PkAudienceLinkServiceImp");
        safeNewEmptyInstance("com.bytedance.android.live.soloktv.SoloKtvServiceDummy");
        safeNewEmptyInstance("com.bytedance.android.livesdk.lottie.LottieService");
        safeNewEmptyInstance("com.bytedance.android.livesdk.feed.tab.FeedUrlService");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.broadcastgame.InteractGameService", "com.bytedance.android.live.broadcastgame.api.InteractGameServiceDummy");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl", "com.bytedance.android.live.openplatform.api.OpenPlatformAnchorServiceDummy");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl", "com.bytedance.android.live.openplatform.api.OpenPlatformAudienceServiceDummy");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.openplatform.impl.base.OpenPlatformOuterServiceImpl", "com.bytedance.android.livesdkapi.openplatform.OpenPlatformOuterServiceDummy");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAnchorServiceImpl", "com.bytedance.android.live.openplatform.api.minigame.OpenPlatformMgAnchorServiceDummy");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAudienceServiceImpl", "com.bytedance.android.live.openplatform.api.minigame.OpenPlatformMgAudienceServiceDummy");
        safeNewEmptyInstance("com.bytedance.android.live.broadcastgame.InteractGameMonitorService");
        boolean z2 = LiveFlavorUtils.isDouyin;
        if (z2 || LiveFlavorUtils.isDylite) {
            safeNewEmptyInstance("com.bytedance.android.live.search.impl.search.LiveSearchService");
        }
        safeNewEmptyInstance("com.bytedance.android.live.revenue.service.recharge.RechargeServiceKt");
        safeNewEmptyInstance("com.bytedance.android.livesdk.livead.LiveMiniAppService");
        safeNewEmptyInstance("com.bytedance.android.live.pushstream.PushStreamService");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.broadcastgame.channel.InteractSourceManager", "com.bytedance.android.live.broadcastgame.api.dummy.InteractSourceManagerDummy");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.broadcast.BroadcastService", "com.bytedance.android.live.broadcast.api.dummy.BroadcastServiceDummy");
        LivePluginSPIManager livePluginSPIManager = LivePluginSPIManager.LJFF;
        C14NB c14nb = new C14NB() { // from class: X.0oEZ
            @Override // X.C14NB
            public final void LIZ() {
                TTLiveSDKContext.safeNewEmptyInstanceWithDummy("com.bytedance.android.live.broadcast.viewmodel.dialog.BroadcastDialogManager", "com.bytedance.android.live.broadcast.api.dummy.BroadcastDialogManagerDummy");
            }
        };
        livePluginSPIManager.getClass();
        LivePluginSPIManager.LJ(c14nb);
        safeNewEmptyInstance("com.bytedance.android.livesdk.chatroom.broadcast.BroadcastSDKServiceImpl");
        safeNewEmptyInstance("com.bytedance.android.livesdk.floatview.VideoFloatWindowOuterService");
        safeNewEmptyInstance("com.bytedance.android.livesdk.feed.LiveFeedOuterService");
        safeNewEmptyInstance("com.bytedance.android.livesdk.service.LiveMiscService");
        safeNewEmptyInstance("com.bytedance.android.live.media.impl.MediaService");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.livesdk.chatroom.vs.cache.VSVideoServiceImp", "com.bytedance.android.livesdkapi.service.dummy.VSVideoServiceDummy");
        safeNewEmptyInstanceWithDummy("com.bytedance.android.live.broadcastgame.qrcode.QRCodeServiceImpl", "com.bytedance.android.live.broadcastgame.api.dummy.QRCodeServiceDummy");
        safeNewEmptyInstance("com.bytedance.android.live.livepullstream.service.CastScreenStreamService");
        safeNewEmptyInstance("com.bytedance.android.livesdk.vscore_impl.VSServiceImpl");
        SkinPreloader.fetchSkinList(true, z2);
        C442650HHg.LIZ().registerActivityLifecycleCallbacks(ActivityUtil.LJ);
        if (z2 && !LiveFlavorUtils.isDylite) {
            LivePluginSPIManager.LJ(new C14NB() { // from class: X.1GJU
                @Override // X.C14NB
                public final void LIZ() {
                    TTLiveSDKContext.safeNewEmptyInstance("com.bytedance.android.live.broadcast.BroadcastMiniGameService");
                }
            });
        }
        if (LiveInitSettingKeys.get_LIVE_IO_PRE_START()) {
            initLiveIO();
        }
        if (!LiveInitAssistant.LJII.LIZ) {
            initStreamStrategyOptimizer();
            initFeatureService(false);
            initAiService();
            initStrategyService();
            initResolutionService();
        }
        initBrightnessService();
        for (String str2 : postRegister) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("com.bytedance.android.live.misc.LiveService$$");
            sb2.append(str2);
            safeCallStaticMethod(StringBuilderCache.release(sb2), "postRegister", new Object[0]);
        }
        safeNewEmptyInstance("com.bytedance.android.livesdk.summer.SummerService");
        safeNewEmptyInstance("com.bytedance.android.livesdk.summer.AcceleratedService");
        safeNewEmptyInstance("com.bytedance.android.live.service.ProfileService");
        safeNewEmptyInstance("com.bytedance.android.live.user.UserServiceV2");
        safeNewEmptyInstance("com.bytedance.android.livesdk.impl.RoomModuleService");
        if (LiveFlavorUtils.isDouyinOnly) {
            safeNewEmptyInstance("com.bytedance.android.format.service.FormatSDKService");
        }
        safeNewEmptyInstance("com.bytedance.android.livesdk.service.RoomReadOnlyHookSet");
        safeNewEmptyInstance("com.bytedance.android.live.core.monitor.TraceMonitorServiceImpl");
        ServiceManager.registerService(IExternalGiftService.class, ExternalGiftService.INSTANCE);
        initRoiSrService();
        initDropFrameService();
        initSmoothResolutionService();
        initHeadsetService(interfaceC1486080ofL.appContext().context());
        initLivePlayerStrategyService();
        initHotRoomLogService();
        LiveInitAssistant liveInitAssistant2 = LiveInitAssistant.INSTANCE;
        liveInitAssistant2.getClass();
        if (!LiveInitAssistant.LJII.LIZ) {
            initPlayerStrategyService();
        }
        liveInitAssistant2.markTimeEnd("livesdk_component_init_duration");
        safeNewEmptyInstance("com.bytedance.android.livesdk.utils.SaaSEmptyStub");
        safeNewEmptyInstance("com.bytedance.android.livesdk.customize.DouyinAccountFollowTool");
    }

    public static void safeCallStaticMethod(String str, String str2, Object... objArr) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C624702Pa.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), str2, C624702Pa.LJI(objArr)), null, C624702Pa.LJII(objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.TTLiveSDKContext", "safeCallStaticMethod", "java/lang/Exception", ProfileManager.VERSION);
            handleComponentInitException(O.C("safeCallStaticMethod ", str, ", ", str2), e);
        }
    }
}
