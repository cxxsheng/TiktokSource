package com.bytedance.android.live.broadcast.widget;

import X.C04C2;
import X.C0WAJ;
import X.C1441520nVT;
import X.C1566205xx;
import X.C637650Osy;
import X.C638160Otn;
import X.C639440Ovr;
import X.C639460Ovt;
import X.C639520Ovz;
import X.InterfaceC1162704Zy;
import X.InterfaceC1445080nbD;
import X.InterfaceC312150C5i;
import X.InterfaceC639430Ovq;
import X.InterfaceC639510Ovy;
import X.InterfaceC639530Ow0;
import X.InterfaceC639670OwE;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.ICameraInfoService;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.widget.util.CameraInfoImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.focus.FocusAndExposureManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PreviewFocusWidget extends AbsPreviewWidget implements InterfaceC639430Ovq {
    public static final int v = UtilityKotlinExtentionsKt.LJIIJ(220) + UtilityKotlinExtentionsKt.LJIIJ(8);
    public static final int w;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 50));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 49));
    public FocusAndExposureManager r;
    public InterfaceC639670OwE s;

    /* renamed from: t, reason: collision with root package name */
    public C639460Ovt f5682t;
    public Disposable u;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewFocusWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC639430Ovq
    public final boolean n1() {
        FocusAndExposureManager focusAndExposureManager = this.r;
        if (focusAndExposureManager == null || !focusAndExposureManager.LJIIIZ) {
            return false;
        }
        return true;
    }

    static {
        UtilityKotlinExtentionsKt.LJIIJ(270);
        w = UtilityKotlinExtentionsKt.LJIIJ(12);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC639530Ow0 interfaceC639530Ow0StartLiveManager = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).startLiveManager();
        ((C639520Ovz) interfaceC639530Ow0StartLiveManager).LIZIZ.remove(this.f5682t);
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final InterfaceC639670OwE zh() {
        StartLiveScene startLiveScene;
        VideoAudioEffectCoreManager videoAudioEffectCoreManager;
        if (this.s == null) {
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            InterfaceC639670OwE interfaceC639670OwE = null;
            if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (videoAudioEffectCoreManager = startLiveScene.g) != null) {
                interfaceC639670OwE = VideoAudioEffectCoreManager.LJIILL() ? videoAudioEffectCoreManager.n : videoAudioEffectCoreManager.g;
            }
            this.s = interfaceC639670OwE;
        }
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Ovt] */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        CameraInfoImpl cameraInfoImpl;
        super.onCreate();
        zh();
        C639440Ovr c639440Ovr = (C639440Ovr) IPreviewWidget.DefaultImpls.LIZIZ(this, C639440Ovr.class).getValue();
        c639440Ovr.getClass();
        c639440Ovr.e = this;
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(ICameraInfoService.class);
        if ((objLIZIZ instanceof CameraInfoImpl) && (cameraInfoImpl = (CameraInfoImpl) objLIZIZ) != null) {
            cameraInfoImpl.clear();
        }
        final C637650Osy c637650Osy = new C637650Osy(this);
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        this.r = new FocusAndExposureManager(containerView, (ImageView) this.p.getValue(), (C04C2) this.q.getValue(), c637650Osy);
        this.f5682t = new InterfaceC639510Ovy() { // from class: X.0Ovt
            @Override // X.InterfaceC639510Ovy
            public final void LIZLLL() {
                CameraInfoImpl cameraInfoImpl2;
                Object objLIZIZ2 = C1566205xx.LIZ.LIZIZ(ICameraInfoService.class);
                if ((objLIZIZ2 instanceof CameraInfoImpl) && (cameraInfoImpl2 = (CameraInfoImpl) objLIZIZ2) != null) {
                    cameraInfoImpl2.e = c637650Osy.getCameraECInfo();
                    cameraInfoImpl2.b = true;
                }
            }
        };
        ((C639520Ovz) ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).startLiveManager()).LIZJ(this.f5682t);
        FocusAndExposureManager focusAndExposureManager = this.r;
        if (focusAndExposureManager != null) {
            int i = w;
            focusAndExposureManager.LJI = i;
            focusAndExposureManager.LJ = v;
            focusAndExposureManager.LJII = i;
        }
        if (C1441520nVT.LJIIIZ(Jg().tl1().getValue().booleanValue(), Jg().sl1().getValue().booleanValue())) {
            PreviewWidgetContext previewWidgetContextJg = Jg();
            DataContextExtensionKt.LIZIZ((InterfaceC1162704Zy) previewWidgetContextJg.B.LIZ(previewWidgetContextJg, PreviewWidgetContext.I[25]), new ALambdaS899S0100000_15(this, 64));
        }
    }

    @Override // X.InterfaceC639430Ovq
    public final boolean G3(MotionEvent event) {
        Rect rectLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C638160Otn.LIZJ()) {
            if (this.r != null && (rectLIZ = C638160Otn.LIZ()) != null && event.getX() >= rectLIZ.left && event.getX() <= rectLIZ.right && event.getY() >= rectLIZ.top && event.getY() <= rectLIZ.bottom) {
                return true;
            }
            return false;
        }
        FocusAndExposureManager focusAndExposureManager = this.r;
        if (focusAndExposureManager != null && focusAndExposureManager.LIZIZ(event)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC639430Ovq
    public final void fe(MotionEvent event) {
        CameraInfoImpl cameraInfoImpl;
        float width;
        CameraInfoImpl cameraInfoImpl2;
        float width2;
        float height;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
            return;
        }
        FocusAndExposureManager focusAndExposureManager = this.r;
        if (focusAndExposureManager != null) {
            focusAndExposureManager.LJFF(event.getX(), event.getY());
            focusAndExposureManager.LJ(event.getX(), event.getY());
            FocusAndExposureManager.LIZJ(true);
        }
        InterfaceC639670OwE interfaceC639670OwE = this.s;
        float height2 = 0.0f;
        if (interfaceC639670OwE != null) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                width2 = viewGroup.getWidth();
            } else {
                width2 = 0.0f;
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                height = viewGroup2.getHeight();
            } else {
                height = 0.0f;
            }
            interfaceC639670OwE.nI(width2, height, event.getX(), event.getY());
        }
        C0WAJ c0waj = C1566205xx.LIZ;
        Object objLIZIZ = c0waj.LIZIZ(ICameraInfoService.class);
        if ((objLIZIZ instanceof CameraInfoImpl) && (cameraInfoImpl2 = (CameraInfoImpl) objLIZIZ) != null) {
            float x = event.getX();
            float y = event.getY();
            cameraInfoImpl2.c = x;
            cameraInfoImpl2.d = y;
            cameraInfoImpl2.a = true;
        }
        InterfaceC639670OwE interfaceC639670OwEZh = zh();
        if (interfaceC639670OwEZh != null) {
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                width = viewGroup3.getWidth();
            } else {
                width = 0.0f;
            }
            ViewGroup viewGroup4 = this.containerView;
            if (viewGroup4 != null) {
                height2 = viewGroup4.getHeight();
            }
            interfaceC639670OwEZh.nI(width, height2, event.getX(), event.getY());
        }
        Object objLIZIZ2 = c0waj.LIZIZ(ICameraInfoService.class);
        if ((objLIZIZ2 instanceof CameraInfoImpl) && (cameraInfoImpl = (CameraInfoImpl) objLIZIZ2) != null) {
            float x2 = event.getX();
            float y2 = event.getY();
            cameraInfoImpl.c = x2;
            cameraInfoImpl.d = y2;
            cameraInfoImpl.a = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("focus on ");
        sb.append(event.getX());
        sb.append(", ");
        sb.append(event.getY());
        ALogger.d("PreviewFocusWidget", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(event.getX());
        sb2.append('-');
        sb2.append(event.getY());
        linkedHashMap.put("point", StringBuilderCache.release(sb2));
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_CAMERA_CLICK_EXPOSURE, linkedHashMap);
    }

    @Override // X.InterfaceC639430Ovq
    public final void ta(MotionEvent e1, MotionEvent e2, float f) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        FocusAndExposureManager focusAndExposureManager = this.r;
        if (focusAndExposureManager != null) {
            focusAndExposureManager.LIZLLL(f);
        }
    }
}
