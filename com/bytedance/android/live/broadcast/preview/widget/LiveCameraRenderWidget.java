package com.bytedance.android.live.broadcast.preview.widget;

import X.C0QC3;
import X.C0QCN;
import X.C1435400nLb;
import X.C1454900nr3;
import X.C1455060nrJ;
import X.C1486870ogc;
import X.C1486920ogh;
import X.C1765670vwI;
import X.C442650HHg;
import X.C638600OuV;
import X.C645190PCg;
import X.InterfaceC1439660nST;
import X.InterfaceC1447900nfl;
import X.RunnableC1486860ogb;
import X.TextureViewSurfaceTextureListenerC1486890oge;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.preview.ILiveCamera;
import com.bytedance.android.live.broadcast.preview.PreviewTouchEventDelegate;
import com.bytedance.android.live.broadcast.preview.widget.LiveCameraRenderWidget;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_PREVIEW_ENABLE_MOCK_SIZE;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.velivepusher.app.CoreAppPreview;
import com.bytedance.velivepusher.app.LiveCoreApp;
import com.bytedance.velivepusher.app.VeLivePusherDef$VeLiveVideoEffectCallback;
import com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.LibraryLoader;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveCameraRenderWidget extends LiveWidget implements ILiveCamera {
    public final int a;
    public final int b;
    public C1486920ogh c;
    public int[] d;
    public ILiveCoreExtraCameraListener e;
    public View f;
    public Surface g;
    public SurfaceTexture h;
    public Surface i;
    public int j;
    public int k;
    public CoreAppPreview l;

    /* renamed from: m, reason: collision with root package name */
    public VeLiveVideoEffectManagerExt f5638m;
    public float o;
    public int r;

    /* renamed from: t, reason: collision with root package name */
    public C0QCN f5639t;
    public InterfaceC1447900nfl u;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 216));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 215));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(22));
    public boolean s = true;

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIJIL(String[] strArr) {
        return -1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJLL() {
        return -1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJZI() {
        return -1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void closeCamera() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4381;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void openCamera() {
    }

    public final void Ig() {
        SurfaceTexture offScreenSurface;
        CoreAppPreview coreAppPreview = this.l;
        if (coreAppPreview != null && (offScreenSurface = coreAppPreview.getOffScreenSurface()) != null) {
            CoreAppPreview coreAppPreview2 = this.l;
            if (coreAppPreview2 != null) {
                coreAppPreview2.updateSurfaceResolution(offScreenSurface, this.a, this.b);
            }
            this.h = offScreenSurface;
            this.g = new Surface(offScreenSurface);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void LJZI() {
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener = this.e;
        if (iLiveCoreExtraCameraListener != null) {
            iLiveCoreExtraCameraListener.onLiveCoreSurfaceDestroy("onStartLive", true);
        }
        CoreAppPreview coreAppPreview = this.l;
        if (coreAppPreview != null) {
            coreAppPreview.release();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        InterfaceC1447900nfl interfaceC1447900nfl = this.u;
        if (interfaceC1447900nfl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
            interfaceC1447900nfl = null;
        }
        interfaceC1447900nfl.init();
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zkf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.uie);
        Lg();
        th();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        MainThreadPostUtils.LIZLLL((RunnableC1486860ogb) this.p.getValue());
        CoreAppPreview coreAppPreview = this.l;
        if (coreAppPreview != null) {
            coreAppPreview.release();
        }
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener = this.e;
        if (iLiveCoreExtraCameraListener != null) {
            iLiveCoreExtraCameraListener.LIZJ(null);
        }
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener2 = this.e;
        if (iLiveCoreExtraCameraListener2 != null) {
            iLiveCoreExtraCameraListener2.LIZ(null);
        }
        this.e = null;
        this.i = null;
    }

    public final void th() {
        int frameRotation;
        View view;
        int i = this.r;
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener = this.e;
        if (iLiveCoreExtraCameraListener != null) {
            frameRotation = iLiveCoreExtraCameraListener.getFrameRotation();
        } else {
            frameRotation = 0;
        }
        this.r = frameRotation;
        CoreAppPreview coreAppPreview = this.l;
        if (coreAppPreview == null) {
            Kg(frameRotation);
        } else if (i != frameRotation) {
            coreAppPreview.setOutputs(this.a, this.b, frameRotation);
        }
        if (this.g == null) {
            Ig();
        }
        if (this.l != null && (view = this.f) != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.TextureView");
            ((TextureView) view).setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC1486890oge() { // from class: X.0oga
                @Override // X.TextureViewSurfaceTextureListenerC1486890oge, android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    CoreAppPreview coreAppPreview2 = this.a.l;
                    if (coreAppPreview2 != null) {
                        coreAppPreview2.resume();
                    }
                }

                @Override // X.TextureViewSurfaceTextureListenerC1486890oge, android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    LiveCameraRenderWidget liveCameraRenderWidget = this.a;
                    liveCameraRenderWidget.g = null;
                    liveCameraRenderWidget.h = null;
                    CoreAppPreview coreAppPreview2 = liveCameraRenderWidget.l;
                    if (coreAppPreview2 != null) {
                        coreAppPreview2.setDisplay(null, liveCameraRenderWidget.j, liveCameraRenderWidget.k);
                    }
                    CoreAppPreview coreAppPreview3 = liveCameraRenderWidget.l;
                    if (coreAppPreview3 != null) {
                        coreAppPreview3.pause();
                        return true;
                    }
                    return true;
                }

                @Override // X.TextureViewSurfaceTextureListenerC1486890oge, android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    CoreAppPreview coreAppPreview2 = this.a.l;
                    if (coreAppPreview2 != null) {
                        coreAppPreview2.pause();
                    }
                    this.a.Jg(surface, i2, i3);
                }

                @Override // X.TextureViewSurfaceTextureListenerC1486890oge, android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i2, int i3) {
                    ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener2;
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    LiveCameraRenderWidget liveCameraRenderWidget = this.a;
                    if (liveCameraRenderWidget.s && (iLiveCoreExtraCameraListener2 = liveCameraRenderWidget.e) != null) {
                        iLiveCoreExtraCameraListener2.LIZIZ();
                    }
                    this.a.Lg();
                    this.a.Jg(surface, i2, i3);
                    MainThreadPostUtils.LIZJ((RunnableC1486860ogb) this.a.p.getValue(), C638190Otq.LIZ.getValue().LIZJ() * 1000);
                }
            });
        }
    }

    public final void Lg() {
        FrameLayout.LayoutParams layoutParams;
        View view;
        int height;
        int i;
        View view2 = this.f;
        if (view2 == null || this.d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        Object parent = null;
        if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null || C0QC3.LJIJI) {
            return;
        }
        int[] iArr = this.d;
        Intrinsics.checkNotNull(iArr);
        int i2 = iArr[2];
        int[] iArr2 = this.d;
        Intrinsics.checkNotNull(iArr2);
        int i3 = i2 - iArr2[0];
        int[] iArr3 = this.d;
        Intrinsics.checkNotNull(iArr3);
        int i4 = iArr3[3];
        int[] iArr4 = this.d;
        Intrinsics.checkNotNull(iArr4);
        int i5 = i4 - iArr4[1];
        int i6 = layoutParams.width;
        if (i6 != 0 && (i = layoutParams.height) != 0 && i3 == i6 && i5 == i && layoutParams.leftMargin == layoutParams.rightMargin) {
            return;
        }
        LIVE_ANCHOR_PREVIEW_ENABLE_MOCK_SIZE live_anchor_preview_enable_mock_size = LIVE_ANCHOR_PREVIEW_ENABLE_MOCK_SIZE.INSTANCE;
        live_anchor_preview_enable_mock_size.getValue().booleanValue();
        layoutParams.width = i3;
        live_anchor_preview_enable_mock_size.getValue().booleanValue();
        layoutParams.height = i5;
        live_anchor_preview_enable_mock_size.getValue().booleanValue();
        int[] iArr5 = this.d;
        Intrinsics.checkNotNull(iArr5);
        layoutParams.topMargin = iArr5[1];
        layoutParams.gravity = 1;
        int i7 = layoutParams.rightMargin;
        if (i7 != layoutParams.leftMargin && i7 == 0) {
            layoutParams.leftMargin = i7;
        }
        if (layoutParams.width == 0) {
            View view3 = this.f;
            if (view3 != null) {
                parent = view3.getParent();
            }
            if ((parent instanceof View) && (view = (View) parent) != null && (height = view.getHeight()) != 0) {
                layoutParams.width = (height * 9) / 16;
            } else {
                layoutParams.width = -1;
            }
        }
        if (layoutParams.height == 0) {
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
        }
        View view4 = this.f;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void LJJLIIJ(int i) {
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener = this.e;
        if (iLiveCoreExtraCameraListener != null) {
            iLiveCoreExtraCameraListener.LJJLIIJ(i);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJIIJ(String[] strArr) {
        C1486920ogh c1486920ogh = this.c;
        if (c1486920ogh != null) {
            return c1486920ogh.LIZJ(strArr);
        }
        return -4;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void Ph(C638600OuV msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1486920ogh c1486920ogh = this.c;
        if (c1486920ogh != null) {
            c1486920ogh.sendEffectMsg(msg.LIZ, msg.LIZIZ, msg.LIZJ, msg.LIZLLL);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void qQ(ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener) {
        if (iLiveCoreExtraCameraListener == null) {
            this.e = null;
        } else {
            iLiveCoreExtraCameraListener.LIZJ(new ILiveCoreExtraCameraListener.ExtraCameraListener() { // from class: X.0ogZ
                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final void LJ() {
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final PreviewTouchEventDelegate LIZIZ() {
                    return new PreviewTouchEventDelegate();
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final void LIZJ() {
                    this.LIZ.th();
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final float getPreviewFps() {
                    return this.LIZ.o;
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final View getSurfaceView() {
                    return this.LIZ.f;
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final void LIZ(int[] location) {
                    Intrinsics.checkNotNullParameter(location, "location");
                    this.LIZ.d = location;
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final void LIZLLL(View renderView) {
                    Intrinsics.checkNotNullParameter(renderView, "renderView");
                    this.LIZ.f = renderView;
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final ILiveCoreExtraCameraListener.SurfaceInfo onCreateSurface(int i) {
                    LiveCameraRenderWidget liveCameraRenderWidget = this.LIZ;
                    liveCameraRenderWidget.r = i;
                    if (liveCameraRenderWidget.l == null) {
                        liveCameraRenderWidget.Kg(i);
                    }
                    LiveCameraRenderWidget liveCameraRenderWidget2 = this.LIZ;
                    if (liveCameraRenderWidget2.g == null) {
                        liveCameraRenderWidget2.Ig();
                    }
                    CoreAppPreview coreAppPreview = this.LIZ.l;
                    Intrinsics.checkNotNull(coreAppPreview);
                    int oesTex = coreAppPreview.getOesTex();
                    Surface surface = this.LIZ.g;
                    Intrinsics.checkNotNull(surface);
                    return new ILiveCoreExtraCameraListener.SurfaceInfo(oesTex, surface, this.LIZ.h);
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final void onStop(String reason, boolean z) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    MainThreadPostUtils.LIZLLL((RunnableC1486860ogb) this.LIZ.p.getValue());
                    ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener2 = this.LIZ.e;
                    if (iLiveCoreExtraCameraListener2 != null) {
                        iLiveCoreExtraCameraListener2.onLiveCoreSurfaceDestroy(reason, z);
                    }
                    LiveCameraRenderWidget liveCameraRenderWidget = this.LIZ;
                    liveCameraRenderWidget.g = null;
                    liveCameraRenderWidget.h = null;
                    CoreAppPreview coreAppPreview = liveCameraRenderWidget.l;
                    if (coreAppPreview != null) {
                        coreAppPreview.setDisplay(null, liveCameraRenderWidget.j, liveCameraRenderWidget.k);
                    }
                    CoreAppPreview coreAppPreview2 = liveCameraRenderWidget.l;
                    if (coreAppPreview2 != null) {
                        coreAppPreview2.pause();
                    }
                }

                @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
                public final void sendCameraPipelineLog(String type, String reason) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    this.LIZ.getClass();
                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_PREVIEW_UPDATE_PIPELINE, null, null, null);
                    c944660aa5LIZJ.LJIIIIZZ(type, "type");
                    c944660aa5LIZJ.LJIIIIZZ(reason, MiPushCommandMessage.KEY_REASON);
                    c944660aa5LIZJ.LIZ().LIZ();
                }
            });
            this.e = iLiveCoreExtraCameraListener;
        }
    }

    public final void Kg(int i) {
        Activity currentActivity;
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        Activity currentActivity2 = null;
        if (iHostApp != null) {
            currentActivity = iHostApp.getCurrentActivity();
        } else {
            currentActivity = null;
        }
        LibraryLoader.setupLibraryLoader(new LibraryLoader.Loader() { // from class: X.0HJA
            @Override // com.ss.avframework.utils.LibraryLoader.Loader
            public final boolean loadLibraryFromPath(String s) {
                Intrinsics.checkNotNullParameter(s, "s");
                return true;
            }

            {
                new ArrayList();
            }

            @Override // com.ss.avframework.utils.LibraryLoader.Loader
            public final boolean loadLibrary(String lib) {
                Intrinsics.checkNotNullParameter(lib, "lib");
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(lib);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.w.LiveCameraRenderWidget$initLivePreview$1", "lolib", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
        }, currentActivity);
        MediaEngineFactory.getLibrarylist();
        LiveCoreApp.init();
        CoreAppPreview.Builder builder = new CoreAppPreview.Builder();
        IHostApp iHostApp2 = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp2 != null) {
            currentActivity2 = iHostApp2.getCurrentActivity();
        }
        builder.setContext(currentActivity2);
        builder.setGLContext(GLThreadManager.getEGLContext());
        CoreAppPreview coreAppPreviewBuild = builder.build();
        this.l = coreAppPreviewBuild;
        if (coreAppPreviewBuild != null) {
            JSONObject jSONObjectLIZ = C645190PCg.LIZ.LIZ();
            VeLiveVideoEffectManagerExt videoEffectManager = coreAppPreviewBuild.getVideoEffectManager();
            int i2 = this.a;
            int i3 = this.b;
            List<String> list = LiveEffectContext.LJII;
            videoEffectManager.configEffect(jSONObjectLIZ, "live", i2, i3, C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJFF(), Build.MODEL, "", C442650HHg.LIZ().getAssets(), new C1765670vwI());
            videoEffectManager.setEnable(true, new VeLivePusherDef$VeLiveVideoEffectCallback() { // from class: X.0ogf
            });
            Intrinsics.checkNotNull(videoEffectManager);
            this.c = new C1486920ogh(videoEffectManager);
            this.f5638m = videoEffectManager;
            coreAppPreviewBuild.setOutputs(this.a, this.b, i);
            C0QCN c0qcn = this.f5639t;
            if (c0qcn != null) {
                c0qcn.LLILII(new InterfaceC1439660nST() { // from class: X.0ogd
                    @Override // X.InterfaceC1439660nST
                    public final void LIZLLL(C637820OtF effect) {
                        Intrinsics.checkNotNullParameter(effect, "effect");
                        effect.LIZ = this.a.c;
                    }
                });
            }
        }
        CoreAppPreview coreAppPreview = this.l;
        if (coreAppPreview != null) {
            coreAppPreview.enableMirror(false, false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void setCustomEffect(String str, String str2) {
        C1486920ogh c1486920ogh = this.c;
        if (c1486920ogh != null) {
            c1486920ogh.setCustomEffect(str, str2);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIIJ(String[] strArr, String[] strArr2) {
        C1486920ogh c1486920ogh = this.c;
        if (c1486920ogh != null) {
            return c1486920ogh.LIZIZ(strArr, strArr2);
        }
        return -4;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void G2(LiveMode liveMode, LiveMode liveMode2) {
        if (liveMode2 == LiveMode.SCREEN_RECORD) {
            this.s = false;
            ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener = this.e;
            if (iLiveCoreExtraCameraListener != null) {
                iLiveCoreExtraCameraListener.setNeedAddSurfaceWhenResume(false);
            }
            ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener2 = this.e;
            if (iLiveCoreExtraCameraListener2 != null) {
                iLiveCoreExtraCameraListener2.onLiveCoreSurfaceDestroy("liveModeChange", true);
                return;
            }
            return;
        }
        if (liveMode2 != LiveMode.VIDEO || this.s) {
            return;
        }
        this.s = true;
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener3 = this.e;
        if (iLiveCoreExtraCameraListener3 != null) {
            iLiveCoreExtraCameraListener3.setNeedAddSurfaceWhenResume(true);
        }
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener4 = this.e;
        if (iLiveCoreExtraCameraListener4 == null) {
            return;
        }
        iLiveCoreExtraCameraListener4.LIZIZ();
    }

    public LiveCameraRenderWidget(int i, int i2) {
        this.a = i;
        this.b = i2;
        BroadcastService.Companion.getClass();
        C1455060nrJ c1455060nrJLIZIZ = ((C1454900nr3) BroadcastService.diComponent).LIZIZ();
        this.u = c1455060nrJLIZIZ.LIZ.LIZIZ.get();
        this.f5639t = c1455060nrJLIZIZ.LIZ.LJIIJ.get();
    }

    public final void Jg(SurfaceTexture surfaceTexture, int i, int i2) {
        this.i = new Surface(surfaceTexture);
        this.j = i;
        this.k = i2;
        CoreAppPreview coreAppPreview = this.l;
        if (coreAppPreview != null) {
            coreAppPreview.setExternalProcessor((C1486870ogc) this.n.getValue());
        }
        CoreAppPreview coreAppPreview2 = this.l;
        if (coreAppPreview2 != null) {
            coreAppPreview2.setDisplay(this.i, this.j, this.k);
        }
        CoreAppPreview coreAppPreview3 = this.l;
        if (coreAppPreview3 != null) {
            coreAppPreview3.resume();
        }
    }
}
