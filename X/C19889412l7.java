package X;

import Y.ACallableS216S0000000_10;
import Y.ACallableS427S0100000_40;
import Y.ACallableS68S0300000_40;
import Y.AContinuationS685S0100000_40;
import Y.AObjectS310S0100000_19;
import Y.ARunnableS147S0000000_10;
import Y.ARunnableS153S0000000_23;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS171S0200000_40;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS53S1100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dt.trace.base.FullTraceMethodCollector;
import com.bytedance.dt.trace.base.MethodTraceConfig;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.IOnFirstFrameRenderListenerImpl;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchReportOpt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginLocalCheck;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IOnFirstFrameRenderListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.HPModeEntranceCtrlAB;
import com.ss.android.ugc.aweme.degrade.experiment.NewRenderCallBackExp;
import com.ss.android.ugc.aweme.experiment.ColdBootOptV3;
import com.ss.android.ugc.aweme.experiment.ExposeKeyOptExperiment;
import com.ss.android.ugc.aweme.experiment.FeedCacheDelayNetworkAB;
import com.ss.android.ugc.aweme.experiment.FeedPerformanceReportExp;
import com.ss.android.ugc.aweme.experiment.FirstFeedBindOptAB;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.android.ugc.aweme.experiment.TaskAfterBootFinishPriorityDegradeExperiment;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper;
import com.ss.android.ugc.aweme.feed.controller.PlaySessionTracker;
import com.ss.android.ugc.aweme.feed.controller.PlayerCallbackMonitor;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.controller.refactor.base.MaxSizeAndSafeGetNullMap;
import com.ss.android.ugc.aweme.feed.controller.refactor.exp.PrePrepareComponentLeakAb;
import com.ss.android.ugc.aweme.feed.controller.refactor.impl.FeedPerformanceReporter;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.data.AwemeModelManager;
import com.ss.android.ugc.aweme.feed.experiment.FeedPlayerOptimizeDebugLogEnableSetting;
import com.ss.android.ugc.aweme.feed.experiment.GlobalPopupInterceptResumePlayExperiment;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FeedManualResolutionChangedParams;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBitrateChangedParams;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoTaskParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper.MeteorVideoPlayStrategyHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2;
import com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.keva.KevaPreloadHolder;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.BootFinishDelayTimeExperiment;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.specact.f2.FestivalF2Impl;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.DetailRenderType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerExtAppLogExp;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadSessionManager;
import com.ss.android.ugc.aweme.video.preload.experiment.PreloadPromptExp;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12l7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19889412l7 implements InterfaceC2399991IqY {
    public static boolean LJIJI;
    public static boolean LJIJJ;
    public static boolean LJIJJLI;
    public static boolean LJIL;
    public static boolean LJJ;
    public static boolean LJJI;
    public final IBaseListFragmentPanel LIZ;
    public final WeakReference<IBaseListFragmentPanel> LIZIZ;
    public final String LIZJ;
    public final C19891112lO LIZLLL;
    public final C19890712lK LJ;
    public PlayStatusHelper LJFF;
    public QPlayVM LJI;
    public C2037007rh LJII;
    public TransmitHandler LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public final int LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILL;
    public double LJIILJJIL = -0.5d;
    public final MaxSizeAndSafeGetNullMap LJIILLIIL = new MaxSizeAndSafeGetNullMap(100);
    public final C1675440tal LJIIZILJ = C1675450tam.LIZ;
    public final MaxSizeAndSafeGetNullMap LJIJ = new MaxSizeAndSafeGetNullMap(100, -1);

    @Override // X.InterfaceC2399991IqY
    public final void LIZ() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJI() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJII() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJIILL() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJIJ() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void LLILZLL() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void onBuffering() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlayStop() {
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlaying() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2399991IqY
    public final void onRenderFirstFrame(final String str, PlayerFirstFrameEvent playerFirstFrameEvent) throws Throwable {
        String aid;
        String str2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        C19894512lw c19894512lwLIZ;
        String aid2;
        FragmentActivity activity;
        C09B0<Unit> c09b0;
        Fragment fragment;
        C1680020ti9 c1680020ti9;
        FeedItemList feedItemList;
        String str3;
        List<? extends Aweme> list;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI;
        String aid3;
        VideoUrlModel playAddr;
        QArchLiveData<FeedFirstFrameParam> qArchLiveData;
        C1680020ti9 c1680020ti92;
        IOnFirstFrameRenderListener iOnFirstFrameRenderListenerLIZ;
        Video video;
        boolean zLIZ;
        try {
            if (!QPerformanceOptAB.LIZ()) {
                FeedPlayerOptimizeDebugLogEnableSetting.LIZ.getClass();
                zLIZ = FeedPlayerOptimizeDebugLogEnableSetting.LIZ();
            } else {
                FeedPlayerOptimizeDebugLogEnableSetting.LIZ.getClass();
                zLIZ = ((Boolean) FeedPlayerOptimizeDebugLogEnableSetting.LIZIZ.getValue()).booleanValue();
            }
            if (zLIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayerController onRenderFirstFrame() called eventId: ");
                sb.append(playerFirstFrameEvent.getId());
                CrashlyticsWrapper.log(3, "playerOptimize", StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.re.im.fee39", "orenfirfra", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String id = playerFirstFrameEvent.getId();
        int iIntValue = (TextUtils.isEmpty(id) || !this.LJIJ.containsKey(id)) ? -1 : ((Integer) this.LJIJ.get(id)).intValue();
        long jLJFF = this.LJ.LJFF(playerFirstFrameEvent.getId());
        C1263390isA.LIZ("player_render_first_frame");
        C1256520ih5.LIZLLL = true;
        if (TextUtils.equals(this.LIZJ, "homepage_hot")) {
            GoldenHouse.LIZ().LJJIIZ().onRenderFirstFrame(playerFirstFrameEvent.getId());
            Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
            C19873212iV.LIZ().onRenderFirstFrame(playerFirstFrameEvent.getId());
        }
        TaskAfterBootFinishPriorityDegradeExperiment.LIZIZ = true;
        MeteorVideoPlayStrategyHelper meteorVideoPlayStrategyHelper = MeteorVideoPlayStrategyHelper.LIZ;
        Aweme awemeLJIILJJIL = LJIILJJIL();
        meteorVideoPlayStrategyHelper.getClass();
        if (awemeLJIILJJIL != null && awemeLJIILJJIL.isMeteor()) {
            Set<String> set = MeteorVideoPlayStrategyHelper.LIZIZ;
            String aid4 = awemeLJIILJJIL.getAid();
            if (aid4 == null) {
                aid4 = "";
            }
            set.add(MeteorVideoPlayStrategyHelper.LIZ(aid4));
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        final String gitSHA = appContextManager.getGitSHA();
        final String versionName = appContextManager.getVersionName();
        boolean z = false;
        if (MethodTraceConfig.isFullTraceOpen() && MethodTraceConfig.isColdBootForApmTrace()) {
            MethodTraceConfig.setColdBootForApmTrace(false);
            final Set<String> allCurrentTraceMethodIds = FullTraceMethodCollector.getAllCurrentTraceMethodIds();
            if (allCurrentTraceMethodIds != null && !allCurrentTraceMethodIds.isEmpty()) {
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0IIJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(versionName);
                        sb2.append("##");
                        sb2.append(allCurrentTraceMethodIds.size());
                        sb2.append("\n");
                        Iterator it = allCurrentTraceMethodIds.iterator();
                        while (it.hasNext()) {
                            sb2.append((String) it.next());
                            sb2.append("\n");
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("file_name", "douyin/method/" + gitSHA + "_filter_method.txt");
                            jSONObject.put("data", sb2.toString());
                            jSONObject.put("commit_id", gitSHA);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.dt.tra2.MethodTraceHelper$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        OkHttpClient.Builder builder = new OkHttpClient.Builder();
                        builder.addInterceptor(new Interceptor() { // from class: X.0IIM
                            public int LIZ;

                            @Override // okhttp3.Interceptor
                            public final Response intercept(Interceptor.Chain chain) throws InterruptedException {
                                int i;
                                Request request = chain.request();
                                Response responseProceed = chain.proceed(request);
                                while (!responseProceed.isSuccessful() && (i = this.LIZ) < 3) {
                                    int i2 = i + 1;
                                    this.LIZ = i2;
                                    try {
                                        Thread.sleep(i2 * PageSessionHandleDelay.DEFAULT);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.dt.tra2.MethodTraceHelper$RetryInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    responseProceed = chain.proceed(request);
                                }
                                return responseProceed;
                            }
                        });
                        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
                        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), String.valueOf(jSONObject));
                        Request.Builder builder2 = new Request.Builder();
                        builder2.url("https://cloudapi.bytedance.net/faas/services/ttirue/invoke/upload_file");
                        builder2.post(requestBodyCreate);
                        okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newCall(builder2.build()).enqueue(new Callback() { // from class: X.0IIK
                            @Override // okhttp3.Callback
                            public final void onFailure(Call call, IOException iOException) {
                            }

                            @Override // okhttp3.Callback
                            public final void onResponse(Call call, Response response) {
                            }
                        });
                    }
                }));
            }
        }
        C1046320dE3.LIZJ.getClass();
        C1046320dE3.LIZLLL = 0;
        C1046320dE3.LJ = 0L;
        C19890712lK c19890712lK = this.LJ;
        String id2 = playerFirstFrameEvent.getId();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c19890712lK.LJIILJJIL = jElapsedRealtime;
        if (!TextUtils.isEmpty(id2)) {
            c19890712lK.LJII.put(id2, Long.valueOf(jElapsedRealtime));
        }
        synchronized (C19889412l7.class) {
            if (!LJJI) {
                C2370751HkU.LIZIZ().LJFF(System.currentTimeMillis());
                LJJI = true;
            }
        }
        C1240740iHd.LIZ = null;
        if (!this.LJIILL) {
            C20302414Pj.LIZIZ("main_activity_boot");
            this.LJIILL = true;
            LJIJI().postDelayed(new ARunnableS155S0000000_27(24), 0L);
            LJIJI().postDelayed(new ARunnableS155S0000000_27(25), 1000L);
            LJIJI().postDelayed(new ARunnableS155S0000000_27(26), 2000L);
            LJIJI().postDelayed(new ARunnableS155S0000000_27(27), 4000L);
        }
        Aweme awemeLJIILJJIL2 = LJIILJJIL();
        FeedCacheDelayNetworkAB.LIZJ();
        LJJIII(awemeLJIILJJIL2, playerFirstFrameEvent);
        AwemePaasTargetUtilsKt.call(new AObjectS310S0100000_19(this, 9));
        if (WarmBootLogger.LIZ) {
            if (CommonAdDataBaseUtils.LJJJ(awemeLJIILJJIL2)) {
                WarmBootLogger.LIZ().put("is_ad", 1L);
                if (LJJ(awemeLJIILJJIL2)) {
                    WarmBootLogger.LIZ().put("is_encrypt", 1L);
                }
                JSONObject jSONObjectLIZ = C1289620jYT.LIZ(awemeLJIILJJIL2);
                if (jSONObjectLIZ != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                    if (WarmBootLogger.LIZIZ().size() < 10 && !TextUtils.isEmpty("ad_info")) {
                        WarmBootLogger.LIZIZ().put("ad_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
            }
            WarmBootLogger.LIZJ();
        }
        boolean z2 = C816430Vte.LIZ;
        if (((Boolean) HPModeEntranceCtrlAB.LIZ.getValue()).booleanValue()) {
            if (!BizDegradeStrategy.LJ().getBoolean("hp_mode_toast", false)) {
                DuxToast.showText(ApplicationHolder.getApplication(), "已为你开启极速性能模式\n\n可前往【我】- 【设置】中关闭");
                BizDegradeStrategy.LJ().storeBoolean("hp_mode_toast", true);
            }
            C19904312nW c19904312nW = new C19904312nW();
            c19904312nW.LIZ(C816430Vte.LIZ ? 1 : 0, "status");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_performance_status", c19904312nW.LIZ, "com.ss.android.ugc.aweme.feed.controller.refactor.impl.FeedUIPlayListener", "com.ss.android.ugc.aweme.feed.controller.refactor.impl.FeedUIPlayListener", "handleHPModeToast", "()V", "0");
        }
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIIL(16);
        ((IPluginLocalCheck) ServiceManager.get().getService(IPluginLocalCheck.class)).onFirstFrameFinish();
        if (PlayerSettingCenter.getAdjustBrightWhenVVRender() && awemeLJIILJJIL2 != null && (video = awemeLJIILJJIL2.getVideo()) != null) {
            Task.callInBackground(new ACallableS68S0300000_40(this, awemeLJIILJJIL2, video, 1));
        }
        C19893212lj.LJFF(this.LIZJ);
        C20123413hl.LJIIIIZZ(this.LIZJ, DetailRenderType.VIDEO_FIRST_FRAME);
        C19353610gt.LIZJ(this.LIZJ).LJIIIIZZ();
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Activity activityLJIIJ = LJIIJ();
        if (activityLJIIJ != null) {
            PerfServiceImpl.LIZ().getRoutePageReportHelper(null, activityLJIIJ).addContentShowStage(activityLJIIJ);
        }
        C1267790izG.LIZ();
        KevaPreloadHolder.onFirstFeedFirstFrame();
        int i = C1276040jCZ.LIZ;
        if (i == 1) {
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: X.0jCY
                @Override // java.lang.Runnable
                public final void run() {
                    if (C1276040jCZ.LIZ == 1) {
                        C1276110jCg.LIZ = false;
                        ArrayList arrayList = new ArrayList();
                        synchronized (C1276040jCZ.LIZJ) {
                            for (Integer num : C1276040jCZ.LIZLLL.keySet()) {
                                if (!C1276040jCZ.LJ.contains(num)) {
                                    arrayList.add(C1276040jCZ.LIZLLL.get(num));
                                }
                            }
                            C1276040jCZ.LIZLLL.clear();
                        }
                        if (!arrayList.isEmpty()) {
                            Keva repo = Keva.getRepo("keva_preload_res_info");
                            int size = arrayList.size();
                            String[] strArr = new String[size];
                            for (int i2 = 0; i2 < size; i2++) {
                                C1276070jCc c1276070jCc = (C1276070jCc) arrayList.get(i2);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("");
                                sb2.append(c1276070jCc.LIZ);
                                sb2.append("^");
                                sb2.append(c1276070jCc.LIZIZ);
                                sb2.append("^");
                                sb2.append(c1276070jCc.LIZJ);
                                sb2.append("^");
                                sb2.append(c1276070jCc.LIZLLL);
                                sb2.append("^");
                                sb2.append(c1276070jCc.LJ);
                                strArr[i2] = StringBuilderCache.release(sb2);
                            }
                            repo.storeStringArray("last_watch_result", strArr);
                            repo.storeLong("last_watch_version", AppContextManager.INSTANCE.getUpdateVersionCode());
                            repo.storeInt("last_watch_dpi", C1276040jCZ.LIZIZ);
                        }
                    }
                }
            }, 5000L);
        } else if (i == 2) {
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new ARunnableS153S0000000_23(0), 5000L);
        }
        Lazy lazy2 = ExposeKeyOptExperiment.LIZ;
        if (((Number) lazy2.getValue()).intValue() == 2) {
            ABManager.getInstance().getIntValue(true, "expose_key_opt_verify_one", ClientExpManager.expose_key_opt_verify_one());
        } else if (((Number) lazy2.getValue()).intValue() == 3) {
            ABManager.getInstance().getIntValue(true, "expose_key_opt_verify_two", ClientExpManager.expose_key_opt_verify_two());
        }
        Iterator it = ((CopyOnWriteArrayList) C1292570jdE.LIZ.LIZ).iterator();
        while (it.hasNext()) {
            ((AbstractC1292820jdd) it.next()).LJI();
        }
        C0IS9.LIZJ = 1;
        C1243690iMO.LIZIZ = true;
        if (C19909912oQ.LIZIZ) {
            C19909912oQ.LJIIJ = System.currentTimeMillis();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOnFirstFrameRenderListener.class, false);
            if (serviceFromMap != null) {
                iOnFirstFrameRenderListenerLIZ = (IOnFirstFrameRenderListener) serviceFromMap;
            } else {
                iOnFirstFrameRenderListenerLIZ = IOnFirstFrameRenderListenerImpl.LIZ();
            }
            iOnFirstFrameRenderListenerLIZ.LJI();
            C19909912oQ.LIZ(true);
        }
        AppLaunchFpsReportHelp.LIZJ(LJIIJ(), this.LIZJ, false);
        String id3 = playerFirstFrameEvent.getId();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jLJFF;
        Lazy lazy3 = VideoPlayOptKt.LIZ;
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(id3);
            sb2.append("] render totalTime : ");
            sb2.append(jElapsedRealtime2);
            sb2.append(", cacheSize : ");
            sb2.append(iIntValue);
            VideoPlayOptKt.LIZ(StringBuilderCache.release(sb2));
        }
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI2 = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI2 instanceof C1231970i3U) {
            C1231970i3U c1231970i3U = (C1231970i3U) iBaseListFragmentPanelLJIJJLI2;
            c1231970i3U.getClass();
            if (C1232370i48.LIZ && !NoDidFeedServerOptAB.LIZ() && ABManager.getInstance().getBooleanValue(true, "fix_feed_black_background_enable", 31744, true)) {
                if (C1232370i48.LIZ) {
                    C1232370i48.LIZ = false;
                }
                QmiHandler.removeCallbacks2(c1231970i3U.f3106t, c1231970i3U.S);
                c1231970i3U.S.run();
            }
            c1231970i3U.LLLLIL();
        }
        Fragment fragment2 = iBaseListFragmentPanelLJIJJLI2.getFragment();
        if (fragment2 != null) {
            try {
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ca.vid218", "ofirfraren", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        CountDownLatch countDownLatch = C1259400ilj.LIZ;
        if (!C1259400ilj.LIZLLL && C1269840j2Z.LIZJ) {
            C1259400ilj.LIZLLL = true;
            C1259400ilj.LIZIZ.countDown();
        }
        C1BUW.LIZIZ.LIZLLL(this.LIZJ);
        FeedFirstFrameParam feedFirstFrameParam = new FeedFirstFrameParam(iBaseListFragmentPanelLJIJJLI2, playerFirstFrameEvent);
        final Aweme awemeLJIILJJIL3 = LJIILJJIL();
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti92 = qPlayVM.c) != null) {
            c1680020ti92.setValue(feedFirstFrameParam);
        }
        QPlayVM qPlayVM2 = feedPlayerContext.LJFF;
        if (qPlayVM2 != null && (qArchLiveData = qPlayVM2.d) != null) {
            qArchLiveData.setValue(feedFirstFrameParam);
        }
        Iterator<FeedPlayListener> it2 = feedPlayerContext.LJJII(FeedPlayContextObserver.FLAG_RenderFirstFrame).iterator();
        while (it2.hasNext()) {
            it2.next().j9(feedFirstFrameParam);
        }
        if (!TextUtils.isEmpty(str)) {
            this.LJIILLIIL.put(str, str);
        }
        CurPlayVideoRecord curPlayVideoRecord = CurPlayVideoRecord.INSTANCE;
        curPlayVideoRecord.setVideoId(str);
        Session sessionLJI = SessionManager.LJJIIZ.LJI();
        if (sessionLJI != null && C13P7.LIZJ.LIZ(sessionLJI.key) != null) {
            System.currentTimeMillis();
        }
        curPlayVideoRecord.setVideoId(str);
        if (!C411570FyC.LIZJ) {
            C411570FyC.LIZ();
        } else {
            String str4 = "";
            if (CommonAdDataBaseUtils.LJJJ(awemeLJIILJJIL3)) {
                if (awemeLJIILJJIL3 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIILJJIL3)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || (str2 = splashInfo.aid) == null) {
                    str2 = "";
                }
                C411570FyC.LJ = str2;
            }
            Map<String, Long> map = C411570FyC.LIZIZ;
            if (awemeLJIILJJIL3 != null && (aid = awemeLJIILJJIL3.getAid()) != null) {
                str4 = aid;
            }
            map.put(str4, Long.valueOf(System.currentTimeMillis()));
            C18NE.LIZ(new C19893412ll("intercept_play"));
        }
        LJJIIZI(awemeLJIILJJIL3);
        IFeedViewHolder iFeedViewHolderLJIL = LJIL(str);
        if (iFeedViewHolderLJIL != null && iFeedViewHolderLJIL.getAweme() != null && iFeedViewHolderLJIL.getFeedPlayerView() != null) {
            if (!AppLaunchFpsReportHelp.LJIIIZ) {
                C1289510jYI.LIZLLL(awemeLJIILJJIL3, "system_launch");
            }
            if (!C21621719cq.LJJIII(iFeedViewHolderLJIL)) {
                iFeedViewHolderLJIL.getFeedPlayerView().onRenderFirstFrame(playerFirstFrameEvent);
            } else {
                C871930Y2i c871930Y2i = new C871930Y2i(5);
                c871930Y2i.LJFF = iFeedViewHolderLJIL.getAweme().getAid();
                c871930Y2i.LJIIIZ = lValueOf;
                c871930Y2i.LJIIIIZZ = iFeedViewHolderLJIL.getAweme().isFromFamiliarCache();
                long jLJFF2 = iBaseListFragmentPanelLJIJJLI2.getFeedContext().feedPlayerContext().LJFF();
                if ((C21629219e3.LIZLLL(this.LIZLLL.LIZJ) || TextUtils.equals("from_mix_video", this.LIZLLL.LIZJ)) && jLJFF2 > 0) {
                    c871930Y2i.LIZIZ = jLJFF2;
                }
                LJJIIJ(c871930Y2i);
                Video video2 = iFeedViewHolderLJIL.getAweme().getVideo();
                if (video2 != null && (playAddr = video2.getPlayAddr()) != null) {
                    IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
                    C20055213Sh.LJIIJJI(playAddr);
                    iVideoPreloadManagerLIZ.LJJL();
                    if (jLJFF != 0) {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jLJFF;
                        C19892112lY.LIZ.LIZJ = jElapsedRealtime3;
                        if (!PlayerSettingCenter.getRemoveRedundantParameters()) {
                            Task.call(new ACallableS216S0000000_10(0), ThreadPoolHelper.getBackgroundExecutor());
                        }
                        this.LIZLLL.LJIIIIZZ(str);
                        this.LIZLLL.LJIJ.getClass();
                        iBaseListFragmentPanelLJIJJLI2.doOnRenderFirstFrame(LJIILJJIL(), jElapsedRealtime3);
                        Long lValueOf2 = Long.valueOf(jElapsedRealtime3);
                        C19891512lS c19891512lS = (C19891512lS) PlayerExtAppLogExp.LIZIZ.getValue();
                        if (c19891512lS != null) {
                            C19890312lG.LIZ(c19891512lS.LJ(), c19891512lS.LIZLLL(), "deterioration_load_testevent_playing");
                        }
                        if ("homepage_learn".equals(this.LIZJ)) {
                            lValueOf2.longValue();
                            EventBusWrapper.post(new Object() { // from class: X.0UEX
                            });
                        }
                        this.LJ.LJIL = 0L;
                        C19891112lO c19891112lO = this.LIZLLL;
                        PlaySessionTracker playSessionTracker = c19891112lO.LJIJ;
                        c19891112lO.LJIIIIZZ(str);
                        playSessionTracker.getClass();
                    }
                }
                C19889512l8.LIZ.getClass();
                int i2 = C19889512l8.LIZJ;
                if (i2 <= 512) {
                    if ((i2 & (C19889512l8.LIZLLL - 1)) == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(C19889512l8.LIZIZ);
                        sb3.append(C19889512l8.LIZJ);
                        C19889512l8.LIZ(StringBuilderCache.release(sb3));
                        C19889512l8.LIZLLL *= 2;
                    }
                    C19889512l8.LIZJ++;
                }
                LJIJI().postDelayed(new ARunnableS155S0000000_27(28), 2500L);
                LJIJI().postDelayed(new ARunnableS363S0100000_27(this, 39), BootFinishDelayTimeExperiment.getDelayTime());
                GoldenHouse.LIZ().onRenderFirstFrame();
                AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.13sC
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C19889412l7 c19889412l7 = this.a;
                        String str5 = str;
                        CallScope callScope = (CallScope) obj;
                        c19889412l7.getClass();
                        callScope.on(2, new ARunnableS53S1100000_40(c19889412l7, str5, 0));
                        return callScope.onDefault(new ARunnableS53S1100000_40(c19889412l7, str5, 1));
                    }
                });
                if (PlayerLog.LIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onRenderFirstFrame() called with: sourceId = [");
                    sb4.append(str);
                    sb4.append("]");
                    PlayerLog.LIZ(StringBuilderCache.release(sb4));
                }
                Aweme aweme = iFeedViewHolderLJIL.getAweme();
                GlobalAcViewModelImpl.LJIIJJI().LJ(this.LIZLLL.LIZIZ, aweme);
                if (TextUtils.equals(this.LIZJ, "homepage_hot")) {
                    RecommendFeedAIHelper.LIZ.getClass();
                    if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
                        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
                            String aid5 = aweme.getAid();
                            if (aid5 != null) {
                                C1021150cZS c1021150cZS = RecommendFeedAIHelper.LJII.get(aid5);
                                if (c1021150cZS != null) {
                                    c1021150cZS.LIZ = true;
                                }
                                RecommendFeedAIHelper.LJIIJ.remove(aid5);
                            }
                        } else {
                            System.out.print((Object) "SmartClientHelper - recommendRenderFirstFrame：aweme == null || TextUtils.isEmpty(aweme.aid)");
                        }
                    }
                }
                C1024930cfY c1024930cfY = C1024930cfY.LIZ;
                String str5 = this.LIZJ;
                int i3 = this.LIZLLL.LIZIZ;
                c1024930cfY.getClass();
                C1023940cdx.LIZ.getClass();
                if (C1023940cdx.LIZIZ) {
                    if (TextUtils.equals(str5, "homepage_hot")) {
                        if (aweme != null && (aid3 = aweme.getAid()) != null) {
                            C1024930cfY.LIZLLL.add(aid3);
                        }
                        if (CollectionsKt___CollectionsKt.contains(C1024930cfY.LJ, aweme != null ? aweme.getAid() : null)) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("aid", aweme != null ? aweme.getAid() : null);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_feed_duplicate_again_consume", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.data.repeat.RecommendDuplicateConsumptionHelper", "com.ss.android.ugc.aweme.feed.data.repeat.RecommendDuplicateConsumptionHelper", "feedRenderFirstFrame", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;I)V", "0");
                        }
                    } else if (aweme != null && !aweme.isAd() && !aweme.isLive() && aweme.questionnaire == null && !Intrinsics.areEqual(str5, "related_video_page") && (aweme.getAwemeType() == 0 || aweme.getAwemeType() == 4 || aweme.getAwemeType() == 68 || aweme.isMeteor())) {
                        HashMap<String, C1023960cdz> map2 = C1024930cfY.LIZJ;
                        if (map2.size() > C170300eI.LIZ) {
                            map2.clear();
                        }
                        String aid6 = aweme.getAid();
                        if (aid6 == null) {
                            aid6 = "";
                        }
                        map2.put(aid6, new C1023960cdz(str5, i3, System.currentTimeMillis()));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("catch aid list : ");
                        sb5.append(map2);
                        StringBuilderCache.release(sb5);
                    }
                }
                String str6 = this.LIZJ;
                int i4 = this.LIZLLL.LIZIZ;
                InterfaceC1659530tB6 feedContext = LJIJJLI() != null ? LJIJJLI().getFeedContext() : null;
                SafetyControlManager.LIZ.getClass();
                SafetyControlManager.LJIILJJIL(aweme, str6, i4, feedContext);
                if (aweme != null) {
                    Music music = aweme.getMusic();
                    C744890T3s.LIZ = String.valueOf(music != null ? Long.valueOf(music.getId()) : null);
                    C744890T3s.LIZIZ = aweme.getStickerIDs();
                    aweme.getAwemeType();
                }
                iBaseListFragmentPanelLJIJJLI2.getFeedContext().feedPlayerContext().LJJIIZI(new AbstractC19892712le() { // from class: X.12lb
                    {
                        PlayerHelper.LIZ.getClass();
                        ((Boolean) PlayerHelper.LJI.getValue()).booleanValue();
                    }
                }, false);
                if (this.LIZLLL.LJIIJ && (iBaseListFragmentPanelLJIJJLI = LJIJJLI()) != null) {
                    iBaseListFragmentPanelLJIJJLI.preparePreload(str);
                }
            }
        }
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.13sD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C19889412l7 c19889412l7 = this.a;
                Aweme aweme2 = awemeLJIILJJIL3;
                CallScope callScope = (CallScope) obj;
                c19889412l7.getClass();
                callScope.on(2, new ARunnableS171S0200000_40(c19889412l7, aweme2, 0));
                return callScope.onDefault(new ARunnableS147S0000000_10(11));
            }
        });
        C1020710cYk c1020710cYk = C1269800j2V.LIZJ;
        if (c1020710cYk != null) {
            long jLIZJ = ((C0UON) FirstFeedBindOptAB.LIZJ.getValue()).LIZJ();
            if (jLIZJ > 0 && (c1020710cYk.LJ != null || c1020710cYk.LJFF != null)) {
                if (!c1020710cYk.LIZJ()) {
                    feedItemList = c1020710cYk.LJFF;
                    if (feedItemList == null) {
                        str3 = "normalData";
                        Intrinsics.throwUninitializedPropertyAccessException(str3);
                        feedItemList = null;
                    }
                    feedItemList.setAppendCache(true);
                    if (2 == c1020710cYk.LJII) {
                        c1020710cYk.LIZLLL(jLIZJ, true, true);
                        c1020710cYk.LJII = 3;
                    }
                } else {
                    feedItemList = c1020710cYk.LJ;
                    if (feedItemList == null) {
                        str3 = "dataFromCache";
                        Intrinsics.throwUninitializedPropertyAccessException(str3);
                        feedItemList = null;
                    }
                    feedItemList.setAppendCache(true);
                    if (2 == c1020710cYk.LJII && (list = c1020710cYk.LIZLLL) != null && list.size() > 1) {
                        c1020710cYk.LIZLLL(jLIZJ, true, true);
                        c1020710cYk.LJII = 3;
                    }
                }
            }
        }
        C0IMV c0imv = new C0IMV(str);
        c0imv.LIZIZ = 7;
        c0imv.LIZLLL = System.currentTimeMillis();
        FeedPlayerContext feedPlayerContext2 = LJIIZILJ().feedPlayerContext();
        feedPlayerContext2.getClass();
        QPlayVM qPlayVM3 = feedPlayerContext2.LJFF;
        if (qPlayVM3 != null && (c1680020ti9 = qPlayVM3.w) != null) {
            c1680020ti9.setValue(c0imv);
        }
        C1263390isA.LIZIZ("player_render_first_frame");
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.137l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str7;
                int iLJIIJ;
                int iIntValue2;
                Aweme aweme2;
                Aweme aweme3;
                String aid7;
                FeedSmartVolumeManagerV2 feedSmartVolumeManagerV22 = FeedSmartVolumeManagerV2.LIZ;
                int bootType = PerfServiceImpl.LIZ().getBootInfo().getBootType();
                int i5 = 1;
                String str8 = "cold";
                int awemeType = -1;
                String str9 = "";
                if (bootType != 1) {
                    if (bootType != 2) {
                        if (bootType != 3) {
                            iLJIIJ = -1;
                            iIntValue2 = -1;
                            str7 = "";
                        } else {
                            BehaviorSubject<Integer> behaviorSubject = FeedSmartVolumeManagerV2.LJIIIZ;
                            Integer value = behaviorSubject.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                            behaviorSubject.onNext(Integer.valueOf(value.intValue() + 1));
                            Integer value2 = behaviorSubject.getValue();
                            if (value2 != null && value2.intValue() == 1) {
                                iIntValue2 = FeedSmartVolumeManagerV2.LJIIJ();
                                str7 = "launch_volume_status";
                            } else {
                                iIntValue2 = -1;
                                str7 = "";
                            }
                            Integer value3 = behaviorSubject.getValue();
                            if (value3 != null && value3.intValue() == 5) {
                                iLJIIJ = FeedSmartVolumeManagerV2.LJIIJ();
                                FeedSmartVolumeManagerV2.LJ(bootType, iLJIIJ);
                                str7 = "launch_5vv_volume";
                            } else {
                                iLJIIJ = -1;
                            }
                            str8 = "hot";
                        }
                    } else {
                        BehaviorSubject<Integer> behaviorSubject2 = FeedSmartVolumeManagerV2.LJIIIIZZ;
                        Integer value4 = behaviorSubject2.getValue();
                        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Int");
                        behaviorSubject2.onNext(Integer.valueOf(value4.intValue() + 1));
                        Integer value5 = behaviorSubject2.getValue();
                        if (value5 != null && value5.intValue() == 1) {
                            iIntValue2 = FeedSmartVolumeManagerV2.LJIIJ();
                            str7 = "launch_volume_status";
                        } else {
                            iIntValue2 = -1;
                            str7 = "";
                        }
                        Integer value6 = behaviorSubject2.getValue();
                        str8 = "warm";
                        if (value6 != null && value6.intValue() == 5) {
                            iLJIIJ = FeedSmartVolumeManagerV2.LJIIJ();
                            str7 = "launch_5vv_volume";
                        } else {
                            iLJIIJ = -1;
                        }
                    }
                } else {
                    BehaviorSubject<Integer> behaviorSubject3 = FeedSmartVolumeManagerV2.LJII;
                    Integer value7 = behaviorSubject3.getValue();
                    Intrinsics.checkNotNull(value7, "null cannot be cast to non-null type kotlin.Int");
                    behaviorSubject3.onNext(Integer.valueOf(value7.intValue() + 1));
                    Integer value8 = behaviorSubject3.getValue();
                    if (value8 != null && value8.intValue() == 1) {
                        str7 = "launch_volume_status";
                    } else {
                        str7 = "";
                    }
                    Integer value9 = behaviorSubject3.getValue();
                    if (value9 != null && value9.intValue() == 5) {
                        iLJIIJ = FeedSmartVolumeManagerV2.LJIIJ();
                        FeedSmartVolumeManagerV2.LJ(bootType, iLJIIJ);
                        str7 = "launch_5vv_volume";
                    } else {
                        iLJIIJ = -1;
                    }
                    iIntValue2 = ((Number) FeedSmartVolumeManagerV2.LJIIJ.getValue()).intValue();
                }
                if (!TextUtils.isEmpty(str7)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("launch_volume_pct", Float.valueOf(FeedSmartVolumeManagerV2.LJIIL(feedSmartVolumeManagerV22, iIntValue2)));
                        jSONObject.put("launch_type", str8);
                        jSONObject.put("earphone_status", FeedSmartVolumeManagerV2.LIZLLL());
                        if (Intrinsics.areEqual(str7, "launch_5vv_volume")) {
                            jSONObject.put("5vv_volume_pct", Float.valueOf(FeedSmartVolumeManagerV2.LJIIL(feedSmartVolumeManagerV22, iLJIIJ))).put("volume_max_index", FeedSmartVolumeManagerV2.LJIIIZ()).put("volume_min_index", ((Number) FeedSmartVolumeManagerV2.LIZLLL.getValue()).intValue()).put("speaker_volume_max_db", Float.valueOf(((Number) FeedSmartVolumeManagerV2.LJ.getValue()).floatValue())).put("speaker_volume_min_db", Float.valueOf(((Number) FeedSmartVolumeManagerV2.LJFF.getValue()).floatValue())).put("speaker_volume_db_array", FeedSmartVolumeManagerV2.LJI.getValue());
                        }
                        if (Intrinsics.areEqual(str7, "launch_volume_status")) {
                            String str10 = FeedVolumeMocHelper.LIZ;
                            jSONObject.put("item_source", FeedVolumeMocHelper.LIZLLL());
                            WeakReference<Aweme> weakReference = FeedVolumeMocHelper.LIZIZ;
                            if (weakReference != null && (aweme3 = weakReference.get()) != null && (aid7 = aweme3.getAid()) != null) {
                                str9 = aid7;
                            }
                            jSONObject.put("group_id", str9);
                            WeakReference<Aweme> weakReference2 = FeedVolumeMocHelper.LIZIZ;
                            if (weakReference2 != null && (aweme2 = weakReference2.get()) != null) {
                                awemeType = aweme2.getAwemeType();
                            }
                            jSONObject.put("aweme_type", awemeType);
                            int iLJ = FeedSmartVolumeManagerV2.LJIIJJI;
                            if (iLJ < 0) {
                                iLJ = FeedVolumeMocHelper.LJ();
                            }
                            jSONObject.put("adjusted_volume_pct", Float.valueOf(FeedSmartVolumeManagerV2.LJIIL(feedSmartVolumeManagerV22, iLJ)));
                            if (FeedSmartVolumeManagerV2.LJIIJJI < 0) {
                                i5 = 0;
                            }
                            jSONObject.put("is_auto_adjusted", i5);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vol.fee49", "rlauvowhplint1", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str7, jSONObject, "com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2", "com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2", "reportLaunchVolumeWhenPlayInternal", "()V", "0");
                }
            }
        }, ABManager.getInstance().getLongValue(true, "feed_smart_volume_report_delay_time", 31744, 0L), TimeUnit.MILLISECONDS);
        String aid7 = "";
        if (awemeLJIILJJIL3 != null && (aid7 = awemeLJIILJJIL3.getAid()) == null) {
            aid7 = "";
        }
        C19891112lO c19891112lO2 = this.LIZLLL;
        Pair<String, Boolean> pair = new Pair<>(aid7, Boolean.TRUE);
        c19891112lO2.getClass();
        c19891112lO2.LJIIJJI = pair;
        Aweme awemeLJIILJJIL4 = LJIILJJIL();
        if (awemeLJIILJJIL4 != null) {
            EventBusWrapper.post(new C318820CUz(awemeLJIILJJIL4.getAid()));
        }
        if (((Boolean) GlobalPopupInterceptResumePlayExperiment.LIZ.getValue()).booleanValue() && (fragment = iBaseListFragmentPanelLJIJJLI2.getFragment()) != null && FestivalF2Impl.LJ().LIZ(fragment.getActivity())) {
            iBaseListFragmentPanelLJIJJLI2.getFeedContext().feedPlayerContext().LJJIII();
        }
        if (iBaseListFragmentPanelLJIJJLI2.getFragment() != null && (activity = iBaseListFragmentPanelLJIJJLI2.getFragment().getActivity()) != null) {
            C2001707m0 c2001707m0LIZ = C1970907h2.LIZ(activity);
            if (c2001707m0LIZ.Yk1(LJIILJJIL() == null ? null : LJIILJJIL().getAid()) && c2001707m0LIZ.c) {
                iBaseListFragmentPanelLJIJJLI2.getFeedContext().feedPlayerContext().LJJIII();
                C1970907h2.LIZ(activity).Zk1();
            }
            C09DU c09duLIZ = C03C9.LIZ(activity);
            if (c09duLIZ != null && (c09b0 = c09duLIZ.a) != null) {
                c09b0.postValue(Unit.INSTANCE);
            }
        }
        if (FeedVolumeMocHelper.LJI == null) {
            Observable.fromCallable(new Callable() { // from class: X.137j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str7 = FeedVolumeMocHelper.LIZ;
                    int iLJ = FeedSmartVolumeManagerV2.LJIIJJI;
                    if (iLJ <= 0) {
                        String str8 = FeedVolumeMocHelper.LIZ;
                        iLJ = FeedVolumeMocHelper.LJ();
                    }
                    FeedVolumeMocHelper.LJ = iLJ;
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    Activity currentActivity = appMonitor.getCurrentActivity();
                    if (currentActivity != null) {
                        String str9 = FeedVolumeMocHelper.LIZ;
                        FeedVolumeMocHelper.LIZ(currentActivity);
                    }
                    FeedVolumeMocHelper.LJI = appMonitor.getActivityCreatedOb().subscribe(new Consumer() { // from class: X.137k
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            C692702gM c692702gM = (C692702gM) obj;
                            if (c692702gM != null && c692702gM.LIZ != null) {
                                String str10 = FeedVolumeMocHelper.LIZ;
                                Activity activity2 = c692702gM.LIZ;
                                Intrinsics.checkNotNull(activity2);
                                FeedVolumeMocHelper.LIZ(activity2);
                            }
                        }
                    });
                    FeedVolumeMocHelper.LJII = FeedVolumeMocHelper.LJFF.subscribeOn(Schedulers.io()).debounce(3L, TimeUnit.SECONDS).subscribe(new Consumer() { // from class: X.137i
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            String aid8;
                            Aweme aweme2;
                            Aweme aweme3;
                            String str10 = FeedVolumeMocHelper.LIZ;
                            int iLJ2 = FeedVolumeMocHelper.LJ();
                            if (iLJ2 != FeedVolumeMocHelper.LJ) {
                                float fLJI = FeedVolumeMocHelper.LJI(iLJ2);
                                float fLJI2 = FeedVolumeMocHelper.LJI(FeedVolumeMocHelper.LJ);
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("earphone_status", FeedVolumeMocHelper.LIZIZ());
                                eventMapBuilderNewBuilder2.appendParam("from_volume_pct", Float.valueOf(fLJI2));
                                eventMapBuilderNewBuilder2.appendParam("to_volume_pct", Float.valueOf(fLJI));
                                eventMapBuilderNewBuilder2.appendParam("volume_pct_diff", Float.valueOf(fLJI - fLJI2));
                                eventMapBuilderNewBuilder2.appendParam("item_source", FeedVolumeMocHelper.LIZLLL());
                                WeakReference<Aweme> weakReference = FeedVolumeMocHelper.LIZIZ;
                                Integer numValueOf = null;
                                if (weakReference != null && (aweme3 = weakReference.get()) != null) {
                                    aid8 = aweme3.getAid();
                                } else {
                                    aid8 = null;
                                }
                                eventMapBuilderNewBuilder2.appendParam("group_id", aid8);
                                eventMapBuilderNewBuilder2.appendParam("enter_from", FeedVolumeMocHelper.LIZ);
                                WeakReference<Aweme> weakReference2 = FeedVolumeMocHelper.LIZIZ;
                                if (weakReference2 != null && (aweme2 = weakReference2.get()) != null) {
                                    numValueOf = Integer.valueOf(aweme2.getAwemeType());
                                }
                                eventMapBuilderNewBuilder2.appendParam("aweme_type", numValueOf);
                                eventMapBuilderNewBuilder2.appendParam("play_order", C20058113Tk.LIZLLL);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("active_adjust_volume", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper", "com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper$registerVolumeCallback$1$4", "accept", "(Ljava/lang/Integer;)V", "0");
                                FeedVolumeMocHelper.LJ = iLJ2;
                            }
                        }
                    });
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }
        if (AnonymousClass0175.LIZ) {
            if (AnonymousClass0175.LIZIZ) {
                CleanModeServiceImpl.LJJIIJZLJL().checkXiaomiPushPermission(iBaseListFragmentPanelLJIJJLI2.getFragment().getActivity());
            }
        } else {
            AnonymousClass0175.LIZ = false;
        }
        if (awemeLJIILJJIL3 != null) {
            MainThreadExecutor.INSTANCE.execute(new ARunnableS171S0200000_40(iBaseListFragmentPanelLJIJJLI2, awemeLJIILJJIL3, 1));
        }
        PlayerCallbackMonitor.LIZ.getClass();
        PlayerCallbackMonitor.LIZ("on_render_first_frame", str);
        MLCommonService.instance().onPlayFirstFrame(awemeLJIILJJIL3, this.LIZJ);
        InteractivePlayableVideoViewHolder.u4.LIZ = !C1653670t1e.LIZ(awemeLJIILJJIL3);
        InteractivePlayableVideoViewHolder.v4.LIZ = !C2032007qt.LIZ(awemeLJIILJJIL3);
        C19891112lO c19891112lO3 = this.LIZLLL;
        if (c19891112lO3.LJIILL == C19517111Hi.LIZ) {
            c19891112lO3.LJIILL = new C19516911Hg(str);
        }
        if (C180800fz.LIZ && C03UK.LIZ) {
            C03UK.LIZ = false;
            z = false;
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).initService().avCameraInitManagerInit(true, false, 0, false, false);
        }
        if (awemeLJIILJJIL3 != null && (aid2 = awemeLJIILJJIL3.getAid()) != null) {
            float f = C142900Zs.LIZ;
            if (f > 0.0f && C03UK.LIZ(awemeLJIILJJIL3, aid2) >= f) {
                boolean z3 = z;
                boolean z4 = z;
                boolean z5 = z;
                z = z;
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).initService().avCameraInitManagerInit(z3, true, z4 ? 1 : 0, z5, z);
            }
        }
        if (GoneViewODFirstFeedExperiment.LIZ) {
            if (ABManager.getInstance().getBooleanValue(true, "gone_view_on_demand_first_feed_enable", 31744, z)) {
                C818160VwR.setIsOptOpen(z);
            }
            if (ABManager.getInstance().getBooleanValue(true, "gone_view_on_demand_first_feed_open", 31744, z)) {
                C818160VwR.setIsOptOpen(true);
            }
        }
        GoneViewODFirstFeedExperiment.LIZ = z;
        C1238810iEW.LIZ(this.LIZJ);
        if (LJIJI || (c19894512lwLIZ = C19894612lx.LIZ()) == null || c19894512lwLIZ.LIZIZ() || c19894512lwLIZ.LIZLLL() == null || c19894512lwLIZ.LIZLLL().isEmpty()) {
            return;
        }
        Task.delay(r3.LIZ() * 1000).continueWith(new AContinuationS685S0100000_40(C19894612lx.LIZ(), 0), Task.BACKGROUND_EXECUTOR);
        LJIJI = true;
    }

    public final Context LJIILIIL() {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI != null) {
            return iBaseListFragmentPanelLJIJJLI.getContext();
        }
        return null;
    }

    public final Activity LJIIJ() {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI == null || iBaseListFragmentPanelLJIJJLI.getFeedContext() == null) {
            return null;
        }
        return iBaseListFragmentPanelLJIJJLI.getFeedContext().getActivityP();
    }

    public final Aweme LJIILJJIL() {
        if (LJIJJLI() != null) {
            return LJIIJJI(LJIJJLI().getCurFeedViewHolder());
        }
        return null;
    }

    public final InterfaceC1659530tB6 LJIIZILJ() {
        if (LJIJJLI() != null) {
            return LJIJJLI().getFeedContext();
        }
        return null;
    }

    public final Handler LJIJI() {
        if (this.LJIIIIZZ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedUIPlayListener_getHandler_mHandler");
            this.LJIIIIZZ = transmitHandler;
        }
        return this.LJIIIIZZ;
    }

    public final IBaseListFragmentPanel LJIJJLI() {
        if (PrePrepareComponentLeakAb.LIZ()) {
            return this.LIZIZ.get();
        }
        return this.LIZ;
    }

    public final void LJJIFFI() {
        if ("homepage_hot".equals(this.LIZJ)) {
            C1255200iex c1255200iex = C1255200iex.LIZ;
            Activity activityLJIIJ = LJIIJ();
            c1255200iex.getClass();
            C1255200iex.LIZIZ(activityLJIIJ, 1004, "play_failed");
        }
    }

    public final boolean LJJI() {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI == null) {
            return false;
        }
        AbsFragment absFragment = (AbsFragment) iBaseListFragmentPanelLJIJJLI.getFragment();
        if (absFragment == null) {
            if (iBaseListFragmentPanelLJIJJLI.getFeedContext() == null || iBaseListFragmentPanelLJIJJLI.getFeedContext().getActivityP() == null || iBaseListFragmentPanelLJIJJLI.getFeedContext().getActivityP().isFinishing()) {
                return false;
            }
            return true;
        }
        return absFragment.isViewValid();
    }

    public final void LJJII() {
        Context contextLJIILIIL = LJIILIIL();
        if (!LJJ && contextLJIILIIL != null && (contextLJIILIIL instanceof FragmentActivity) && C206400k7.LIZ) {
            LJJ = true;
            C0M4G.LIZ((FragmentActivity) contextLJIILIIL).f4534m.setValue(2);
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onDecoderBuffering(boolean z) {
        this.LJ.LJIIIIZZ(z, false);
    }

    public static Aweme LJIIJJI(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder != null) {
            return iFeedViewHolder.getAweme();
        }
        return null;
    }

    public final IFeedViewHolder LJIL(String str) {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI == null) {
            return null;
        }
        return iBaseListFragmentPanelLJIJJLI.getViewHolderByAwemeId(str);
    }

    public static long LJIIL(Aweme aweme) {
        if (aweme != null && aweme.getVideo() != null && aweme.getVideo().getDuration() > 0) {
            return aweme.getVideo().getDuration();
        }
        return 0L;
    }

    @Override // X.InterfaceC2399991IqY
    public final void I1(FeedTryPreRenderParam param) {
        C1680020ti9 c1680020ti9;
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        Intrinsics.checkNotNullParameter(param, "param");
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.D) != null) {
            c1680020ti9.setValue(param);
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJFF(Fragment fragment) {
        this.LJI = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
        this.LJII = (C2037007rh) ViewModelProviders.of(fragment).get(C2037007rh.class);
    }

    public static boolean LJJ(Aweme aweme) {
        if (aweme != null && aweme.getVideo() != null && aweme.getVideo().getPlayAddr() != null && !TextUtils.isEmpty(aweme.getVideo().getPlayAddr().getaK())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2399991IqY
    public final void LJ(int i) {
        AbstractC19892712le abstractC19892712le;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI != null) {
            FeedPlayerContext feedPlayerContext = iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext();
            PlayerHelper.LIZ.getClass();
            if (i >= ((Number) PlayerHelper.LJIIL.getValue()).intValue()) {
                abstractC19892712le = new AbstractC19891912lW() { // from class: X.12lV
                };
            } else {
                abstractC19892712le = new AbstractC19891912lW() { // from class: X.12lX
                };
            }
            feedPlayerContext.LJJIIZI(abstractC19892712le, false);
        }
    }

    public final void LJJIIZ(int i) {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI != null && (iFeedViewHolderLJIIL = ((PlayerControllerV2) iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext().LIZIZ.mPlayerController).LJIIL()) != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.LIZIZ(i);
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onRenderFirstFrameFromResume(String str) {
        C1680020ti9 c1680020ti9;
        FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam = new FeedFirstFrameFromResumeParam(str);
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.r) != null) {
            c1680020ti9.setValue(feedFirstFrameFromResumeParam);
        }
        Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.A0).iterator();
        while (it.hasNext()) {
            it.next().Ao(feedFirstFrameFromResumeParam);
        }
    }

    public final long LJIILLIIL(Aweme aweme) {
        Video video;
        int duration;
        if ((aweme != null || (aweme = LJIILJJIL()) != null) && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0) {
            return duration;
        }
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI == null) {
            return 0L;
        }
        long jLJIIIIZZ = iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext().LJIIIIZZ();
        if (jLJIIIIZZ > 0) {
            return jLJIIIIZZ;
        }
        InterfaceC19891012lN interfaceC19891012lN = (InterfaceC19891012lN) C1328480kZ9.LIZ(iBaseListFragmentPanelLJIJJLI.getFragment()).getAbility(InterfaceC19891012lN.class);
        if (interfaceC19891012lN != null) {
            return interfaceC19891012lN.LLLLZI();
        }
        return -1L;
    }

    public final void LJJIIJ(C871930Y2i c871930Y2i) {
        Intent intent;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI != null) {
            iBaseListFragmentPanelLJIJJLI.isDetail();
        }
        Aweme awemeLJIILJJIL = LJIILJJIL();
        if (awemeLJIILJJIL != null && TextUtils.isEmpty(c871930Y2i.LJFF)) {
            c871930Y2i.LJFF = awemeLJIILJJIL.getAid();
        }
        c871930Y2i.LJ = this.LIZLLL.LIZ;
        Activity activityP = LJIJJLI().getFeedContext().getActivityP();
        if (activityP != null && (intent = activityP.getIntent()) != null) {
            c871930Y2i.LJII = intent.getExtras();
        }
        EventBusWrapper.post(c871930Y2i);
    }

    public final void LJJIIZI(Aweme aweme) {
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            LJJIIZ(300);
            return;
        }
        int i = this.LJIIL;
        if (i >= 100 && i <= 1000 && LJIIL(aweme) > 29000) {
            long jLJIIL = LJIIL(aweme) / this.LJIIL;
            if (jLJIIL > 500) {
                jLJIIL = 500;
            } else if (jLJIIL <= 50) {
                return;
            }
            LJJIIZ((int) jLJIIL);
            return;
        }
        LJJIIZ(300);
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlayRelease(String str) throws JSONException {
        PlayerCallbackMonitor playerCallbackMonitor = PlayerCallbackMonitor.LIZ;
        LJIILJJIL();
        playerCallbackMonitor.getClass();
        PlayerCallbackMonitor.LIZ("on_play_release", str);
        FeedPlayBaseParam feedPlayBaseParam = new FeedPlayBaseParam();
        feedPlayBaseParam.LIZIZ(str);
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        Iterator it = ((ArrayList) feedPlayerContext.LJJ()).iterator();
        while (it.hasNext()) {
            ((FeedPlayListener) it.next()).k4(feedPlayBaseParam);
        }
        Iterator<FeedPlayListener> it2 = feedPlayerContext.LJJII(FeedPlayContextObserver.J0).iterator();
        while (it2.hasNext()) {
            it2.next().k4(feedPlayBaseParam);
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPreRenderSessionMissed(String str) {
        IFeedViewHolder iFeedViewHolderLJIL = LJIL(str);
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI != null) {
            iBaseListFragmentPanelLJIJJLI.postRequestId();
        }
        if (iFeedViewHolderLJIL != null && iFeedViewHolderLJIL.getAweme() != null && iFeedViewHolderLJIL.getFeedPlayerView() != null) {
            if (!C21621719cq.LJJIII(iFeedViewHolderLJIL)) {
                iFeedViewHolderLJIL.getFeedPlayerView().onPreparePlay(str);
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strValueOf)) {
                this.LIZLLL.LJIJI.put(str, strValueOf);
            }
            this.LIZLLL.LJI = str;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (iBaseListFragmentPanelLJIJJLI != null) {
                iBaseListFragmentPanelLJIJJLI.setVideoAppLogDuration(jElapsedRealtime);
            }
            new PlayerEvent(str);
            C19891512lS c19891512lS = (C19891512lS) PlayerExtAppLogExp.LIZIZ.getValue();
            if (c19891512lS != null) {
                C19890312lG.LIZ(c19891512lS.LJI(), c19891512lS.LJFF(), "deterioration_load_testevent_preplay");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    @Override // X.InterfaceC2399991IqY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayCompletedFirstTime(java.lang.String r6) throws org.json.JSONException {
        /*
            r5 = this;
            boolean r0 = r5.LJJI()
            if (r0 != 0) goto L7
            return
        L7:
            r4 = 1
            X.C19889412l7.LJIJJ = r4
            com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam r2 = new com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.<init>(r6, r0)
            X.12lO r0 = r5.LIZLLL
            java.lang.String r0 = r0.LJII
            r2.LJIJJ(r0)
            X.0tB6 r0 = r5.LJIIZILJ()
            com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r0 = r0.feedPlayerContext()
            long r0 = r0.LJFF()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LJIILL(r0)
            X.0tB6 r0 = r5.LJIIZILJ()
            com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r0 = r0.feedPlayerContext()
            r0.LIZIZ(r2)
            X.0tB6 r0 = r5.LJIIZILJ()
            com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r0 = r0.feedPlayerContext()
            r0.LJJIFFI(r2)
            com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r3 = r5.LJIJJLI()
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r5.LJIL(r6)
            if (r1 == 0) goto L5e
            com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r0 = r1.getFeedPlayerView()
            if (r0 == 0) goto L5e
            boolean r0 = X.C21621719cq.LJJIII(r1)
            if (r0 != 0) goto L5e
            com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r0 = r1.getFeedPlayerView()
            r0.onPlayCompletedFirstTime(r6)
        L5e:
            X.0Y2i r2 = new X.0Y2i
            r0 = 6
            r2.<init>(r0)
            r2.LJFF = r6
            if (r1 == 0) goto L7a
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getAweme()
            if (r1 == 0) goto L7b
            int r0 = r1.isFromFamiliarCache()
        L72:
            r2.LJIIIIZZ = r0
            r5.LJJIIJ(r2)
            if (r1 != 0) goto L7d
            return
        L7a:
            r1 = 0
        L7b:
            r0 = 0
            goto L72
        L7d:
            X.115r r0 = com.ss.android.ugc.aweme.discover.hitrank.IHitRankService.LIZ
            r0.getClass()
            X.C194868115r.LIZ()
            X.0GZs r0 = X.C421970GZs.LIZ
            r0.LIZ(r4, r1)
            X.0tB6 r0 = r3.getFeedContext()
            X.0tzC r0 = r0.feedMobContext()
            r0.LIZLLL(r1, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.LJIILJJIL()
            if (r2 != 0) goto L9c
            return
        L9c:
            X.0Xvf r0 = new X.0Xvf
            X.C16EO.LJJIFFI(r2)
            r0.<init>()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            X.12lH r1 = new X.12lH
            java.lang.String r0 = X.C16EO.LIZIZ(r2)
            r1.<init>(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
            com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel r0 = com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl.LJIIJJI()
            r0.LJIILL()
            com.ss.android.ugc.aweme.feed.controller.PlayerCallbackMonitor r0 = com.ss.android.ugc.aweme.feed.controller.PlayerCallbackMonitor.LIZ
            r5.LJIILJJIL()
            r0.getClass()
            java.lang.String r0 = "on_play_complete_first_time"
            com.ss.android.ugc.aweme.feed.controller.PlayerCallbackMonitor.LIZ(r0, r6)
            com.ss.android.ugc.aweme.ml.api.IMLCommonService r1 = com.ss.android.ugc.aweme.ml.api.MLCommonService.instance()
            java.lang.String r0 = r5.LIZJ
            r1.onPlayFinishFirst(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19889412l7.onPlayCompletedFirstTime(java.lang.String):void");
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlaying(String str) throws JSONException {
        String aid;
        HandlerC19924412ql handlerC19924412ql;
        Message messageObtainMessage;
        C1680020ti9 c1680020ti9;
        FeedPlayingParam feedPlayingParam = new FeedPlayingParam(str);
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.f) != null) {
            c1680020ti9.setValue(feedPlayingParam);
        }
        Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.FLAG_Playing).iterator();
        while (it.hasNext()) {
            it.next().eN(feedPlayingParam);
        }
        String strLJIIIIZZ = this.LIZLLL.LJIIIIZZ(str);
        PlaySessionTracker playSessionTracker = this.LIZLLL.LJIJ;
        playSessionTracker.getClass();
        if (!TextUtils.isEmpty(strLJIIIIZZ) && !TextUtils.isEmpty(str)) {
            playSessionTracker.LIZIZ.put(str, strLJIIIIZZ);
        }
        this.LIZLLL.LJIJ.getClass();
        Aweme awemeLJIILJJIL = LJIILJJIL();
        PlayerCallbackMonitor.LIZ.getClass();
        PlayerCallbackMonitor.LIZ("on_playing", str);
        EventBusWrapper.post(new C1107050eo0(true));
        VideoCoverPreloader videoCoverPreloaderLIZJ = VideoCoverPreloader.LIZJ();
        videoCoverPreloaderLIZJ.getClass();
        C1654430t2s c1654430t2s = VideoCoverPreloader.LJIIIIZZ;
        if (c1654430t2s.LIZ() && c1654430t2s.LIZLLL() && awemeLJIILJJIL != null && (aid = awemeLJIILJJIL.getAid()) != null && StringUtilsKt.isNonNullOrEmpty(aid) && (handlerC19924412ql = videoCoverPreloaderLIZJ.LJFF) != null && (messageObtainMessage = handlerC19924412ql.obtainMessage(5, awemeLJIILJJIL)) != null) {
            messageObtainMessage.sendToTarget();
        }
        if (awemeLJIILJJIL != null) {
            String aid2 = awemeLJIILJJIL.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            C0RJG.LIZ = aid2;
        }
        String str2 = FeedVolumeMocHelper.LIZ;
        FeedVolumeMocHelper.LJIIIIZZ(LJIILJJIL(), true);
        if (awemeLJIILJJIL != null && awemeLJIILJJIL.getAid() != null) {
            AwemeModelManager awemeModelManager = AwemeModelManager.LIZ;
            String aid3 = awemeLJIILJJIL.getAid();
            awemeModelManager.getClass();
            AwemeModelManager.LIZ().LIZ = aid3;
            return;
        }
        AwemeModelManager.LIZ.getClass();
        AwemeModelManager.LIZ().LIZ = str;
    }

    @Override // X.InterfaceC2399991IqY
    public final void onRetryOnError(final MediaError mediaError) {
        IFeedViewHolder iFeedViewHolderLJIL;
        final Video video;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRetryOnError() called with: error = [");
            sb.append(mediaError);
            sb.append("]");
            PlayerLog.LIZJ(StringBuilderCache.release(sb));
        }
        if (LJJI() && (iFeedViewHolderLJIL = LJIL(mediaError.sourceId)) != null && iFeedViewHolderLJIL.getFeedPlayerView() != null) {
            iFeedViewHolderLJIL.getFeedPlayerView().onRetryOnError(mediaError);
            LJIJJLI().getFeedContext().feedPlayerContext().LIZIZ.mPlayerController.getClass();
            final PlayerConfig.Type playerType = ISimPlayerService.Companion.get().getPlayerType();
            Intrinsics.checkNotNullExpressionValue(playerType, "getPlayerType(...)");
            if (C19894912m0.LIZ[playerType.ordinal()] == 1) {
                Object obj = mediaError.extraInfo;
                if ((obj != null && !(obj instanceof Integer)) || iFeedViewHolderLJIL.getAweme() == null || (video = iFeedViewHolderLJIL.getAweme().getVideo()) == null) {
                    return;
                }
                Worker.postWorker(new Runnable() { // from class: X.14C8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String string;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            MediaError mediaError2 = mediaError;
                            if (mediaError2.extraInfo == null) {
                                mediaError2.extraInfo = 1;
                            }
                            jSONObject.put("type", mediaError.extraInfo.toString());
                            jSONObject.put("sourceId", mediaError.sourceId);
                            jSONObject.put("errorCode", mediaError.errorCode);
                            jSONObject.put("errorExtra", mediaError.errorExtra);
                            C2178221A6n c2178221A6n = C14CC.LIZ;
                            jSONObject.put("netWorkQuality", c2178221A6n.LIZIZ().toString());
                            jSONObject.put("netWorkSpeed", (int) c2178221A6n.LIZJ());
                            jSONObject.put("playUrl", JsonParseUtils.LIZLLL(video.getProperPlayAddr()));
                            jSONObject.put("playUrlIsLowBr", video.isLowBr());
                            jSONObject.put("playerType", playerType.toString());
                            Object obj2 = mediaError.extraInfo;
                            if (obj2 != null) {
                                jSONObject.put("extraInfo", obj2.toString());
                            }
                            File fileLJIIIIZZ = FileHelper.LJIIIIZZ(FileHelper.LJIIJJI());
                            if (fileLJIIIIZZ != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(fileLJIIIIZZ.getPath());
                                sb2.append("/");
                                sb2.append(C20063913Vq.LIZ(video.getProperPlayAddr().getUri()));
                                string = new C14C9(StringBuilderCache.release(sb2)).toString();
                            } else {
                                string = "";
                            }
                            jSONObject.put("file", string);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.re.im.FeedUIPlayListener$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        TerminalMonitor.monitorCommonLog("aweme_media_play_retry_on_freezing", jSONObject);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_media_play_retry_on_freezing", jSONObject, "com.ss.android.ugc.aweme.feed.controller.refactor.impl.FeedUIPlayListener", "com.ss.android.ugc.aweme.feed.controller.refactor.impl.FeedUIPlayListener$2", "run", "()V", "0");
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPausePlay(String str) throws JSONException {
        IFeedViewHolder leafFeedViewHolder;
        Aweme aweme;
        int iIsFromFamiliarCache;
        boolean z;
        C1263390isA.LIZ("player_pause");
        boolean z2 = JankDataManager.LJFF;
        JankDataManager jankDataManagerLIZ = C819780Vz3.LIZ();
        long jLJFF = 0;
        if (((Number) jankDataManagerLIZ.LIZLLL.getValue()).longValue() <= 0 && JankDataManager.LJFF && jankDataManagerLIZ.LIZ) {
            jankDataManagerLIZ.LIZIZ();
        }
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI != null) {
            jLJFF = iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext().LJFF();
        }
        Aweme aweme2 = null;
        if (LJIJJLI() == null) {
            leafFeedViewHolder = null;
        } else {
            leafFeedViewHolder = LJIJJLI().getLeafFeedViewHolder();
        }
        FeedPausePlayParam feedPausePlayParam = new FeedPausePlayParam(Long.valueOf(jLJFF), str, this.LIZLLL.LJII, Boolean.FALSE);
        if (!ViewLeakFixV3.LIZ()) {
            feedPausePlayParam.LIZ().put("view_holder", leafFeedViewHolder);
        }
        LJIIZILJ().feedPlayerContext().LJJI(feedPausePlayParam);
        if (LJIILIIL() == null) {
            return;
        }
        IFeedViewHolder iFeedViewHolderLJIL = LJIL(str);
        if (leafFeedViewHolder != null) {
            aweme = leafFeedViewHolder.getAweme();
        } else {
            aweme = null;
        }
        if (iFeedViewHolderLJIL != null) {
            aweme2 = iFeedViewHolderLJIL.getAweme();
        }
        LJIIZILJ().feedMobContext().LJII(str);
        LJJIIJZLJL(3, str);
        if (leafFeedViewHolder != null && leafFeedViewHolder.getFeedPlayerView() != null) {
            if (!C21621719cq.LJJIII(leafFeedViewHolder)) {
                leafFeedViewHolder.getFeedPlayerView().onPausePlay(str);
            }
            if (aweme != null) {
                if (TextUtils.equals(str, aweme.getAid()) && iBaseListFragmentPanelLJIJJLI != null) {
                    iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext().LJJIJ();
                }
                if (!TextUtils.isEmpty(this.LIZLLL.LJII)) {
                    EventBusWrapper.post(new C1215880hdX(this.LIZLLL.LJII, 1, (long) (this.LJIILJJIL * 1000.0d), str));
                }
            }
        } else if (aweme != null) {
            if (!TextUtils.isEmpty(this.LIZLLL.LJII) && !TextUtils.isEmpty(str)) {
                EventBusWrapper.post(new C1215880hdX(this.LIZLLL.LJII, 1, (long) (this.LJIILJJIL * 1000.0d), str));
            }
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPausePlay() called with: sourceId = [");
            sb.append(str);
            sb.append("]");
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        C871930Y2i c871930Y2i = new C871930Y2i(4);
        c871930Y2i.LJFF = str;
        boolean z3 = false;
        if (aweme == null) {
            iIsFromFamiliarCache = 0;
        } else {
            iIsFromFamiliarCache = aweme.isFromFamiliarCache();
        }
        c871930Y2i.LJIIIIZZ = iIsFromFamiliarCache;
        if (LJIIJ() != null && LJIIJ().isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        c871930Y2i.LJI = z;
        c871930Y2i.LIZIZ = (long) this.LJIILJJIL;
        LJJIIJ(c871930Y2i);
        GlobalAcViewModelImpl.LJIIJJI().LJI(this.LIZLLL.LIZIZ);
        if (LJIJJ && !LJIJJLI) {
            AudioUtils.getCurrentMusicVolume(AppContextManager.INSTANCE.getApplicationContext());
            int i = C538801wd.LIZ;
            LJIJJLI = true;
        }
        PlayerCallbackMonitor playerCallbackMonitor = PlayerCallbackMonitor.LIZ;
        LJIILJJIL();
        playerCallbackMonitor.getClass();
        PlayerCallbackMonitor.LIZ("on_pause_play", str);
        IMLCommonService iMLCommonServiceInstance = MLCommonService.instance();
        String str2 = this.LIZJ;
        if (LJIJJLI() != null && !LJIJJLI().isResumed()) {
            z3 = true;
        }
        iMLCommonServiceInstance.onPlayPause(aweme2, str2, z3);
        C1263390isA.LIZIZ("player_pause");
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlayCompleted(String str) throws JSONException {
        IFeedViewHolder leafFeedViewHolder;
        int iIsFromFamiliarCache;
        InterfaceC1659530tB6 feedContext;
        C19893112li c19893112li;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI;
        if (!LJJI()) {
            return;
        }
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI2 = LJIJJLI();
        MeteorVideoPlayStrategyHelper meteorVideoPlayStrategyHelper = MeteorVideoPlayStrategyHelper.LIZ;
        Aweme awemeLJIILJJIL = LJIILJJIL();
        meteorVideoPlayStrategyHelper.getClass();
        if (awemeLJIILJJIL != null && awemeLJIILJJIL.isMeteor()) {
            Set<String> set = MeteorVideoPlayStrategyHelper.LIZJ;
            String aid = awemeLJIILJJIL.getAid();
            if (aid == null) {
                aid = "";
            }
            set.add(MeteorVideoPlayStrategyHelper.LIZ(aid));
        }
        if (iBaseListFragmentPanelLJIJJLI2 == null) {
            leafFeedViewHolder = null;
        } else {
            leafFeedViewHolder = iBaseListFragmentPanelLJIJJLI2.getLeafFeedViewHolder();
        }
        long jLJIILLIIL = LJIILLIIL(LJIIJJI(leafFeedViewHolder));
        FeedPlayCompletedParam feedPlayCompletedParam = new FeedPlayCompletedParam(str, Boolean.FALSE);
        feedPlayCompletedParam.LJIILLIIL(jLJIILLIIL);
        feedPlayCompletedParam.LJIIL(iBaseListFragmentPanelLJIJJLI2.isAdHasClickRefresh());
        if (!ViewLeakFixV3.LIZ()) {
            feedPlayCompletedParam.LIZ().put("view_holder", leafFeedViewHolder);
        }
        LJIIZILJ().feedPlayerContext().LIZIZ(feedPlayCompletedParam);
        if (TextUtils.equals(this.LJIIJJI, str) && !feedPlayCompletedParam.LJIIIZ()) {
            this.LJIIJ++;
        } else {
            this.LJIIJ = 1;
            this.LJIIJJI = str;
        }
        feedPlayCompletedParam.LJIJI(this.LJIIJ);
        LJIIZILJ().feedPlayerContext().LJJIFFI(feedPlayCompletedParam);
        boolean z = JankDataManager.LJFF;
        JankDataManager jankDataManagerLIZ = C819780Vz3.LIZ();
        if (((Number) jankDataManagerLIZ.LIZLLL.getValue()).longValue() <= 0 && JankDataManager.LJFF && jankDataManagerLIZ.LIZ) {
            jankDataManagerLIZ.LIZIZ();
        }
        Session sessionLJI = SessionManager.LJJIIZ.LJI();
        if (sessionLJI != null) {
            C13P7.LIZJ.LIZ(sessionLJI.key);
        }
        iBaseListFragmentPanelLJIJJLI2.getFeedContext().feedPlayerContext().LJJIIZI(C19892612ld.LJI, false);
        if (!C21621719cq.LJJIII(leafFeedViewHolder)) {
            return;
        }
        if (leafFeedViewHolder.getAweme() != null && leafFeedViewHolder.getAweme().getVideoControl() != null && leafFeedViewHolder.getAweme().getVideoControl().showProgressBar == 0 && !C1675870tbS.LIZIZ(leafFeedViewHolder.getAweme()) && leafFeedViewHolder.stopSamplePlayProgressWhenPlayCompleted()) {
            iBaseListFragmentPanelLJIJJLI2.getFeedContext().feedPlayerContext().LJJIJ();
        }
        iBaseListFragmentPanelLJIJJLI2.onPlayCompletedToShowSwipeUpGuide();
        C871930Y2i c871930Y2i = new C871930Y2i(7);
        c871930Y2i.LJFF = str;
        Aweme awemeLJIIJJI = LJIIJJI(leafFeedViewHolder);
        if (awemeLJIIJJI == null) {
            iIsFromFamiliarCache = 0;
        } else {
            iIsFromFamiliarCache = awemeLJIIJJI.isFromFamiliarCache();
        }
        c871930Y2i.LJIIIIZZ = iIsFromFamiliarCache;
        LJJIIJ(c871930Y2i);
        C039F.LIZIZ(awemeLJIIJJI);
        Aweme aweme = leafFeedViewHolder.getAweme();
        C1693360u3f.LJIIJJI(aweme, this.LIZJ);
        C1343770kxo c1343770kxo = C1343770kxo.LIZIZ;
        if (c1343770kxo.LIZIZ()) {
            c1343770kxo.LIZ(this.LIZJ, aweme, this.LJIIJ);
        }
        C1670260tSP c1670260tSP = C1670260tSP.LIZIZ;
        if (c1670260tSP.LIZIZ()) {
            c1670260tSP.LIZ(this.LIZJ, aweme, this.LJIIJ);
        } else if (c1670260tSP.LJII() && this.LJIIZILJ.LJ() == this.LJIIJ) {
            c1670260tSP.LIZLLL(aweme);
        }
        String str2 = this.LIZJ;
        int i = this.LIZLLL.LIZIZ;
        if (LJIJJLI() != null) {
            feedContext = LJIJJLI().getFeedContext();
        } else {
            feedContext = null;
        }
        SafetyControlManager.LIZ.getClass();
        SafetyControlManager.LJIILJJIL(aweme, str2, i, feedContext);
        iBaseListFragmentPanelLJIJJLI2.onPlayCompletedToShowShareGuide(str);
        C812270Vmw.LIZIZ.getClass();
        IExternalService.Companion.getOrDefault().initService().avCameraInitManagerInit(this.LJIIJ, false, false);
        int i2 = this.LJIIJ;
        long jLJIILLIIL2 = LJIILLIIL(null);
        C1046320dE3.LIZJ.getClass();
        C1046320dE3.LIZLLL = i2;
        C1046320dE3.LJ = jLJIILLIIL2;
        Aweme aweme2 = leafFeedViewHolder.getAweme();
        if (((C01F1) PreloadPromptExp.LIZIZ.getValue()).LIZLLL() && (iBaseListFragmentPanelLJIJJLI = LJIJJLI()) != null) {
            iBaseListFragmentPanelLJIJJLI.preparePreload(str);
        }
        GlobalAcViewModelImpl.LJIIJJI().LJFF(this.LIZLLL.LIZIZ, aweme2);
        PlayerCallbackMonitor playerCallbackMonitor = PlayerCallbackMonitor.LIZ;
        LJIILJJIL();
        playerCallbackMonitor.getClass();
        PlayerCallbackMonitor.LIZ("on_play_completed", str);
        if (str != null && (c19893112li = C19891212lP.LIZ.get(str)) != null) {
            Task.call(new ACallableS427S0100000_40(c19893112li, 45), MobClickHelper.getExecutorService());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    @Override // X.InterfaceC2399991IqY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayPause(java.lang.String r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19889412l7.onPlayPause(java.lang.String):void");
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlayProgressChange(float f) {
        int duration;
        C1680020ti9 c1680020ti9;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        FeedPlayProgressParam feedPlayProgressParam = new FeedPlayProgressParam(f, iBaseListFragmentPanelLJIJJLI);
        IFeedViewHolder leafFeedViewHolder = iBaseListFragmentPanelLJIJJLI.getLeafFeedViewHolder();
        Aweme awemeLJIIJJI = LJIIJJI(leafFeedViewHolder);
        if (awemeLJIIJJI != null) {
            feedPlayProgressParam.LJIIIIZZ(awemeLJIIJJI.getAid());
            String secAuthorUid = awemeLJIIJJI.getSecAuthorUid();
            if (secAuthorUid == null) {
                secAuthorUid = "";
            }
            feedPlayProgressParam.LJIIJJI(secAuthorUid);
            if (awemeLJIIJJI.getVideo() != null) {
                feedPlayProgressParam.LJIIIZ(awemeLJIIJJI.getVideo().getDuration());
            }
        }
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.g) != null) {
            c1680020ti9.setValue(feedPlayProgressParam);
        }
        Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.C0).iterator();
        while (it.hasNext()) {
            it.next().Pz(feedPlayProgressParam);
        }
        if (awemeLJIIJJI != null) {
            if (leafFeedViewHolder != null && leafFeedViewHolder.getFeedPlayerView() != null && leafFeedViewHolder.getOriginalAweme() != null && TextUtils.equals(awemeLJIIJJI.getAid(), leafFeedViewHolder.getOriginalAweme().getAid()) && !C21621719cq.LJJIII(leafFeedViewHolder)) {
                leafFeedViewHolder.getFeedPlayerView().onPlayProgressChange(f);
            }
            Video video = awemeLJIIJJI.getVideo();
            if (video != null) {
                duration = video.getDuration();
                if (duration <= 0) {
                    return;
                }
            } else {
                duration = 0;
            }
            double d = (duration * (f / 100.0f)) / 1000.0f;
            if (this.LJIILJJIL < Math.floor(d)) {
                iBaseListFragmentPanelLJIJJLI.onProgressUpdated(awemeLJIIJJI.getAid(), (int) Math.floor(d));
            }
            this.LJIILJJIL = d;
            EventBusWrapper.post(new C19890512lI(C16EO.LIZIZ(awemeLJIIJJI), d));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0214  */
    @Override // X.InterfaceC2399991IqY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayStop(java.lang.String r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19889412l7.onPlayStop(java.lang.String):void");
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPreparePlay(String str) throws JSONException {
        int iIsFromFamiliarCache;
        WeakReference<InterfaceC19895112m2> weakReference;
        VideoTaskParams value;
        int iLJJLIIJ;
        C1680020ti9 c1680020ti9;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI;
        boolean z = PlayerLog.LIZ;
        C1263390isA.LIZ("player_prepare");
        C19353610gt.LIZJ(this.LIZJ).LIZIZ();
        if (TextUtils.equals(this.LIZJ, "homepage_hot")) {
            GoldenHouse.LIZ().LJJIIZ().onPlayPrepare(str);
            Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
            C19873212iV.LIZ().onPlayPrepare(str);
        }
        IFeedViewHolder leafFeedViewHolder = null;
        this.LIZLLL.LJIILIIL = null;
        QmiHandler.removeCallbacks2(LJIJI(), null);
        LJIIZILJ().feedMobContext().LJIJJLI(str);
        this.LIZLLL.LJI = str;
        if (C20058113Tk.LJIIIZ() && (iBaseListFragmentPanelLJIJJLI = LJIJJLI()) != null) {
            iBaseListFragmentPanelLJIJJLI.makeCurrentPlayScene();
        }
        String strLJIIIIZZ = this.LIZLLL.LJIIIIZZ(str);
        PlaySessionTracker playSessionTracker = this.LIZLLL.LJIJ;
        playSessionTracker.getClass();
        if (!TextUtils.isEmpty(strLJIIIIZZ) && !TextUtils.isEmpty(str)) {
            playSessionTracker.LIZIZ.put(str, strLJIIIIZZ);
        }
        if (this.LIZLLL.LJIIJ) {
            C13U1.LIZ().LJJLIIIJJIZ();
        }
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI2 = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI2 != null) {
            iBaseListFragmentPanelLJIJJLI2.postRequestId();
        }
        FeedPlayPrepareParam feedPlayPrepareParam = new FeedPlayPrepareParam(str);
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.j) != null) {
            c1680020ti9.setValue(feedPlayPrepareParam);
        }
        Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.E0).iterator();
        while (it.hasNext()) {
            it.next().qe(feedPlayPrepareParam);
        }
        IFeedViewHolder iFeedViewHolderLJIL = LJIL(str);
        if (iFeedViewHolderLJIL != null && iFeedViewHolderLJIL.getAweme() != null && iFeedViewHolderLJIL.getFeedPlayerView() != null) {
            if (!C21621719cq.LJJIII(iFeedViewHolderLJIL)) {
                iFeedViewHolderLJIL.getFeedPlayerView().onPreparePlay(str);
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strValueOf)) {
                this.LIZLLL.LJIJI.put(str, strValueOf);
            }
            this.LIZLLL.LJI = str;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (iBaseListFragmentPanelLJIJJLI2 != null) {
                iBaseListFragmentPanelLJIJJLI2.setVideoAppLogDuration(jElapsedRealtime);
            }
            C19891512lS c19891512lS = (C19891512lS) PlayerExtAppLogExp.LIZIZ.getValue();
            if (c19891512lS != null) {
                C19890312lG.LIZ(c19891512lS.LJI(), c19891512lS.LJFF(), "deterioration_load_testevent_preplay");
            }
            PlaySessionTracker playSessionTracker2 = this.LIZLLL.LJIJ;
            playSessionTracker2.LIZIZ.remove((Object) str);
            if (!TextUtils.isEmpty(strValueOf) && !TextUtils.isEmpty(str)) {
                playSessionTracker2.LIZ.put(strValueOf, str);
            }
            if (this.LJ.LJIL != 0) {
                this.LIZLLL.LJIJ.getClass();
            }
            if (iFeedViewHolderLJIL.getAweme().getVideo() != null && iFeedViewHolderLJIL.getAweme().getVideo().getPlayAddr() != null && !TextUtils.isEmpty(str)) {
                SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(iFeedViewHolderLJIL.getAweme().getVideo().getPlayAddr());
                if (C13U1.LIZ().isCache(simVideoUrlModelLJIIJJI)) {
                    iLJJLIIJ = C13U1.LIZ().LJJLIIJ(simVideoUrlModelLJIIJJI);
                } else if (PreloadSessionManager.LIZIZ.LIZ(str) == null) {
                    iLJJLIIJ = -2;
                } else {
                    iLJJLIIJ = -1;
                }
                if (!TextUtils.isEmpty(str)) {
                    this.LJIJ.put(str, Integer.valueOf(iLJJLIIJ));
                }
            }
            C19890712lK c19890712lK = this.LJ;
            c19890712lK.LJIL = jElapsedRealtime;
            if (!TextUtils.isEmpty(str) && jElapsedRealtime > 0) {
                c19890712lK.LJIIIZ.put(str, Long.valueOf(jElapsedRealtime));
            }
            C13U1.LIZ().LJJIJLIJ(iBaseListFragmentPanelLJIJJLI2);
        }
        if (this.LJII != null && !TextUtils.isEmpty(str) && ((value = this.LJII.a.getValue()) == null || !str.equals(value.LIZIZ()))) {
            VideoTaskParams videoTaskParams = new VideoTaskParams(str);
            if (iBaseListFragmentPanelLJIJJLI2 != null) {
                leafFeedViewHolder = iBaseListFragmentPanelLJIJJLI2.getLeafFeedViewHolder();
            }
            Aweme awemeLJIIJJI = LJIIJJI(leafFeedViewHolder);
            if (awemeLJIIJJI != null) {
                videoTaskParams.LIZLLL(awemeLJIIJJI);
                if (PlayerSettingCenter.INSTANCE.isWormholePreviewVMCheckCache() && awemeLJIIJJI.getVideo() != null && awemeLJIIJJI.getVideo().getPlayAddr() != null) {
                    if (C13U1.LIZ().LJJIIZI(C20055213Sh.LJIIJJI(awemeLJIIJJI.getVideo().getPlayAddr()))) {
                        videoTaskParams.LJ(VideoTaskParams.TYPE_PLAY_TASK_COMPLETED);
                    }
                }
            }
            this.LJII.a.setValue(videoTaskParams);
        }
        LJJIIJZLJL(1, str);
        if (iBaseListFragmentPanelLJIJJLI2 != null) {
            iBaseListFragmentPanelLJIJJLI2.startLineProgressBarAnimation();
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPreparePlay() called with: sourceId = [");
            sb.append(str);
            sb.append("]");
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        C871930Y2i c871930Y2i = new C871930Y2i(2);
        c871930Y2i.LJFF = str;
        Aweme awemeLJIIJJI2 = LJIIJJI(iFeedViewHolderLJIL);
        int iIntValue = 0;
        if (awemeLJIIJJI2 == null) {
            iIsFromFamiliarCache = 0;
        } else {
            iIsFromFamiliarCache = awemeLJIIJJI2.isFromFamiliarCache();
        }
        c871930Y2i.LJIIIIZZ = iIsFromFamiliarCache;
        LJJIIJ(c871930Y2i);
        try {
            C19891612lT c19891612lT = (C19891612lT) ABManager.getInstance().getValue(true, "player_unified_ab_config", 31744, C19891612lT.class);
            if (c19891612lT != null && c19891612lT.LIZIZ() == 1) {
                this.LJ.LJIILIIL(str, false);
                this.LJ.LJIILL(-1L, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.re.im.fee39", "opre2pl", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C19890712lK c19890712lK2 = this.LJ;
        c19890712lK2.LJIILJJIL = 0L;
        if (!TextUtils.isEmpty(str)) {
            c19890712lK2.LJII.put(str, 0L);
        }
        this.LJ.LJIIJJI(str, false);
        this.LJ.LJIIL(str, false);
        C19890712lK c19890712lK3 = this.LJ;
        c19890712lK3.LJIJ = false;
        c19890712lK3.LJIILJJIL(0L, str);
        this.LJ.LJJ = 0L;
        PlayerCallbackMonitor playerCallbackMonitor = PlayerCallbackMonitor.LIZ;
        LJIILJJIL();
        playerCallbackMonitor.getClass();
        PlayerCallbackMonitor.LIZ("on_prepare_play", str);
        IMLCommonService iMLCommonServiceInstance = MLCommonService.instance();
        String str2 = this.LIZJ;
        if (iBaseListFragmentPanelLJIJJLI2 != null && ((weakReference = C19889812lB.LIZ) == null || weakReference.get() != iBaseListFragmentPanelLJIJJLI2)) {
            C19889812lB.LIZ = new WeakReference<>(iBaseListFragmentPanelLJIJJLI2);
        }
        iMLCommonServiceInstance.onPlayPrepare(awemeLJIIJJI2, str2, C19889812lB.LIZIZ);
        C19891112lO c19891112lO = this.LIZLLL;
        String str3 = c19891112lO.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        C19890112lE.LIZ = str3;
        Integer numValueOf = Integer.valueOf(c19891112lO.LIZIZ);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        C19890112lE.LIZIZ = iIntValue;
        C1263390isA.LIZIZ("player_prepare");
        if (iBaseListFragmentPanelLJIJJLI2 != null) {
            iBaseListFragmentPanelLJIJJLI2.preparePlay(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0101 A[LOOP:0: B:30:0x00fb->B:32:0x0101, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0122 A[LOOP:1: B:37:0x011c->B:39:0x0122, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0166 A[LOOP:2: B:48:0x0160->B:50:0x0166, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e2  */
    @Override // X.InterfaceC2399991IqY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRenderReady(com.ss.android.ugc.playerkit.model.PlayerEvent r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19889412l7.onRenderReady(com.ss.android.ugc.playerkit.model.PlayerEvent):void");
    }

    @Override // X.InterfaceC2399991IqY
    public final void onResumePlay(String str) throws JSONException {
        int iIsFromFamiliarCache;
        Aweme aweme;
        FragmentActivity activity;
        Fragment fragment;
        C19893112li c19893112li;
        C1680020ti9 c1680020ti9;
        C1680020ti9 c1680020ti92;
        C19891112lO c19891112lO = this.LIZLLL;
        if (c19891112lO.LJIILL == C19517111Hi.LIZ) {
            c19891112lO.LJIILL = new C19516811Hf(str);
        }
        if (!LJJI()) {
            return;
        }
        C19893212lj.LJFF(this.LIZJ);
        C20123413hl.LJIIIIZZ(this.LIZJ, DetailRenderType.VIDEO_RESUME);
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        FeedResumePlayParam feedResumePlayParam = new FeedResumePlayParam(iBaseListFragmentPanelLJIJJLI, str, this.LIZLLL.LJII, Long.valueOf(iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext().LJFF()));
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        Iterator it = ((ArrayList) feedPlayerContext.LJJ()).iterator();
        while (it.hasNext()) {
            ((FeedPlayListener) it.next()).yD(feedResumePlayParam);
        }
        Iterator<FeedPlayListener> it2 = feedPlayerContext.LJJII(FeedPlayContextObserver.R0).iterator();
        while (it2.hasNext()) {
            it2.next().yD(feedResumePlayParam);
        }
        Aweme awemeLJIILJJIL = LJIILJJIL();
        LJJIIZI(awemeLJIILJJIL);
        this.LIZLLL.LJIILLIIL = AudioUtils.getVolume();
        if (!Double.isNaN(this.LIZLLL.LJIILLIIL)) {
            C19891112lO c19891112lO2 = this.LIZLLL;
            c19891112lO2.LJIIZILJ.put(str, Double.valueOf(c19891112lO2.LJIILLIIL));
        }
        LJIILJJIL();
        final IFeedViewHolder iFeedViewHolderLJIL = LJIL(str);
        if (C1670170tSG.LIZJ(LJIIJ(), str, this.LJIILIIL)) {
            if (LJIIZILJ().feedMobContext().LJIIIIZZ(str) == -1) {
                LJIIZILJ().feedMobContext().LJIIJ(System.currentTimeMillis(), str);
            }
            if (iFeedViewHolderLJIL != null && iFeedViewHolderLJIL.getAweme() != null && iFeedViewHolderLJIL.getFeedPlayerView() != null) {
                if (TextUtils.equals(this.LIZJ, "general_search")) {
                    this.LIZLLL.LJIIJ(LJIIJJI(iFeedViewHolderLJIL));
                }
                iFeedViewHolderLJIL.onResumePlayInContinue(str);
            }
        } else {
            if (awemeLJIILJJIL != null && AwemeRawAdExtensions.LIZIZ(awemeLJIILJJIL) != null && (AwemeRawAdExtensions.LIZIZ(awemeLJIILJJIL).getAdStyleType() == 25 || AwemeRawAdExtensions.LIZIZ(awemeLJIILJJIL).getAdStyleType() == 27)) {
                this.LIZLLL.LJIIJ(LJIIJJI(iFeedViewHolderLJIL));
            }
            LJIIZILJ().feedMobContext().LJIIJ(System.currentTimeMillis(), str);
        }
        FeedPlayerContext feedPlayerContext2 = LJIIZILJ().feedPlayerContext();
        boolean z = this.LJIILIIL;
        QPlayVM qPlayVM = feedPlayerContext2.LJFF;
        if (qPlayVM != null && (c1680020ti92 = qPlayVM.u) != null) {
            c1680020ti92.setValue(Boolean.valueOf(z));
        }
        feedResumePlayParam.LIZ().put("last_aweme", this.LIZLLL.LIZLLL());
        FeedPlayerContext feedPlayerContext3 = iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext();
        feedPlayerContext3.getClass();
        QPlayVM qPlayVM2 = feedPlayerContext3.LJFF;
        if (qPlayVM2 != null && (c1680020ti9 = qPlayVM2.e) != null) {
            c1680020ti9.setValue(feedResumePlayParam);
        }
        Iterator<FeedPlayListener> it3 = feedPlayerContext3.LJJII(FeedPlayContextObserver.B0).iterator();
        while (it3.hasNext()) {
            it3.next().Na(feedResumePlayParam);
        }
        this.LJIILIIL = true;
        if (iFeedViewHolderLJIL != null && iFeedViewHolderLJIL.getAweme() != null && iFeedViewHolderLJIL.getFeedPlayerView() != null) {
            if (!C21621719cq.LJJIII(iFeedViewHolderLJIL)) {
                iFeedViewHolderLJIL.getFeedPlayerView().onResumePlay(str);
                if (!iFeedViewHolderLJIL.getAweme().isLive()) {
                    iBaseListFragmentPanelLJIJJLI.postDelayed(new Runnable() { // from class: X.12lA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!this.b.LJJI()) {
                                return;
                            }
                            iFeedViewHolderLJIL.getFeedPlayerView().onFeedResumePlay();
                        }
                    }, 400L);
                }
            }
            if (!this.LJ.LIZIZ(str)) {
                iBaseListFragmentPanelLJIJJLI.stopLineProgressBarAnimation();
            }
            if (iBaseListFragmentPanelLJIJJLI.getFragment() != null && iBaseListFragmentPanelLJIJJLI.getFragment().isResumed()) {
                iBaseListFragmentPanelLJIJJLI.hideIvPlay();
            }
        }
        LJJIIJZLJL(2, str);
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResumePlay() called with: sourceId = [");
            sb.append(str);
            sb.append("]");
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        C871930Y2i c871930Y2i = new C871930Y2i(3);
        c871930Y2i.LJFF = str;
        if (awemeLJIILJJIL == null) {
            iIsFromFamiliarCache = 0;
        } else {
            iIsFromFamiliarCache = awemeLJIILJJIL.isFromFamiliarCache();
        }
        c871930Y2i.LJIIIIZZ = iIsFromFamiliarCache;
        LJJIIJ(c871930Y2i);
        LJIIZILJ().feedMobContext().LJIIL(iFeedViewHolderLJIL, awemeLJIILJJIL);
        Feed0VVManagerUtils.LIZLLL(PAGE.FEED);
        if (this.LJ.LIZIZ(str)) {
            this.LJ.LJIILJJIL(SystemClock.elapsedRealtime(), str);
        }
        C19890712lK c19890712lK = this.LJ;
        if (c19890712lK.LJIJ) {
            c19890712lK.LJJ = SystemClock.elapsedRealtime();
        }
        if (str != null && (c19893112li = C19891212lP.LIZ.get(str)) != null) {
            c19893112li.LJFF = false;
            c19893112li.LIZJ = SystemClock.elapsedRealtime();
        }
        String aid = null;
        if (iFeedViewHolderLJIL != null) {
            aweme = iFeedViewHolderLJIL.getAweme();
        } else {
            aweme = null;
        }
        GlobalAcViewModelImpl.LJIIJJI().LJIIIIZZ(this.LIZLLL.LIZIZ, aweme);
        C1IUN.LIZJ.LLLLLLJ(awemeLJIILJJIL, this.LIZLLL.LJII());
        PlayerCallbackMonitor playerCallbackMonitor = PlayerCallbackMonitor.LIZ;
        LJIILJJIL();
        playerCallbackMonitor.getClass();
        PlayerCallbackMonitor.LIZ("on_resume_play", str);
        MLCommonService.instance().onPlayResume(aweme, this.LIZJ);
        Object obj = this.LIZLLL.LJIIJJI.second;
        if (obj != null && ((Boolean) obj).booleanValue()) {
            Aweme awemeLJIILJJIL2 = LJIILJJIL();
            if (awemeLJIILJJIL2 != null) {
                EventBusWrapper.post(new C318820CUz(awemeLJIILJJIL2.getAid()));
            }
            if (((Boolean) GlobalPopupInterceptResumePlayExperiment.LIZ.getValue()).booleanValue() && (fragment = iBaseListFragmentPanelLJIJJLI.getFragment()) != null && FestivalF2Impl.LJ().LIZ(fragment.getActivity())) {
                iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext().LJJIII();
            }
        }
        Fragment fragment2 = iBaseListFragmentPanelLJIJJLI.getFragment();
        if (fragment2 != null && (activity = fragment2.getActivity()) != null) {
            C2001707m0 c2001707m0LIZ = C1970907h2.LIZ(activity);
            if (LJIILJJIL() != null) {
                aid = LJIILJJIL().getAid();
            }
            if (c2001707m0LIZ.Yk1(aid) && c2001707m0LIZ.c) {
                iBaseListFragmentPanelLJIJJLI.getFeedContext().feedPlayerContext().LJJIII();
                C1970907h2.LIZ(activity).Zk1();
            }
        }
    }

    public final void LJJIIJZLJL(int i, String str) {
        String str2;
        if (str != null && (str2 = this.LIZLLL.LJI) != null) {
            if (str.equals(str2)) {
                this.LJFF.LIZ = i;
                return;
            }
            return;
        }
        this.LJFF.LIZ = i;
    }

    @Override // X.InterfaceC2399991IqY
    public final void onSeekEnd(String str, boolean z) {
        C1680020ti9 c1680020ti9;
        if (str != null) {
            FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
            FeedSeekEndParam feedSeekEndParam = new FeedSeekEndParam(str, z);
            feedPlayerContext.getClass();
            QPlayVM qPlayVM = feedPlayerContext.LJFF;
            if (qPlayVM != null && (c1680020ti9 = qPlayVM.B) != null) {
                c1680020ti9.setValue(feedSeekEndParam);
            }
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onSpeedChanged(String str, float f) {
        C1680020ti9 c1680020ti9;
        FeedSpeedChangedParam feedSpeedChangedParam = new FeedSpeedChangedParam(str, f);
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.C) != null) {
            c1680020ti9.setValue(feedSpeedChangedParam);
        }
        Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.N0).iterator();
        while (it.hasNext()) {
            it.next().onSpeedChanged(feedSpeedChangedParam);
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onBuffering(String str, boolean z) throws JSONException {
        C1680020ti9 c1680020ti9;
        FeedPlayBufferingParam feedPlayBufferingParam = new FeedPlayBufferingParam(str, z);
        FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
        feedPlayerContext.getClass();
        QPlayVM qPlayVM = feedPlayerContext.LJFF;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.q) != null) {
            c1680020ti9.setValue(feedPlayBufferingParam);
        }
        Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.M0).iterator();
        while (it.hasNext()) {
            it.next().nj(feedPlayBufferingParam);
        }
        if (!TextUtils.equals(this.LIZLLL.LJI, str)) {
            return;
        }
        IFeedViewHolder curFeedViewHolder = LJIJJLI().getCurFeedViewHolder();
        if (curFeedViewHolder != null && curFeedViewHolder.getFeedPlayerView() != null) {
            curFeedViewHolder.getFeedPlayerView().onBuffering(z);
        }
        this.LJ.LJIIJJI(str, z);
        this.LJ.LJII(str, z, false);
        PlayerCallbackMonitor playerCallbackMonitor = PlayerCallbackMonitor.LIZ;
        LJIILJJIL();
        playerCallbackMonitor.getClass();
        PlayerCallbackMonitor.LIZ("on_buffering", str);
    }

    @Override // X.InterfaceC2399991IqY
    public final void onCompleteLoaded(String str, boolean z) {
        HandlerC19924412ql handlerC19924412ql;
        Message messageObtainMessage;
        VideoTaskParams value;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
        if (iBaseListFragmentPanelLJIJJLI != null) {
            iBaseListFragmentPanelLJIJJLI.onDownloadDone(str, z);
        }
        if (this.LJII != null && !TextUtils.isEmpty(str) && (value = this.LJII.a.getValue()) != null && str.equals(value.LIZIZ())) {
            int iLIZJ = value.LIZJ();
            if (iLIZJ == VideoTaskParams.TYPE_PRELOAD_TASK_COMPLETED) {
                value.LJ(VideoTaskParams.TYPE_BOTH_TASK_COMPLETED);
            } else if (iLIZJ == VideoTaskParams.TYPE_DEFAULT) {
                value.LJ(VideoTaskParams.TYPE_PLAY_TASK_COMPLETED);
            }
            this.LJII.a.setValue(value);
        }
        VideoCoverPreloader videoCoverPreloaderLIZJ = VideoCoverPreloader.LIZJ();
        videoCoverPreloaderLIZJ.getClass();
        C1654430t2s c1654430t2s = VideoCoverPreloader.LJIIIIZZ;
        if (c1654430t2s.LIZ() && c1654430t2s.LIZLLL() && str != null && str.length() != 0 && (handlerC19924412ql = videoCoverPreloaderLIZJ.LJFF) != null && (messageObtainMessage = handlerC19924412ql.obtainMessage(3, str)) != null) {
            messageObtainMessage.sendToTarget();
        }
    }

    public static void LJJIII(Aweme aweme, PlayerFirstFrameEvent playerFirstFrameEvent) throws Throwable {
        int codecType;
        if (!C1259950imc.LJJIIZI) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJI("feed_video_to_total", true);
            c1259950imc.LJI("feed_total", true);
            c1259950imc.LJI("boot_feed_total", false);
            if (aweme != null) {
                c1259950imc.LIZIZ("aweme_type", Integer.valueOf(aweme.getAwemeType()));
                c1259950imc.LIZIZ("media_type", Integer.valueOf(aweme.mediaType));
                try {
                    IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                    Map<String, Object> mapR = iDanmakuServiceLIZ.R(aweme, "portrait");
                    if (mapR != null) {
                        for (Map.Entry<String, Object> entry : mapR.entrySet()) {
                            C997103oM.LIZ.LIZIZ(entry.getKey(), entry.getValue());
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.dan16", "orcol3boo1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            C1022820cc9.LIZJ("feed_texture_available_to_total");
            C1259950imc c1259950imc2 = C997103oM.LIZ;
            if (playerFirstFrameEvent == null) {
                codecType = -1;
            } else {
                codecType = playerFirstFrameEvent.getCodecType();
            }
            c1259950imc2.LIZIZ("video_codec_type", Integer.valueOf(codecType));
            if (C1269750j2Q.LIZIZ) {
                if (aweme != null && CommonAdDataBaseUtils.LJJJ(aweme)) {
                    c1259950imc2.LJ(1L, "is_ad");
                    if (LJJ(aweme)) {
                        c1259950imc2.LJ(1L, "is_encrypt");
                    }
                    JSONObject jSONObjectLIZ = C1289620jYT.LIZ(aweme);
                    if (jSONObjectLIZ != null) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                        if (((ConcurrentHashMap) c1259950imc2.LIZLLL).size() < 10 && !TextUtils.isEmpty("ad_info")) {
                            ((ConcurrentHashMap) c1259950imc2.LIZLLL).put("ad_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    }
                } else {
                    c1259950imc2.LJ = false;
                }
            }
            if (C697202h5.LIZ > 0) {
                Task.callInBackground(new CallableC697102h4());
            }
            int i = 2;
            if (ColdBootOptV3.LIZ(2)) {
                c1259950imc2.LJJIII = false;
            }
            if (aweme != null && ((Number) FeedPerformanceReportExp.LIZ.getValue()).intValue() > 0) {
                Map<String, Map<String, Object>> map = FeedPerformanceReporter.LIZ;
                if (c1259950imc2.LJFF) {
                    i = 1;
                }
                String aid = aweme.getAid();
                Map params = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("performance_score", Float.valueOf(c1259950imc2.LJII("boot_feed_total"))));
                Intrinsics.checkNotNullParameter(params, "params");
                if (aid != null) {
                    Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(params);
                    mutableMap.put("performance_scene", Integer.valueOf(i));
                    Map<String, Map<String, Object>> map2 = FeedPerformanceReporter.LIZ;
                    synchronized (map2) {
                        map2.put(aid, mutableMap);
                    }
                }
            }
            if (C21629519e6.LJJJIL(aweme) && ((Boolean) PhotoFirstLaunchReportOpt.LIZ.getValue()).booleanValue()) {
                PhotosService.LIZIZ.LJJJJI();
            } else {
                c1259950imc2.LJIILIIL();
                C1259950imc.LJJIIZI = true;
            }
            if (!NewRenderCallBackExp.LIZ()) {
                ((InterfaceC1232500i4L) C818850VxY.LIZ.LJI.getValue()).onEvent("play_first_frame");
                BizDegradeStrategy.LJI();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01eb  */
    @Override // X.InterfaceC2399991IqY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayFailed(java.lang.String r14, com.ss.android.ugc.playerkit.model.MediaError r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1081
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19889412l7.onPlayFailed(java.lang.String, com.ss.android.ugc.playerkit.model.MediaError):void");
    }

    @Override // X.InterfaceC2399991IqY
    public final void onSeekStart(String str, int i, float f) {
        C1680020ti9 c1680020ti9;
        if (str != null) {
            FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
            FeedSeekStartParam feedSeekStartParam = new FeedSeekStartParam(str, i, f);
            feedPlayerContext.getClass();
            QPlayVM qPlayVM = feedPlayerContext.LJFF;
            if (qPlayVM != null && (c1680020ti9 = qPlayVM.A) != null) {
                c1680020ti9.setValue(feedSeekStartParam);
            }
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        C1680020ti9 c1680020ti9;
        if (!TextUtils.isEmpty(str)) {
            FeedPlayBitrateChangedParams feedPlayBitrateChangedParams = new FeedPlayBitrateChangedParams(str);
            feedPlayBitrateChangedParams.LJ(i);
            feedPlayBitrateChangedParams.LJFF(iResolution);
            FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
            feedPlayerContext.getClass();
            QPlayVM qPlayVM = feedPlayerContext.LJFF;
            if (qPlayVM != null && (c1680020ti9 = qPlayVM.s) != null) {
                c1680020ti9.setValue(feedPlayBitrateChangedParams);
            }
        }
    }

    public C19889412l7(C19891112lO c19891112lO, C19890712lK c19890712lK, IBaseListFragmentPanel iBaseListFragmentPanel) {
        this.LIZJ = c19891112lO.LIZ;
        this.LIZLLL = c19891112lO;
        this.LJ = c19890712lK;
        if (PrePrepareComponentLeakAb.LIZ()) {
            this.LIZIZ = new WeakReference<>(iBaseListFragmentPanel);
        } else {
            this.LIZ = iBaseListFragmentPanel;
        }
        try {
            this.LJIIL = C01Z8.LIZIZ.LIZ.getVideoPlayProgressCount().intValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.re.im.fee39", "<i", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        C1680020ti9 c1680020ti9;
        if (!TextUtils.isEmpty(str)) {
            FeedManualResolutionChangedParams feedManualResolutionChangedParams = new FeedManualResolutionChangedParams(str);
            feedManualResolutionChangedParams.LJ(i);
            feedManualResolutionChangedParams.LJFF(manualResolution);
            FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
            feedPlayerContext.getClass();
            QPlayVM qPlayVM = feedPlayerContext.LJFF;
            if (qPlayVM != null && (c1680020ti9 = qPlayVM.f10003t) != null) {
                c1680020ti9.postValue(feedManualResolutionChangedParams);
            }
            Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.W0).iterator();
            while (it.hasNext()) {
                it.next().onManualResolutionChanged(feedManualResolutionChangedParams.getId(), feedManualResolutionChangedParams.LIZLLL(), feedManualResolutionChangedParams.LIZJ());
            }
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlayProgressChange(String str, long j, long j2) {
        C1680020ti9 c1680020ti9;
        if (j2 > 0) {
            IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
            FeedPlayProgressParam feedPlayProgressParam = new FeedPlayProgressParam((100 * j) / j2, iBaseListFragmentPanelLJIJJLI);
            feedPlayProgressParam.LIZIZ(str);
            feedPlayProgressParam.LJIIJ(j);
            feedPlayProgressParam.LJIIIZ(j2);
            Aweme awemeLJIIJJI = LJIIJJI(iBaseListFragmentPanelLJIJJLI.getLeafFeedViewHolder());
            if (awemeLJIIJJI != null) {
                feedPlayProgressParam.LJIIIIZZ(awemeLJIIJJI.getAid());
                String secAuthorUid = awemeLJIIJJI.getSecAuthorUid();
                if (secAuthorUid == null) {
                    secAuthorUid = "";
                }
                feedPlayProgressParam.LJIIJJI(secAuthorUid);
            }
            FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
            feedPlayerContext.getClass();
            QPlayVM qPlayVM = feedPlayerContext.LJFF;
            if (qPlayVM != null && (c1680020ti9 = qPlayVM.h) != null) {
                c1680020ti9.setValue(feedPlayProgressParam);
            }
            Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.D0).iterator();
            while (it.hasNext()) {
                it.next().VC(feedPlayProgressParam, feedPlayProgressParam.getId());
            }
            Aweme awemeLJIILJJIL = LJIILJJIL();
            if (awemeLJIILJJIL != null && !TextUtils.equals(str, awemeLJIILJJIL.getAid())) {
                if ("chat".equals(this.LIZJ)) {
                    if (awemeLJIILJJIL.getVideo() != null && awemeLJIILJJIL.getVideo().getPlayAddr() != null && !TextUtils.equals(str, awemeLJIILJJIL.getVideo().getPlayAddr().getSourceId())) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C1693360u3f.LJIIJ(this.LIZLLL.LIZ, awemeLJIILJJIL, LJIIZILJ().feedPlayerContext().LJIIIZ(), j);
        }
    }

    @Override // X.InterfaceC2399991IqY
    public final void onPlayProgressChange(String str, long j, long j2, boolean z) {
        C1680020ti9 c1680020ti9;
        if (j2 > 0) {
            IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI = LJIJJLI();
            FeedPlayProgressParam feedPlayProgressParam = new FeedPlayProgressParam((100 * j) / j2, iBaseListFragmentPanelLJIJJLI);
            feedPlayProgressParam.LIZIZ(str);
            feedPlayProgressParam.LJIIJ(j);
            feedPlayProgressParam.LJIIIZ(j2);
            feedPlayProgressParam.LJII(z);
            Aweme awemeLJIIJJI = LJIIJJI(iBaseListFragmentPanelLJIJJLI.getLeafFeedViewHolder());
            if (awemeLJIIJJI != null) {
                feedPlayProgressParam.LJIIIIZZ(awemeLJIIJJI.getAid());
                String secAuthorUid = awemeLJIIJJI.getSecAuthorUid();
                if (secAuthorUid == null) {
                    secAuthorUid = "";
                }
                feedPlayProgressParam.LJIIJJI(secAuthorUid);
            }
            FeedPlayerContext feedPlayerContext = LJIIZILJ().feedPlayerContext();
            feedPlayerContext.getClass();
            QPlayVM qPlayVM = feedPlayerContext.LJFF;
            if (qPlayVM != null && (c1680020ti9 = qPlayVM.i) != null) {
                c1680020ti9.setValue(feedPlayProgressParam);
            }
            Iterator<FeedPlayListener> it = feedPlayerContext.LJJII(FeedPlayContextObserver.d1).iterator();
            while (it.hasNext()) {
                it.next().Xu(feedPlayProgressParam, feedPlayProgressParam.getId(), feedPlayProgressParam.LJI());
            }
        }
    }

    public void onStrategyEvent(String str, int i, int i2, String str2) {
        C2037007rh c2037007rh;
        VideoTaskParams value;
        if (i == 2012 && (c2037007rh = this.LJII) != null && (value = c2037007rh.a.getValue()) != null && !TextUtils.isEmpty(str) && str.equals(value.LIZIZ())) {
            int iLIZJ = value.LIZJ();
            if (iLIZJ == VideoTaskParams.TYPE_PLAY_TASK_COMPLETED) {
                value.LJ(VideoTaskParams.TYPE_BOTH_TASK_COMPLETED);
            } else if (iLIZJ == VideoTaskParams.TYPE_DEFAULT) {
                value.LJ(VideoTaskParams.TYPE_PRELOAD_TASK_COMPLETED);
            }
            if (SmartFeedLoadMoreService.instance().isSmartFeedLoadMoreScene(this.LIZJ)) {
                MLCommonService.instance().onFeedPreloadFinish(this.LIZJ, true);
            }
            this.LJII.a.setValue(value);
        }
    }
}
