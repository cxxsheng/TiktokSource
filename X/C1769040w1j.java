package X;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.framework.TECameraModeBase;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0w1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1769040w1j extends AbstractC1769010w1g {
    public final InterfaceC1769370w2G LJFF;
    public AtomicBoolean LJI;

    @Override // X.AbstractC1769010w1g
    public final void LJFF(CameraCaptureSession.CaptureCallback captureCallback) {
    }

    @Override // X.InterfaceC1769210w20
    public final int LJIIIIZZ() {
        return ((TECameraModeBase) this.LJFF).LJJIJLIJ();
    }

    public C1769040w1j(InterfaceC1769370w2G interfaceC1769370w2G) {
        this.LJFF = interfaceC1769370w2G;
    }

    @Override // X.InterfaceC1769210w20
    public final CameraCaptureSession.CaptureCallback LIZIZ(final boolean z) {
        return new CameraCaptureSession.CaptureCallback() { // from class: X.0w1k
            public boolean LIZ;

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                C1769040w1j c1769040w1j;
                TEFocusSettings tEFocusSettings;
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                if (!z && (tEFocusSettings = (c1769040w1j = this.LIZJ).LIZIZ) != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, c1769040w1j.LIZJ.d, captureFailure.toString());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Manual Metering Failed: ");
                sb.append(captureFailure);
                C1766350vxO.LIZIZ("TEFocusAndMeterStrategy", StringBuilderCache.release(sb));
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                TEFocusSettings tEFocusSettings;
                Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num == null) {
                    C1766350vxO.LJ("TEFocusAndMeterStrategy", "metering failed.");
                    return;
                }
                if (num.intValue() == 3 || num.intValue() == 2) {
                    if (!z && (tEFocusSettings = this.LIZJ.LIZIZ) != null && !this.LIZ) {
                        tEFocusSettings.LJIIJJI.LIZ(tEFocusSettings.LIZ(), this.LIZJ.LIZJ.d, "Done");
                        this.LIZ = true;
                    }
                    this.LIZJ.LJFF.LIZ();
                }
                C1769040w1j c1769040w1j = this.LIZJ;
                if (c1769040w1j.LIZLLL) {
                    c1769040w1j.LIZLLL = C1766340vxN.LJII(totalCaptureResult);
                }
            }
        };
    }

    @Override // X.AbstractC1769010w1g
    public final void LJ(CaptureRequest.Builder builder, Rect rect) {
        builder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect, 999)});
    }

    @Override // X.AbstractC1769010w1g
    public final void LIZLLL(CaptureRequest.Builder builder, Rect rect) {
        builder.set(CaptureRequest.CONTROL_MODE, 1);
        builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        builder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect, 999)});
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
    }

    @Override // X.InterfaceC1769210w20
    public final CameraCaptureSession.CaptureCallback LIZJ(final CaptureRequest.Builder builder, AtomicBoolean atomicBoolean, final boolean z) {
        this.LJI = atomicBoolean;
        return new CameraCaptureSession.CaptureCallback() { // from class: X.0w1l
            public int LIZ = -1;
            public boolean LIZIZ;

            public final void LIZ(CameraCaptureSession cameraCaptureSession) {
                if (z) {
                    builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    ((TECameraModeBase) this.LJ.LJFF).LJJLI(cameraCaptureSession, builder);
                }
                AtomicBoolean atomicBoolean2 = this.LJ.LJI;
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(false);
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
                super.onCaptureSequenceAborted(cameraCaptureSession, i);
                C1766350vxO.LIZIZ("TEFocusAndMeterStrategy", "Manual Focus capture abort ");
                C1769040w1j c1769040w1j = this.LJ;
                TEFocusSettings tEFocusSettings = c1769040w1j.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-438, c1769040w1j.LIZJ.d, "Manual Focus capture abort ");
                }
                LIZ(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
                super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                C1766350vxO.LIZ("TEFocusAndMeterStrategy", "Focus onCaptureProgressed!");
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
                super.onCaptureSequenceCompleted(cameraCaptureSession, i, j);
                C1766350vxO.LIZ("TEFocusAndMeterStrategy", "Focus onCaptureSequenceCompleted!");
                AtomicBoolean atomicBoolean2 = this.LJ.LJI;
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(false);
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Manual Focus Failed: ");
                sb.append(captureFailure);
                sb.append(", session: ");
                sb.append(cameraCaptureSession);
                C1766350vxO.LIZIZ("TEFocusAndMeterStrategy", StringBuilderCache.release(sb));
                C1769040w1j c1769040w1j = this.LJ;
                TEFocusSettings tEFocusSettings = c1769040w1j.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, c1769040w1j.LIZJ.d, captureFailure.toString());
                }
                LIZ(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                boolean z2;
                Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num == null) {
                    C1766350vxO.LJ("TEFocusAndMeterStrategy", "Focus failed.");
                    AtomicBoolean atomicBoolean2 = this.LJ.LJI;
                    if (atomicBoolean2 != null) {
                        atomicBoolean2.set(false);
                        return;
                    }
                    return;
                }
                if (this.LIZ != num.intValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Focus onCaptureCompleted! afState = ");
                    sb.append(num);
                    C1766350vxO.LIZLLL("TEFocusAndMeterStrategy", StringBuilderCache.release(sb));
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.LIZ = num.intValue();
                if (z2 && (num.intValue() == 4 || num.intValue() == 5)) {
                    if (z) {
                        ((TECameraModeBase) this.LJ.LJFF).LJJLI(cameraCaptureSession, builder);
                    } else {
                        ((TECameraModeBase) this.LJ.LJFF).LJJIJLIJ();
                    }
                    if (!this.LIZIZ) {
                        this.LIZIZ = true;
                        TEFocusSettings tEFocusSettings = this.LJ.LIZIZ;
                        if (tEFocusSettings != null) {
                            tEFocusSettings.LJIIJJI.LIZ(tEFocusSettings.LIZ(), this.LJ.LIZJ.d, "Done");
                        }
                    }
                    AtomicBoolean atomicBoolean3 = this.LJ.LJI;
                    if (atomicBoolean3 != null) {
                        atomicBoolean3.set(false);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Focus done, isLock = ");
                    sb2.append(z);
                    sb2.append(", afState = ");
                    sb2.append(num);
                    C1766350vxO.LIZLLL("TEFocusAndMeterStrategy", StringBuilderCache.release(sb2));
                }
                if (this.LIZIZ && num.intValue() != 4 && num.intValue() != 5) {
                    C1766350vxO.LIZIZ("TEFocusAndMeterStrategy", "afState error!!!, may be re-auto-focus in some device, switch to caf");
                    ((TECameraModeBase) this.LJ.LJFF).LJJIJLIJ();
                }
                C1769040w1j c1769040w1j = this.LJ;
                if (c1769040w1j.LIZLLL) {
                    c1769040w1j.LIZLLL = C1766340vxN.LJII(totalCaptureResult);
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
                C1766350vxO.LIZ("TEFocusAndMeterStrategy", "Focus onCaptureStarted!");
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
                super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Manual Focus capture buffer lost , session: ");
                sb.append(cameraCaptureSession);
                C1766350vxO.LIZIZ("TEFocusAndMeterStrategy", StringBuilderCache.release(sb));
                TEFocusSettings tEFocusSettings = this.LJ.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, tEFocusSettings.LIZ(), "Manual Focus capture buffer lost ");
                }
                LIZ(cameraCaptureSession);
            }
        };
    }
}
