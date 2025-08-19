package X;

import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.aweme.port.in.live.ILivePreviewFrameController;
import com.ss.android.ugc.aweme.port.in.live.SurfaceInfo;
import com.ss.android.vesdk.frame.TETextureCapturePipeline;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0wDI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1776210wDI implements InterfaceC1776170wDE {
    public final AtomicBoolean LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final ILivePreviewFrameController LIZJ;
    public SurfaceInfo LIZLLL;

    @Override // X.InterfaceC1776170wDE
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public final int LIZLLL() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public final void LJFF(C2352351Gvu callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public final void LJIIIIZZ() {
    }

    public abstract void LJIIJ(SurfaceInfo surfaceInfo, String str);

    public abstract void LJIIJJI(String str, boolean z);

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public final int getFrameRotation() {
        return LJIIIZ();
    }

    @Override // X.InterfaceC1776170wDE
    public final void onDestroy() {
        LJIIJJI("onDestroy", true);
    }

    @Override // X.InterfaceC1776170wDE
    public final void LIZJ() {
        SurfaceInfo liveCoreInputSurface;
        ILivePreviewFrameController iLivePreviewFrameController = this.LIZJ;
        if (iLivePreviewFrameController != null) {
            liveCoreInputSurface = iLivePreviewFrameController.getLiveCoreInputSurface(LJIIIZ());
        } else {
            liveCoreInputSurface = null;
        }
        this.LIZLLL = liveCoreInputSurface;
        ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
        if (iLivePreviewFrameController2 != null) {
            iLivePreviewFrameController2.LIZ(this);
        }
    }

    public final int LJIIIZ() {
        this.LIZIZ.l0().getCameraController().LLJJI().k.getClass();
        return RangesKt___RangesKt.coerceAtLeast(TECameraServer.INSTANCE.getFrameInfo(), 0);
    }

    @Override // X.InterfaceC1776170wDE
    public final void onResume() {
        SurfaceInfo surfaceInfo;
        if (this.LIZ.get() && (surfaceInfo = this.LIZLLL) != null) {
            LJIIJ(surfaceInfo, "onResume");
        }
    }

    @Override // X.InterfaceC1776170wDE
    public final void LIZ() {
        SurfaceInfo liveCoreInputSurface;
        ILivePreviewFrameController iLivePreviewFrameController = this.LIZJ;
        if (iLivePreviewFrameController != null) {
            liveCoreInputSurface = iLivePreviewFrameController.getLiveCoreInputSurface(LJIIIZ());
        } else {
            liveCoreInputSurface = null;
        }
        this.LIZLLL = liveCoreInputSurface;
        ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
        if (iLivePreviewFrameController2 != null) {
            iLivePreviewFrameController2.LIZ(this);
        }
        SurfaceInfo surfaceInfo = this.LIZLLL;
        if (surfaceInfo != null) {
            LJIIJ(surfaceInfo, "onLivePreviewStart");
        }
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public void LJII() {
        SurfaceInfo surfaceInfo = this.LIZLLL;
        if (surfaceInfo != null) {
            ILivePreviewFrameController iLivePreviewFrameController = this.LIZJ;
            if (iLivePreviewFrameController != null) {
                iLivePreviewFrameController.sendCameraPipelineLog("ADD_SURFACE", "switchCamera");
            }
            this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE));
        }
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public void LJIIL() {
        SurfaceInfo surfaceInfo;
        if (this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ() != 3 && (surfaceInfo = this.LIZLLL) != null) {
            ILivePreviewFrameController iLivePreviewFrameController = this.LIZJ;
            if (iLivePreviewFrameController != null) {
                iLivePreviewFrameController.sendCameraPipelineLog("ADD_SURFACE", "openCamera");
            }
            this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE));
        }
    }

    @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
    public final void onFinishReleaseLiveCore(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJIIJJI(reason, z);
    }

    public AbstractC1776210wDI(AtomicBoolean isAtLiveTab, InterfaceC687550QrG cameraApiComponent, ILivePreviewFrameController iLivePreviewFrameController) {
        Intrinsics.checkNotNullParameter(isAtLiveTab, "isAtLiveTab");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.LIZ = isAtLiveTab;
        this.LIZIZ = cameraApiComponent;
        this.LIZJ = iLivePreviewFrameController;
    }
}
