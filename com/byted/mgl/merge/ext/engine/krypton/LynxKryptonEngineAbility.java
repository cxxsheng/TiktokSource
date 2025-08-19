package com.byted.mgl.merge.ext.engine.krypton;

import X.C485420Iu1;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.ext.engine.krypton.camera.LynxKryptonCameraServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.canvas.LynxKryptonDoFrameCallback;
import com.byted.mgl.merge.ext.engine.krypton.canvas.LynxKryptonFrameServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.effect.LynxKryptonEffectConfigServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonLoaderServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.permission.LynxKryptonPermissionServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.player.LynxKryptonVideoPlayerServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.recorder.LynxKryptonMediaRecorderServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.MediaLoaderListener;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.MonitorListener;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.OnInitListener;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.logger.UnisusLoggerService;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonCameraService;
import com.lynx.canvas.KryptonCompat;
import com.lynx.canvas.KryptonDownStreamManager;
import com.lynx.canvas.KryptonEffectConfigService;
import com.lynx.canvas.KryptonFeatureFlag;
import com.lynx.canvas.KryptonFrameService;
import com.lynx.canvas.KryptonLoaderService;
import com.lynx.canvas.KryptonMediaRecorderService;
import com.lynx.canvas.KryptonPermissionService;
import com.lynx.canvas.KryptonVideoPlayerService;
import com.lynx.canvas.KryptonViewAdaptor;
import com.lynx.canvas.SurfaceScaleMode;
import com.lynx.canvas.callback.TimeToInteractiveCallback;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.jsbridge.JsRuntime;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LynxKryptonEngineAbility implements IMglGameEngineAbility, LynxKryptonDoFrameCallback {
    public static final Companion Companion = new Companion();
    public static long addedSurfaceId;
    public static final Lazy<JSONObject> featureFlagSettings$delegate;
    public static volatile int gpuThreadGroup;
    public static final Map<String, Boolean> presetConfig;
    public final Application context;
    public KryptonViewAdaptor mAdaptor;
    public BdpAppContext mAppContext;
    public boolean mAppContextRelatedServicesRegistered;
    public long mEnterFrameTimeMs;
    public final Lazy mFrameServiceImpl$delegate;
    public Handler mJsThreadHandler;
    public KryptonApp mKryptonApp;
    public boolean mKryptonBootstraped;
    public boolean mLibraryLoaded;
    public OnInitListener mOnInitListener;
    public JsRuntime mTmgRuntime;
    public boolean mToOpenMonitor;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void flushRecord(long j, long j2) {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long getPresentationTime() {
        return 0L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void initView(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void isLiveStream(boolean z) {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void releaseRecord() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void setMediaLoaderListener(MediaLoaderListener mediaLoaderListener) {
        Intrinsics.checkNotNullParameter(mediaLoaderListener, "mediaLoaderListener");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void setupAudioSampler(MediaCodec encoder) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long startAudioCapture() {
        return -1L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long startVideoRecord(long j, Surface surface, int i, Bitmap bitmap, RectF rectF) {
        return -1L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void stopAudioCapture(long j) {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void stopVideoRecord(long j) {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public String version() {
        return "0.0.1";
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long enterFrameTimeMs() {
        return this.mEnterFrameTimeMs;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public GameEngineType getEngineType() {
        return GameEngineType.LYNX_KRYPTON;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public Handler getHandler() {
        return this.mJsThreadHandler;
    }

    private final synchronized JsRuntime getRuntime() {
        return this.mTmgRuntime;
    }

    @Override // com.byted.mgl.merge.ext.engine.krypton.canvas.LynxKryptonDoFrameCallback
    public void doFrame() {
        this.mEnterFrameTimeMs = System.currentTimeMillis();
    }

    public static final class Companion {
        private final JSONObject getFeatureFlagSettings() {
            return LynxKryptonEngineAbility.featureFlagSettings$delegate.getValue();
        }

        public final synchronized int getGpuThreadGroup() {
            LynxKryptonEngineAbility.gpuThreadGroup++;
            return LynxKryptonEngineAbility.gpuThreadGroup;
        }

        public final KryptonFeatureFlag.Builder generateKryptonFeatureFlag() throws SecurityException {
            Method method;
            Method[] methods = KryptonFeatureFlag.Builder.class.getDeclaredMethods();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Set KryptonFeatureFlag begin, methods: ");
            String string = Arrays.toString(methods);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
            KryptonFeatureFlag.Builder builder = new KryptonFeatureFlag.Builder();
            Iterator<String> itKeys = getFeatureFlagSettings().keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "featureFlagSettings.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = LynxKryptonEngineAbility.Companion.getFeatureFlagSettings().opt(next);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set");
                sb2.append(next);
                String strRelease = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullExpressionValue(methods, "methods");
                int length = methods.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        method = methods[i];
                        if (Intrinsics.areEqual(method.getName(), strRelease)) {
                            break;
                        }
                        i++;
                    } else {
                        method = null;
                        break;
                    }
                }
                if (method == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Set KryptonFeatureFlag failed, method: ");
                    sb3.append(strRelease);
                    sb3.append(", value: ");
                    sb3.append(objOpt);
                    sb3.append(", function not found");
                    BdpLogger.w("KryptonEngineAbility", StringBuilderCache.release(sb3));
                } else {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, builder, new Object[]{objOpt});
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Set KryptonFeatureFlag success, key: ");
                        sb4.append(next);
                        sb4.append(", value: ");
                        sb4.append(objOpt);
                        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb4));
                    } catch (Exception e) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Set KryptonFeatureFlag failed, key: ");
                        sb5.append(next);
                        sb5.append(", value: ");
                        sb5.append(objOpt);
                        sb5.append(", e: ");
                        sb5.append(e.getMessage());
                        BdpLogger.e("KryptonEngineAbility", StringBuilderCache.release(sb5));
                    }
                }
            }
            return builder;
        }
    }

    private final LynxKryptonFrameServiceImpl getMFrameServiceImpl() {
        return (LynxKryptonFrameServiceImpl) this.mFrameServiceImpl$delegate.getValue();
    }

    private final boolean isDestroyed() {
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            return bdpAppContext.isDestroyed();
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void closeDrawCallStatistics() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.setEnableDrawCallStatistics(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void closeMonitor() {
        this.mToOpenMonitor = false;
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.setEnablePerformanceStatistics(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public String getLastDrawCallData() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            return kryptonApp.getDrawCallStatistics();
        }
        return null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void openDrawCallStatistics() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.setEnableDrawCallStatistics(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void openMonitor() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.setEnablePerformanceStatistics(Boolean.TRUE);
        } else {
            this.mToOpenMonitor = true;
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void removeFrameSurface() {
        BdpPool.runOnMain(new ALambdaS866S0100000_35(this, 1));
    }

    private final void registerServices() {
        KryptonApp kryptonApp = this.mKryptonApp;
        Intrinsics.checkNotNull(kryptonApp);
        kryptonApp.registerService(KryptonFrameService.class, getMFrameServiceImpl());
        registerAppContextRelatedServices();
    }

    private final void setupKryptonViewAdaptor() {
        KryptonViewAdaptor kryptonViewAdaptor;
        if (this.mAdaptor != null && this.mKryptonBootstraped && (kryptonViewAdaptor = this.mAdaptor) != null) {
            kryptonViewAdaptor.setup("miniGame", this.mKryptonApp);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void cleanup() {
        this.mEnterFrameTimeMs = -1L;
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.pause();
        }
        KryptonApp kryptonApp2 = this.mKryptonApp;
        if (kryptonApp2 != null) {
            kryptonApp2.destroy();
        }
        this.mKryptonApp = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KryptonEngineAbility cleanup, thread: ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void destroyEngineInstance() {
        setRuntime(null);
        removeFrameSurface();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KryptonEngineAbility destroyEngineInstance, thread: ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public Object getGameEngineApp() {
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            bdpAppContext.getApplicationContext();
        }
        if (C485420Iu1.LIZ(false, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.KRYPTON_ENABLE_LIVE)) {
            return this.mKryptonApp;
        }
        BdpLogger.i("KryptonEngineAbility", "KryptonEngineAbility settings enable live false");
        return null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void pause() {
        JsRuntime runtime;
        BdpLogger.i("KryptonEngineAbility", "call krypton engine pause");
        if (!isDestroyed() && (runtime = getRuntime()) != null) {
            runtime.postOnJsc("krypton engine pause", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility.pause.1
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    LynxKryptonEngineAbility lynxKryptonEngineAbility = LynxKryptonEngineAbility.this;
                    lynxKryptonEngineAbility.mEnterFrameTimeMs = -1L;
                    KryptonApp kryptonApp = lynxKryptonEngineAbility.mKryptonApp;
                    if (kryptonApp != null) {
                        kryptonApp.pause();
                    }
                }
            });
        }
    }

    private final void loadLibraryIfNeed() {
        if (this.mLibraryLoaded) {
            BdpLogger.i("KryptonEngineAbility", "Libraries has already been loaded before. Success is not guaranteed.");
            return;
        }
        this.mLibraryLoaded = true;
        try {
            Krypton.inst().loadLibrary("lynx", true);
            Krypton.inst().loadLibrary("krypton", true);
            Krypton.inst().loadLibrary("kryptonaurum", true);
            Krypton.inst().loadLibrary("kryptonaudioeffect", true);
            Krypton.inst().loadLibrary("kryptonogg", true);
            Krypton.inst().loadLibrary("kryptonlive", true);
            BdpLogger.i("KryptonEngineAbility", "After load all libraries. Success is not guaranteed.");
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load library failed ");
            sb.append(th);
            sb.append('.');
            BdpLogger.e("KryptonEngineAbility", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public String getMonitorData() throws InterruptedException {
        T andResetPerformanceStatistics;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        JsRuntime runtime = getRuntime();
        if (runtime != null && runtime.inJsThread()) {
            KryptonApp kryptonApp = this.mKryptonApp;
            if (kryptonApp != null) {
                andResetPerformanceStatistics = kryptonApp.getAndResetPerformanceStatistics();
            } else {
                andResetPerformanceStatistics = 0;
            }
            objectRef.element = andResetPerformanceStatistics;
        } else {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            JsRuntime runtime2 = getRuntime();
            if (runtime2 != null) {
                runtime2.postOnJsc("krypton engine getMonitorData", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility.getMonitorData.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.he.jsbinding.JsEngine.ScopeCallback
                    public final void run(JsScopedContext jsScopedContext) {
                        T andResetPerformanceStatistics2;
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        KryptonApp kryptonApp2 = this.mKryptonApp;
                        if (kryptonApp2 != null) {
                            andResetPerformanceStatistics2 = kryptonApp2.getAndResetPerformanceStatistics();
                        } else {
                            andResetPerformanceStatistics2 = 0;
                        }
                        objectRef2.element = andResetPerformanceStatistics2;
                        countDownLatch.countDown();
                    }
                });
            }
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
        }
        return (String) objectRef.element;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void resume() {
        GameAdManagerService gameAdManagerService;
        BdpLogger.i("KryptonEngineAbility", "call krypton engine resume");
        if (isDestroyed()) {
            return;
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (gameAdManagerService = (GameAdManagerService) bdpAppContext.getService(GameAdManagerService.class)) != null && gameAdManagerService.isShowingVideoAd()) {
            BdpLogger.i("KryptonEngineAbility", "KryptonEngineAbility resume cancelled due to ad showing");
            return;
        }
        JsRuntime runtime = getRuntime();
        if (runtime != null) {
            runtime.postOnJsc("krytpon engine resume", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility.resume.1
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    KryptonApp kryptonApp = LynxKryptonEngineAbility.this.mKryptonApp;
                    if (kryptonApp != null) {
                        kryptonApp.resume();
                    }
                }
            });
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        presetConfig = MapsKt__MapsKt.mapOf(TuplesKt.to("NeedUseShaderReplaceBlitFramebuffer", bool), TuplesKt.to("EnableWorkaroundFinishPerFrame", bool), TuplesKt.to("NeedBindingRaf", bool), TuplesKt.to("FirstOnScreenCanvasIsTheOnlyOnScreen", bool), TuplesKt.to("EnablePerformanceStatisticsRelatedInterface", bool), TuplesKt.to("EnableAfterframeCallback", bool), TuplesKt.to("EnableWebGLLowMemoryMode", bool), TuplesKt.to("UseVsyncMonitorFromService", bool), TuplesKt.to("EnableWebGLLowMemoryMode", bool), TuplesKt.to("EnableSar", bool2), TuplesKt.to("ExportExtraInfoInCanvasTouchEvent", bool2));
        featureFlagSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(2));
    }

    private final synchronized void registerAppContextRelatedServices() {
        if (this.mKryptonApp != null && this.mAppContext != null && !this.mAppContextRelatedServicesRegistered) {
            JsRuntime runtime = getRuntime();
            if (runtime != null) {
                KryptonApp kryptonApp = this.mKryptonApp;
                Intrinsics.checkNotNull(kryptonApp);
                BdpAppContext bdpAppContext = this.mAppContext;
                Intrinsics.checkNotNull(bdpAppContext);
                kryptonApp.registerService(KryptonLoaderService.class, new LynxKryptonLoaderServiceImpl(bdpAppContext, runtime.getJscLoader()));
            }
            KryptonApp kryptonApp2 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp2);
            BdpAppContext bdpAppContext2 = this.mAppContext;
            Intrinsics.checkNotNull(bdpAppContext2);
            kryptonApp2.registerService(KryptonCameraService.class, new LynxKryptonCameraServiceImpl(bdpAppContext2));
            KryptonApp kryptonApp3 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp3);
            BdpAppContext bdpAppContext3 = this.mAppContext;
            Intrinsics.checkNotNull(bdpAppContext3);
            kryptonApp3.registerService(KryptonPermissionService.class, new LynxKryptonPermissionServiceImpl(bdpAppContext3));
            KryptonApp kryptonApp4 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp4);
            BdpAppContext bdpAppContext4 = this.mAppContext;
            Intrinsics.checkNotNull(bdpAppContext4);
            kryptonApp4.registerService(KryptonVideoPlayerService.class, new LynxKryptonVideoPlayerServiceImpl(bdpAppContext4));
            KryptonApp kryptonApp5 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp5);
            BdpAppContext bdpAppContext5 = this.mAppContext;
            Intrinsics.checkNotNull(bdpAppContext5);
            kryptonApp5.registerService(KryptonEffectConfigService.class, new LynxKryptonEffectConfigServiceImpl(bdpAppContext5));
            KryptonApp kryptonApp6 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp6);
            BdpAppContext bdpAppContext6 = this.mAppContext;
            Intrinsics.checkNotNull(bdpAppContext6);
            kryptonApp6.registerService(KryptonMediaRecorderService.class, new LynxKryptonMediaRecorderServiceImpl(bdpAppContext6));
            this.mAppContextRelatedServicesRegistered = true;
        }
    }

    private final synchronized void setRuntime(JsRuntime jsRuntime) {
        this.mTmgRuntime = jsRuntime;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void setHandler(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.mJsThreadHandler = handler;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void post(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Handler handler = this.mJsThreadHandler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public LynxKryptonEngineAbility(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mEnterFrameTimeMs = -1L;
        this.mFrameServiceImpl$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 0));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void addView(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        addViewWithSize(surfaceView, surfaceView.getWidth(), surfaceView.getHeight());
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KryptonEngineAbility bindAppContext, thread: ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
        this.mAppContext = appContext;
        registerAppContextRelatedServices();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public Bitmap screenshot(int i) {
        KryptonApp.KryptonImageData kryptonImageDataScreenshot;
        int i2;
        int i3;
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp == null || (kryptonImageDataScreenshot = kryptonApp.screenshot()) == null || kryptonImageDataScreenshot.pixels == null || (i2 = kryptonImageDataScreenshot.width) <= 0 || (i3 = kryptonImageDataScreenshot.height) <= 0) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(imageData.w… Bitmap.Config.ARGB_8888)");
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(kryptonImageDataScreenshot.pixels);
        if (i == 0) {
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, kryptonImageDataScreenshot.width >> i, kryptonImageDataScreenshot.height >> i, true);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void setup(Context context, long j) throws SecurityException {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KryptonEngineAbility setup begin, thread: ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
        Krypton.inst().registerLogger("miniGame", new Krypton.IKryptonJavaLogger() { // from class: com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility$setup$javaLogger$1
            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public void d(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.d(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public void e(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.e(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public void i(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.i(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public void v(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.i(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public void w(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.w(str, str2);
                }
            }
        });
        loadLibraryIfNeed();
        Krypton.inst().init(null, context);
        Companion companion = Companion;
        int gpuThreadGroup2 = companion.getGpuThreadGroup();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create kryptonApp with group: ");
        sb2.append(gpuThreadGroup2);
        sb2.append(", thread: ");
        sb2.append(ThreadMethodProxy.currentThread().getId());
        sb2.append(", ");
        sb2.append(System.currentTimeMillis());
        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb2));
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            bdpAppContext.getApplicationContext();
        }
        GameSettings gameSettings = GameSettings.MG_ENGINE_CONFIG;
        if (C485420Iu1.LIZ(true, gameSettings, GameSettings.MgEngineConfig.KRYPTON_USE_REFACTOR_FEATURE_FLAG_PIPELINE)) {
            KryptonFeatureFlag.Builder builderGenerateKryptonFeatureFlag = companion.generateKryptonFeatureFlag();
            builderGenerateKryptonFeatureFlag.setGPUThreadGroup(gpuThreadGroup2);
            this.mKryptonApp = new KryptonApp(builderGenerateKryptonFeatureFlag.build(), context);
        } else {
            BdpAppContext bdpAppContext2 = this.mAppContext;
            if (bdpAppContext2 != null) {
                bdpAppContext2.getApplicationContext();
            }
            boolean zLIZ = C485420Iu1.LIZ(true, gameSettings, GameSettings.MgEngineConfig.KRYPTON_FIX_BLITFRAMEBUFFER);
            BdpAppContext bdpAppContext3 = this.mAppContext;
            if (bdpAppContext3 != null) {
                bdpAppContext3.getApplicationContext();
            }
            boolean zLIZ2 = C485420Iu1.LIZ(true, gameSettings, GameSettings.MgEngineConfig.KRYPTON_WORKAROUND_FINIHSH_PER_FRAME);
            BdpAppContext bdpAppContext4 = this.mAppContext;
            if (bdpAppContext4 != null) {
                bdpAppContext4.getApplicationContext();
            }
            boolean zLIZ3 = C485420Iu1.LIZ(false, gameSettings, GameSettings.MgEngineConfig.KRYPTON_EXPORT_EXTRA_INFO_IN_CANVAS_TOUCH_EVENT);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fixBlitFrameBuffer: ");
            sb3.append(zLIZ);
            sb3.append(", workaroundFinishPerFrame: ");
            sb3.append(zLIZ2);
            sb3.append(", exportExtraInfoInCanvasTouchEvent: ");
            sb3.append(zLIZ3);
            BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb3));
            KryptonFeatureFlag.Builder builder = new KryptonFeatureFlag.Builder();
            builder.setEnableSar(false);
            builder.setGPUThreadGroup(gpuThreadGroup2);
            builder.setNeedBindingRaf(true);
            builder.setFirstOnScreenCanvasIsTheOnlyOnScreen(true);
            builder.setEnablePerformanceStatisticsRelatedInterface(true);
            builder.setNeedUseShaderReplaceBlitFramebuffer(zLIZ);
            builder.setEnableWorkaroundFinishPerFrame(zLIZ2);
            builder.setEnableAfterframeCallback(true);
            builder.setEnableWebGLLowMemoryMode(true);
            builder.setUseVsyncMonitorFromService(true);
            builder.setEnableWebGLLowMemoryMode(true);
            builder.setExportExtraInfoInCanvasTouchEvent(zLIZ3);
            this.mKryptonApp = new KryptonApp(builder.build(), context);
        }
        registerServices();
        long aLogSimpleWriteFuncAddr = ALog.getALogSimpleWriteFuncAddr();
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusLoggerService.class);
        if (iUnisusService != null) {
            Krypton.inst().nativeRegisterLogger("miniGame", ((UnisusLoggerService) iUnisusService).getLoggerFuncPtr(aLogSimpleWriteFuncAddr));
            long jEnsureTaskRunnerForCurrentThread = KryptonCompat.EnsureTaskRunnerForCurrentThread();
            BdpLogger.i("KryptonEngineAbility", "task runner ptr " + jEnsureTaskRunnerForCurrentThread);
            KryptonApp kryptonApp = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp);
            kryptonApp.setRuntimeTaskRunner(jEnsureTaskRunnerForCurrentThread);
            KryptonApp kryptonApp2 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp2);
            kryptonApp2.setFirstOnScreenCanvasFrameCallback(new Runnable() { // from class: com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility.setup.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpLogger.i("KryptonEngineAbility", "krypton first paint callback");
                    OnInitListener onInitListener = LynxKryptonEngineAbility.this.mOnInitListener;
                    if (onInitListener != null) {
                        onInitListener.firstPaintCallback();
                    }
                }
            });
            if (this.mToOpenMonitor) {
                KryptonApp kryptonApp3 = this.mKryptonApp;
                if (kryptonApp3 != null) {
                    kryptonApp3.setEnablePerformanceStatistics(Boolean.TRUE);
                }
                this.mToOpenMonitor = false;
            }
            KryptonApp kryptonApp4 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp4);
            kryptonApp4.setTimeToInteractiveCallback(new TimeToInteractiveCallback() { // from class: com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility.setup.2
                @Override // com.lynx.canvas.callback.TimeToInteractiveCallback
                public void onTimeToInteractive(long j2, float f) {
                    BdpLogger.i("KryptonEngineAbility", "krypton time to interactive callback");
                    OnInitListener onInitListener = LynxKryptonEngineAbility.this.mOnInitListener;
                    if (onInitListener != null) {
                        onInitListener.maybeGameLoaded(j2, f);
                    }
                }
            });
            KryptonApp kryptonApp5 = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp5);
            kryptonApp5.bootstrap(j);
            this.mKryptonBootstraped = true;
            setupKryptonViewAdaptor();
            BdpLogger.i("KryptonEngineAbility", "KryptonEngineAbility setup end.");
            return;
        }
        throw new RuntimeException(UnisusLoggerService.class.getName().concat(" must register service before"));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void init(JsRuntime runtime, OnInitListener onInitListener, MonitorListener monitorListener) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onInitListener, "onInitListener");
        Intrinsics.checkNotNullParameter(monitorListener, "monitorListener");
        setRuntime(runtime);
        this.mOnInitListener = onInitListener;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void addViewWithSize(SurfaceView surfaceView, final int i, final int i2) {
        SurfaceScaleMode surfaceScaleMode;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            bdpAppContext.getApplicationContext();
        }
        if (C485420Iu1.LIZ(true, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.KRYPTON_SCALE_TO_CENTER)) {
            surfaceScaleMode = SurfaceScaleMode.SCALE_TO_CENTER;
        } else {
            surfaceScaleMode = SurfaceScaleMode.SCALE_TO_FILL;
        }
        this.mAdaptor = KryptonViewAdaptor.from(surfaceView, surfaceScaleMode);
        setupKryptonViewAdaptor();
        surfaceView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility.addViewWithSize.1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                KryptonViewAdaptor kryptonViewAdaptor = LynxKryptonEngineAbility.this.mAdaptor;
                if (kryptonViewAdaptor != null) {
                    kryptonViewAdaptor.notifyLayoutUpdate(new Rect(i3, i4, i5, i6));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notify width: ");
                sb.append(i);
                sb.append(", height: ");
                sb.append(i2);
                sb.append(" bottom-top: ");
                sb.append(i6 - i4);
                sb.append(" right-left: ");
                sb.append(i5 - i3);
                BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
            }
        });
        if (i != surfaceView.getWidth() || i2 != surfaceView.getHeight()) {
            KryptonViewAdaptor kryptonViewAdaptor = this.mAdaptor;
            if (kryptonViewAdaptor != null) {
                kryptonViewAdaptor.notifyLayoutUpdate(new Rect(0, 0, i, i2));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call width: ");
            sb.append(i);
            sb.append(", height: ");
            sb.append(i2);
            BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long addFrameSurface(Surface surface, Integer num, Integer num2, Integer num3, Integer num4) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        MiniGameLiveCastService miniGameLiveCastService;
        IAppInfo appInfo;
        Context applicationContext = this.context.getApplicationContext();
        int screenWidth = DevicesUtil.getScreenWidth(applicationContext);
        int screenHeight = DevicesUtil.getScreenHeight(applicationContext);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = screenWidth;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = screenHeight;
        }
        int i = 0;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        float f = iIntValue3;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        float f2 = iIntValue4;
        float f3 = screenWidth;
        float f4 = screenHeight;
        RectF rectF = new RectF(f / f3, f2 / f4, (f + iIntValue) / f3, (f2 + iIntValue2) / f4);
        if (surface != null && surface.isValid() && addedSurfaceId == 0) {
            SurfaceScaleMode surfaceScaleMode = SurfaceScaleMode.SCALE_TO_FILL_WITH_SOURCE_CROP;
            BdpAppContext bdpAppContext = this.mAppContext;
            if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && appInfo.isLandScape()) {
                surfaceScaleMode = SurfaceScaleMode.SCALE_TO_FILL_AND_CROP;
            }
            BdpAppContext bdpAppContext2 = this.mAppContext;
            if (bdpAppContext2 != null && (miniGameLiveCastService = (MiniGameLiveCastService) bdpAppContext2.getService(MiniGameLiveCastService.class)) != null && miniGameLiveCastService.isLiveAnchor()) {
                i = 30;
            }
            KryptonDownStreamManager kryptonDownStreamManager = KryptonDownStreamManager.getInstance();
            KryptonApp kryptonApp = this.mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp);
            kryptonDownStreamManager.getClass();
            addedSurfaceId = KryptonDownStreamManager.LIZ(kryptonApp, "miniGame", surface, iIntValue, iIntValue2, surfaceScaleMode, rectF, i);
        }
        return addedSurfaceId;
    }
}
