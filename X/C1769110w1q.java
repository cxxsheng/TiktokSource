package X;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.framework.TECameraModeBase;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0w1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769110w1q extends AbstractC1769010w1g {
    public AtomicBoolean LJFF;
    public final InterfaceC1769370w2G LJI;
    public CameraCaptureSession.CaptureCallback LJII;

    @Override // X.InterfaceC1769210w20
    public final int LJIIIIZZ() {
        return ((TECameraModeBase) this.LJI).LJJIJLIJ();
    }

    public C1769110w1q(InterfaceC1769370w2G interfaceC1769370w2G) {
        this.LJI = interfaceC1769370w2G;
    }

    @Override // X.InterfaceC1769210w20
    public final CameraCaptureSession.CaptureCallback LIZIZ(final boolean z) {
        return new CameraCaptureSession.CaptureCallback() { // from class: X.0w1o
            public boolean LIZ;

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                C1769110w1q c1769110w1q;
                TEFocusSettings tEFocusSettings;
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                if (!z && (tEFocusSettings = (c1769110w1q = this.LIZJ).LIZIZ) != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, c1769110w1q.LIZJ.d, captureFailure.toString());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Manual Metering Failed: ");
                sb.append(captureFailure);
                C1766350vxO.LIZIZ("TEImageFocus", StringBuilderCache.release(sb));
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                TEFocusSettings tEFocusSettings;
                CameraCaptureSession.CaptureCallback captureCallback;
                Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num == null) {
                    C1766350vxO.LJ("TEImageFocus", "metering failed.");
                    return;
                }
                if (num.intValue() == 3 || num.intValue() == 2) {
                    if (!z && (tEFocusSettings = this.LIZJ.LIZIZ) != null && !this.LIZ) {
                        tEFocusSettings.LJIIJJI.LIZ(tEFocusSettings.LIZ(), this.LIZJ.LIZJ.d, "Done");
                        this.LIZ = true;
                    }
                    C1769110w1q c1769110w1q = this.LIZJ;
                    if (!c1769110w1q.LIZJ.q || !c1769110w1q.LJ) {
                        c1769110w1q.LJI.LIZ();
                    }
                    C1766350vxO.LIZ("TEImageFocus", "Manual Metering success");
                }
                C1769110w1q c1769110w1q2 = this.LIZJ;
                if (c1769110w1q2.LIZLLL) {
                    c1769110w1q2.LIZLLL = C1766340vxN.LJII(totalCaptureResult);
                }
                synchronized (this.LIZJ) {
                    captureCallback = this.LIZJ.LJII;
                }
                if (captureCallback != null) {
                    captureCallback.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
            }
        };
    }

    @Override // X.AbstractC1769010w1g
    public final synchronized void LJFF(CameraCaptureSession.CaptureCallback captureCallback) {
        this.LJII = captureCallback;
    }

    @Override // X.InterfaceC1769210w20
    public final void LIZ(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
    }

    @Override // X.AbstractC1769010w1g
    public final void LJ(CaptureRequest.Builder builder, Rect rect) {
        builder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
        super.LJ(builder, rect);
    }

    @Override // X.InterfaceC1769210w20
    public final CameraCaptureSession.CaptureCallback LIZJ(final CaptureRequest.Builder builder, AtomicBoolean atomicBoolean, final boolean z) {
        this.LJFF = atomicBoolean;
        return new CameraCaptureSession.CaptureCallback() { // from class: X.0w1n
            public int LIZ = -1;
            public boolean LIZIZ;

            public final void LIZ(CameraCaptureSession cameraCaptureSession) {
                if (z) {
                    builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    ((TECameraModeBase) this.LJ.LJI).LJJLI(cameraCaptureSession, builder);
                }
                AtomicBoolean atomicBoolean2 = this.LJ.LJFF;
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(false);
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
                super.onCaptureSequenceAborted(cameraCaptureSession, i);
                C1766350vxO.LIZIZ("TEImageFocus", "Manual Focus capture abort ");
                C1769110w1q c1769110w1q = this.LJ;
                TEFocusSettings tEFocusSettings = c1769110w1q.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-438, c1769110w1q.LIZJ.d, "Manual Focus capture abort ");
                }
                LIZ(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Manual Focus Failed: ");
                sb.append(captureFailure);
                C1766350vxO.LIZIZ("TEImageFocus", StringBuilderCache.release(sb));
                C1769110w1q c1769110w1q = this.LJ;
                TEFocusSettings tEFocusSettings = c1769110w1q.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, c1769110w1q.LIZJ.d, captureFailure.toString());
                }
                LIZ(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                CameraCaptureSession.CaptureCallback captureCallback;
                if (captureRequest != null && "FOCUS_TAG".equals(captureRequest.getTag())) {
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                    if (num == null) {
                        C1766350vxO.LJ("TEImageFocus", "Focus failed.");
                        AtomicBoolean atomicBoolean2 = this.LJ.LJFF;
                        if (atomicBoolean2 != null) {
                            atomicBoolean2.set(false);
                            return;
                        }
                        return;
                    }
                    if (this.LIZ != num.intValue() && (num.intValue() == 4 || num.intValue() == 5)) {
                        if (z) {
                            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                            ((TECameraModeBase) this.LJ.LJI).LJJLI(cameraCaptureSession, builder);
                        } else {
                            C1769110w1q c1769110w1q = this.LJ;
                            if (!c1769110w1q.LIZJ.q || !c1769110w1q.LJ) {
                                ((TECameraModeBase) c1769110w1q.LJI).LJJIJLIJ();
                            }
                        }
                        if (!this.LIZIZ) {
                            this.LIZIZ = true;
                            TEFocusSettings tEFocusSettings = this.LJ.LIZIZ;
                            if (tEFocusSettings != null) {
                                tEFocusSettings.LJIIJJI.LIZ(tEFocusSettings.LIZ(), this.LJ.LIZJ.d, "Done");
                            }
                        }
                        AtomicBoolean atomicBoolean3 = this.LJ.LJFF;
                        if (atomicBoolean3 != null) {
                            atomicBoolean3.set(false);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Focus done, isLock = ");
                        sb.append(z);
                        sb.append(", afState = ");
                        sb.append(num);
                        C1766350vxO.LIZLLL("TEImageFocus", StringBuilderCache.release(sb));
                    }
                    if (this.LIZIZ && num.intValue() != 4 && num.intValue() != 5) {
                        C1766350vxO.LIZIZ("TEImageFocus", "afState error!!!, may be re-auto-focus in some device, switch to caf");
                        C1769110w1q c1769110w1q2 = this.LJ;
                        if (!c1769110w1q2.LIZJ.q || !c1769110w1q2.LJ) {
                            ((TECameraModeBase) c1769110w1q2.LJI).LJJIJLIJ();
                        }
                    }
                    this.LIZ = num.intValue();
                    C1769110w1q c1769110w1q3 = this.LJ;
                    if (c1769110w1q3.LIZLLL) {
                        c1769110w1q3.LIZLLL = C1766340vxN.LJII(totalCaptureResult);
                    }
                    synchronized (this.LJ) {
                        captureCallback = this.LJ.LJII;
                    }
                    if (captureCallback != null) {
                        captureCallback.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                        return;
                    }
                    return;
                }
                C1766350vxO.LJ("TEImageFocus", "Not focus request!");
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
                super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                C1766350vxO.LIZIZ("TEImageFocus", "Manual Focus capture buffer lost ");
                C1769110w1q c1769110w1q = this.LJ;
                TEFocusSettings tEFocusSettings = c1769110w1q.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, c1769110w1q.LIZJ.d, "Manual Focus capture buffer lost ");
                }
                LIZ(cameraCaptureSession);
            }
        };
    }
}
