package X;

import O.O;
import android.content.Context;
import android.hardware.Camera;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0w19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768680w19 extends AbstractC1768600w11 {
    public Camera LJJIL;
    public Camera.Parameters LJJIZ;
    public final C1768700w1B LJJJ;
    public String LJJJI;
    public int LJJJIL;
    public List<TEFrameSizei> LJJJJ;
    public List<TEFrameSizei> LJJJJI;
    public List<TEFrameSizei> LJJJJIZL;
    public List<Integer> LJJJJJ;
    public float LJJJJJL;
    public int LJJJJL;
    public final AtomicBoolean LJJJJLI;
    public long LJJJJLL;
    public int LJJJJZ;
    public boolean LJJJJZI;

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJIZ() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJLIIIJ(long j) {
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int getCameraType() {
        return 1;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final JSONObject LJJJZ() {
        return this.LJIJJ;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final boolean LIZIZ() {
        C1766350vxO.LIZLLL("TECamera1", "isSupportedExposureCompensation...");
        if (this.LJJIL != null && this.LJJIZ != null && this.LIZJ) {
            return this.LIZIZ.M.LIZ();
        }
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIIIZZ() {
        C1766350vxO.LIZ("TECamera1", "cancelFocus...");
        Camera camera = this.LJJIL;
        if (camera != null) {
            try {
                camera.cancelAutoFocus();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttv2.TECamera1", "cancelFocus", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final List<TEFrameSizei> LJJIFFI() {
        Camera.Parameters parameters = this.LJJIZ;
        if (parameters == null) {
            this.LJJJJI.clear();
            return this.LJJJJI;
        }
        List<TEFrameSizei> listLJLL = LJLL(parameters.getSupportedPictureSizes());
        this.LJJJJI = listLJLL;
        return listLJLL;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final List<TEFrameSizei> LJJLL() {
        Camera.Parameters parameters = this.LJJIZ;
        if (parameters == null) {
            this.LJJJJ.clear();
            return this.LJJJJ;
        }
        List<TEFrameSizei> listLJLL = LJLL(parameters.getSupportedPreviewSizes());
        this.LJJJJ = listLJLL;
        return listLJLL;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJLI() {
        Camera.Parameters parameters;
        C1766350vxO.LIZLLL("TECamera1", "isAutoExposureLockSupported...");
        if (this.LJJIL != null && (parameters = this.LJJIZ) != null && this.LIZJ) {
            return parameters.isAutoExposureLockSupported();
        }
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJI() {
        Camera.Parameters parameters;
        try {
            if (this.LJJIL != null && (parameters = this.LJJIZ) != null && parameters.getSupportedWhiteBalance() != null) {
                if (this.LJJIZ.isAutoWhiteBalanceLockSupported()) {
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "isSupportWhiteBalance", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LIZIZ("TECamera1", O.C("Unsupported whileBalance!: ", e.toString()));
        }
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int[] LJJLIIIJLJLI() {
        Camera.Size pictureSize;
        Camera camera = this.LJJIL;
        if (camera != null) {
            try {
                pictureSize = camera.getParameters().getPictureSize();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "getPictureSize", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            pictureSize = null;
        }
        if (pictureSize == null) {
            return null;
        }
        return new int[]{pictureSize.width, pictureSize.height};
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int[] LJLIIL() {
        Camera camera = this.LJJIL;
        if (camera != null) {
            try {
                Camera.Size previewSize = camera.getParameters().getPreviewSize();
                return new int[]{previewSize.width, previewSize.height};
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "getCameraCaptureSize", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int[] getPreviewFps() {
        Camera camera = this.LJJIL;
        if (camera != null) {
            try {
                int[] iArr = new int[2];
                camera.getParameters().getPreviewFpsRange(iArr);
                iArr[0] = iArr[0] / 1000;
                iArr[1] = iArr[1] / 1000;
                return iArr;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "getPreviewFps", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJ() {
        if (this.LJJIL != null && this.LJJIZ != null) {
            C1766350vxO.LIZ("TECamera1", "enableCaf...");
            try {
                if (this.LJJIZ.getSupportedFocusModes().contains("continuous-video")) {
                    this.LJJIL.cancelAutoFocus();
                    this.LJJIZ.setFocusMode("continuous-video");
                    this.LJJIL.setParameters(this.LJJIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttv2.TECamera1", "enableCaf", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error: focusAtPoint failed: ");
                sb.append(th.toString());
                String strRelease = StringBuilderCache.release(sb);
                C1766350vxO.LIZIZ("TECamera1", strRelease);
                this.LIZLLL.LIZLLL(1, -411, strRelease, this.LJJIL);
            }
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final float[] LJJIII() {
        float[] fArr = new float[2];
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "getFOV: camera device is null.");
            this.LIZLLL.LIZLLL(1, -439, "getFOV: camera device is null.", this.LJJIL);
            return new float[]{-2.0f, -2.0f};
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            this.LJJIZ = parameters;
            fArr[0] = parameters.getVerticalViewAngle();
            fArr[1] = this.LJJIZ.getHorizontalViewAngle();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Camera1:verticalFOV = ");
            sb.append(fArr[0]);
            sb.append(",horizontalFOV = ");
            sb.append(fArr[1]);
            C1766350vxO.LIZ("TECamera1", StringBuilderCache.release(sb));
            return fArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "getFOV", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new float[]{-2.0f, -2.0f};
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final boolean LJJIJLIJ() {
        Camera.Parameters parameters;
        C1766350vxO.LIZLLL("TECamera1", "isAutoFocusLockSupported...");
        Camera camera = this.LJJIL;
        if (camera != null && (parameters = this.LJJIZ) != null && this.LIZJ) {
            try {
                if (parameters.getSupportedFocusModes().contains("fixed")) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "isAutoFocusLockSupported", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZLLL.LJI(-433, -433, "isAutoFocusLockSupported failed", this.LJJIL);
                return false;
            }
        }
        this.LIZLLL.LIZLLL(1, -439, "setAutoFocusLock failed. ： Camera is null.", camera);
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJLIIIJL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.b);
        sb.append("_");
        sb.append(this.LIZIZ.d);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isTorchSupported key = ");
        sb2.append(strRelease);
        C1766350vxO.LIZ("TECamera1", StringBuilderCache.release(sb2));
        BaseBundle baseBundle = (BaseBundle) ((HashMap) this.LJIIZILJ).get(strRelease);
        if (baseBundle == null) {
            return false;
        }
        return baseBundle.getBoolean("camera_torch_supported", false);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int i0() {
        String flashMode;
        Camera camera = this.LJJIL;
        if (camera != null) {
            try {
                if (this.LJJIZ == null) {
                    this.LJJIZ = camera.getParameters();
                }
                flashMode = this.LJJIZ.getFlashMode();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "getFlashMode", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                flashMode = null;
            }
            if ("on".equals(flashMode)) {
                return 1;
            }
            if ("auto".equals(flashMode)) {
                return 3;
            }
            if ("off".equals(flashMode)) {
                return 0;
            }
            if ("torch".equals(flashMode)) {
                return 2;
            }
            if ("red-eye".equals(flashMode)) {
                return 4;
            }
            return -1;
        }
        return -1;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void stopCapture() {
        Handler handler;
        C1766350vxO.LIZLLL("TECamera1", "Camera stopCapture...");
        C1768300w0X.LIZ("TECamera1-stopCapture");
        if (this.LIZJ && this.LJJIL != null) {
            this.LIZJ = false;
            this.LJJJJLI.set(false);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.LJJIL.stopPreview();
                C1767520vzH.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "te_record_camera1_stop_preview_cost");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "stocap", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("camera stopcapture failed: ");
                sb.append(e.getMessage());
                C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb));
            }
            this.LJJJJLL = 0L;
            this.LJJIII = 0;
            TECameraSettings tECameraSettings = this.LIZIZ;
            if (tECameraSettings != null && (handler = this.LJ) != null && tECameraSettings.mEnableMonitorRuntimeInfo) {
                QmiHandler.removeCallbacks2(handler, this.LJJIJLIJ);
            }
            C1766350vxO.LIZLLL("TECamera1", "Camera preview stopped!");
            this.LIZLLL.LIZJ("TECamera1 preview stoped", this.LJJIL);
        }
        this.LJJJJJL = 100.0f;
        C1768300w0X.LIZIZ();
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJIIZ() {
        Camera.Parameters parameters = this.LJJIZ;
        if (parameters == null) {
            return;
        }
        if (this.LJJIL == null) {
            C1766350vxO.LIZIZ("TECamera1", "setPreviewFpsRange : camera is null");
            this.LIZLLL.LIZLLL(1, -439, "setPreviewFpsRange : camera is null", this.LJJIL);
            return;
        }
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        int iLIZ = TEFrameRateRange.LIZ(supportedPreviewFpsRange);
        TECameraSettings tECameraSettings = this.LIZIZ;
        int[] iArrLJIILIIL = C1766340vxN.LJIILIIL(supportedPreviewFpsRange, tECameraSettings.c.LIZIZ(iLIZ), tECameraSettings.Q, tECameraSettings.d);
        this.LJJIZ.setPreviewFpsRange(iArrLJIILIIL[0], iArrLJIILIIL[1]);
        this.LIZLLL.LJI(BuildConfig.VERSION_CODE, 0, new TEFrameRateRange(iArrLJIILIIL[0], iArrLJIILIIL[1]).toString(), null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Camera1:setPreviewFpsRange(");
        sb.append(iArrLJIILIIL[0]);
        sb.append(", ");
        sb.append(iArrLJIILIIL[1]);
        sb.append(") strategy=");
        sb.append(this.LIZIZ.Q);
        C1766350vxO.LIZLLL("TECamera1", StringBuilderCache.release(sb));
        try {
            this.LJJIL.setParameters(this.LJJIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "setPreviewFpsRange", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Failed to set parameters: ");
            sb2.append(e);
            C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.AbstractC1768600w11
    public final Bundle LJLJJL() {
        List<TEFrameSizei> listLJLL;
        ArrayList<? extends Parcelable> arrayList;
        Camera.Parameters parameters;
        this.LIZIZ.K = this.LIZIZ.d + "";
        Bundle bundleLJLJJL = super.LJLJJL();
        if (bundleLJLJJL != null) {
            bundleLJLJJL.putParcelableArrayList("support_preview_sizes", (ArrayList) LJJLL());
            bundleLJLJJL.putParcelableArrayList("support_picture_sizes", (ArrayList) LJJIFFI());
            Camera.Parameters parameters2 = this.LJJIZ;
            if (parameters2 != null && parameters2.getSupportedVideoSizes() != null) {
                listLJLL = LJLL(this.LJJIZ.getSupportedVideoSizes());
                this.LJJJJIZL = listLJLL;
            } else {
                ((ArrayList) this.LJJJJIZL).clear();
                listLJLL = this.LJJJJIZL;
            }
            bundleLJLJJL.putParcelableArrayList("support_video_sizes", (ArrayList) listLJLL);
            Camera.Parameters parameters3 = this.LJJIZ;
            boolean z = true;
            if (parameters3 == null) {
                arrayList = null;
            } else {
                List<int[]> supportedPreviewFpsRange = parameters3.getSupportedPreviewFpsRange();
                arrayList = new ArrayList<>(supportedPreviewFpsRange.size());
                for (int[] iArr : supportedPreviewFpsRange) {
                    arrayList.add(new TEFrameRateRange(iArr[0], iArr[1]));
                }
            }
            bundleLJLJJL.putParcelableArrayList("camera_support_fps_range", arrayList);
            bundleLJLJJL.putParcelable("camera_preview_size", this.LIZIZ.v);
            try {
                if (this.LJJIL == null || (parameters = this.LJJIZ) == null || parameters.getSupportedFlashModes() == null) {
                    z = false;
                }
                bundleLJLJJL.putBoolean("camera_torch_supported", z);
                return bundleLJLJJL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "fil1fea1", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZIZ("TECamera1", "Get camera torch information failed: " + e.toString());
                bundleLJLJJL.putBoolean("camera_torch_supported", false);
            }
        }
        return bundleLJLJJL;
    }

    @Override // X.AbstractC1768600w11
    public final int LJLJL() {
        int iLJIIJJI = this.LJIIJ;
        if (iLJIIJJI < 0) {
            iLJIIJJI = C1766340vxN.LJIIJJI(this.LJFF);
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.LJII = this.LJIIIIZZ;
        try {
            Camera.getCameraInfo(this.LIZIZ.f, cameraInfo);
            if (this.LJII == 1) {
                int i = (cameraInfo.orientation + iLJIIJJI) % 360;
                this.LJIIIZ = i;
                this.LJIIIZ = ((360 - i) + 180) % 360;
            } else {
                this.LJIIIZ = ((cameraInfo.orientation - iLJIIJJI) + 360) % 360;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mDeviceRotation = ");
            sb.append(this.LJIIJ);
            sb.append(", mFacing = ");
            sb.append(this.LJII);
            sb.append(", degrees = ");
            sb.append(iLJIIJJI);
            sb.append(", senserOrientation = ");
            sb.append(cameraInfo.orientation);
            sb.append(", mCameraSettings.mRotation = ");
            sb.append(this.LIZIZ.e);
            sb.append(", mCameraSettings: ");
            sb.append(this.LIZIZ.hashCode());
            C1766350vxO.LIZLLL("TECamera1", StringBuilderCache.release(sb));
            return this.LJIIIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "getFrameOrientation", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFrameOrientation :");
            sb2.append(e.getMessage());
            interfaceC1768760w1H.LIZLLL(1, -405, StringBuilderCache.release(sb2), this.LJJIL);
            return 0;
        }
    }

    public final TEFrameSizei LJLLI() {
        char c;
        if (LJLJLLL(this.LJJIZ)) {
            c = 17;
        } else {
            c = 256;
        }
        if (this.LIZIZ.E) {
            List<TEFrameSizei> listLJLL = LJLL(this.LJJIZ.getSupportedPictureSizes());
            TECameraSettings tECameraSettings = this.LIZIZ;
            return C1766340vxN.LJIIIZ(listLJLL, tECameraSettings.v, tECameraSettings.x, tECameraSettings.D);
        }
        if (this.LJIILIIL != null) {
            List<TEFrameSizei> listLJLL2 = LJLL(this.LJJIZ.getSupportedPictureSizes());
            ArrayList arrayList = new ArrayList();
            if (c == 17) {
                Iterator it = ((ArrayList) listLJLL2).iterator();
                while (it.hasNext()) {
                    TEFrameSizei tEFrameSizei = (TEFrameSizei) it.next();
                    if (tEFrameSizei.a % 16 == 0 && tEFrameSizei.b % 16 == 0) {
                        arrayList.add(tEFrameSizei);
                    }
                }
                if (arrayList.isEmpty()) {
                    C1766350vxO.LIZIZ("TECamera1", "final pic sizes is empty...");
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(listLJLL2);
            }
            TEFrameSizei tEFrameSizeiLIZ = this.LJIILIIL.LIZ(arrayList, LJLL(this.LJJIZ.getSupportedPreviewSizes()));
            if (tEFrameSizeiLIZ != null) {
                return tEFrameSizeiLIZ;
            }
        }
        List<TEFrameSizei> listLJJIFFI = LJJIFFI();
        TECameraSettings tECameraSettings2 = this.LIZIZ;
        return C1766340vxN.LJIIJ(listLJJIFFI, tECameraSettings2.v, tECameraSettings2.w);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x016f A[Catch: Exception -> 0x01f4, TryCatch #2 {Exception -> 0x01f4, blocks: (B:45:0x0168, B:47:0x016f, B:48:0x0173, B:50:0x0179, B:52:0x01aa, B:53:0x01af, B:54:0x01d4, B:56:0x01e7, B:57:0x01ec), top: B:68:0x0168 }] */
    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768680w19.LJJJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0380 A[PHI: r1
      0x0380: PHI (r1v20 java.lang.String) = (r1v19 java.lang.String), (r1v22 java.lang.String) binds: [B:123:0x0375, B:114:0x035c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJLLJ() {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768680w19.LJLLJ():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0352 A[Catch: Exception -> 0x03b3, TryCatch #1 {Exception -> 0x03b3, blocks: (B:9:0x0022, B:11:0x0026, B:13:0x002a, B:15:0x002e, B:24:0x0063, B:16:0x0035, B:18:0x0039, B:19:0x0041, B:21:0x0059, B:23:0x005f, B:26:0x0067, B:28:0x00a0, B:113:0x0397, B:34:0x00bc, B:38:0x00c7, B:40:0x00d0, B:42:0x00da, B:44:0x00e2, B:46:0x00ea, B:48:0x00f2, B:49:0x00fc, B:57:0x0145, B:59:0x0149, B:61:0x0155, B:63:0x016f, B:64:0x017e, B:71:0x01cd, B:73:0x01dd, B:75:0x01e9, B:85:0x0243, B:77:0x01f5, B:79:0x0217, B:81:0x021b, B:82:0x0231, B:83:0x023f, B:86:0x024e, B:89:0x0257, B:90:0x028a, B:92:0x029a, B:97:0x02df, B:98:0x02eb, B:100:0x0352, B:102:0x0356, B:104:0x035a, B:96:0x02ad, B:65:0x018b, B:67:0x01a3, B:107:0x036c, B:108:0x0374, B:109:0x0375, B:110:0x037c, B:111:0x037d, B:50:0x010f, B:52:0x0117, B:54:0x0125, B:56:0x0131, B:68:0x01b8, B:105:0x0363, B:106:0x036b, B:31:0x00af, B:33:0x00b9, B:115:0x03ab, B:116:0x03b2), top: B:145:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0408 A[Catch: Exception -> 0x041a, TRY_LEAVE, TryCatch #0 {Exception -> 0x041a, blocks: (B:128:0x0404, B:130:0x0408), top: B:143:0x0404 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7 A[Catch: Exception -> 0x03b3, TRY_ENTER, TryCatch #1 {Exception -> 0x03b3, blocks: (B:9:0x0022, B:11:0x0026, B:13:0x002a, B:15:0x002e, B:24:0x0063, B:16:0x0035, B:18:0x0039, B:19:0x0041, B:21:0x0059, B:23:0x005f, B:26:0x0067, B:28:0x00a0, B:113:0x0397, B:34:0x00bc, B:38:0x00c7, B:40:0x00d0, B:42:0x00da, B:44:0x00e2, B:46:0x00ea, B:48:0x00f2, B:49:0x00fc, B:57:0x0145, B:59:0x0149, B:61:0x0155, B:63:0x016f, B:64:0x017e, B:71:0x01cd, B:73:0x01dd, B:75:0x01e9, B:85:0x0243, B:77:0x01f5, B:79:0x0217, B:81:0x021b, B:82:0x0231, B:83:0x023f, B:86:0x024e, B:89:0x0257, B:90:0x028a, B:92:0x029a, B:97:0x02df, B:98:0x02eb, B:100:0x0352, B:102:0x0356, B:104:0x035a, B:96:0x02ad, B:65:0x018b, B:67:0x01a3, B:107:0x036c, B:108:0x0374, B:109:0x0375, B:110:0x037c, B:111:0x037d, B:50:0x010f, B:52:0x0117, B:54:0x0125, B:56:0x0131, B:68:0x01b8, B:105:0x0363, B:106:0x036b, B:31:0x00af, B:33:0x00b9, B:115:0x03ab, B:116:0x03b2), top: B:145:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f A[Catch: Exception -> 0x03b3, TryCatch #1 {Exception -> 0x03b3, blocks: (B:9:0x0022, B:11:0x0026, B:13:0x002a, B:15:0x002e, B:24:0x0063, B:16:0x0035, B:18:0x0039, B:19:0x0041, B:21:0x0059, B:23:0x005f, B:26:0x0067, B:28:0x00a0, B:113:0x0397, B:34:0x00bc, B:38:0x00c7, B:40:0x00d0, B:42:0x00da, B:44:0x00e2, B:46:0x00ea, B:48:0x00f2, B:49:0x00fc, B:57:0x0145, B:59:0x0149, B:61:0x0155, B:63:0x016f, B:64:0x017e, B:71:0x01cd, B:73:0x01dd, B:75:0x01e9, B:85:0x0243, B:77:0x01f5, B:79:0x0217, B:81:0x021b, B:82:0x0231, B:83:0x023f, B:86:0x024e, B:89:0x0257, B:90:0x028a, B:92:0x029a, B:97:0x02df, B:98:0x02eb, B:100:0x0352, B:102:0x0356, B:104:0x035a, B:96:0x02ad, B:65:0x018b, B:67:0x01a3, B:107:0x036c, B:108:0x0374, B:109:0x0375, B:110:0x037c, B:111:0x037d, B:50:0x010f, B:52:0x0117, B:54:0x0125, B:56:0x0131, B:68:0x01b8, B:105:0x0363, B:106:0x036b, B:31:0x00af, B:33:0x00b9, B:115:0x03ab, B:116:0x03b2), top: B:145:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01dd A[Catch: Exception -> 0x03b3, TryCatch #1 {Exception -> 0x03b3, blocks: (B:9:0x0022, B:11:0x0026, B:13:0x002a, B:15:0x002e, B:24:0x0063, B:16:0x0035, B:18:0x0039, B:19:0x0041, B:21:0x0059, B:23:0x005f, B:26:0x0067, B:28:0x00a0, B:113:0x0397, B:34:0x00bc, B:38:0x00c7, B:40:0x00d0, B:42:0x00da, B:44:0x00e2, B:46:0x00ea, B:48:0x00f2, B:49:0x00fc, B:57:0x0145, B:59:0x0149, B:61:0x0155, B:63:0x016f, B:64:0x017e, B:71:0x01cd, B:73:0x01dd, B:75:0x01e9, B:85:0x0243, B:77:0x01f5, B:79:0x0217, B:81:0x021b, B:82:0x0231, B:83:0x023f, B:86:0x024e, B:89:0x0257, B:90:0x028a, B:92:0x029a, B:97:0x02df, B:98:0x02eb, B:100:0x0352, B:102:0x0356, B:104:0x035a, B:96:0x02ad, B:65:0x018b, B:67:0x01a3, B:107:0x036c, B:108:0x0374, B:109:0x0375, B:110:0x037c, B:111:0x037d, B:50:0x010f, B:52:0x0117, B:54:0x0125, B:56:0x0131, B:68:0x01b8, B:105:0x0363, B:106:0x036b, B:31:0x00af, B:33:0x00b9, B:115:0x03ab, B:116:0x03b2), top: B:145:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0257 A[Catch: Exception -> 0x03b3, TRY_ENTER, TryCatch #1 {Exception -> 0x03b3, blocks: (B:9:0x0022, B:11:0x0026, B:13:0x002a, B:15:0x002e, B:24:0x0063, B:16:0x0035, B:18:0x0039, B:19:0x0041, B:21:0x0059, B:23:0x005f, B:26:0x0067, B:28:0x00a0, B:113:0x0397, B:34:0x00bc, B:38:0x00c7, B:40:0x00d0, B:42:0x00da, B:44:0x00e2, B:46:0x00ea, B:48:0x00f2, B:49:0x00fc, B:57:0x0145, B:59:0x0149, B:61:0x0155, B:63:0x016f, B:64:0x017e, B:71:0x01cd, B:73:0x01dd, B:75:0x01e9, B:85:0x0243, B:77:0x01f5, B:79:0x0217, B:81:0x021b, B:82:0x0231, B:83:0x023f, B:86:0x024e, B:89:0x0257, B:90:0x028a, B:92:0x029a, B:97:0x02df, B:98:0x02eb, B:100:0x0352, B:102:0x0356, B:104:0x035a, B:96:0x02ad, B:65:0x018b, B:67:0x01a3, B:107:0x036c, B:108:0x0374, B:109:0x0375, B:110:0x037c, B:111:0x037d, B:50:0x010f, B:52:0x0117, B:54:0x0125, B:56:0x0131, B:68:0x01b8, B:105:0x0363, B:106:0x036b, B:31:0x00af, B:33:0x00b9, B:115:0x03ab, B:116:0x03b2), top: B:145:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ad A[Catch: Exception -> 0x03b3, TryCatch #1 {Exception -> 0x03b3, blocks: (B:9:0x0022, B:11:0x0026, B:13:0x002a, B:15:0x002e, B:24:0x0063, B:16:0x0035, B:18:0x0039, B:19:0x0041, B:21:0x0059, B:23:0x005f, B:26:0x0067, B:28:0x00a0, B:113:0x0397, B:34:0x00bc, B:38:0x00c7, B:40:0x00d0, B:42:0x00da, B:44:0x00e2, B:46:0x00ea, B:48:0x00f2, B:49:0x00fc, B:57:0x0145, B:59:0x0149, B:61:0x0155, B:63:0x016f, B:64:0x017e, B:71:0x01cd, B:73:0x01dd, B:75:0x01e9, B:85:0x0243, B:77:0x01f5, B:79:0x0217, B:81:0x021b, B:82:0x0231, B:83:0x023f, B:86:0x024e, B:89:0x0257, B:90:0x028a, B:92:0x029a, B:97:0x02df, B:98:0x02eb, B:100:0x0352, B:102:0x0356, B:104:0x035a, B:96:0x02ad, B:65:0x018b, B:67:0x01a3, B:107:0x036c, B:108:0x0374, B:109:0x0375, B:110:0x037c, B:111:0x037d, B:50:0x010f, B:52:0x0117, B:54:0x0125, B:56:0x0131, B:68:0x01b8, B:105:0x0363, B:106:0x036b, B:31:0x00af, B:33:0x00b9, B:115:0x03ab, B:116:0x03b2), top: B:145:0x0022 }] */
    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startCapture() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768680w19.startCapture():void");
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJII(int i) {
        C1766350vxO.LJ("TECamera1", "Does not support switch mode for camera1");
        this.LIZLLL.LJI(-200, -200, "Does not support switch mode for camera1", this.LJJIL);
    }

    public final boolean LJLJLLL(Camera.Parameters parameters) {
        if (!parameters.getSupportedPictureFormats().contains(17)) {
            return false;
        }
        return LIZLLL();
    }

    public static List<TEFrameSizei> LJLL(List<Camera.Size> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Camera.Size size : list) {
            arrayList.add(new TEFrameSizei(size.width, size.height));
        }
        return arrayList;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJIIZILJ(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        BaseBundle baseBundle = (BaseBundle) ((HashMap) this.LJIIZILJ).get(this.LIZIZ.K);
        for (String str : bundle.keySet()) {
            if (C1767300vyv.LIZ(bundle.get(str), str) && TextUtils.equals(str, "support_light_soft")) {
                baseBundle.putBoolean("support_light_soft", bundle.getBoolean("support_light_soft"));
            }
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJIJL(Cert cert) {
        C1766350vxO.LIZLLL("TECamera1", "force close camera: " + this.LJJIL);
        try {
            Camera camera = this.LJJIL;
            if (camera != null) {
                C1769020w1h.LIZ(cert, camera);
                this.LJJIL = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "forceCloseCamera", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LIZIZ("TECamera1", "force close camera failed");
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJIL(int i) {
        super.LJJJIL(i);
        if (i == 0) {
            if (this.LIZIZ.L0) {
                try {
                    this.LJJIZ.setRecordingHint(false);
                    this.LJJIL.setParameters(this.LJJIZ);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "applyCaptureScene", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            if (this.LIZIZ.L0) {
                try {
                    this.LJJIZ.setRecordingHint(true);
                    this.LJJIL.setParameters(this.LJJIZ);
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.TECamera1", "applyRecordScene", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException("un support scene");
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJJL(final C1767830vzm c1767830vzm) {
        if (this.LJJIL == null) {
            C1766350vxO.LIZIZ("TECamera1", "takePicture: camera is null.");
            this.LIZLLL.LIZLLL(1, -439, "takePicture: camera is null.", this.LJJIL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("takePicture: camera is null.");
            sb.append(", errorCode=");
            sb.append(-1000);
            c1767830vzm.LIZ(new Exception(StringBuilderCache.release(sb)));
            return;
        }
        try {
            this.LIZJ = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("takePicture size: ");
            sb2.append(this.LIZIZ.w.toString());
            C1766350vxO.LIZLLL("TECamera1", StringBuilderCache.release(sb2));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJJIL.takePicture(null, null, new Camera.PictureCallback() { // from class: X.0w1C
                @Override // android.hardware.Camera.PictureCallback
                public final void onPictureTaken(byte[] bArr, Camera camera) {
                    int i;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("capture data arrive consume: ");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1766350vxO.LIZLLL("TECamera1", StringBuilderCache.release(sb3));
                    Camera camera2 = this.LIZJ.LJJIL;
                    if (camera2 != null) {
                        camera2.stopPreview();
                    }
                    if (c1767830vzm != null) {
                        int pictureFormat = this.LIZJ.LJJIZ.getPictureFormat();
                        Camera.Size pictureSize = this.LIZJ.LJJIZ.getPictureSize();
                        int i2 = pictureSize.width;
                        int i3 = pictureSize.height;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("take picture format: ");
                        sb4.append(pictureFormat);
                        sb4.append(", w: ");
                        sb4.append(i2);
                        sb4.append(", h: ");
                        sb4.append(i3);
                        C1766350vxO.LIZLLL("TECamera1", StringBuilderCache.release(sb4));
                        TECameraFrame.ETEPixelFormat eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG;
                        if (this.LIZJ.LJIIIIZZ == 1) {
                            i = 270;
                        } else {
                            i = 90;
                        }
                        if (pictureFormat == 17) {
                            eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21;
                        }
                        c1767830vzm.LIZIZ(new TECameraFrame(bArr, eTEPixelFormat, i2, i3, i, 0), this.LIZJ);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "takePicture", "java/lang/Exception", ProfileManager.VERSION);
            C1767360vz1.LIZ(e);
            c1767830vzm.LIZ(AbstractC1768600w11.LJLJJI(-1000, e));
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJLI(boolean z) {
        Camera.Parameters parameters;
        C1766350vxO.LIZLLL("TECamera1", "setAutoExposureLock...");
        Camera camera = this.LJJIL;
        if (camera != null && (parameters = this.LJJIZ) != null && this.LIZJ) {
            if (!parameters.isAutoExposureLockSupported()) {
                C1766350vxO.LJ("TECamera1", "Current camera doesn't support ae lock.");
                this.LIZLLL.LJI(-426, -426, "Current camera doesn't support ae lock.", this.LJJIL);
                return;
            }
            try {
                this.LJJIZ.setAutoExposureLock(z);
                this.LJJIL.setParameters(this.LJJIZ);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "setAutoExposureLock", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error: setAutoExposureLock failed: ");
                sb.append(e.toString());
                String strRelease = StringBuilderCache.release(sb);
                C1766350vxO.LIZIZ("TECamera1", strRelease);
                this.LIZLLL.LJI(-427, -427, strRelease, this.LJJIL);
                return;
            }
        }
        this.LIZLLL.LIZLLL(1, -439, "setAutoExposureLock failed. ： Camera is null.", camera);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJLZIJ(boolean z) {
        C1766350vxO.LIZLLL("TECamera1", "setAutoFocusLock...");
        Camera camera = this.LJJIL;
        if (camera != null && this.LJJIZ != null && this.LIZJ) {
            if (!LJJIJLIJ()) {
                C1766350vxO.LJ("TECamera1", "Current camera doesn't support af lock.");
                this.LIZLLL.LJI(-433, -433, "Current camera doesn't support af lock.", this.LJJIL);
                return;
            }
            try {
                if (!z) {
                    this.LJJIZ.setFocusMode("continuous-video");
                } else {
                    this.LJJIZ.setFocusMode("fixed");
                }
                this.LJJIL.setParameters(this.LJJIZ);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "setAutoFocusLock", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error: setAutoFocusLock failed: ");
                sb.append(e.toString());
                String strRelease = StringBuilderCache.release(sb);
                C1766350vxO.LIZIZ("TECamera1", strRelease);
                this.LIZLLL.LJI(-427, -427, strRelease, this.LJJIL);
                return;
            }
        }
        this.LIZLLL.LIZLLL(1, -439, "setAutoFocusLock failed. ： Camera is null.", camera);
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJLIL(InterfaceC1768770w1I interfaceC1768770w1I) {
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: STOP_ZOOM. Code: -439. Reason: mCameraDevice is null");
            C1766350vxO.LIZIZ("TECamera1", "stopZoom : Camera is null!");
            this.LIZLLL.LIZLLL(1, -439, "stopZoom : Camera is null!", this.LJJIL);
            return;
        }
        try {
            if (camera.getParameters().isSmoothZoomSupported() && interfaceC1768770w1I != null && interfaceC1768770w1I.enableSmooth()) {
                this.LJJIL.stopSmoothZoom();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "stopZoom", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[VE_UI_TEST]Failed event: STOP_ZOOM. Code: -420. Reason: ");
            sb.append(e);
            C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Stop zoom failed : ");
            sb2.append(e.toString());
            String strRelease = StringBuilderCache.release(sb2);
            C1766350vxO.LIZIZ("TECamera1", strRelease);
            this.LIZLLL.LIZLLL(1, -420, strRelease, this.LJJIL);
        }
    }

    public final int LJLLILLLL(int i) {
        int size = this.LJJJJJ.size() - 1;
        int i2 = 0;
        while (size - i2 > 1) {
            int i3 = (i2 + size) / 2;
            if (i > this.LJJJJJ.get(i3).intValue()) {
                i2 = i3;
            } else {
                size = i3;
            }
        }
        if (Math.abs(i - this.LJJJJJ.get(i2).intValue()) > Math.abs(i - this.LJJJJJ.get(size).intValue())) {
            return size;
        }
        return i2;
    }

    public final void LJLLL(int i) {
        C1766350vxO.LIZ("TECamera1", "Camera start face detect");
        if (this.LIZJ && this.LJJIL != null && this.LJJIZ.getMaxNumDetectedFaces() > 0) {
            try {
                if (i == 1) {
                    if (this.LJII == 1) {
                        this.LJJIL.startFaceDetection();
                        C1766350vxO.LIZLLL("TECamera1", "use faceae for front");
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    if (this.LJII == 0) {
                        this.LJJIL.startFaceDetection();
                        C1766350vxO.LIZLLL("TECamera1", "use faceae for rear");
                        return;
                    }
                    return;
                }
                if (i == 3) {
                    this.LJJIL.startFaceDetection();
                    C1766350vxO.LIZLLL("TECamera1", "use faceae for all");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "useFaceAEStrategy", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZIZ("TECamera1", "camera start face detect failed");
            }
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIJ(String str) {
        Camera camera = this.LJJIL;
        if (camera != null && this.LIZJ) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                this.LJJIZ = parameters;
                List<String> supportedWhiteBalance = parameters.getSupportedWhiteBalance();
                if (supportedWhiteBalance != null && supportedWhiteBalance.contains(str)) {
                    this.LJJIZ.setWhiteBalance(str);
                    this.LJJIL.setParameters(this.LJJIZ);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SupportWBList has no value: ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                C1766350vxO.LIZIZ("TECamera1", strRelease);
                this.LIZLLL.LIZLLL(1, -424, strRelease, this.LJJIL);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "setWhiteBalance", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Set WhileBalance failed: ");
                sb2.append(e.toString());
                String strRelease2 = StringBuilderCache.release(sb2);
                C1766350vxO.LIZIZ("TECamera1", strRelease2);
                this.LIZLLL.LIZLLL(1, -424, strRelease2, this.LJJIL);
                return;
            }
        }
        C1766350vxO.LIZIZ("TECamera1", "setWhileBalance : Camera is null!");
        this.LIZLLL.LIZLLL(1, -439, "setWhileBalance : Camera is null!", this.LJJIL);
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJ(InterfaceC1767470vzC interfaceC1767470vzC) {
        if (interfaceC1767470vzC == null) {
            C1766350vxO.LIZIZ("TECamera1", "ShaderZoomCallback is null, do nothing!");
            return;
        }
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "queryShaderZoomStep : Camera is null!");
            this.LIZLLL.LIZLLL(1, -439, "queryShaderZoomStep : Camera is null!", this.LJJIL);
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters != null && parameters.isZoomSupported()) {
                int maxZoom = parameters.getMaxZoom();
                if (maxZoom > 99) {
                    maxZoom = 99;
                }
                List<Integer> zoomRatios = parameters.getZoomRatios();
                if (maxZoom > 0) {
                    Math.pow(((zoomRatios.get(1).intValue() - zoomRatios.get(0).intValue()) / 100.0f) + 1.0f, 0.5d);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "queryShaderZoomStep", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Query shader zoom step failed : ");
            sb.append(e.toString());
            String strRelease = StringBuilderCache.release(sb);
            C1766350vxO.LIZIZ("TECamera1", strRelease);
            this.LIZLLL.LIZLLL(1, -420, strRelease, this.LJJIL);
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJZZI(TEFrameRateRange tEFrameRateRange) {
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: setPreviewFpsRangeWhenRunning. Code: -439. Reason: mCameraDevice is null");
            C1766350vxO.LIZIZ("TECamera1", "setPreviewFpsRangeWhenRunning : Camera is null!");
            this.LIZLLL.LIZLLL(1, -439, "setPreviewFpsRangeWhenRunning : Camera is null!", this.LJJIL);
            return;
        }
        try {
            if (this.LJJIZ == null) {
                this.LJJIZ = camera.getParameters();
            }
            List<int[]> supportedPreviewFpsRange = this.LJJIZ.getSupportedPreviewFpsRange();
            int iLIZ = TEFrameRateRange.LIZ(supportedPreviewFpsRange);
            int[] iArrLJIILIIL = C1766340vxN.LJIILIIL(supportedPreviewFpsRange, tEFrameRateRange.LIZIZ(iLIZ), 3, this.LIZIZ.d);
            this.LJJIZ.setPreviewFpsRange(iArrLJIILIIL[0], iArrLJIILIIL[1]);
            this.LIZLLL.LJI(BuildConfig.VERSION_CODE, 0, new TEFrameRateRange(iArrLJIILIIL[0], iArrLJIILIIL[1]).toString(), null);
            this.LJJIL.setParameters(this.LJJIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "setPreviewFpsRangeWhenRunning", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[VE_UI_TEST]Failed event: setPreviewFpsRangeWhenRunning. Code: -420. Reason: ");
            sb.append(e);
            C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setPreviewFpsRangeWhenRunning failed : ");
            sb2.append(e.toString());
            String strRelease = StringBuilderCache.release(sb2);
            C1766350vxO.LIZIZ("TECamera1", strRelease);
            this.LIZLLL.LIZLLL(1, -439, strRelease, this.LJJIL);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJLILLLLZI(boolean z) {
        String str;
        int i = 0;
        this.LJJJJZI = false;
        if (this.LJJIL == null) {
            C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -439. Reason: mCameraDevice is null");
            C1766350vxO.LIZIZ("TECamera1", "toggleTorch : Camera is not ready!");
            this.LIZLLL.LIZLLL(1, -439, "toggleTorch : Camera is not ready!", this.LJJIL);
            this.LIZLLL.LJFF(z ? 1 : 0, "toggleTorch : Camera is not ready!");
            return;
        }
        if (this.LIZIZ.d == 1) {
            C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -416. Reason: not support torch");
            C1766350vxO.LJ("TECamera1", "Front camera does not support torch!");
            this.LIZLLL.LJI(-416, -416, "Front camera does not support torch!", this.LJJIL);
            this.LIZLLL.LJFF(z ? 1 : 0, "Front camera does not support torch!");
            return;
        }
        try {
            InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera1 will change flash mode ");
            sb.append(z);
            interfaceC1768760w1H.LJI(104, 0, StringBuilderCache.release(sb), null);
            Camera.Parameters parameters = this.LJJIL.getParameters();
            this.LJJIZ = parameters;
            if (!z) {
                str = "off";
            } else {
                str = "torch";
            }
            parameters.setFlashMode(str);
            this.LJJIL.setParameters(this.LJJIZ);
            InterfaceC1768760w1H interfaceC1768760w1H2 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("camera1 did change flash mode ");
            sb2.append(z);
            interfaceC1768760w1H2.LJI(105, 0, StringBuilderCache.release(sb2), null);
            InterfaceC1768760w1H interfaceC1768760w1H3 = this.LIZLLL;
            if (z) {
                i = 1;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("toggleTorch ");
            sb3.append(z);
            interfaceC1768760w1H3.LJ(i, StringBuilderCache.release(sb3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "toggleTorch", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -417. Reason: ");
            sb4.append(e);
            C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Toggle torch failed: ");
            sb5.append(e.toString());
            String strRelease = StringBuilderCache.release(sb5);
            C1766350vxO.LIZIZ("TECamera1", strRelease);
            this.LIZLLL.LIZLLL(1, -417, strRelease, this.LJJIL);
            this.LIZLLL.LJFF(z ? 1 : 0, strRelease);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean setExposureCompensation(int i) {
        String strRelease;
        this.LJJJJL = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExposureCompensation... value: ");
        sb.append(i);
        C1766350vxO.LIZLLL("TECamera1", StringBuilderCache.release(sb));
        int i2 = -413;
        if (this.LJJIL != null && this.LJJIZ != null && this.LIZJ && this.LIZIZ.M.LIZ()) {
            C632030Oju c632030Oju = this.LIZIZ.M;
            if (i <= c632030Oju.LIZ && i >= c632030Oju.LIZJ) {
                try {
                    this.LJJIZ.setExposureCompensation(i);
                    this.LJJIL.setParameters(this.LJJIZ);
                    this.LIZIZ.M.LIZIZ = this.LJJIZ.getExposureCompensation();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("EC = ");
                    sb2.append(this.LIZIZ.M.LIZIZ);
                    sb2.append(", EV = ");
                    sb2.append(r2.LIZIZ * this.LIZIZ.M.LIZLLL);
                    C1766350vxO.LIZ("TECamera1", StringBuilderCache.release(sb2));
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "seexp6com45", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Error: setExposureCompensation failed: ");
                    sb3.append(e.toString());
                    strRelease = StringBuilderCache.release(sb3);
                    this.LIZLLL.LIZLLL(1, -413, strRelease, this.LJJIL);
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Invalid exposure: ");
                sb4.append(i);
                this.LIZLLL.LIZLLL(1, -415, StringBuilderCache.release(sb4), this.LJJIL);
                return false;
            }
        } else {
            Camera camera = this.LJJIL;
            if (camera != null && this.LJJIZ != null && this.LIZJ) {
                i2 = -414;
                strRelease = "Unsupported exposure compensation!";
            } else {
                strRelease = "setExposureCompensation ： Camera is null.";
                this.LIZLLL.LIZLLL(1, -439, "setExposureCompensation ： Camera is null.", camera);
            }
            this.LIZLLL.LIZLLL(1, i2, strRelease, this.LJJIL);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("setExposureCompensation failed: ");
        sb5.append(strRelease);
        C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb5));
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJI(final int i) throws InterruptedException {
        String strRelease;
        int i2;
        String str;
        int i3;
        Handler handler;
        int i4 = 0;
        if (this.LJJIL == null) {
            C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -439. Reason: mCameraDevice is null");
            C1766350vxO.LIZIZ("TECamera1", "switchFlashMode failed: Camera is not ready!");
            this.LIZLLL.LIZLLL(1, -439, "switchFlashMode failed: Camera is not ready!", this.LJJIL);
            InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
            if (i != 0) {
                i4 = 1;
            }
            interfaceC1768760w1H.LJFF(i4, "switchFlashMode failed: Camera is not ready!");
            return;
        }
        if (this.LJJJJLL != 0 && System.currentTimeMillis() - this.LJJJJLL < 200 && (handler = this.LJ) != null) {
            handler.postDelayed(new Runnable() { // from class: X.0w17
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LJI(i);
                }
            }, 200L);
            return;
        }
        this.LJJJJZI = false;
        try {
            Camera.Parameters parameters = this.LJJIL.getParameters();
            this.LJJIZ = parameters;
            List<String> supportedFlashModes = parameters.getSupportedFlashModes();
            if (supportedFlashModes != null) {
                if (i == 0) {
                    str = "off";
                } else if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                str = "red-eye";
                            }
                        } else {
                            str = "auto";
                        }
                    } else {
                        str = "torch";
                    }
                } else {
                    str = "on";
                    this.LJJJJZI = true;
                }
                if (supportedFlashModes.contains(str)) {
                    InterfaceC1768760w1H interfaceC1768760w1H2 = this.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("camera1 will change flash mode ");
                    sb.append(str);
                    interfaceC1768760w1H2.LJI(104, 0, StringBuilderCache.release(sb), null);
                    this.LJJIZ.setFlashMode(str);
                    this.LJJIL.setParameters(this.LJJIZ);
                    if ("off".equalsIgnoreCase(str) && this.LIZIZ.f8346J.getBoolean("enableSwitchFlashSleepToTakeEffect")) {
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "switchFlashMode", "java/lang/InterruptedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    InterfaceC1768760w1H interfaceC1768760w1H3 = this.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("camera1 did change flash mode ");
                    sb2.append(str);
                    interfaceC1768760w1H3.LJI(105, 0, StringBuilderCache.release(sb2), null);
                    InterfaceC1768760w1H interfaceC1768760w1H4 = this.LIZLLL;
                    if (i == 0) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    interfaceC1768760w1H4.LJ(i3, "torch success");
                    return;
                }
            }
            if (supportedFlashModes == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Camera does not support flash mode: ");
                sb3.append(i);
                strRelease = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Camera does not support flash mode: ");
                sb4.append(i);
                sb4.append("support list: ");
                sb4.append(supportedFlashModes.toString());
                strRelease = StringBuilderCache.release(sb4);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -419. Reason: not support flash mode ");
            sb5.append(i);
            C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb5));
            C1766350vxO.LIZIZ("TECamera1", strRelease);
            this.LIZLLL.LIZLLL(1, -419, strRelease, this.LJJIL);
            InterfaceC1768760w1H interfaceC1768760w1H5 = this.LIZLLL;
            if (i == 0) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            interfaceC1768760w1H5.LJFF(i2, strRelease);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.TECamera1", "switchFlashMode", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -419. Reason: ");
            sb6.append(e2);
            C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Switch flash mode failed: ");
            sb7.append(e2.toString());
            String strRelease2 = StringBuilderCache.release(sb7);
            C1766350vxO.LIZIZ("TECamera1", strRelease2);
            this.LIZLLL.LIZLLL(1, -418, strRelease2, this.LJJIL);
            InterfaceC1768760w1H interfaceC1768760w1H6 = this.LIZLLL;
            if (i != 0) {
                i4 = 1;
            }
            interfaceC1768760w1H6.LJFF(i4, strRelease2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(final com.ss.android.ttvecamera.TEFocusSettings r22) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768680w19.LJIIJJI(com.ss.android.ttvecamera.TEFocusSettings):void");
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int close(Object obj) {
        Handler handler;
        C1768300w0X.LIZ("TECamera1-close");
        this.LJJJJZI = false;
        C1766350vxO.LIZLLL("TECamera1", "Camera close start...");
        if (this.LJJIL != null) {
            if (this.LIZJ) {
                try {
                    if (this.LIZIZ.H2) {
                        if (i0() == 2) {
                            if (this.LJJIZ == null) {
                                this.LJJIZ = this.LJJIL.getParameters();
                            }
                            this.LJJIZ.setFlashMode("off");
                            this.LJJIL.setParameters(this.LJJIZ);
                        }
                    } else {
                        C1766350vxO.LIZLLL("TECamera1", "Camera close torch...");
                        Camera.Parameters parameters = this.LJJIL.getParameters();
                        this.LJJIZ = parameters;
                        parameters.setFlashMode("off");
                        this.LJJIL.setParameters(this.LJJIZ);
                    }
                    C1766350vxO.LIZLLL("TECamera1", "Camera stopPreview...");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.LJJIL.stopPreview();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C1766350vxO.LIZLLL("TECamera1", "Camera stopPreview end...");
                    this.LJJIII = 0;
                    TECameraSettings tECameraSettings = this.LIZIZ;
                    if (tECameraSettings != null && (handler = this.LJ) != null && tECameraSettings.mEnableMonitorRuntimeInfo) {
                        QmiHandler.removeCallbacks2(handler, this.LJJIJLIJ);
                    }
                    C1767520vzH.LIZ(jCurrentTimeMillis2, "te_record_camera1_stop_preview_cost");
                    if (this.LJI.LJ() == 1) {
                        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.LJI.LJFF(), null, null);
                    } else if (this.LJI.LJ() == 4) {
                        this.LJJIL.setPreviewCallbackWithBuffer(null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "clo", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Close camera failed: ");
                    sb.append(e.getMessage());
                    C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb));
                }
                this.LIZJ = false;
            }
            try {
                this.LJJIL.setErrorCallback(null);
                LJLJI(108, "will close camera1");
                C1769020w1h.LIZ(obj, this.LJJIL);
                LJLJI(109, "did close camera1");
                LIZJ(109, 0, "did close camera1");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.TECamera1", "clo", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Camera release failed: ");
                sb2.append(e2.getMessage());
                C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb2));
                LIZJ(109, -442, "did close camera1");
            }
            this.LJJJJLI.set(false);
            this.LJJIL = null;
            C1766350vxO.LIZLLL("TECamera1", "Camera closed end!");
            this.LIZLLL.LJIIIZ(1, this, this.LJJIL);
        }
        this.LJIJ = null;
        C1768300w0X.LIZIZ();
        return 0;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJLL(int i, int i2) {
        TECameraSettings tECameraSettings = this.LIZIZ;
        tECameraSettings.F = true;
        TEFrameSizei tEFrameSizei = tECameraSettings.w;
        tEFrameSizei.a = i;
        tEFrameSizei.b = i2;
        stopCapture();
        startCapture();
    }

    @Override // X.InterfaceC1767730vzc
    public final TEFrameSizei LJJJJZI(float f, TEFrameSizei tEFrameSizei) {
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "getBestPreviewSize: Camera is not opened!");
            return null;
        }
        if (this.LJJIZ == null) {
            this.LJJIZ = camera.getParameters();
        }
        if (tEFrameSizei != null) {
            return C1766340vxN.LIZIZ(LJJLL(), tEFrameSizei, this.LIZIZ.l4);
        }
        return C1766340vxN.LIZJ(f, LJJLL());
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIJ(float f, final InterfaceC1768770w1I interfaceC1768770w1I) {
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -439. Reason: mCameraDevice is null");
            C1766350vxO.LIZIZ("TECamera1", "startZoom : Camera is null!");
            this.LIZLLL.LIZLLL(1, -439, "startZoom : Camera is null!", this.LJJIL);
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            this.LJJIZ = parameters;
            if (!parameters.isZoomSupported() && !this.LJJIZ.isSmoothZoomSupported()) {
                C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -421. Reason: camera is not support zoom");
                C1766350vxO.LIZIZ("TECamera1", "Camera is not support zoom!");
                this.LIZLLL.LIZLLL(1, -421, "Camera is not support zoom!", this.LJJIL);
                return;
            }
            int iMin = (int) Math.min(this.LJJIZ.getMaxZoom(), f);
            if (this.LJJIZ.isSmoothZoomSupported() && interfaceC1768770w1I != null && interfaceC1768770w1I.enableSmooth()) {
                this.LJJIL.startSmoothZoom(iMin);
                this.LJJIL.setZoomChangeListener(new Camera.OnZoomChangeListener() { // from class: X.0w1J
                    @Override // android.hardware.Camera.OnZoomChangeListener
                    public final void onZoomChange(int i, boolean z, Camera camera2) {
                        InterfaceC1768770w1I interfaceC1768770w1I2 = interfaceC1768770w1I;
                        if (interfaceC1768770w1I2 != null) {
                            interfaceC1768770w1I2.onChange(1, i, z);
                        }
                    }
                });
                return;
            }
            this.LJJIZ.setZoom(iMin);
            this.LJJIL.setParameters(this.LJJIZ);
            if (interfaceC1768770w1I != null) {
                interfaceC1768770w1I.onChange(1, iMin, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "startZoom", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: ");
            sb.append(e);
            C1766350vxO.LIZIZ("TECamera1", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Start zoom failed : ");
            sb2.append(e.toString());
            String strRelease = StringBuilderCache.release(sb2);
            C1766350vxO.LIZIZ("TECamera1", strRelease);
            this.LIZLLL.LIZLLL(1, -420, strRelease, this.LJJIL);
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJJI(float f, InterfaceC1768770w1I interfaceC1768770w1I) {
        if (this.LJJJJJ != null && this.LJJIL != null) {
            float f2 = this.LJJJJJL * f;
            this.LJJJJJL = f2;
            try {
                if (f2 < r3.get(0).intValue()) {
                    this.LJJJJJL = this.LJJJJJ.get(0).intValue();
                }
                float f3 = this.LJJJJJL;
                List<Integer> list = this.LJJJJJ;
                if (f3 > list.get(list.size() - 1).intValue()) {
                    List<Integer> list2 = this.LJJJJJ;
                    this.LJJJJJL = list2.get(list2.size() - 1).intValue();
                }
                Camera.Parameters parameters = this.LJJIL.getParameters();
                if (parameters != null && parameters.isZoomSupported()) {
                    int iLJLLILLLL = LJLLILLLL((int) this.LJJJJJL);
                    if (parameters.getZoom() != iLJLLILLLL) {
                        parameters.setZoom(iLJLLILLLL);
                        this.LJJIL.setParameters(parameters);
                        if (interfaceC1768770w1I != null) {
                            interfaceC1768770w1I.onChange(1, this.LJJJJJ.get(iLJLLILLLL).intValue() / 100.0f, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: SET_ZOOM. Code: -420. Reason: getParameters is null");
                C1766350vxO.LIZIZ("TECamera1", "setZoom failed for getParameters null");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "zoomV2", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZIZ("TECamera1", "[VE_UI_TEST]Failed event: SET_ZOOM. Code: -420. Reason: " + e);
                C1766350vxO.LIZIZ("TECamera1", "setZoom failed, " + e.getMessage());
            }
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJLIIL(InterfaceC1768770w1I interfaceC1768770w1I, boolean z) {
        if (interfaceC1768770w1I == null) {
            C1766350vxO.LIZIZ("TECamera1", "ZoomCallback is null, do nothing!");
            return;
        }
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "queryZoomAbility : Camera is null!");
            this.LIZLLL.LIZLLL(1, -439, "queryZoomAbility : Camera is null!", this.LJJIL);
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            this.LJIIJJI = parameters.getMaxZoom();
            if (z) {
                interfaceC1768770w1I.onZoomSupport(1, parameters.isZoomSupported(), parameters.isSmoothZoomSupported(), this.LJJJJJ.get((int) r0).intValue() / 100.0f, parameters.getZoomRatios());
            } else {
                interfaceC1768770w1I.onZoomSupport(1, parameters.isZoomSupported(), parameters.isSmoothZoomSupported(), parameters.getMaxZoom(), parameters.getZoomRatios());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "qzoabi1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Query zoom ability failed : ");
            sb.append(e.toString());
            String strRelease = StringBuilderCache.release(sb);
            C1766350vxO.LIZIZ("TECamera1", strRelease);
            this.LIZLLL.LIZLLL(1, -420, strRelease, this.LJJIL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0114 A[Catch: RuntimeException -> 0x01fa, TryCatch #1 {RuntimeException -> 0x01fa, blocks: (B:3:0x002b, B:5:0x0031, B:7:0x0039, B:8:0x0051, B:10:0x0058, B:12:0x005c, B:14:0x0060, B:15:0x006c, B:24:0x00d9, B:26:0x00dd, B:28:0x00e1, B:29:0x00ea, B:31:0x0114, B:32:0x011a, B:33:0x014c, B:34:0x015e, B:36:0x0162, B:38:0x016b, B:39:0x0170, B:16:0x006d, B:17:0x00a0, B:19:0x00a4, B:21:0x00d0, B:22:0x00d4), top: B:69:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014c A[Catch: RuntimeException -> 0x01fa, TryCatch #1 {RuntimeException -> 0x01fa, blocks: (B:3:0x002b, B:5:0x0031, B:7:0x0039, B:8:0x0051, B:10:0x0058, B:12:0x005c, B:14:0x0060, B:15:0x006c, B:24:0x00d9, B:26:0x00dd, B:28:0x00e1, B:29:0x00ea, B:31:0x0114, B:32:0x011a, B:33:0x014c, B:34:0x015e, B:36:0x0162, B:38:0x016b, B:39:0x0170, B:16:0x006d, B:17:0x00a0, B:19:0x00a4, B:21:0x00d0, B:22:0x00d4), top: B:69:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d2  */
    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJL(com.ss.android.ttvecamera.TECameraSettings r16, java.lang.Object r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768680w19.LJJL(com.ss.android.ttvecamera.TECameraSettings, java.lang.Object):int");
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJIJIIJI(int i, int i2, final InterfaceC1768430w0k interfaceC1768430w0k) {
        Camera camera = this.LJJIL;
        if (camera == null) {
            C1766350vxO.LIZIZ("TECamera1", "takePicture : camera is null");
            this.LIZLLL.LIZLLL(1, -439, "takePicture : camera is null", this.LJJIL);
            if (interfaceC1768430w0k != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("takePicture : camera is null");
                sb.append(", errorCode=");
                sb.append(-1000);
                interfaceC1768430w0k.LIZ(new Exception(StringBuilderCache.release(sb)));
                return;
            }
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            this.LJJIZ = parameters;
            if (parameters.getPictureSize().width != i || this.LJJIZ.getPictureSize().height != i2) {
                TEFrameSizei tEFrameSizeiLJIIJ = C1766340vxN.LJIIJ(LJLL(this.LJJIZ.getSupportedPictureSizes()), this.LIZIZ.v, new TEFrameSizei(i, i2));
                this.LJJIZ.setPictureSize(tEFrameSizeiLJIIJ.a, tEFrameSizeiLJIIJ.b);
                if (LJLJLLL(this.LJJIZ)) {
                    this.LJJIZ.setPictureFormat(17);
                } else {
                    this.LJJIZ.setPictureFormat(256);
                    this.LJJIZ.setJpegQuality(100);
                }
                this.LJJIL.setParameters(this.LJJIZ);
            }
            this.LIZJ = false;
            this.LJJIL.takePicture(null, null, new Camera.PictureCallback() { // from class: X.0w1D
                @Override // android.hardware.Camera.PictureCallback
                public final void onPictureTaken(byte[] bArr, Camera camera2) {
                    int i3;
                    if (interfaceC1768430w0k != null) {
                        int pictureFormat = this.LIZIZ.LJJIZ.getPictureFormat();
                        Camera.Size pictureSize = this.LIZIZ.LJJIZ.getPictureSize();
                        int i4 = pictureSize.width;
                        int i5 = pictureSize.height;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("take picture format: ");
                        sb2.append(pictureFormat);
                        sb2.append(", w: ");
                        sb2.append(i4);
                        sb2.append(", h: ");
                        sb2.append(i5);
                        C1766350vxO.LIZLLL("TECamera1", StringBuilderCache.release(sb2));
                        TECameraFrame.ETEPixelFormat eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG;
                        if (this.LIZIZ.LJIIIIZZ == 1) {
                            i3 = 270;
                        } else {
                            i3 = 90;
                        }
                        if (pictureFormat == 17) {
                            eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21;
                        }
                        interfaceC1768430w0k.LIZIZ(new TECameraFrame(bArr, eTEPixelFormat, i4, i5, i3, 0), this.LIZIZ);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera1", "takePicture", "java/lang/Exception", ProfileManager.VERSION);
            C1767360vz1.LIZ(e);
            if (interfaceC1768430w0k != null) {
                interfaceC1768430w0k.LIZ(AbstractC1768600w11.LJLJJI(-1000, e));
            }
        }
    }

    public C1768680w19(Context context, InterfaceC1768760w1H interfaceC1768760w1H, Handler handler, InterfaceC1766290vxI interfaceC1766290vxI) {
        super(context, interfaceC1768760w1H, handler, interfaceC1766290vxI);
        this.LJJJI = "";
        this.LJJJJ = new ArrayList();
        this.LJJJJI = new ArrayList();
        this.LJJJJIZL = new ArrayList();
        this.LJJJJJ = null;
        this.LJJJJJL = 100.0f;
        this.LJJJJL = 0;
        this.LJJJJLI = new AtomicBoolean(false);
        this.LJJJJLL = 0L;
        this.LJJJJZ = 0;
        this.LJJJJZI = false;
        this.LIZIZ = new TECameraSettings(context, 1);
        this.LJJJ = new C1768700w1B();
        this.LJIJ = null;
    }
}
