package X;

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

/* renamed from: X.0w1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769120w1r extends AbstractC1769010w1g {
    public final InterfaceC1769370w2G LJFF;
    public AtomicBoolean LJI;

    @Override // X.InterfaceC1769210w20
    public final int LJIIIIZZ() {
        return ((TECameraModeBase) this.LJFF).LJJIJLIJ();
    }

    public C1769120w1r(InterfaceC1769370w2G interfaceC1769370w2G) {
        this.LJFF = interfaceC1769370w2G;
    }

    @Override // X.InterfaceC1769210w20
    public final CameraCaptureSession.CaptureCallback LIZIZ(final boolean z) {
        return new CameraCaptureSession.CaptureCallback() { // from class: X.0w1p
            public boolean LIZ;

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                C1769120w1r c1769120w1r;
                TEFocusSettings tEFocusSettings;
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                if (!z && (tEFocusSettings = (c1769120w1r = this.LIZJ).LIZIZ) != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, c1769120w1r.LIZJ.d, captureFailure.toString());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Manual Metering Failed: ");
                sb.append(captureFailure);
                C1766350vxO.LIZIZ("TEVideoFocus", StringBuilderCache.release(sb));
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                TEFocusSettings tEFocusSettings;
                Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num == null) {
                    C1766350vxO.LJ("TEVideoFocus", "metering failed.");
                    return;
                }
                if (num.intValue() == 3 || num.intValue() == 2) {
                    if (!z && (tEFocusSettings = this.LIZJ.LIZIZ) != null && !this.LIZ) {
                        tEFocusSettings.LJIIJJI.LIZ(tEFocusSettings.LIZ(), this.LIZJ.LIZJ.d, "Done");
                        this.LIZ = true;
                    }
                    C1769120w1r c1769120w1r = this.LIZJ;
                    if (!c1769120w1r.LIZJ.q || !c1769120w1r.LJ) {
                        c1769120w1r.LJFF.LIZ();
                    }
                    C1766350vxO.LIZ("TEVideoFocus", "Manual Metering success");
                }
                C1769120w1r c1769120w1r2 = this.LIZJ;
                if (c1769120w1r2.LIZLLL) {
                    c1769120w1r2.LIZLLL = C1766340vxN.LJII(totalCaptureResult);
                }
            }
        };
    }

    @Override // X.InterfaceC1769210w20
    public final void LIZ(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
    }

    @Override // X.InterfaceC1769210w20
    public final CameraCaptureSession.CaptureCallback LIZJ(final CaptureRequest.Builder builder, AtomicBoolean atomicBoolean, final boolean z) {
        this.LJI = atomicBoolean;
        return new CameraCaptureSession.CaptureCallback() { // from class: X.0w1m
            public int LIZ = -1;
            public boolean LIZIZ;

            public final void LIZ() {
                AtomicBoolean atomicBoolean2 = this.LJ.LJI;
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(false);
                }
            }

            public final void LIZIZ(CameraCaptureSession cameraCaptureSession) {
                if (z) {
                    builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    ((TECameraModeBase) this.LJ.LJFF).LJJLI(cameraCaptureSession, builder);
                }
                LIZ();
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
                super.onCaptureSequenceAborted(cameraCaptureSession, i);
                C1766350vxO.LIZIZ("TEVideoFocus", "Manual Focus capture abort ");
                C1769120w1r c1769120w1r = this.LJ;
                TEFocusSettings tEFocusSettings = c1769120w1r.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-438, c1769120w1r.LIZJ.d, "Manual Focus capture abort ");
                }
                LIZIZ(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
                super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                C1766350vxO.LIZ("TEVideoFocus", "Focus onCaptureProgressed!");
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
                super.onCaptureSequenceCompleted(cameraCaptureSession, i, j);
                C1766350vxO.LIZ("TEVideoFocus", "Focus onCaptureSequenceCompleted!");
                LIZ();
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Manual Focus Failed: ");
                sb.append(captureFailure);
                C1766350vxO.LIZIZ("TEVideoFocus", StringBuilderCache.release(sb));
                C1769120w1r c1769120w1r = this.LJ;
                TEFocusSettings tEFocusSettings = c1769120w1r.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, c1769120w1r.LIZJ.d, captureFailure.toString());
                }
                LIZIZ(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                if (captureRequest != null && "FOCUS_TAG".equals(captureRequest.getTag())) {
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                    Object obj = captureRequest.get(CaptureRequest.CONTROL_AF_TRIGGER);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Manual Focus onCaptureCompleted: afState = ");
                    sb.append(num);
                    sb.append(", triggerState = ");
                    sb.append(obj);
                    C1766350vxO.LIZ("TEVideoFocus", StringBuilderCache.release(sb));
                    if (num == null) {
                        C1766350vxO.LJ("TEVideoFocus", "Focus failed.");
                        LIZ();
                        return;
                    }
                    if (this.LIZ != num.intValue() && (num.intValue() == 4 || num.intValue() == 5)) {
                        if (z) {
                            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                            ((TECameraModeBase) this.LJ.LJFF).LJJLI(cameraCaptureSession, builder);
                        } else {
                            C1769120w1r c1769120w1r = this.LJ;
                            if (!c1769120w1r.LIZJ.q || !c1769120w1r.LJ) {
                                ((TECameraModeBase) c1769120w1r.LJFF).LJJIJLIJ();
                            }
                        }
                        if (!this.LIZIZ) {
                            this.LIZIZ = true;
                            TEFocusSettings tEFocusSettings = this.LJ.LIZIZ;
                            if (tEFocusSettings != null) {
                                tEFocusSettings.LJIIJJI.LIZ(tEFocusSettings.LIZ(), this.LJ.LIZJ.d, "Done");
                            }
                        }
                        LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Focus done, isLock = ");
                        sb2.append(z);
                        sb2.append(", afState = ");
                        sb2.append(num);
                        C1766350vxO.LIZLLL("TEVideoFocus", StringBuilderCache.release(sb2));
                    }
                    if (this.LIZIZ && num.intValue() != 4 && num.intValue() != 5) {
                        C1766350vxO.LIZIZ("TEVideoFocus", "afState error!!!, may be re-auto-focus in some device, switch to caf");
                        C1769120w1r c1769120w1r2 = this.LJ;
                        if (!c1769120w1r2.LIZJ.q || !c1769120w1r2.LJ) {
                            ((TECameraModeBase) c1769120w1r2.LJFF).LJJIJLIJ();
                        }
                    }
                    this.LIZ = num.intValue();
                    C1769120w1r c1769120w1r3 = this.LJ;
                    if (c1769120w1r3.LIZLLL) {
                        c1769120w1r3.LIZLLL = C1766340vxN.LJII(totalCaptureResult);
                        return;
                    }
                    return;
                }
                C1766350vxO.LJ("TEVideoFocus", "Not focus request!");
                LIZ();
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
                C1766350vxO.LIZ("TEVideoFocus", "Focus onCaptureStarted!");
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
                super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                C1766350vxO.LIZIZ("TEVideoFocus", "Manual Focus capture buffer lost ");
                TEFocusSettings tEFocusSettings = this.LJ.LIZIZ;
                if (tEFocusSettings != null) {
                    tEFocusSettings.LJIIJJI.LIZ(-411, tEFocusSettings.LIZ(), "Manual Focus capture buffer lost ");
                }
                LIZIZ(cameraCaptureSession);
            }
        };
    }
}
