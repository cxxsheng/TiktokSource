package com.bytedance.android.live.broadcast.preview.widget;

import X.C0QCN;
import X.C1454900nr3;
import X.C1455060nrJ;
import X.C2359291HGy;
import X.C638600OuV;
import X.C645190PCg;
import X.C944660aa5;
import X.InterfaceC1447900nfl;
import X.InterfaceC638400OuB;
import X.InterfaceC639450Ovs;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.preview.ILiveCamera;
import com.bytedance.android.live.broadcast.preview.PreviewTouchEventDelegate;
import com.bytedance.android.live.broadcast.preview.widget.LiveCameraRenderWidgetForOldLivecore;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_PREVIEW_ENABLE_MOCK_SIZE;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.SurfaceTextureSharedHandler;
import com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ThreadUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveCameraRenderWidgetForOldLivecore extends LiveWidget implements ILiveCamera {
    public final int a;
    public final int b;
    public IPushFrameAfterCapture c;
    public InterfaceC638400OuB d;
    public int[] e;
    public InterfaceC639450Ovs f;
    public ILiveCoreExtraCameraListener g;
    public View h;
    public SurfaceTextureSharedHandler i;
    public SurfaceTextureSharedHandler.SurfaceInternal j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f5640m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 34));
    public C0QCN o;
    public InterfaceC1447900nfl p;

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void G2(LiveMode liveMode, LiveMode liveMode2) {
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIJIL(String[] strArr) {
        return -1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJLL() {
        return -1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void LJZI() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void Ph(C638600OuV msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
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

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJZI() {
        InterfaceC638400OuB interfaceC638400OuB = this.d;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.composerSetMode(1, 0);
        }
        return -4;
    }

    public static void Kg() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("event_page", "live_take_page");
        C645190PCg.LIZ.getClass();
        if (C645190PCg.LJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("event_page", str);
        C2359291HGy.LIZLLL().sendLog("live_anchor_start_live_preview_effect_ab_status", linkedHashMap, new Object[0]);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        InterfaceC1447900nfl interfaceC1447900nfl = this.p;
        if (interfaceC1447900nfl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
            interfaceC1447900nfl = null;
        }
        interfaceC1447900nfl.init();
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zkf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.uie);
        this.k = true;
        Lg();
        Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        MainThreadPostUtils.LIZLLL((Runnable) this.n.getValue());
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener = this.g;
        if (iLiveCoreExtraCameraListener != null) {
            iLiveCoreExtraCameraListener.LIZJ(null);
        }
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener2 = this.g;
        if (iLiveCoreExtraCameraListener2 != null) {
            iLiveCoreExtraCameraListener2.LIZ(null);
        }
        this.g = null;
        IPushFrameAfterCapture iPushFrameAfterCapture = this.c;
        if (iPushFrameAfterCapture != null) {
            iPushFrameAfterCapture.release();
        }
        this.c = null;
        InterfaceC639450Ovs interfaceC639450Ovs = this.f;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.release();
        }
        this.f = null;
        this.j = null;
        this.k = false;
        this.l = false;
    }

    public final void Ig() {
        FrameLayout.LayoutParams layoutParams;
        View view = this.h;
        if (view == null || this.e == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            LIVE_ANCHOR_PREVIEW_ENABLE_MOCK_SIZE live_anchor_preview_enable_mock_size = LIVE_ANCHOR_PREVIEW_ENABLE_MOCK_SIZE.INSTANCE;
            live_anchor_preview_enable_mock_size.getValue().booleanValue();
            int[] iArr = this.e;
            Intrinsics.checkNotNull(iArr);
            int i = iArr[2];
            int[] iArr2 = this.e;
            Intrinsics.checkNotNull(iArr2);
            layoutParams.width = i - iArr2[0];
            live_anchor_preview_enable_mock_size.getValue().booleanValue();
            int[] iArr3 = this.e;
            Intrinsics.checkNotNull(iArr3);
            int i2 = iArr3[3];
            int[] iArr4 = this.e;
            Intrinsics.checkNotNull(iArr4);
            layoutParams.height = i2 - iArr4[1];
            live_anchor_preview_enable_mock_size.getValue().booleanValue();
            int[] iArr5 = this.e;
            Intrinsics.checkNotNull(iArr5);
            layoutParams.topMargin = iArr5[1];
            int[] iArr6 = this.e;
            Intrinsics.checkNotNull(iArr6);
            layoutParams.leftMargin = iArr6[0];
            View view2 = this.h;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg() {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.widget.LiveCameraRenderWidgetForOldLivecore.Lg():void");
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void LJJLIIJ(int i) {
        ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener = this.g;
        if (iLiveCoreExtraCameraListener != null) {
            iLiveCoreExtraCameraListener.LJJLIIJ(i);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJIIJ(String[] strArr) {
        InterfaceC638400OuB interfaceC638400OuB = this.d;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.LIZJ(strArr);
        }
        return -4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ou3] */
    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void qQ(ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener) {
        if (iLiveCoreExtraCameraListener == 0) {
            this.g = null;
            return;
        }
        iLiveCoreExtraCameraListener.LIZ(new Object() { // from class: X.0Ou3
        });
        iLiveCoreExtraCameraListener.LIZJ(new ILiveCoreExtraCameraListener.ExtraCameraListener() { // from class: X.0Oto
            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final void LJ() {
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final PreviewTouchEventDelegate LIZIZ() {
                return new PreviewTouchEventDelegate();
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final float getPreviewFps() {
                return this.LIZ.f5640m;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final View getSurfaceView() {
                return this.LIZ.h;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final void LIZJ() {
                LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore = this.LIZ;
                if (liveCameraRenderWidgetForOldLivecore.k) {
                    liveCameraRenderWidgetForOldLivecore.Lg();
                }
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final void LIZ(int[] location) {
                Intrinsics.checkNotNullParameter(location, "location");
                LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore = this.LIZ;
                liveCameraRenderWidgetForOldLivecore.e = location;
                liveCameraRenderWidgetForOldLivecore.Ig();
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final void LIZLLL(View renderView) {
                Intrinsics.checkNotNullParameter(renderView, "renderView");
                this.LIZ.h = renderView;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final ILiveCoreExtraCameraListener.SurfaceInfo onCreateSurface(int i) {
                SurfaceTextureSharedHandler.SurfaceInternal surfaceInternal;
                LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore = this.LIZ;
                if (liveCameraRenderWidgetForOldLivecore.i == null || liveCameraRenderWidgetForOldLivecore.j == null) {
                    Handler mainGlHandle = GLThreadManager.getMainGlHandle();
                    final LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore2 = this.LIZ;
                    ThreadUtils.invokeAtFrontUninterruptibly(mainGlHandle, new Runnable() { // from class: X.0OgD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            liveCameraRenderWidgetForOldLivecore2.i = new SurfaceTextureSharedHandler(GLThreadManager.getMainGlHandle());
                        }
                    });
                    LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore3 = this.LIZ;
                    SurfaceTextureSharedHandler surfaceTextureSharedHandler = liveCameraRenderWidgetForOldLivecore3.i;
                    Intrinsics.checkNotNull(surfaceTextureSharedHandler);
                    LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore4 = this.LIZ;
                    int i2 = liveCameraRenderWidgetForOldLivecore4.a;
                    int i3 = liveCameraRenderWidgetForOldLivecore4.b;
                    synchronized (surfaceTextureSharedHandler) {
                        if (surfaceTextureSharedHandler.LIZ == null) {
                            surfaceTextureSharedHandler.getSurfaceTexture().setDefaultBufferSize(i2, i3);
                            surfaceTextureSharedHandler.LIZ = new SurfaceTextureSharedHandler.SurfaceInternal(surfaceTextureSharedHandler.getSurfaceTexture(), surfaceTextureSharedHandler, i2, i3);
                            String str = SurfaceTextureSharedHandler.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Create surface ");
                            sb.append(surfaceTextureSharedHandler.LIZ);
                            sb.append(" with w ");
                            sb.append(i2);
                            sb.append(" h ");
                            sb.append(i3);
                            sb.append(" tex ");
                            sb.append(surfaceTextureSharedHandler.getTextureId());
                            AVLog.iow(str, StringBuilderCache.release(sb));
                        }
                        surfaceInternal = surfaceTextureSharedHandler.LIZ;
                    }
                    liveCameraRenderWidgetForOldLivecore3.j = surfaceInternal;
                }
                SurfaceTextureSharedHandler surfaceTextureSharedHandler2 = this.LIZ.i;
                Intrinsics.checkNotNull(surfaceTextureSharedHandler2);
                int textureId = surfaceTextureSharedHandler2.getTextureId();
                SurfaceTextureSharedHandler.SurfaceInternal surfaceInternal2 = this.LIZ.j;
                Intrinsics.checkNotNull(surfaceInternal2);
                return new ILiveCoreExtraCameraListener.SurfaceInfo(textureId, surfaceInternal2, null);
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final void sendCameraPipelineLog(String type, String reason) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.Jg(NewBroadcastMonitor.SERVICE.SERVICE_PREVIEW_UPDATE_PIPELINE, type, reason);
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener.ExtraCameraListener
            public final void onStop(String reason, boolean z) {
                LiveCore liveCore;
                Intrinsics.checkNotNullParameter(reason, "reason");
                MainThreadPostUtils.LIZLLL((Runnable) this.LIZ.n.getValue());
                LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore = this.LIZ;
                liveCameraRenderWidgetForOldLivecore.l = false;
                ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener2 = liveCameraRenderWidgetForOldLivecore.g;
                if (iLiveCoreExtraCameraListener2 != null) {
                    iLiveCoreExtraCameraListener2.onLiveCoreSurfaceDestroy(reason, z);
                }
                LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore2 = this.LIZ;
                InterfaceC639450Ovs interfaceC639450Ovs = liveCameraRenderWidgetForOldLivecore2.f;
                if (interfaceC639450Ovs != null) {
                    liveCore = interfaceC639450Ovs.getLiveCore();
                } else {
                    liveCore = null;
                }
                liveCameraRenderWidgetForOldLivecore2.Jg(NewBroadcastMonitor.SERVICE.SERVICE_PREVIEW_SET_DISPLAY, "end", reason);
                if (liveCore != null) {
                    liveCore.setDisplay(null);
                }
            }
        });
        this.g = iLiveCoreExtraCameraListener;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void setCustomEffect(String str, String str2) {
        InterfaceC638400OuB interfaceC638400OuB = this.d;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.setCustomEffect(str, str2);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIIJ(String[] strArr, String[] strArr2) {
        InterfaceC638400OuB interfaceC638400OuB = this.d;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.LIZIZ(strArr, strArr2);
        }
        return -4;
    }

    public LiveCameraRenderWidgetForOldLivecore(int i, int i2) {
        this.a = i;
        this.b = i2;
        BroadcastService.Companion.getClass();
        C1455060nrJ c1455060nrJLIZIZ = ((C1454900nr3) BroadcastService.diComponent).LIZIZ();
        this.p = c1455060nrJLIZIZ.LIZ.LIZIZ.get();
        this.o = c1455060nrJLIZIZ.LIZ.LJIIJ.get();
    }

    public final void Jg(String str, String str2, String str3) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(str, null, null, null);
        c944660aa5LIZJ.LJIIIIZZ(str2, "type");
        c944660aa5LIZJ.LJIIIIZZ(str3, MiPushCommandMessage.KEY_REASON);
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
