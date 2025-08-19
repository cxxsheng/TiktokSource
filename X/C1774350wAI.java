package X;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.text.TextUtils;
import android.util.Size;
import android.view.OrientationEventListener;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.livedetect.view.AutoFixTextureView;
import com.bytedance.bdturing.livedetect.view.LiveDetectView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: X.0wAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774350wAI {
    public Activity LIZ;
    public AutoFixTextureView LIZJ;
    public PthreadHandlerThreadV2 LIZLLL;
    public TransmitHandler LJ;
    public String LJFF;
    public int LJI;
    public Size LJII;
    public C1774400wAN LJIIIIZZ;
    public ImageReader LJIIIZ;
    public C1774340wAH LJIIJ;
    public C0WMF LJIIJJI;
    public CaptureRequest.Builder LJIIL;
    public CameraDevice LJIILIIL;
    public CameraCaptureSession LJIILL;
    public final C1774360wAJ LJIILJJIL = new CameraDevice.StateCallback() { // from class: X.0wAJ
        public AsyncContext _async_context;

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(CameraDevice cameraDevice) {
            Object[] objArr = {cameraDevice};
            if (!(HeliosOptimize.shouldSkip(100200, this, objArr) | HeliosOptimize.shouldSkip(100200, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/camera2/CameraDevice;)V");
                extraInfo.setHashTokenValue(497641588);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100200, "com/bytedance/bdturing/livedetect/camera/TuringCamera2Helper$2", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(cameraDevice);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onClosed(CameraDevice cameraDevice) {
            super.onClosed(cameraDevice);
            C0WMG.LIZIZ().LIZJ("onClosed", null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onDisconnected(CameraDevice cameraDevice) {
            C0WMG.LIZIZ().LIZJ("onDisconnected", null);
            this.LIZ.LJIILIIL = null;
        }

        public final void LIZ(CameraDevice cameraDevice) throws CameraAccessException {
            C0WMG.LIZIZ().LIZJ("onOpened", null);
            C1774350wAI c1774350wAI = this.LIZ;
            c1774350wAI.LJIILIIL = cameraDevice;
            try {
                SurfaceTexture surfaceTexture = c1774350wAI.LIZJ.getSurfaceTexture();
                surfaceTexture.setDefaultBufferSize(c1774350wAI.LJII.getWidth(), c1774350wAI.LJII.getHeight());
                Surface surface = new Surface(surfaceTexture);
                CaptureRequest.Builder builderCreateCaptureRequest = c1774350wAI.LJIILIIL.createCaptureRequest(1);
                c1774350wAI.LJIIL = builderCreateCaptureRequest;
                builderCreateCaptureRequest.addTarget(surface);
                c1774350wAI.LJIIL.addTarget(c1774350wAI.LJIIIZ.getSurface());
                c1774350wAI.LJIILIIL.createCaptureSession(Arrays.asList(surface, c1774350wAI.LJIIIZ.getSurface()), c1774350wAI.LJIILLIIL, c1774350wAI.LJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.TuringCamera2Helper", "createCameraPreviewSession", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c1774350wAI.LIZLLL(40004, e);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onError(CameraDevice cameraDevice, int i) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                this.LIZ.LJIILIIL = null;
                C0WMG.LIZIZ().LIZJ("onError", null);
                C1774350wAI c1774350wAI = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("camera onError:error_code=");
                sb.append(i);
                c1774350wAI.LIZLLL(40001, new IllegalStateException(StringBuilderCache.release(sb)));
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
    public final C1774370wAK LJIILLIIL = new C1774370wAK(this);
    public final C1774410wAO LIZIZ = new C1774410wAO();

    public static void LIZJ(CameraDevice cameraDevice) {
        if (HeliosOptimize.shouldSkip(100201, cameraDevice)) {
            cameraDevice.close();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100201, cameraDevice, objArr)) {
            cameraDevice.close();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1396155566);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraDevice.close();
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, null, extraInfo, true);
        }
    }

    public final void LJFF() {
        if (this.LIZLLL != null) {
            LJII();
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BdTuring_Camera_Thread");
        this.LIZLLL = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.LIZLLL.getLooper());
        QmiHandler.setName2(transmitHandler, "TuringCamera2Helper_startBackGroundThread_mBackgroundHandler");
        this.LJ = transmitHandler;
    }

    public final void LJII() {
        try {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LIZLLL;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quit();
                ThreadMethodProxy.join(this.LIZLLL);
            }
            this.LIZLLL = null;
            this.LJ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.TuringCamera2Helper", "stopBackGroundThread", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIIIIZZ() {
        try {
            if (this.LJIILIIL == null) {
                return;
            }
            CameraCaptureSession cameraCaptureSession = this.LJIILL;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
                this.LJIILL = null;
            }
            LIZJ(this.LJIILIIL);
            this.LJIILIIL = null;
            ImageReader imageReader = this.LJIIIZ;
            if (imageReader != null) {
                imageReader.close();
                this.LJIIIZ = null;
            }
            C1774400wAN c1774400wAN = this.LJIIIIZZ;
            if (c1774400wAN != null) {
                c1774400wAN.disable();
            }
            LJII();
            C0WMG.LIZIZ().LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.TuringCamera2Helper", "stopCamera", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJI() {
        if (this.LIZJ == null) {
            return;
        }
        C0WMG.LIZIZ().LIZ();
        C0WMG.LIZIZ().LIZJ("openCameraInner", "start");
        enable();
        CameraManager cameraManager = (CameraManager) this.LIZ.getSystemService("camera");
        try {
            LJ();
            this.LJIIIZ = ImageReader.newInstance(this.LJII.getWidth(), this.LJII.getHeight(), 35, 2);
            C1774340wAH c1774340wAH = this.LJIIJ;
            if (c1774340wAH != null) {
                c1774340wAH.LIZJ();
            }
            LJFF();
            C1774340wAH c1774340wAH2 = new C1774340wAH(this.LJIIJJI, this.LIZIZ);
            this.LJIIJ = c1774340wAH2;
            this.LJIIIZ.setOnImageAvailableListener(c1774340wAH2, this.LJ);
            if (!TextUtils.isEmpty(this.LJFF)) {
                LIZ(cameraManager, this.LJFF, this.LJIILJJIL, this.LJ);
                C0WMG.LIZIZ().LIZJ("openCameraInner", "finish");
                return;
            }
            throw new IllegalStateException("no available camera");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.TuringCamera2Helper", "opcaminn", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LIZLLL(40000, e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        r1.LIZJ = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        r6 = (android.hardware.camera2.params.StreamConfigurationMap) r3.get(android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r6 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r2 = r9.LIZ.getWindowManager().getDefaultDisplay().getRotation();
        r1 = ((java.lang.Integer) r3.get(android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        r9.LJI = r1;
        r9.LIZIZ.LIZ(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r2 == 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        if (r2 == 2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r2 == 3) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        r1 = r9.LJI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r1 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        r1 = r9.LJI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        if (r1 == 90) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        if (r1 != 270) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r1 != 180) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Display rotation is invalid: ");
        r1.append(r2);
        com.bytedance.memoryx.StringBuilderCache.release(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
    
        r1 = new android.graphics.Point();
        r9.LIZ.getWindowManager().getDefaultDisplay().getSize(r1);
        r5 = r1.x;
        r4 = r1.y;
        r2 = 480;
        r1 = 640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
    
        if (r7 == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        r5 = r4;
        r4 = r5;
        r1 = 480;
        r2 = 640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c9, code lost:
    
        if (r5 <= 1920) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cb, code lost:
    
        r5 = 1920;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cf, code lost:
    
        if (r4 <= 1080) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d1, code lost:
    
        r4 = 1080;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d3, code lost:
    
        r9.LJII = LIZIZ(r6.getOutputSizes(android.graphics.SurfaceTexture.class), r2, r1, r5, r4);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("====>mPreviewSize:");
        r1.append(r9.LJII);
        com.bytedance.memoryx.StringBuilderCache.release(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fc, code lost:
    
        if (r9.LIZ.getResources().getConfiguration().orientation != 2) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fe, code lost:
    
        r9.LIZJ.LIZ(r9.LJII.getWidth(), r9.LJII.getHeight());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0110, code lost:
    
        r9.LIZJ.LIZ(r9.LJII.getHeight(), r9.LJII.getWidth());
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0121, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0129, code lost:
    
        throw new java.lang.IllegalStateException("streamCfgMap is null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        r9.LJFF = r1;
        r1 = r9.LIZIZ;
        r0 = r2.intValue();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774350wAI.LJ():void");
    }

    public final void LIZLLL(int i, Exception exc) {
        TransmitHandler transmitHandler;
        C0WMF c0wmf = this.LJIIJJI;
        if (c0wmf != null) {
            LiveDetectView liveDetectView = (LiveDetectView) c0wmf;
            if (liveDetectView.f != null && (transmitHandler = liveDetectView.c) != null) {
                transmitHandler.post(new RunnableC826060WLx(liveDetectView, i, exc));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wAJ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wAN, android.view.OrientationEventListener] */
    public C1774350wAI(final Activity activity, AutoFixTextureView autoFixTextureView) {
        this.LIZ = activity;
        this.LIZJ = autoFixTextureView;
        ?? r0 = new OrientationEventListener(activity) { // from class: X.0wAN
            public int LIZ;

            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) {
                int i2 = 0;
                if (i >= 0 && i > 45 && i <= 315 && i > 45) {
                    if (i <= 135) {
                        i2 = 90;
                    } else if (i > 135) {
                        i2 = i <= 225 ? 180 : 270;
                    }
                }
                if (i2 != this.LIZ) {
                    this.LIZ = i2;
                    C1774410wAO c1774410wAO = this.LIZIZ.LIZIZ;
                    synchronized (c1774410wAO) {
                        c1774410wAO.LIZ = i2;
                    }
                }
            }
        };
        this.LJIIIIZZ = r0;
        r0.enable();
    }

    public static void LIZ(CameraManager cameraManager, String str, C1774360wAJ c1774360wAJ, TransmitHandler transmitHandler) throws CameraAccessException {
        if (c1774360wAJ != null) {
            CallbackContextCarrier.captureAndSet(c1774360wAJ);
        }
        if (!HeliosOptimize.shouldSkip(100206, cameraManager)) {
            Object[] objArr = {str, c1774360wAJ, transmitHandler};
            if (!HeliosOptimize.shouldSkip(100206, cameraManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
                extraInfo.setHashTokenValue(599557925);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, "void", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return;
                } else {
                    cameraManager.openCamera(str, c1774360wAJ, transmitHandler);
                    heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, null, extraInfo, true);
                    return;
                }
            }
        }
        cameraManager.openCamera(str, c1774360wAJ, transmitHandler);
    }

    public static Size LIZIZ(Size[] sizeArr, int i, int i2, int i3, int i4) {
        Size size;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder("[");
        for (Size size2 : sizeArr) {
            sb.append("[");
            sb.append(size2.getWidth());
            sb.append("x");
            sb.append(size2.getHeight());
            sb.append("],");
            if (size2.getWidth() <= i3 && size2.getHeight() <= i4 && size2.getHeight() == (size2.getWidth() * i2) / i) {
                if (size2.getWidth() >= i && size2.getHeight() >= i2) {
                    arrayList.add(size2);
                } else {
                    arrayList2.add(size2);
                }
            }
        }
        sb.append("]");
        if (arrayList.size() > 0) {
            size = (Size) Collections.min(arrayList, new Comparator<Size>() { // from class: X.0wAM
                @Override // java.util.Comparator
                public final int compare(Size size3, Size size4) {
                    Size size5 = size3;
                    Size size6 = size4;
                    return Long.signum((size5.getWidth() * size5.getHeight()) - (size6.getWidth() * size6.getHeight()));
                }
            });
        } else if (arrayList2.size() > 0) {
            size = (Size) Collections.max(arrayList2, new Comparator<Size>() { // from class: X.0wAM
                @Override // java.util.Comparator
                public final int compare(Size size3, Size size4) {
                    Size size5 = size3;
                    Size size6 = size4;
                    return Long.signum((size5.getWidth() * size5.getHeight()) - (size6.getWidth() * size6.getHeight()));
                }
            });
        } else {
            size = new Size(i, i2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("=====>chooseOptimalSize:finalChooseSize=");
        sb2.append(size);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append((Object) sb);
        StringBuilderCache.release(sb2);
        return size;
    }
}
