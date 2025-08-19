package X;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.os.Handler;
import android.util.Range;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEXmV2Camera;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.xiaomi.camera.sdk.MiCamera;
import com.xiaomi.camera.sdk.bean.Mode;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.0w1T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768880w1T extends C1768810w1M {
    public final MiCamera LJLLLLLL;
    public int LJLZ;
    public boolean LJZ;

    @Override // X.C1768810w1M
    public final void LJJLJLI(CaptureResult captureResult) {
        if (Build.VERSION.SDK_INT >= 28) {
            boolean zIsHDRDetected = MiCamera.isHDRDetected(captureResult);
            this.LJZ = zIsHDRDetected;
            if (zIsHDRDetected) {
                C1766350vxO.LIZ("TEXmV2ImageMode", "mHdrDetected");
            }
        }
    }

    @Override // X.C1768810w1M
    public final void LJJLL(CaptureResult captureResult) {
        boolean zIsHDREffected = MiCamera.isHDREffected(captureResult);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hdrEffect = ");
        sb.append(zIsHDREffected);
        C1766350vxO.LIZLLL("TEXmV2ImageMode", StringBuilderCache.release(sb));
    }

    @Override // X.C1768810w1M
    public final void LJLIIL(CaptureRequest.Builder builder) {
        TECameraProviderManager tECameraProviderManager;
        Surface surfaceLIZJ;
        C1768800w1L c1768800w1L = this.LJI;
        if (c1768800w1L != null && (tECameraProviderManager = c1768800w1L.LJI) != null) {
            if (tECameraProviderManager.LIZLLL().LJIIL() == 32) {
                TECameraProviderManager tECameraProviderManager2 = this.LJI.LJI;
                int i = this.LJII.d;
                AbstractC1768330w0a abstractC1768330w0a = tECameraProviderManager2.LIZ;
                if (abstractC1768330w0a != null) {
                    surfaceLIZJ = abstractC1768330w0a.LIZLLL(i);
                } else {
                    surfaceLIZJ = null;
                }
            } else {
                surfaceLIZJ = this.LJI.LJI.LIZJ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stillCaptureRequestSetting surface = ");
            sb.append(surfaceLIZJ);
            sb.append(" facing = ");
            sb.append(this.LJII.d);
            C1766350vxO.LIZLLL("TEXmV2ImageMode", StringBuilderCache.release(sb));
            if (surfaceLIZJ != null) {
                builder.addTarget(surfaceLIZJ);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stillCaptureRequestSetting return, mCameraHolder = ");
        sb2.append(this.LJI);
        C1766350vxO.LJ("TEXmV2ImageMode", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final C1769190w1y LJJL(CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler) {
        this.LJLLLLLL.applyCommonParam(this.LIZJ);
        return super.LJJL(builder, captureCallback, handler);
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final C1769190w1y LJII(CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler) {
        TECameraSettings tECameraSettings;
        int i;
        this.LJLLLLLL.applyCommonParam(builder);
        TECameraSettings tECameraSettings2 = this.LJII;
        if (tECameraSettings2.u && this.LJLLLLLL.isAlgoSupported(this.LJLZ, tECameraSettings2.K, 1) && this.LJZ) {
            C1766350vxO.LIZLLL("TEXmV2ImageMode", "applyHDR");
            this.LJLLLLLL.applyHDR(builder, true);
        } else if (this.LJLLLLLL.isAlgoSupported(this.LJLZ, this.LJII.K, 32) && ((((i = (tECameraSettings = this.LJII).f8351t) == 1 || i == 3) && tECameraSettings.d == 1) || ((i == 2 || i == 3) && tECameraSettings.d == 0))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyMFNR facing = ");
            sb.append(this.LJII.d);
            C1766350vxO.LIZLLL("TEXmV2ImageMode", StringBuilderCache.release(sb));
            this.LJLLLLLL.applyMFNR(builder, true);
        }
        return LJIIIIZZ(builder, captureCallback, handler, false);
    }

    @Override // X.C1768810w1M, com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIILL(List list, C1768900w1V c1768900w1V, Handler handler) throws CameraAccessException {
        Range<Integer> rangeLJIILIIL = LJIILIIL(new Range<>(Integer.valueOf(this.LJJIII.a / this.LJII.c.c), Integer.valueOf(this.LJJIII.b / this.LJII.c.c)));
        if (this.LIZJ == null) {
            this.LIZJ = this.LJIIIZ.createCaptureRequest(1);
        }
        this.LIZJ.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeLJIILIIL);
        LJJJLZIJ(this.LJJJJL);
        this.LJLLLLLL.applyCommonParam(this.LIZJ);
        this.LJLZ = Mode.CAPTURE;
        this.LJLLLLLL.createCaptureSession(Mode.CAPTURE, this.LJIIIZ, 1, 0, list, new Executor() { // from class: X.0w2A
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.LJIIJJI.post(runnable);
            }
        }, this.LJJLI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPreview currentMode = ");
        sb.append(this.LJLZ);
        sb.append("，mCameraSettings.mEnableStabilization = ");
        sb.append(this.LJII.f8348X);
        C1766350vxO.LIZLLL("TEXmV2ImageMode", StringBuilderCache.release(sb));
    }

    public C1768880w1T(TEXmV2Camera tEXmV2Camera, Context context, CameraManager cameraManager, Handler handler) {
        super(tEXmV2Camera, context, cameraManager, handler);
        this.LJLZ = Mode.CAPTURE;
        this.LJLLLLLL = tEXmV2Camera.LJJJLL;
    }
}
