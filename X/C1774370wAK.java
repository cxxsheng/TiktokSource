package X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0wAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1774370wAK extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ C1774350wAI LIZ;

    public C1774370wAK(C1774350wAI c1774350wAI) {
        this.LIZ = c1774350wAI;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        C0WMG c0wmgLIZIZ = C0WMG.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCaptureSession:");
        sb.append(cameraCaptureSession);
        c0wmgLIZIZ.LIZJ("onConfigureFailed", StringBuilderCache.release(sb));
        this.LIZ.LIZLLL(40002, new IllegalStateException("camera configureFailed:"));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
        C1774350wAI c1774350wAI = this.LIZ;
        if (c1774350wAI.LJIILIIL == null) {
            return;
        }
        c1774350wAI.LJIILL = cameraCaptureSession;
        try {
            c1774350wAI.LJIIL.set(CaptureRequest.CONTROL_AF_MODE, 4);
            this.LIZ.LJIIL.set(CaptureRequest.CONTROL_AE_MODE, 2);
            C1774350wAI c1774350wAI2 = this.LIZ;
            c1774350wAI2.LJIILL.setRepeatingRequest(c1774350wAI2.LJIIL.build(), new CameraCaptureSession.CaptureCallback() { // from class: X.0wAL
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession2, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                    C0WMG c0wmgLIZIZ = C0WMG.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("captureFailed: reason=");
                    sb.append(captureFailure.getReason());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(captureFailure);
                    c0wmgLIZIZ.LIZJ("onCaptureFailed", StringBuilderCache.release(sb));
                    C1774350wAI c1774350wAI3 = this.LIZ.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("captureFailed: reason=");
                    sb2.append(captureFailure.getReason());
                    sb2.append(Constants.COLON_SEPARATOR);
                    sb2.append(captureFailure.toString());
                    c1774350wAI3.LIZLLL(40002, new IllegalStateException(StringBuilderCache.release(sb2)));
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x002b A[Catch: all -> 0x0041, TRY_ENTER, TryCatch #0 {, blocks: (B:5:0x0009, B:7:0x000d, B:8:0x0019, B:19:0x0035, B:18:0x002b), top: B:23:0x0009 }] */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0035 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0009, B:7:0x000d, B:8:0x0019, B:19:0x0035, B:18:0x002b), top: B:23:0x0009 }] */
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCaptureStarted(android.hardware.camera2.CameraCaptureSession r4, android.hardware.camera2.CaptureRequest r5, long r6, long r8) {
                    /*
                        r3 = this;
                        X.0wAK r0 = r3.LIZ
                        X.0wAI r0 = r0.LIZ
                        X.0wAO r2 = r0.LIZIZ
                        if (r2 == 0) goto L2a
                        monitor-enter(r2)
                        int r0 = r2.LIZJ     // Catch: java.lang.Throwable -> L41
                        if (r0 != 0) goto L19
                        int r1 = r2.LIZIZ     // Catch: java.lang.Throwable -> L41
                        int r0 = r2.LIZ     // Catch: java.lang.Throwable -> L41
                        int r1 = r1 - r0
                        int r0 = r1 + 360
                        int r0 = r0 % 360
                        r2.LIZLLL = r0     // Catch: java.lang.Throwable -> L41
                        goto L29
                    L19:
                        int r1 = r2.LIZ     // Catch: java.lang.Throwable -> L41
                        if (r1 == 0) goto L2b
                        r0 = 90
                        if (r1 == r0) goto L35
                        r0 = 180(0xb4, float:2.52E-43)
                        if (r1 == r0) goto L2b
                        r0 = 270(0x10e, float:3.78E-43)
                        if (r1 == r0) goto L35
                    L29:
                        monitor-exit(r2)
                    L2a:
                        return
                    L2b:
                        int r0 = r2.LIZIZ     // Catch: java.lang.Throwable -> L41
                        int r0 = r0 - r1
                        int r0 = r0 + 360
                        int r0 = r0 % 360
                        r2.LIZLLL = r0     // Catch: java.lang.Throwable -> L41
                        goto L29
                    L35:
                        int r0 = r2.LIZIZ     // Catch: java.lang.Throwable -> L41
                        int r0 = r0 + r1
                        int r0 = r0 % 360
                        int r0 = 360 - r0
                        int r0 = r0 % 360
                        r2.LIZLLL = r0     // Catch: java.lang.Throwable -> L41
                        goto L29
                    L41:
                        r0 = move-exception
                        monitor-exit(r2)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1774380wAL.onCaptureStarted(android.hardware.camera2.CameraCaptureSession, android.hardware.camera2.CaptureRequest, long, long):void");
                }
            }, this.LIZ.LJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.TuringCamera2Helper$3", "ocon72", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.LIZ.LIZLLL(40002, e);
        }
    }
}
