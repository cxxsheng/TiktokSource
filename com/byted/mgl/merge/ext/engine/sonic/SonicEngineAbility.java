package com.byted.mgl.merge.ext.engine.sonic;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.ext.engine.sonic.audio.SonicAudioLoaderServiceImpl;
import com.byted.mgl.merge.ext.engine.sonic.camera.SonicCameraServiceImpl;
import com.byted.mgl.merge.ext.engine.sonic.loader.SonicLoader;
import com.byted.mgl.merge.ext.engine.sonic.media.SonicMediaRecorderServiceImpl;
import com.byted.mgl.merge.ext.engine.sonic.permission.SonicPermissionServiceImpl;
import com.byted.mgl.merge.ext.engine.sonic.player.SonicPlayerServiceImpl;
import com.byted.mgl.merge.ext.engine.sonic.settings.SonicSettingsServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.MediaLoaderListener;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.MonitorListener;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.OnInitListener;
import com.bytedance.sonic.amazing_engine.SonicAmazingService;
import com.bytedance.sonic.audio.SonicAudioLoaderService;
import com.bytedance.sonic.audio.SonicAudioService;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.io.SonicLoaderService;
import com.bytedance.sonic.base.service.settings.SonicSettingsService;
import com.bytedance.sonic.base.service.ui.SonicFrameService;
import com.bytedance.sonic.base.service.ui.SonicLooperFrameService;
import com.bytedance.sonic.camera.SonicCameraService;
import com.bytedance.sonic.canvas.SonicCanvasService;
import com.bytedance.sonic.canvas.SonicView;
import com.bytedance.sonic.canvas.video.SonicPlayerService;
import com.bytedance.sonic.media_recorder.SonicMediaRecorderService;
import com.bytedance.sonic.permission.SonicPermissionService;
import com.bytedance.sonic.vm_worker.SonicVMWorkerService;
import com.bytedance.sonic.zlib.SonicZlibService;
import com.bytendace.sonic.bytenn.SonicBytennService;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class SonicEngineAbility implements IMglGameEngineAbility, SonicFrameService.FrameCallback {
    public static final Companion Companion = new Companion();
    public final Context context;
    public BdpAppContext mAppContext;
    public final Lazy mCanvasService$delegate;
    public volatile long mEnterFrameTimeMs;
    public Handler mJsThreadHandler;
    public final Lazy mLooperFrameService$delegate;
    public OnInitListener mOnInitListener;
    public final Lazy mSonicApp$delegate;
    public SonicView mSonicView;
    public JsRuntime mTmgRuntime;

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long addFrameSurface(Surface surface, Integer num, Integer num2, Integer num3, Integer num4) {
        return 0L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void closeDrawCallStatistics() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void flushRecord(long j, long j2) {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public String getLastDrawCallData() {
        return null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long getPresentationTime() {
        return -1L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void isLiveStream(boolean z) {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void openDrawCallStatistics() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void releaseRecord() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void removeFrameSurface() {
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
        return "14.6.0.0";
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public long enterFrameTimeMs() {
        return this.mEnterFrameTimeMs;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public GameEngineType getEngineType() {
        return GameEngineType.SONIC;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public Handler getHandler() {
        return this.mJsThreadHandler;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void cleanup() {
        this.mEnterFrameTimeMs = -1L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public Object getGameEngineApp() {
        return getMSonicApp();
    }

    private final SonicLooperFrameService getMLooperFrameService() {
        return (SonicLooperFrameService) this.mLooperFrameService$delegate.getValue();
    }

    private final JsRuntime getRuntime() throws Exception {
        JsRuntime jsRuntime = this.mTmgRuntime;
        if (jsRuntime != null) {
            return jsRuntime;
        }
        throw new Exception("you must set tmgRuntime first!");
    }

    private final boolean isDestroyed() {
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            return bdpAppContext.isDestroyed();
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void closeMonitor() {
        getRuntime().runOnJsc("sonic engine closeMonitor", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.closeMonitor.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicEngineAbility.this.getMCanvasService().closeMonitor();
            }
        });
    }

    public final SonicCanvasService getMCanvasService() {
        return (SonicCanvasService) this.mCanvasService$delegate.getValue();
    }

    public final SonicApp getMSonicApp() {
        return (SonicApp) this.mSonicApp$delegate.getValue();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void openMonitor() {
        getRuntime().runOnJsc("sonic engine openMonitor", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.openMonitor.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicEngineAbility.this.getMCanvasService().openMonitor();
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void destroyEngineInstance() {
        getRuntime().runOnJsc("sonic engine destroyEngineInstance", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.destroyEngineInstance.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicEngineAbility.this.mEnterFrameTimeMs = -1L;
                SonicEngineAbility.this.getMSonicApp().destroy();
            }
        });
        this.mTmgRuntime = null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void pause() {
        if (isDestroyed()) {
            return;
        }
        getRuntime().runOnJsc("sonic engine pause", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.pause.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicEngineAbility.this.mEnterFrameTimeMs = -1L;
                SonicEngineAbility.this.getMSonicApp().pause();
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void resume() {
        if (isDestroyed()) {
            return;
        }
        getRuntime().runOnJsc("sonic engine resume", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.resume.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicEngineAbility.this.getMSonicApp().resume();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public String getMonitorData() throws InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        getRuntime().runOnJsc("sonic engine getMonitorData", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.getMonitorData.1
            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                objectRef.element = this.getMCanvasService().getMonitorData();
                countDownLatch.countDown();
            }
        });
        countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
        return (String) objectRef.element;
    }

    @Override // com.bytedance.sonic.base.service.ui.SonicFrameService.FrameCallback
    public void doFrame(long j) {
        this.mEnterFrameTimeMs = System.currentTimeMillis();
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

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void addView(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        getRuntime().runOnJsc("sonic engine addView", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.addView.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicEngineAbility sonicEngineAbility = SonicEngineAbility.this;
                SonicView sonicView = sonicEngineAbility.mSonicView;
                if (sonicView != null) {
                    sonicEngineAbility.getMCanvasService().addView(sonicView);
                }
            }
        });
    }

    public SonicEngineAbility(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mSonicApp$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(2));
        this.mCanvasService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(0));
        this.mLooperFrameService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(1));
        this.mEnterFrameTimeMs = -1L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void initView(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        final SonicView sonicViewFromSurfaceView$default = SonicView.Companion.fromSurfaceView$default(SonicView.Companion, surfaceView, false, 2, null);
        View view = sonicViewFromSurfaceView$default.getView();
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility$initView$1$1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent event) {
                    SonicView sonicView = sonicViewFromSurfaceView$default;
                    Intrinsics.checkNotNullExpressionValue(view2, "view");
                    Intrinsics.checkNotNullExpressionValue(event, "event");
                    sonicView.onTouch(view2, event);
                    return true;
                }
            });
        }
        sonicViewFromSurfaceView$default.setPaintListener(new Runnable() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility$initView$1$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OnInitListener onInitListener = this.this$0.mOnInitListener;
                if (onInitListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOnInitListener");
                    onInitListener = null;
                }
                onInitListener.firstPaintCallback();
                sonicViewFromSurfaceView$default.setPaintListener(null);
            }
        });
        this.mSonicView = sonicViewFromSurfaceView$default;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mAppContext = appContext;
        this.mTmgRuntime = ((JsRuntimeService) appContext.getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        getMSonicApp().registerService(SonicLoaderService.class, new SonicLoader(getRuntime().getJscLoader()));
        getMSonicApp().registerService(SonicPermissionService.class, new SonicPermissionServiceImpl(appContext));
        getMSonicApp().registerService(SonicPlayerService.class, new SonicPlayerServiceImpl(appContext));
        getMSonicApp().registerService(SonicCameraService.class, new SonicCameraServiceImpl(appContext));
        getMSonicApp().registerService(SonicMediaRecorderService.class, new SonicMediaRecorderServiceImpl(appContext));
        getMSonicApp().registerService(SonicAudioLoaderService.class, new SonicAudioLoaderServiceImpl(appContext));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public Bitmap screenshot(int i) {
        int width;
        SonicView sonicView = this.mSonicView;
        if (sonicView == null) {
            return null;
        }
        Intrinsics.checkNotNull(sonicView);
        View view = sonicView.getView();
        int height = 0;
        if (view != null) {
            width = view.getWidth();
        } else {
            width = 0;
        }
        int i2 = width >> i;
        SonicView sonicView2 = this.mSonicView;
        Intrinsics.checkNotNull(sonicView2);
        View view2 = sonicView2.getView();
        if (view2 != null) {
            height = view2.getHeight();
        }
        int i3 = height >> i;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2 * i3 * 4);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(dstWidth * dstHeight * 4)");
        SonicCanvasService mCanvasService = getMCanvasService();
        SonicView sonicView3 = this.mSonicView;
        Intrinsics.checkNotNull(sonicView3);
        if (!mCanvasService.screenshot(sonicView3.getId(), i2, i3, byteBufferAllocateDirect)) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(dstWidth, d… Bitmap.Config.ARGB_8888)");
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void setup(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            SonicApp mSonicApp = getMSonicApp();
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            mSonicApp.bootstrap(j, (Application) applicationContext);
            getMLooperFrameService().addFrameCallback(this);
        } catch (Exception e) {
            BdpLogger.e("SonicEngineAbility", e);
            OnInitListener onInitListener = this.mOnInitListener;
            if (onInitListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOnInitListener");
                onInitListener = null;
            }
            onInitListener.onSetupError(e);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void addViewWithSize(SurfaceView surfaceView, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        getRuntime().runOnJsc("sonic engine addViewWithSize", new JsEngine.ScopeCallback() { // from class: com.byted.mgl.merge.ext.engine.sonic.SonicEngineAbility.addViewWithSize.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicEngineAbility sonicEngineAbility = SonicEngineAbility.this;
                SonicView sonicView = sonicEngineAbility.mSonicView;
                if (sonicView != null) {
                    sonicEngineAbility.getMCanvasService().addView(sonicView);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility
    public void init(JsRuntime runtime, OnInitListener onInitListener, MonitorListener monitorListener) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onInitListener, "onInitListener");
        Intrinsics.checkNotNullParameter(monitorListener, "monitorListener");
        this.mOnInitListener = onInitListener;
        getMSonicApp().registerService(SonicSettingsService.class, new SonicSettingsServiceImpl(this.context));
        getMSonicApp().registerService(SonicFrameService.class, getMLooperFrameService());
        getMSonicApp().registerService(SonicCanvasService.class, getMCanvasService());
        getMSonicApp().registerService(SonicVMWorkerService.class, new SonicVMWorkerService());
        getMSonicApp().registerService(SonicZlibService.class, new SonicZlibService());
        getMSonicApp().registerService(SonicAudioService.class, new SonicAudioService());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            getMSonicApp().registerService(SonicAmazingService.class, new SonicAmazingService());
            getMSonicApp().registerService(SonicBytennService.class, new SonicBytennService());
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
