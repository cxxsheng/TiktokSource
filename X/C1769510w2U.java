package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.avrecord.AVRecordGLSurfaceView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w2U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769510w2U {
    public final AVRecordGLSurfaceView LIZ;
    public CameraDevice LIZIZ;
    public CameraCaptureSession LIZJ;
    public final Context LIZLLL;
    public String LJ;
    public final Size LJFF;

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r13 = this;
            r0 = r13
            android.hardware.camera2.CameraCaptureSession r2 = r0.LIZJ
            r1 = 0
            if (r2 == 0) goto Lb
            r2.close()
            r0.LIZJ = r1
        Lb:
            android.hardware.camera2.CameraDevice r8 = r0.LIZIZ
            if (r8 == 0) goto L5a
            r4 = 100201(0x18769, float:1.40412E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r2 != 0) goto L6f
            r3 = 0
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r2 != 0) goto L6f
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()V"
            r11.<init>(r3, r2)
            r2 = -1641742362(0xffffffff9e24ffe6, float:-8.735006E-21)
            r11.setHashTokenValue(r2)
            r11.psm = r3
            r5 = 100201(0x18769, float:1.40412E-40)
            java.lang.String r6 = "android/hardware/camera2/CameraDevice"
            java.lang.String r7 = "close"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L5b
            r5 = 100201(0x18769, float:1.40412E-40)
            java.lang.String r6 = "android/hardware/camera2/CameraDevice"
            java.lang.String r7 = "close"
            java.lang.Object r10 = r3.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
        L58:
            r0.LIZIZ = r1
        L5a:
            return
        L5b:
            r8.close()
            r5 = 100201(0x18769, float:1.40412E-40)
            java.lang.String r6 = "android/hardware/camera2/CameraDevice"
            java.lang.String r7 = "close"
            r12 = 1
            r4 = r4
            r8 = r8
            r9 = r9
            r10 = r1
            r11 = r11
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L58
        L6f:
            r8.close()
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1769510w2U.LIZIZ():void");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0w2V] */
    public final void LIZJ(String cameraId) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Object systemService = this.LIZLLL.getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        try {
            this.LJ = cameraId;
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(cameraId);
            Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
            cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            LIZ(cameraManager, this.LJ, new CameraDevice.StateCallback() { // from class: X.0w2V
                public AsyncContext _async_context;

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public final void onError(CameraDevice cameraDevice, int i) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(cameraDevice);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public final void onOpened(CameraDevice cameraDevice) {
                    Object[] objArr = {cameraDevice};
                    if (!(HeliosOptimize.shouldSkip(100200, this, objArr) | HeliosOptimize.shouldSkip(100200, this))) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/camera2/CameraDevice;)V");
                        extraInfo.setHashTokenValue(-1119846500);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(100200, "com/ss/android/ugc/aweme/live/avrecord/CameraCapture$openCamera$1", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZIZ(cameraDevice);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.hardware.camera2.CameraDevice r12) {
                    /*
                        r11 = this;
                        java.lang.String r0 = "camera"
                        r6 = r12
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        r2 = 100201(0x18769, float:1.40412E-40)
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                        if (r0 != 0) goto L5f
                        r1 = 0
                        java.lang.Object[] r7 = new java.lang.Object[r1]
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                        if (r0 != 0) goto L5f
                        com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                        r2.<init>()
                        com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                        java.lang.String r0 = "()V"
                        r9.<init>(r1, r0)
                        r0 = 1161823983(0x454006ef, float:3072.4333)
                        r9.setHashTokenValue(r0)
                        r9.psm = r1
                        r3 = 100201(0x18769, float:1.40412E-40)
                        java.lang.String r4 = "android/hardware/camera2/CameraDevice"
                        java.lang.String r5 = "close"
                        java.lang.String r8 = "void"
                        com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                        boolean r0 = r1.isIntercept()
                        if (r0 == 0) goto L52
                        java.lang.String r4 = "android/hardware/camera2/CameraDevice"
                        java.lang.String r5 = "close"
                        java.lang.Object r8 = r1.getReturnValue()
                        r10 = 0
                        r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
                    L4c:
                        X.0w2U r1 = r11.LIZ
                        r0 = 0
                        r1.LIZIZ = r0
                        return
                    L52:
                        r6.close()
                        java.lang.String r4 = "android/hardware/camera2/CameraDevice"
                        java.lang.String r5 = "close"
                        r8 = 0
                        r10 = 1
                        r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
                        goto L4c
                    L5f:
                        r6.close()
                        goto L4c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1769520w2V.LIZ(android.hardware.camera2.CameraDevice):void");
                }

                public final void LIZIZ(CameraDevice camera) throws CameraAccessException {
                    Intrinsics.checkNotNullParameter(camera, "camera");
                    final C1769510w2U c1769510w2U = this.LIZ;
                    c1769510w2U.LIZIZ = camera;
                    c1769510w2U.getClass();
                    try {
                        SurfaceTexture surfaceTexture = c1769510w2U.LIZ.getSurfaceTexture();
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(c1769510w2U.LJFF.getWidth(), c1769510w2U.LJFF.getHeight());
                        }
                        Surface surface = new Surface(surfaceTexture);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(surface);
                        final CaptureRequest.Builder builderCreateCaptureRequest = camera.createCaptureRequest(1);
                        Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "createCaptureRequest(...)");
                        builderCreateCaptureRequest.addTarget(surface);
                        camera.createCaptureSession(arrayList, new CameraCaptureSession.StateCallback() { // from class: X.0w2W
                            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                            public final void onConfigureFailed(CameraCaptureSession session) {
                                Intrinsics.checkNotNullParameter(session, "session");
                                C1EWD.LIZJ(6, "CameraCapture", "Configure failed");
                            }

                            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                            public final void onConfigured(CameraCaptureSession session) throws CameraAccessException {
                                Intrinsics.checkNotNullParameter(session, "session");
                                c1769510w2U.LIZJ = session;
                                try {
                                    session.setRepeatingRequest(builderCreateCaptureRequest.build(), null, null);
                                } catch (CameraAccessException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.avrecord.CameraCapture$createCameraPreviewSession$1", "ocon72", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }, null);
                    } catch (CameraAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.avrecord.CameraCapture", "createCameraPreviewSession", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
                @Override // android.hardware.camera2.CameraDevice.StateCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onDisconnected(android.hardware.camera2.CameraDevice r12) {
                    /*
                        r11 = this;
                        java.lang.String r0 = "camera"
                        r6 = r12
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        r2 = 100201(0x18769, float:1.40412E-40)
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                        if (r0 != 0) goto L5f
                        r1 = 0
                        java.lang.Object[] r7 = new java.lang.Object[r1]
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                        if (r0 != 0) goto L5f
                        com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                        r2.<init>()
                        com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                        java.lang.String r0 = "()V"
                        r9.<init>(r1, r0)
                        r0 = -1921770962(0xffffffff8d741a2e, float:-7.521982E-31)
                        r9.setHashTokenValue(r0)
                        r9.psm = r1
                        r3 = 100201(0x18769, float:1.40412E-40)
                        java.lang.String r4 = "android/hardware/camera2/CameraDevice"
                        java.lang.String r5 = "close"
                        java.lang.String r8 = "void"
                        com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                        boolean r0 = r1.isIntercept()
                        if (r0 == 0) goto L52
                        java.lang.String r4 = "android/hardware/camera2/CameraDevice"
                        java.lang.String r5 = "close"
                        java.lang.Object r8 = r1.getReturnValue()
                        r10 = 0
                        r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
                    L4c:
                        X.0w2U r1 = r11.LIZ
                        r0 = 0
                        r1.LIZIZ = r0
                        return
                    L52:
                        r6.close()
                        java.lang.String r4 = "android/hardware/camera2/CameraDevice"
                        java.lang.String r5 = "close"
                        r8 = 0
                        r10 = 1
                        r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
                        goto L4c
                    L5f:
                        r6.close()
                        goto L4c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1769520w2V.onDisconnected(android.hardware.camera2.CameraDevice):void");
                }
            });
        } catch (CameraAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.avrecord.CameraCapture", "opcam", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C1769510w2U(Context context, AVRecordGLSurfaceView mirrorView, Size previewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mirrorView, "mirrorView");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        this.LIZ = mirrorView;
        this.LJ = "";
        this.LIZLLL = context;
        this.LJFF = previewSize;
    }

    public static void LIZ(CameraManager cameraManager, String str, C1769520w2V c1769520w2V) throws CameraAccessException {
        CallbackContextCarrier.captureAndSet(c1769520w2V);
        if (!HeliosOptimize.shouldSkip(100206, cameraManager)) {
            Object[] objArr = {str, c1769520w2V, null};
            if (!HeliosOptimize.shouldSkip(100206, cameraManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
                extraInfo.setHashTokenValue(-1168103869);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, "void", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return;
                } else {
                    cameraManager.openCamera(str, c1769520w2V, (Handler) null);
                    heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, null, extraInfo, true);
                    return;
                }
            }
        }
        cameraManager.openCamera(str, c1769520w2V, (Handler) null);
    }
}
