package X;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Trace;
import android.util.Range;
import android.view.Surface;
import anet.channel.util.ErrorConstant;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.sensor.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.framework.TECameraModeBase;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VEConfigCenter;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0w1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1768800w1L extends AbstractC1768600w11 {
    public final C1768850w1Q LJJIL;
    public volatile int LJJIZ;
    public CameraCharacteristics LJJJ;
    public CameraManager LJJJI;
    public volatile CameraDevice LJJJIL;
    public boolean LJJJJ;
    public TECameraModeBase LJJJJI;
    public C1768930w1Y LJJJJIZL;
    public boolean LJJJJJ;
    public boolean LJJJJJL;
    public List<TEFrameSizei> LJJJJL;
    public List<TEFrameSizei> LJJJJLI;
    public final boolean LJJJJLL;
    public final ConditionVariable LJJJJZ;
    public final AtomicBoolean LJJJJZI;
    public final C1768870w1S LJJJLIIL;

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJI() {
        return true;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final boolean LJJIJLIJ() {
        return true;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJLIL(InterfaceC1768770w1I interfaceC1768770w1I) {
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int getCameraType() {
        return 2;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final JSONObject LJJJZ() {
        return this.LJIJJ;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int LJIILL() {
        this.LJJJJI.LJJJJJ();
        return 0;
    }

    public final boolean LJLJLLL() {
        if (this.LJJJIL != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int stopRecording() {
        this.LJJJJI.LJJJJJL();
        return 0;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int[] LJLIIL() {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase == null) {
            return null;
        }
        return tECameraModeBase.LJIJJ();
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int i0() {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase == null) {
            return -1;
        }
        return tECameraModeBase.LJJII();
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJIJIIJIL() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2;
        C1766350vxO.LIZLLL("TECamera2", "clearResourceBeforeRestartWhenCameraErr");
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null && (pthreadHandlerThreadV2 = tECameraModeBase.LJJIIZ) != null) {
            pthreadHandlerThreadV2.quitSafely();
            tECameraModeBase.LJJIIZ = null;
            tECameraModeBase.LJJIIJZLJL = null;
            C1766350vxO.LIZLLL("TECameraModeBase", "releaseCameraThread");
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int[] LJJLIIIJLJLI() {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase == null) {
            C1766350vxO.LIZIZ("TECamera2", "get picture size failed, no mode...");
            return null;
        }
        return tECameraModeBase.LJJIIJ();
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJLJ() {
        if (!LJLJLLL()) {
            C1766350vxO.LIZIZ("TECamera2", "Device is not ready.");
            return;
        }
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null) {
            tECameraModeBase.LIZJ();
        }
    }

    public void LJLZ() {
        C1766350vxO.LIZ("TECamera2", "create TEImage2Mode");
        this.LJJJJI = new C1768810w1M(this, this.LJFF, this.LJJJI, this.LJ);
    }

    public void LJZ() {
        C1766350vxO.LIZ("TECamera2", "create TEVideo2Mode");
        this.LJJJJI = new C1768820w1N(this, this.LJFF, this.LJJJI, this.LJ);
    }

    public final void LL() {
        if (this.LIZIZ.n) {
            this.LJJJJZ.open();
            C1766350vxO.LIZLLL("TECamera2", "open camera-operation lock");
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final boolean LIZIZ() {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZLLL("TECamera2", "isSupportedExposureCompensation...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setExposureCompensation operation.");
            return false;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && tECameraModeBase.LIZ != null) {
            return this.LIZIZ.M.LIZ();
        }
        C1766350vxO.LIZIZ("TECamera2", "isSupportedExposureCompensation : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -413, "isSupportedExposureCompensation : camera is null.", this.LJJJIL);
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIIIZZ() {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ == 1) {
            C1766350vxO.LIZ("TECamera2", "Camera is opening, ignore cancelAutoFocus operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null) {
                tECameraModeBase.LJFF.LJI(-100, -100, "rollbackNormalSessionRequest : param is null.", tECameraModeBase.LJIIIZ);
                return;
            } else {
                tECameraModeBase.LJIIIIZZ.LJIIIIZZ();
                return;
            }
        }
        C1766350vxO.LIZIZ("TECamera2", "cancelFocus : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "cancelFocus : camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public List<TEFrameSizei> LJJIFFI() {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null && tECameraModeBase.LIZ != null) {
            if (this.LJJJJLI == null) {
                this.LJJJJLI = C1766340vxN.LJFF(tECameraModeBase.LJJ(256, null));
            }
            return this.LJJJJLI;
        }
        C1766350vxO.LIZIZ("TECamera2", "getSupportedPictureSizes: camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getSupportedPictureSizes: camera is null.", this.LJJJIL);
        return null;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public List<TEFrameSizei> LJJLL() {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null && tECameraModeBase.LIZ != null) {
            if (this.LJJJJL == null) {
                this.LJJJJL = C1766340vxN.LJFF(tECameraModeBase.LJJI());
            }
            return this.LJJJJL;
        }
        C1766350vxO.LIZIZ("TECamera2", "getSupportedPreviewSizes: camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getSupportedPreviewSizes: camera is null.", this.LJJJIL);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLL() {
        /*
            r4 = this;
            com.ss.android.ttvecamera.TECameraSettings r3 = r4.LIZIZ
            boolean r0 = r3.L1
            if (r0 == 0) goto L2a
            int r1 = r3.b
            r0 = 2
            if (r1 != r0) goto L2a
            int r0 = r3.H
            r2 = 1
            if (r0 == 0) goto L12
            if (r0 != r2) goto L2a
        L12:
            X.0w1Q r1 = r4.LJJIL
            com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r4.LJJJJI
            android.hardware.camera2.CameraCharacteristics r0 = r0.LIZ
            r1.getClass()
            boolean r0 = X.C1768850w1Q.LJII(r0, r2)
            if (r0 == 0) goto L2a
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L2a
        L27:
            r3.L1 = r2
            return
        L2a:
            r2 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768800w1L.LJLLLL():void");
    }

    public final void LLFF() {
        if (this.LIZIZ.n) {
            this.LJJJJZ.close();
            C1766350vxO.LIZLLL("TECamera2", "block camera-operation start...");
            boolean zBlock = this.LJJJJZ.block(1000L);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("block camera-operation end...result = ");
            sb.append(zBlock);
            C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int[] getPreviewFps() {
        CaptureRequest.Builder builder;
        Range range;
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase == null || (builder = tECameraModeBase.LIZJ) == null || (range = (Range) builder.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE)) == null) {
            return null;
        }
        return new int[]{((Integer) range.getLower()).intValue(), ((Integer) range.getUpper()).intValue()};
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void stopCapture() {
        C1766350vxO.LIZLLL("TECamera2", "stopCapture...");
        if (!LJLJLLL()) {
            C1766350vxO.LIZIZ("TECamera2", "Device is not ready.");
            return;
        }
        if (this.LJJIZ != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopCapture, invalid state: ");
            sb.append(this.LJJIZ);
            C1766350vxO.LIZIZ("TECamera2", StringBuilderCache.release(sb));
        }
        C1768300w0X.LIZ("TECamera2-stopCapture");
        LJLLJ();
        C1768300w0X.LIZIZ();
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJ() {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ == 1) {
            C1766350vxO.LIZ("TECamera2", "Camera is opening, ignore cancelAutoFocus operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            CaptureRequest.Builder builder = tECameraModeBase.LIZJ;
            if (builder == null) {
                tECameraModeBase.LJFF.LIZLLL(tECameraModeBase.LJII.b, -100, "rollbackNormalSessionRequest : param is null.", tECameraModeBase.LJIIIZ);
                return;
            } else {
                tECameraModeBase.LJIIIIZZ.LIZ(builder);
                tECameraModeBase.LJJLI(tECameraModeBase.LIZLLL, tECameraModeBase.LIZJ);
                return;
            }
        }
        C1766350vxO.LIZIZ("TECamera2", "enableCaf : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "enableCaf : camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int LJJII() {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZ("TECamera2", "getISO...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setISO operation.");
            return -1;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null || tECameraModeBase.LIZLLL == null) {
                tECameraModeBase.LJFF.LJI(-430, -430, "Capture Session is null", tECameraModeBase.LJIIIZ);
            }
            return tECameraModeBase.LJJIIJ;
        }
        C1766350vxO.LJ("TECamera2", "getISO : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getISO : camera is null.", this.LJJJIL);
        return -1;
    }

    @Override // X.InterfaceC1767730vzc
    public final float[] LJJIII() {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZ("TECamera2", "getVFOV...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LIZ("TECamera2", "Camera is opening, ignore getVFOV operation.");
            return new float[]{-2.0f, -2.0f};
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            return tECameraModeBase.LJJIFFI();
        }
        C1766350vxO.LIZIZ("TECamera2", "getFOV : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getFOV : camera is null.", this.LJJJIL);
        return new float[]{-2.0f, -2.0f};
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJIZ() {
        TECameraModeBase tECameraModeBase;
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && tECameraModeBase.LIZ != null) {
            if (this.LJJIL == null) {
                C1766350vxO.LIZIZ("TECamera2", "DeviceProxy is null!");
                this.LIZLLL.LIZLLL(this.LIZIZ.b, -441, "isHDR10BitSupported: DeviceProxy is null!", this.LJJJIL);
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ.b);
            sb.append("_");
            sb.append(this.LIZIZ.d);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isHDR10BitSupported key = ");
            sb2.append(strRelease);
            C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb2));
            BaseBundle baseBundle = (BaseBundle) ((HashMap) this.LJIIZILJ).get(strRelease);
            if (baseBundle == null) {
                return false;
            }
            return baseBundle.getBoolean("camera_hdr_10_bit_supported", false);
        }
        C1766350vxO.LJ("TECamera2", "Query HDR info failed, you must open camera first.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "Query HDR info failed, you must open camera first.", this.LJJJIL);
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final float LJJLI() {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ == 1) {
            C1766350vxO.LIZ("TECamera2", "Camera is opening, ignore getManualFocusAbility operation.");
            return -1.0f;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null || tECameraModeBase.LIZLLL == null) {
                tECameraModeBase.LJFF.LJI(-435, -435, "Capture Session is null", tECameraModeBase.LJIIIZ);
            }
            if (tECameraModeBase.LIZ.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE) != null) {
                float fFloatValue = ((Float) tECameraModeBase.LIZ.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE)).floatValue();
                if (fFloatValue >= 0.0f) {
                    return fFloatValue;
                }
            }
            tECameraModeBase.LJFF.LJI(-435, -435, "can not get manual focus ability", tECameraModeBase.LJIIIZ);
            return -1.0f;
        }
        C1766350vxO.LIZIZ("TECamera2", "getManualFocusAbility : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getManualFocusAbility : camera is null.", this.LJJJIL);
        return -1.0f;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJLIIIJL() {
        TECameraModeBase tECameraModeBase;
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && tECameraModeBase.LIZ != null) {
            if (this.LJJIL == null) {
                C1766350vxO.LIZIZ("TECamera2", "DeviceProxy is null!");
                this.LIZLLL.LIZLLL(this.LIZIZ.b, -417, "isTorchSupported: DeviceProxy is null!", this.LJJJIL);
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ.b);
            sb.append("_");
            sb.append(this.LIZIZ.d);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isTorchSupported key = ");
            sb2.append(strRelease);
            C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb2));
            BaseBundle baseBundle = (BaseBundle) ((HashMap) this.LJIIZILJ).get(strRelease);
            if (baseBundle == null) {
                return false;
            }
            return baseBundle.getBoolean("camera_torch_supported", false);
        }
        C1766350vxO.LJ("TECamera2", "Query torch info failed, you must open camera first.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "Query torch info failed, you must open camera first.", this.LJJJIL);
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final float[] LJJLIIIJLLLLLLLZ() {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZ("TECamera2", "getApertureRange...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore getApertureRange operation.");
            return new float[]{-1.0f, -1.0f};
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            return tECameraModeBase.LJIJI();
        }
        C1766350vxO.LJ("TECamera2", "getApertureRange : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getApertureRange : camera is null.", this.LJJJIL);
        return new float[]{-1.0f, -1.0f};
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int[] LJJLIL() {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZ("TECamera2", "getISORange...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setWhileBalance operation.");
            return new int[]{-1, -1};
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            return tECameraModeBase.LJJIII();
        }
        C1766350vxO.LJ("TECamera2", "setWhileBalance : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setWhileBalance : camera is null.", this.LJJJIL);
        return new int[]{-1, -1};
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJLI() {
        TECameraModeBase tECameraModeBase;
        CameraCharacteristics cameraCharacteristics;
        C1766350vxO.LIZLLL("TECamera2", "isAutoExposureLockSupported...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore isAutoExposureLockSupported operation.");
            return false;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && (cameraCharacteristics = tECameraModeBase.LIZ) != null) {
            Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        C1766350vxO.LIZIZ("TECamera2", "isAutoExposureLockSupported : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "isAutoExposureLockSupported : camera is null.", this.LJJJIL);
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final long[] LJLIIIL() {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZ("TECamera2", "getShutterTimeRange...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore getShutterTimeRange operation.");
            return new long[]{-1, -1};
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            return tECameraModeBase.LJJIIJZLJL();
        }
        C1766350vxO.LJ("TECamera2", "getShutterTimeRange : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getShutterTimeRange : camera is null.", this.LJJJIL);
        return new long[]{-1, -1};
    }

    public final void LJLLJ() {
        Handler handler;
        if (this.LJJJJI == null) {
            this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "_stopCapture : mode is null", this.LJJJIL);
            return;
        }
        try {
            C1768300w0X.LIZ("TECamera2-_stopCapture-closePreviewSession");
            this.LJJJJI.LJIIL();
            C1768300w0X.LIZIZ();
            this.LJJIII = 0;
            this.LJJIFFI = 0L;
            TECameraSettings tECameraSettings = this.LIZIZ;
            if (tECameraSettings != null && (handler = this.LJ) != null && tECameraSettings.mEnableMonitorRuntimeInfo) {
                QmiHandler.removeCallbacks2(handler, this.LJJIJLIJ);
            }
            this.LIZLLL.LIZJ("TECamera2 preview stoped", this.LJJJIL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2", "_stopCapture", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LJFF("TECamera2", "_stopCapture exception occurred.", e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_stopCapture error occurred, err msg: ");
            sb.append(e.getMessage());
            this.LIZLLL.LIZLLL(this.LIZIZ.b, -425, StringBuilderCache.release(sb), this.LJJJIL);
        }
    }

    public boolean LJZL() {
        String strLJ;
        boolean z;
        if (this.LIZIZ.T2) {
            Context context = this.LJFF;
            synchronized (C1768890w1U.class) {
                Map<String, Object> map = C1768890w1U.LIZ;
                if (((HashMap) map).containsKey("CAMERA_2_WIDE_ID")) {
                    strLJ = (String) ((HashMap) map).get("CAMERA_2_WIDE_ID");
                } else {
                    try {
                        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
                        strLJ = C1768890w1U.LJ(C1768890w1U.LIZIZ(cameraManager), cameraManager);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ttv2.TECameraProp", "getWideAngleIDInternal", "java/lang/Throwable", ProfileManager.VERSION);
                        C1766350vxO.LIZJ("TECameraProb", "exception occurs when getWideAngleID", th);
                        strLJ = "0";
                    }
                    ((HashMap) C1768890w1U.LIZ).put("CAMERA_2_WIDE_ID", strLJ);
                }
                z = !"0".equals(strLJ);
            }
            return z;
        }
        C1768850w1Q c1768850w1Q = this.LJJIL;
        if (c1768850w1Q != null && c1768850w1Q.LJIIIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void destroy() {
        Sensor sensor;
        super.destroy();
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null) {
            C1766350vxO.LIZLLL("TECameraModeBase", "removeFocusSettings");
            AbstractC1769010w1g abstractC1769010w1g = tECameraModeBase.LJIIIIZZ;
            if (abstractC1769010w1g != null) {
                abstractC1769010w1g.LIZIZ = null;
                tECameraModeBase.LJJII = null;
            }
        }
        C1768930w1Y c1768930w1Y = this.LJJJJIZL;
        if (c1768930w1Y != null) {
            Cert certLJLJJLL = LJLJJLL(TECameraSettings.TECameraPrivacyCertType.UNREGISTER_SENSOR);
            C1766350vxO.LIZLLL("Gyro", "destroy sensor, Cert: " + certLJLJJLL);
            c1768930w1Y.LJ.clear();
            c1768930w1Y.LIZ();
            SensorManager sensorManager = c1768930w1Y.LIZ;
            if (sensorManager != null && (sensor = c1768930w1Y.LIZIZ) != null) {
                try {
                    SensorEntry.unregisterListener(sensorManager, c1768930w1Y.LJFF, sensor, certLJLJJLL);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.focusmanager.Gyro", "des", "java/lang/Exception", ProfileManager.VERSION);
                    C1766350vxO.LJFF("Gyro", "sensorManager unregister listener exception occurred.", e);
                }
            }
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJLIIIJJI() throws CameraAccessException {
        TECameraModeBase tECameraModeBase;
        OutputConfiguration outputConfiguration;
        OutputConfiguration outputConfiguration2;
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            C1766350vxO.LIZLLL("TECameraModeBase", "updateSurface");
            TECameraProviderManager tECameraProviderManager = tECameraModeBase.LJI.LJI;
            if (tECameraProviderManager != null && tECameraProviderManager.LIZLLL() != null && tECameraModeBase.LIZLLL != null) {
                Surface surfaceLJ = tECameraProviderManager.LIZLLL().LJ();
                if (surfaceLJ == null) {
                    C1766350vxO.LIZ("TECameraModeBase", "surface is null");
                    return;
                }
                int i = C1767850vzo.LIZ[tECameraProviderManager.LIZLLL().LJFF().ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 28 && (outputConfiguration2 = tECameraModeBase.LJJJJI) != null && tECameraModeBase.LJJJJIZL) {
                        outputConfiguration2.removeSurface(surfaceLJ);
                        tECameraModeBase.LJJJJIZL = false;
                    }
                    tECameraModeBase.LIZJ.addTarget(tECameraProviderManager.LIZLLL().LIZJ());
                    tECameraModeBase.LIZJ.removeTarget(surfaceLJ);
                    tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
                    tECameraProviderManager.LIZLLL().LJIJI();
                    return;
                }
                if (Build.VERSION.SDK_INT >= 28 && (outputConfiguration = tECameraModeBase.LJJJJI) != null) {
                    outputConfiguration.addSurface(surfaceLJ);
                    try {
                        tECameraModeBase.LIZLLL.updateOutputConfiguration(tECameraModeBase.LJJJJI);
                        tECameraModeBase.LJJJJIZL = true;
                    } catch (CameraAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "updateSurface", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                tECameraModeBase.LIZJ.addTarget(surfaceLJ);
                tECameraModeBase.LIZJ.removeTarget(tECameraProviderManager.LIZLLL().LIZJ());
                tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
                return;
            }
            C1766350vxO.LIZ("TECameraModeBase", "providerManager or provider or camera session is null");
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "updateSurface, device is not readt or mode is null...");
    }

    @Override // X.AbstractC1768600w11
    public final int LJLJL() {
        int iIntValue;
        CameraCharacteristics cameraCharacteristics;
        int iLJIIJJI = this.LJIIJ;
        if (iLJIIJJI < 0) {
            iLJIIJJI = C1766340vxN.LJIIJJI(this.LJFF);
        }
        this.LJII = this.LJIIIIZZ;
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null && (cameraCharacteristics = tECameraModeBase.LIZ) != null) {
            iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        } else {
            iIntValue = this.LIZIZ.e;
        }
        if (this.LJII == 1) {
            int i = (iIntValue + iLJIIJJI) % 360;
            this.LJIIIZ = i;
            this.LJIIIZ = ((360 - i) + 180) % 360;
        } else {
            this.LJIIIZ = ((iIntValue - iLJIIJJI) + 360) % 360;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mDeviceRotation = ");
        sb.append(this.LJIIJ);
        sb.append(", mFacing = ");
        sb.append(this.LJII);
        sb.append(", degrees = ");
        sb.append(iLJIIJJI);
        sb.append(", senserOrientation = ");
        sb.append(iIntValue);
        sb.append(", mCameraSettings.mRotation = ");
        sb.append(this.LIZIZ.e);
        sb.append(", mCameraSettings: ");
        sb.append(this.LIZIZ.hashCode());
        C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
        return this.LJIIIZ;
    }

    public final void LJLLILLLL() {
        int i;
        C1768300w0X.LIZ("VECamera-TECamera2-_startCapture");
        if (this.LJJJJI == null) {
            this.LJIIL = 0;
            this.LIZLLL.LIZ(this.LIZIZ.b, -439, "_startCapture : mode is null", this.LJJJIL);
            return;
        }
        try {
            C1766350vxO.LIZLLL("TECamera2", "CAMERA_COST camera2 system startPreview start");
            int iLJJJJIZL = this.LJJJJI.LJJJJIZL();
            C1766350vxO.LIZLLL("TECamera2", "CAMERA_COST camera2 system startPreview end");
            if (iLJJJJIZL != 0) {
                LL();
                this.LIZLLL.LIZ(this.LIZIZ.b, iLJJJJIZL, "_startCapture : something wrong", this.LJJJIL);
            }
            C1768300w0X.LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2", "_startCapture", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof CameraAccessException) {
                i = -410;
            } else if (e instanceof IllegalArgumentException) {
                i = -402;
            } else if (e instanceof IllegalStateException) {
                i = -409;
            } else {
                i = -425;
            }
            LL();
            C1766350vxO.LJFF("TECamera2", "_startCapture exception occurred.", e);
            C1767360vz1.LIZ(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_startCapture error occurred, err msg: ");
            sb.append(e.getMessage());
            this.LIZLLL.LIZ(this.LIZIZ.b, i, StringBuilderCache.release(sb), this.LJJJIL);
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void startCapture() {
        super.startCapture();
        if (this.LJJJJI == null) {
            this.LJIIL = 0;
            this.LIZLLL.LIZ(this.LIZIZ.b, -439, "startCapture : mode is null", this.LJJJIL);
            return;
        }
        C1766350vxO.LIZLLL("TECamera2", "CAMERA_COST camera2 startCapture start");
        C1768300w0X.LIZ("VECamera-TECamera2-startCapture");
        C1766350vxO.LIZ("TECamera2", "startCapture...");
        if (LJLJLLL() && this.LJI != null) {
            if (this.LJJIZ != 2 && this.LJJIZ != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startCapture, invalid state: ");
                sb.append(this.LJJIZ);
                C1766350vxO.LIZIZ("TECamera2", StringBuilderCache.release(sb));
                return;
            }
            try {
                this.LIZIZ.e = LJLJL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Camera rotation = ");
                sb2.append(this.LIZIZ.e);
                C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2", "stcap", "java/lang/Exception", ProfileManager.VERSION);
                C1767360vz1.LIZ(e);
                LJLLI(this.LJIJ);
                InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
                if (interfaceC1768760w1H != null) {
                    interfaceC1768760w1H.LJII(this.LIZIZ.b, -425, this, this.LJJJIL);
                }
            }
            int i = this.LIZIZ.H;
            if (i != 0 ? i != 1 || (this.LJJJJI instanceof C1768810w1M) : (this.LJJJJI instanceof C1768820w1N)) {
                LJLLILLLL();
                C1768300w0X.LIZIZ();
                if (C1768300w0X.LIZ && Build.VERSION.SDK_INT >= 29) {
                    Trace.beginAsyncSection("VECamera-TECamera2-camera-frame", 2);
                }
                C1766350vxO.LIZLLL("TECamera2", "CAMERA_COST camera2 startCapture end");
                return;
            }
            LJLLL(i);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startCapture failed, _isDeviceReady() = ");
        sb3.append(LJLJLLL());
        sb3.append(", mProviderMgr = ");
        sb3.append(this.LJI);
        C1766350vxO.LIZIZ("TECamera2", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105 A[EDGE_INSN: B:45:0x0105->B:43:0x0105 BREAK  A[LOOP:1: B:22:0x0092->B:42:0x0102], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4 A[EDGE_INSN: B:47:0x00e4->B:37:0x00e4 BREAK  A[LOOP:2: B:33:0x00db->B:41:0x00ff], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // X.AbstractC1768600w11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LJLJJL() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768800w1L.LJLJJL():android.os.Bundle");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02af A[Catch: Exception -> 0x0425, CameraAccessException -> 0x04fd, LOOP:3: B:100:0x02ad->B:101:0x02af, LOOP_END, TryCatch #11 {Exception -> 0x0425, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:105:0x02e7, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:116:0x033e), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02e7 A[Catch: Exception -> 0x0425, CameraAccessException -> 0x04fd, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0425, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:105:0x02e7, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:116:0x033e), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0303 A[Catch: Exception -> 0x0425, CameraAccessException -> 0x04fd, TRY_ENTER, TryCatch #11 {Exception -> 0x0425, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:105:0x02e7, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:116:0x033e), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x030a A[Catch: Exception -> 0x0425, CameraAccessException -> 0x04fd, LOOP:5: B:111:0x0308->B:112:0x030a, LOOP_END, TryCatch #11 {Exception -> 0x0425, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:105:0x02e7, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:116:0x033e), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x033e A[Catch: Exception -> 0x0425, CameraAccessException -> 0x04fd, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0425, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:105:0x02e7, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:116:0x033e), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x035a A[Catch: Exception -> 0x0428, CameraAccessException -> 0x04fd, TryCatch #10 {Exception -> 0x0428, blocks: (B:103:0x02d7, B:106:0x02ef, B:114:0x032e, B:117:0x0346, B:119:0x035a, B:121:0x035d, B:123:0x0361), top: B:266:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0361 A[Catch: Exception -> 0x0428, CameraAccessException -> 0x04fd, TRY_LEAVE, TryCatch #10 {Exception -> 0x0428, blocks: (B:103:0x02d7, B:106:0x02ef, B:114:0x032e, B:117:0x0346, B:119:0x035a, B:121:0x035d, B:123:0x0361), top: B:266:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0375 A[Catch: Exception -> 0x04fb, CameraAccessException -> 0x04fd, TryCatch #16 {CameraAccessException -> 0x04fd, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:103:0x02d7, B:105:0x02e7, B:106:0x02ef, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:114:0x032e, B:116:0x033e, B:117:0x0346, B:119:0x035a, B:121:0x035d, B:123:0x0361, B:124:0x0364, B:125:0x036a, B:126:0x036f, B:128:0x0375, B:130:0x0384, B:132:0x0387, B:134:0x038b, B:135:0x0393, B:136:0x0398, B:138:0x039e, B:140:0x03a6, B:142:0x03b2, B:144:0x03bc, B:146:0x03d4, B:147:0x03d8, B:149:0x03de, B:150:0x03ec, B:151:0x03f1, B:152:0x03f4, B:195:0x0437, B:197:0x0444, B:199:0x0451, B:200:0x0455, B:202:0x045b, B:203:0x0467, B:205:0x046d, B:207:0x047b, B:210:0x048c, B:215:0x04a0, B:216:0x04a4, B:218:0x04bb, B:219:0x04bd, B:221:0x04c8, B:222:0x04cd, B:224:0x04d8, B:225:0x04dc, B:227:0x04e2, B:229:0x04f3, B:228:0x04ec), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x039e A[Catch: Exception -> 0x04fb, CameraAccessException -> 0x04fd, TryCatch #16 {CameraAccessException -> 0x04fd, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:103:0x02d7, B:105:0x02e7, B:106:0x02ef, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:114:0x032e, B:116:0x033e, B:117:0x0346, B:119:0x035a, B:121:0x035d, B:123:0x0361, B:124:0x0364, B:125:0x036a, B:126:0x036f, B:128:0x0375, B:130:0x0384, B:132:0x0387, B:134:0x038b, B:135:0x0393, B:136:0x0398, B:138:0x039e, B:140:0x03a6, B:142:0x03b2, B:144:0x03bc, B:146:0x03d4, B:147:0x03d8, B:149:0x03de, B:150:0x03ec, B:151:0x03f1, B:152:0x03f4, B:195:0x0437, B:197:0x0444, B:199:0x0451, B:200:0x0455, B:202:0x045b, B:203:0x0467, B:205:0x046d, B:207:0x047b, B:210:0x048c, B:215:0x04a0, B:216:0x04a4, B:218:0x04bb, B:219:0x04bd, B:221:0x04c8, B:222:0x04cd, B:224:0x04d8, B:225:0x04dc, B:227:0x04e2, B:229:0x04f3, B:228:0x04ec), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03b2 A[Catch: Exception -> 0x04fb, CameraAccessException -> 0x04fd, TryCatch #16 {CameraAccessException -> 0x04fd, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:103:0x02d7, B:105:0x02e7, B:106:0x02ef, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:114:0x032e, B:116:0x033e, B:117:0x0346, B:119:0x035a, B:121:0x035d, B:123:0x0361, B:124:0x0364, B:125:0x036a, B:126:0x036f, B:128:0x0375, B:130:0x0384, B:132:0x0387, B:134:0x038b, B:135:0x0393, B:136:0x0398, B:138:0x039e, B:140:0x03a6, B:142:0x03b2, B:144:0x03bc, B:146:0x03d4, B:147:0x03d8, B:149:0x03de, B:150:0x03ec, B:151:0x03f1, B:152:0x03f4, B:195:0x0437, B:197:0x0444, B:199:0x0451, B:200:0x0455, B:202:0x045b, B:203:0x0467, B:205:0x046d, B:207:0x047b, B:210:0x048c, B:215:0x04a0, B:216:0x04a4, B:218:0x04bb, B:219:0x04bd, B:221:0x04c8, B:222:0x04cd, B:224:0x04d8, B:225:0x04dc, B:227:0x04e2, B:229:0x04f3, B:228:0x04ec), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03bc A[Catch: Exception -> 0x04fb, CameraAccessException -> 0x04fd, TryCatch #16 {CameraAccessException -> 0x04fd, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:103:0x02d7, B:105:0x02e7, B:106:0x02ef, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:114:0x032e, B:116:0x033e, B:117:0x0346, B:119:0x035a, B:121:0x035d, B:123:0x0361, B:124:0x0364, B:125:0x036a, B:126:0x036f, B:128:0x0375, B:130:0x0384, B:132:0x0387, B:134:0x038b, B:135:0x0393, B:136:0x0398, B:138:0x039e, B:140:0x03a6, B:142:0x03b2, B:144:0x03bc, B:146:0x03d4, B:147:0x03d8, B:149:0x03de, B:150:0x03ec, B:151:0x03f1, B:152:0x03f4, B:195:0x0437, B:197:0x0444, B:199:0x0451, B:200:0x0455, B:202:0x045b, B:203:0x0467, B:205:0x046d, B:207:0x047b, B:210:0x048c, B:215:0x04a0, B:216:0x04a4, B:218:0x04bb, B:219:0x04bd, B:221:0x04c8, B:222:0x04cd, B:224:0x04d8, B:225:0x04dc, B:227:0x04e2, B:229:0x04f3, B:228:0x04ec), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0444 A[Catch: Exception -> 0x04fb, CameraAccessException -> 0x04fd, TryCatch #16 {CameraAccessException -> 0x04fd, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:103:0x02d7, B:105:0x02e7, B:106:0x02ef, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:114:0x032e, B:116:0x033e, B:117:0x0346, B:119:0x035a, B:121:0x035d, B:123:0x0361, B:124:0x0364, B:125:0x036a, B:126:0x036f, B:128:0x0375, B:130:0x0384, B:132:0x0387, B:134:0x038b, B:135:0x0393, B:136:0x0398, B:138:0x039e, B:140:0x03a6, B:142:0x03b2, B:144:0x03bc, B:146:0x03d4, B:147:0x03d8, B:149:0x03de, B:150:0x03ec, B:151:0x03f1, B:152:0x03f4, B:195:0x0437, B:197:0x0444, B:199:0x0451, B:200:0x0455, B:202:0x045b, B:203:0x0467, B:205:0x046d, B:207:0x047b, B:210:0x048c, B:215:0x04a0, B:216:0x04a4, B:218:0x04bb, B:219:0x04bd, B:221:0x04c8, B:222:0x04cd, B:224:0x04d8, B:225:0x04dc, B:227:0x04e2, B:229:0x04f3, B:228:0x04ec), top: B:268:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3 A[Catch: Exception -> 0x0503, CameraAccessException -> 0x0529, TRY_ENTER, TRY_LEAVE, TryCatch #4 {CameraAccessException -> 0x0529, blocks: (B:8:0x0029, B:11:0x0038, B:16:0x0061, B:18:0x0075, B:20:0x0082, B:17:0x006c, B:23:0x00a3, B:30:0x00d1), top: B:260:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa A[Catch: CameraAccessException -> 0x04ff, Exception -> 0x0501, TRY_ENTER, TryCatch #17 {CameraAccessException -> 0x04ff, blocks: (B:9:0x002b, B:21:0x0098, B:25:0x00b0, B:28:0x00c4, B:33:0x00e0, B:31:0x00d8, B:24:0x00aa), top: B:271:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x02d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0215 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4 A[Catch: CameraAccessException -> 0x04ff, Exception -> 0x0501, TryCatch #17 {CameraAccessException -> 0x04ff, blocks: (B:9:0x002b, B:21:0x0098, B:25:0x00b0, B:28:0x00c4, B:33:0x00e0, B:31:0x00d8, B:24:0x00aa), top: B:271:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b3 A[Catch: Exception -> 0x0404, CameraAccessException -> 0x0422, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CameraAccessException -> 0x0422, blocks: (B:50:0x0159, B:52:0x0168, B:53:0x0175, B:55:0x017d, B:56:0x0186, B:58:0x018e, B:59:0x0198, B:61:0x019e, B:64:0x01b3, B:67:0x01c2, B:73:0x01d3), top: B:258:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b8 A[Catch: Exception -> 0x042b, CameraAccessException -> 0x042e, TRY_ENTER, TryCatch #27 {CameraAccessException -> 0x042e, Exception -> 0x042b, blocks: (B:62:0x01ad, B:65:0x01b8), top: B:277:0x01ad }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0223 A[Catch: Exception -> 0x040d, CameraAccessException -> 0x0410, TRY_ENTER, TRY_LEAVE, TryCatch #23 {CameraAccessException -> 0x0410, Exception -> 0x040d, blocks: (B:77:0x01fa, B:78:0x0210, B:81:0x0223), top: B:285:0x01fa }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024a A[Catch: Exception -> 0x0419, CameraAccessException -> 0x041c, TRY_ENTER, TryCatch #28 {CameraAccessException -> 0x041c, Exception -> 0x0419, blocks: (B:79:0x0215, B:82:0x022b, B:86:0x024a, B:87:0x024e, B:89:0x0254), top: B:275:0x0215 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028c A[Catch: Exception -> 0x0425, CameraAccessException -> 0x04fd, TryCatch #11 {Exception -> 0x0425, blocks: (B:90:0x0263, B:91:0x0279, B:92:0x027e, B:94:0x028c, B:95:0x0294, B:97:0x02a8, B:99:0x02ab, B:101:0x02af, B:102:0x02d2, B:105:0x02e7, B:108:0x0303, B:110:0x0306, B:112:0x030a, B:113:0x0329, B:116:0x033e), top: B:268:0x0263 }] */
    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ() throws org.json.JSONException, android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 1468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768800w1L.LJJJ():void");
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJLIIIJ(long j) {
        return this.LIZIZ.b4.contains(Long.valueOf(j));
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJIL(int i) {
        super.LJJJIL(i);
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase == null) {
            C1766350vxO.LIZIZ("TECamera2", "set scene failed, no mode...");
        } else {
            tECameraModeBase.LJJJIL(i);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJLILLLLZI(boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleTorch: ");
        sb.append(z);
        C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb));
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        LJI(i);
    }

    public final C1768930w1Y LJZI(boolean z) {
        if (z && this.LJJJJLL && this.LJJJJIZL == null) {
            this.LJJJJIZL = new C1768930w1Y(this.LJFF);
            C1766350vxO.LIZLLL("TECamera2", "init gyro when focus at point");
        }
        return this.LJJJJIZL;
    }

    public static int LJLLLLLL(CameraAccessException cameraAccessException) {
        int reason = cameraAccessException.getReason();
        if (reason != 1) {
            if (reason != 2) {
                if (reason != 3) {
                    if (reason != 4 && reason != 5) {
                        return -401;
                    }
                    return -406;
                }
                return -410;
            }
            return -409;
        }
        return -408;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJII(int i) {
        if (this.LJJIZ != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchCameraMode， invalid state: ");
            sb.append(this.LJJIZ);
            C1766350vxO.LJ("TECamera2", StringBuilderCache.release(sb));
            return;
        }
        LJLLL(i);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJIIZILJ(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        BaseBundle baseBundle = (BaseBundle) ((HashMap) this.LJIIZILJ).get(this.LIZIZ.K);
        for (String str : bundle.keySet()) {
            if (C1767300vyv.LIZ(bundle.get(str), str) && "support_light_soft".equalsIgnoreCase(str)) {
                baseBundle.putBoolean("support_light_soft", bundle.getBoolean("support_light_soft"));
            }
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJJL(C1767830vzm c1767830vzm) {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ == 1) {
            C1766350vxO.LIZ("TECamera2", "Camera is opening, ignore takePicture operation.");
            return;
        }
        if (this.LJJIZ == 2) {
            C1766350vxO.LIZ("TECamera2", "Camera is opened, ignore takePicture operation.");
        } else if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            tECameraModeBase.LJJJJZI(c1767830vzm, this.LJIIIIZZ);
        } else {
            C1766350vxO.LIZIZ("TECamera2", "takePicture : camera is null.");
            this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "takePicture : camera is null.", this.LJJJIL);
        }
    }

    public final void LLF(int i) {
        if (this.LJJIZ == i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No need update state: ");
            sb.append(i);
            C1766350vxO.LJ("TECamera2", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[updateSessionState]: ");
        sb2.append(this.LJJIZ);
        sb2.append(" -> ");
        sb2.append(i);
        C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb2));
        this.LJJIZ = i;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int close(Object obj) {
        C1766350vxO.LIZLLL("TECamera2", "close...");
        if (this.LJJIZ == 1) {
            if (this.LJJJJJL) {
                this.LJJJJJ = true;
                return -114;
            }
            return -114;
        }
        LJLLI(obj);
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null) {
            tECameraModeBase.LJIIJJI();
            return 0;
        }
        return 0;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJIIJJI(TEFocusSettings tEFocusSettings) {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZ("TECamera2", "setFocusAreas...");
        if (this.LJJIZ != 3) {
            C1766350vxO.LJ("TECamera2", "Camera is not previewing, ignore setFocusAreas operation.");
            tEFocusSettings.LJIIJJI.LIZ(0, this.LIZIZ.d, "Camera is not previewing, ignore setFocusAreas operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            int iLJIJ = tECameraModeBase.LJIJ(tEFocusSettings);
            if (iLJIJ != 0) {
                C1766350vxO.LIZIZ("TECamera2", "focusAtPoint : something wrong.");
                this.LIZLLL.LJI(-411, iLJIJ, "focusAtPoint : something wrong.", this.LJJJIL);
                return;
            }
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "focusAtPoint : camera is null.");
        tEFocusSettings.LJIIJJI.LIZ(-439, this.LIZIZ.d, "focusAtPoint : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "focusAtPoint : camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJIJL(Cert cert) {
        AtomicBoolean atomicBoolean;
        C1766350vxO.LIZLLL("TECamera2", "force close camera: " + this.LJJJIL + ", facing=" + this.LJII);
        if (this.LJJJIL != null) {
            try {
                CameraDevice cameraDevice = this.LJJJIL;
                if (this.LIZIZ.H3 > 0) {
                    atomicBoolean = this.LJJJJZI;
                } else {
                    atomicBoolean = null;
                }
                C1768990w1e.LIZ(cert, cameraDevice, atomicBoolean);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2", "forceCloseCamera", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZJ("TECamera2", "Exception occur:", e);
            }
            this.LJJJIL = null;
        }
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJLZIJ(boolean z) {
        TECameraModeBase tECameraModeBase;
        C1766350vxO.LIZLLL("TECamera2", "setAutoFocusLock...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setAutoFocusLock operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && tECameraModeBase.LIZ != null) {
            if (tECameraModeBase.LIZJ != null && tECameraModeBase.LIZLLL != null) {
                try {
                    tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "setAutoFocusLock", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    tECameraModeBase.LJFF.LJI(-434, -434, e.toString(), tECameraModeBase.LJIIIZ);
                    return;
                }
            }
            tECameraModeBase.LJFF.LIZLLL(tECameraModeBase.LJII.b, -100, "setAutoFocusLock : Capture Session is null", tECameraModeBase.LJIIIZ);
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "setAutoFocusLock : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setAutoFocusLock : camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJZ(boolean z) {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase == null) {
            C1766350vxO.LIZIZ("TECamera2", "enableMulticamZoom failed, mode is null...");
            return;
        }
        if (!z && tECameraModeBase.LJIIZILJ != 1.0f) {
            tECameraModeBase.LJIIZILJ = 1.0f;
            if (Build.VERSION.SDK_INT >= 30) {
                if (tECameraModeBase.LIZJ != null && tECameraModeBase.LIZLLL != null) {
                    tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(tECameraModeBase.LJIIZILJ));
                    C1769190w1y c1769190w1yLJJJZ = tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
                    if (!c1769190w1yLJJJZ.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: ");
                        sb.append(c1769190w1yLJJJZ.LIZIZ);
                        C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb));
                        tECameraModeBase.LJFF.LJI(-420, -420, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase.LJIIIZ);
                        return;
                    }
                } else {
                    tECameraModeBase.LJFF.LIZLLL(tECameraModeBase.LJII.b, -100, "enableMulticamZoom : Capture Session is null", tECameraModeBase.LJIIIZ);
                    return;
                }
            }
            tECameraModeBase.LJIJJ = tECameraModeBase.LJ();
        }
        tECameraModeBase.LJJIZ = z;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJZZI(TEFrameRateRange tEFrameRateRange) {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ != 3) {
            C1766350vxO.LIZIZ("TECamera2", "[VE_UI_TEST]Failed event: setPreviewFpsRangeWhenRunning. Code: -439. Reason: session is not running");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid state, state = ");
            sb.append(this.LJJIZ);
            this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, StringBuilderCache.release(sb), this.LJJJIL);
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            C1768850w1Q c1768850w1Q = tECameraModeBase.LIZIZ;
            CameraCharacteristics cameraCharacteristics = tECameraModeBase.LIZ;
            int i = tEFrameRateRange.a;
            int i2 = tEFrameRateRange.b;
            int i3 = tECameraModeBase.LJII.d;
            c1768850w1Q.getClass();
            TEFrameRateRange tEFrameRateRangeLIZJ = C1768850w1Q.LIZJ(cameraCharacteristics, i, i2, 3, i3);
            tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, new Range(Integer.valueOf(tEFrameRateRangeLIZJ.a), Integer.valueOf(tEFrameRateRangeLIZJ.b)));
            tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "[VE_UI_TEST]Failed event: setPreviewFpsRangeWhenRunning. Code: -439. Reason: camera is null");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setPreviewFpsRangeWhenRunning : Camera is null.", this.LJJJIL);
    }

    public final void LJLLL(int i) {
        TECameraSettings tECameraSettings;
        String str;
        C1766350vxO.LIZLLL("TECamera2", "_switchCameraMode");
        if (this.LJJJJI == null) {
            return;
        }
        LJLLJ();
        if (i == 0) {
            LJZ();
            this.LJJJJI.LJIJJLI = this.LJIILIIL;
        } else if (i == 1) {
            LJLZ();
            TECameraModeBase tECameraModeBase = this.LJJJJI;
            tECameraModeBase.LJIJJLI = this.LJIILIIL;
            tECameraModeBase.LJIL = this.LJIILJJIL;
            tECameraModeBase.LJJ = this.LJIILL;
        }
        if (this.LIZIZ.n) {
            this.LJJJJI.LJIJJLI();
        }
        try {
            TECameraSettings tECameraSettings2 = this.LIZIZ;
            tECameraSettings2.K = LLD(tECameraSettings2.d);
            tECameraSettings = this.LIZIZ;
            str = tECameraSettings.K;
        } catch (CameraAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2", "_switchCameraMode", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (str == null) {
            return;
        }
        if (this.LJJJJI.LJJIJIIJI(tECameraSettings.I, str) != 0) {
            return;
        }
        this.LJJJJI.LJJIZ(this.LJJJIL);
        LJLLILLLL();
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJI(int i) {
        TECameraModeBase tECameraModeBase;
        if (i == 2 && !LJJLIIIJL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchFlashMode not support torch, just return facing = ");
            sb.append(this.LIZIZ.K);
            C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("switchFlashMode: ");
        sb2.append(i);
        C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb2));
        int i2 = 0;
        if (this.LJJIZ == 1) {
            TECameraModeBase tECameraModeBase2 = this.LJJJJI;
            if (tECameraModeBase2 != null && ((tECameraModeBase2 instanceof C1768810w1M) || (tECameraModeBase2 instanceof C1768820w1N))) {
                tECameraModeBase2.LJJJLZIJ(i);
                return;
            }
            C1766350vxO.LIZIZ("TECamera2", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -439. Reason: camera is opening, ignore toggleTorch operation");
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore toggleTorch operation.");
            InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
            if (i != 0) {
                i2 = 1;
            }
            interfaceC1768760w1H.LJFF(i2, "Camera is opening, ignore toggleTorch operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            tECameraModeBase.LJJJJLI(i);
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -439. Reason: camera is null");
        C1766350vxO.LIZIZ("TECamera2", "switch flash mode  failed, you must open camera first.");
        InterfaceC1768760w1H interfaceC1768760w1H2 = this.LIZLLL;
        if (i != 0) {
            i2 = 1;
        }
        interfaceC1768760w1H2.LJFF(i2, "switch flash mode  failed, you must open camera first.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "switch flash mode  failed, you must open camera first.", this.LJJJIL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1767730vzc
    public final void LJIJ(String str) {
        TECameraModeBase tECameraModeBase;
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setWhileBalance: ");
        sb.append(str);
        C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb));
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setWhileBalance operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null || tECameraModeBase.LIZLLL == null) {
                tECameraModeBase.LJFF.LJI(-424, -424, "Capture Session is null", tECameraModeBase.LJIIIZ);
            }
            if (((HashMap) tECameraModeBase.LJJJJJ).get(str) == null) {
                iIntValue = 1;
            } else {
                iIntValue = ((Integer) ((HashMap) tECameraModeBase.LJJJJJ).get(str)).intValue();
            }
            if (!Arrays.asList(tECameraModeBase.LIZ.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES)).contains(Integer.valueOf(iIntValue))) {
                tECameraModeBase.LJFF.LJI(-424, -424, "invalid white balance", tECameraModeBase.LJIIIZ);
                return;
            }
            C1769190w1y c1769190w1yLJJJZ = tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
            if (c1769190w1yLJJJZ.LIZ) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setWhiteBalance exception: ");
            sb2.append(c1769190w1yLJJJZ.LIZIZ);
            C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
            tECameraModeBase.LJFF.LJI(-424, -424, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase.LJIIIZ);
            return;
        }
        C1766350vxO.LJ("TECamera2", "setWhileBalance : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setWhileBalance : camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJIJI(float f) {
        TECameraModeBase tECameraModeBase;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAperture : ");
        sb.append(f);
        C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb));
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setAperture operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null || tECameraModeBase.LIZLLL == null) {
                tECameraModeBase.LJFF.LJI(-432, -432, "Capture Session is null", tECameraModeBase.LJIIIZ);
            }
            if (tECameraModeBase.LJIJI().length == 1 && !Arrays.asList(tECameraModeBase.LJIJI()).contains(Float.valueOf(f))) {
                tECameraModeBase.LJFF.LJI(-432, -432, "invalid aperture", tECameraModeBase.LJIIIZ);
                return;
            }
            if (!((Integer) tECameraModeBase.LIZJ.get(CaptureRequest.CONTROL_AE_MODE)).equals(0)) {
                tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 0);
            }
            if (!((Integer) tECameraModeBase.LIZJ.get(CaptureRequest.CONTROL_MODE)).equals(0)) {
                tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_MODE, 0);
            }
            tECameraModeBase.LIZJ.set(CaptureRequest.LENS_APERTURE, Float.valueOf(f));
            C1769190w1y c1769190w1yLJJJZ = tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
            if (c1769190w1yLJJJZ.LIZ) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setAperture exception: ");
            sb2.append(c1769190w1yLJJJZ.LIZIZ);
            C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
            tECameraModeBase.LJFF.LJI(-432, -432, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase.LJIIIZ);
            return;
        }
        C1766350vxO.LJ("TECamera2", "setAperture : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setAperture : camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJIJJLI(float f) {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ == 1) {
            C1766350vxO.LIZ("TECamera2", "Camera is opening, ignore setManualFocusDistance operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null || tECameraModeBase.LIZLLL == null) {
                tECameraModeBase.LJFF.LJI(-436, -436, "Capture Session is null", tECameraModeBase.LJIIIZ);
            }
            if (f < 0.0f) {
                tECameraModeBase.LJFF.LJI(-436, -436, "invalid distance", tECameraModeBase.LJIIIZ);
                return;
            }
            tECameraModeBase.LIZJ.set(CaptureRequest.LENS_FOCUS_DISTANCE, Float.valueOf(f));
            C1769190w1y c1769190w1yLJJJZ = tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
            if (c1769190w1yLJJJZ.LIZ) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setManualFocusDistance exception: ");
            sb.append(c1769190w1yLJJJZ.LIZIZ);
            C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb));
            tECameraModeBase.LJFF.LJI(-430, -430, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase.LJIIIZ);
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "setManualFocusDistance : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setManualFocusDistance : camera is null.", this.LJJJIL);
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJ(InterfaceC1767470vzC interfaceC1767470vzC) {
        TECameraModeBase tECameraModeBase;
        CameraCharacteristics cameraCharacteristics;
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && (cameraCharacteristics = tECameraModeBase.LIZ) != null) {
            if (this.LJJIL == null) {
                C1766350vxO.LIZIZ("TECamera2", "DeviceProxy is null!");
                this.LIZLLL.LIZLLL(this.LIZIZ.b, -420, "queryShaderZoomStep: DeviceProxy is null!", this.LJJJIL);
                return;
            }
            float fFloatValue = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
            Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            try {
                Float.valueOf(new DecimalFormat("0.00").format(((rect.width() - ((int) (rect.width() / fFloatValue))) / fFloatValue) / rect.width()).trim()).floatValue();
                return;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.har6.TECameraHardware2Proxy", "getShaderZoomStep", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        C1766350vxO.LIZIZ("TECamera2", "queryShaderZoomStep: camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "queryShaderZoomStep: camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJJIZL(long j) {
        TECameraModeBase tECameraModeBase;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setShutterTime : ");
        sb.append(j);
        C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb));
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setShutterTime operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null || tECameraModeBase.LIZLLL == null) {
                tECameraModeBase.LJFF.LJI(-431, -431, "Capture Session is null", tECameraModeBase.LJIIIZ);
            }
            if (j <= tECameraModeBase.LJJIIJZLJL()[1] && j >= tECameraModeBase.LJJIIJZLJL()[0]) {
                if (!((Integer) tECameraModeBase.LIZJ.get(CaptureRequest.CONTROL_AE_MODE)).equals(0)) {
                    tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 0);
                }
                if (!((Integer) tECameraModeBase.LIZJ.get(CaptureRequest.CONTROL_MODE)).equals(0)) {
                    tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_MODE, 0);
                }
                tECameraModeBase.LIZJ.set(CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j));
                C1769190w1y c1769190w1yLJJJZ = tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
                if (!c1769190w1yLJJJZ.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setShutterTime exception: ");
                    sb2.append(c1769190w1yLJJJZ.LIZIZ);
                    C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
                    tECameraModeBase.LJFF.LJI(-431, -431, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase.LJIIIZ);
                    return;
                }
                return;
            }
            tECameraModeBase.LJFF.LJI(-431, -431, "invalid shutter time", tECameraModeBase.LJIIIZ);
            return;
        }
        C1766350vxO.LJ("TECamera2", "setISO : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setISO : camera is null.", this.LJJJIL);
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJLI(boolean z) {
        TECameraModeBase tECameraModeBase;
        CameraCharacteristics cameraCharacteristics;
        C1766350vxO.LIZLLL("TECamera2", "setAutoExposureLock...");
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setAutoExposureLock operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && (cameraCharacteristics = tECameraModeBase.LIZ) != null) {
            Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
            if (bool != null && bool.booleanValue()) {
                TECameraModeBase tECameraModeBase2 = this.LJJJJI;
                if (tECameraModeBase2.LIZJ != null && tECameraModeBase2.LIZLLL != null) {
                    try {
                        tECameraModeBase2.LIZJ.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.valueOf(z));
                        tECameraModeBase2.LJJJZ(tECameraModeBase2.LIZJ);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "setAutoExposureLock", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        tECameraModeBase2.LJFF.LJI(-427, -427, e.toString(), tECameraModeBase2.LJIIIZ);
                        return;
                    }
                }
                tECameraModeBase2.LJFF.LIZLLL(tECameraModeBase2.LJII.b, -100, "setExposureCompensation : Capture Session is null", tECameraModeBase2.LJIIIZ);
                return;
            }
            C1766350vxO.LJ("TECamera2", "Current camera doesn't support auto exposure lock.");
            this.LIZLLL.LJI(-426, -426, "Current camera doesn't support auto exposure lock.", this.LJJJIL);
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "setAutoExposureLock : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setAutoExposureLock : camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJJZ(int i) {
        TECameraModeBase tECameraModeBase;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setISO : ");
        sb.append(i);
        C1766350vxO.LIZ("TECamera2", StringBuilderCache.release(sb));
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setISO operation.");
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (tECameraModeBase.LIZJ == null || tECameraModeBase.LIZLLL == null) {
                tECameraModeBase.LJFF.LJI(-430, -430, "Capture Session is null", tECameraModeBase.LJIIIZ);
            }
            if (i <= tECameraModeBase.LJJIII()[1] && i >= tECameraModeBase.LJJIII()[0]) {
                if (!((Integer) tECameraModeBase.LIZJ.get(CaptureRequest.CONTROL_AE_MODE)).equals(0)) {
                    tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 0);
                }
                if (!((Integer) tECameraModeBase.LIZJ.get(CaptureRequest.CONTROL_MODE)).equals(0)) {
                    tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_MODE, 0);
                }
                tECameraModeBase.LIZJ.set(CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(i));
                C1769190w1y c1769190w1yLJJJZ = tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
                if (!c1769190w1yLJJJZ.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setISO exception: ");
                    sb2.append(c1769190w1yLJJJZ.LIZIZ);
                    C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
                    tECameraModeBase.LJFF.LJI(-430, -430, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase.LJIIIZ);
                    return;
                }
                return;
            }
            tECameraModeBase.LJFF.LJI(-430, -430, "invalid iso", tECameraModeBase.LJIIIZ);
            return;
        }
        C1766350vxO.LJ("TECamera2", "setISO : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "setISO : camera is null.", this.LJJJIL);
    }

    public final void LJLLI(Object obj) {
        AtomicBoolean atomicBoolean;
        Handler handler;
        try {
            TECameraModeBase tECameraModeBase = this.LJJJJI;
            tECameraModeBase.LJIJJ = null;
            tECameraModeBase.LJJIJLIJ = 0;
            tECameraModeBase.LJIIL();
            this.LJJIII = 0;
            this.LJJIFFI = 0L;
            TECameraSettings tECameraSettings = this.LIZIZ;
            if (tECameraSettings != null && (handler = this.LJ) != null && tECameraSettings.mEnableMonitorRuntimeInfo) {
                QmiHandler.removeCallbacks2(handler, this.LJJIJLIJ);
            }
            if (this.LJJJIL != null) {
                LJLJI(108, "will close camera2");
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("_reset closeCamera , facing=");
                    sb.append(this.LJII);
                    C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
                    CameraDevice cameraDevice = this.LJJJIL;
                    if (this.LIZIZ.H3 > 0) {
                        atomicBoolean = this.LJJJJZI;
                    } else {
                        atomicBoolean = null;
                    }
                    C1768990w1e.LIZ(obj, cameraDevice, atomicBoolean);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2", "_reset", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("closeCamera err:");
                    sb2.append(e.getMessage());
                    C1766350vxO.LIZIZ("TECamera2", StringBuilderCache.release(sb2));
                }
                LJLJI(109, "did close camera2");
                LIZJ(109, 0, "did close camera2");
                this.LIZLLL.LJIIIZ(2, this, this.LJJJIL);
                this.LJJJIL = null;
            } else {
                LIZJ(109, -443, "did close camera2");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttv2.TECamera2", "_reset", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_reset err:");
            sb3.append(th.getMessage());
            C1766350vxO.LIZIZ("TECamera2", StringBuilderCache.release(sb3));
            LIZJ(109, -442, "did close camera2");
        }
        LLF(0);
        this.LJIJ = null;
        this.LJJJIL = null;
    }

    public int LJLL(Object obj) {
        Handler handlerLJIJJLI;
        int i;
        C1766350vxO.LIZLLL("TECamera2", "CAMERA_COST camera2 system innerOpen start");
        C1768300w0X.LIZ("VECamera-TECamera2-_open");
        CameraManager cameraManager = C1768890w1U.LJ;
        this.LJJJI = cameraManager;
        if (cameraManager == null) {
            this.LJJJI = (CameraManager) this.LJFF.getSystemService("camera");
            if (VEConfigCenter.getInstance().getValue("veabtest_cache_camera_manager", false).booleanValue()) {
                C1768890w1U.LJ = this.LJJJI;
            }
            if (this.LJJJI == null) {
                return ErrorConstant.ERROR_OPEN_CONNECTION_NULL;
            }
        }
        int i2 = this.LIZIZ.H;
        if (i2 == 0) {
            LJZ();
            this.LJJJJI.LJIJJLI = this.LJIILIIL;
        } else if (i2 == 1) {
            LJLZ();
            TECameraModeBase tECameraModeBase = this.LJJJJI;
            tECameraModeBase.LJIJJLI = this.LJIILIIL;
            tECameraModeBase.LJJ = this.LJIILL;
        }
        TECameraModeBase tECameraModeBase2 = this.LJJJJI;
        tECameraModeBase2.LJIL = this.LJIILJJIL;
        if (this.LIZIZ.n) {
            handlerLJIJJLI = tECameraModeBase2.LJIJJLI();
        } else {
            handlerLJIJJLI = this.LJ;
        }
        TECameraSettings tECameraSettings = this.LIZIZ;
        tECameraSettings.K = LLD(tECameraSettings.d);
        TECameraSettings tECameraSettings2 = this.LIZIZ;
        String str = tECameraSettings2.K;
        if (str == null) {
            C1766350vxO.LIZIZ("TECamera2", "Invalid CameraID");
            return -405;
        }
        TECameraModeBase tECameraModeBase3 = this.LJJJJI;
        if (this.LJJJJ) {
            i = tECameraSettings2.I;
        } else {
            i = 0;
        }
        int iLJJIJIIJI = tECameraModeBase3.LJJIJIIJI(i, str);
        if (iLJJIJIIJI != 0) {
            return iLJJIJIIJI;
        }
        LJLLLL();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJLJJL();
        this.LIZLLL.LJI(1, 0, "TECamera2 features are ready", this.LJJJIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update features before open camera, cost time = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
        if (this.LJJJIL != null && this.LIZIZ.k && this.LJJJIL.getId().equals(this.LIZIZ.K)) {
            C1766350vxO.LJ("TECamera2", "Camera opened. Skip open call.");
            return -423;
        }
        if (this.LIZIZ.n) {
            try {
                this.LJJJIL = null;
                C1768990w1e.LIZIZ(obj, this.LJJJI, this.LIZIZ.K, this.LJJJLIIL, handlerLJIJJLI);
                if (this.LJJJIL == null) {
                    LLFF();
                }
            } catch (CameraAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2", "_open", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                int iLJLLLLLL = LJLLLLLL(e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LL();
                return iLJLLLLLL;
            }
        } else {
            try {
                LJLJI(106, "will start camera2");
                C1768990w1e.LIZIZ(obj, this.LJJJI, this.LIZIZ.K, this.LJJJLIIL, handlerLJIJJLI);
            } catch (CameraAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.TECamera2", "_open", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                int iLJLLLLLL2 = LJLLLLLL(e2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return iLJLLLLLL2;
            }
        }
        C1768300w0X.LIZIZ();
        C1766350vxO.LIZLLL("TECamera2", "CAMERA_COST camera2 system innerOpen end");
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean setExposureCompensation(int i) {
        TECameraModeBase tECameraModeBase;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExposureCompensation... value: ");
        sb.append(i);
        C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
        if (this.LJJIZ == 1) {
            C1766350vxO.LJ("TECamera2", "Camera is opening, ignore setExposureCompensation operation.");
            return false;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && tECameraModeBase.LIZ != null) {
            if (!this.LIZIZ.M.LIZ()) {
                C1766350vxO.LJ("TECamera2", "Current camera doesn't support setting exposure compensation.");
                this.LIZLLL.LJI(-414, -414, "Current camera doesn't support setting exposure compensation.", this.LJJJIL);
                return false;
            }
            C632030Oju c632030Oju = this.LIZIZ.M;
            if (i <= c632030Oju.LIZ && i >= c632030Oju.LIZJ) {
                TECameraModeBase tECameraModeBase2 = this.LJJJJI;
                tECameraModeBase2.LJIJI = i;
                if (tECameraModeBase2.LIZJ != null && tECameraModeBase2.LIZLLL != null) {
                    Integer num = (Integer) tECameraModeBase2.LIZJ.get(CaptureRequest.CONTROL_AE_MODE);
                    if (num != null && num.intValue() == 0) {
                        C1766350vxO.LJ("TECameraModeBase", "Can't set exposure compensation when ae mode is off.");
                        return false;
                    }
                    if (tECameraModeBase2.LJII.M.LIZIZ == i) {
                        C1766350vxO.LIZLLL("TECameraModeBase", "setExposureCompensation return, no need to set");
                        return false;
                    }
                    tECameraModeBase2.LIZJ.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i));
                    tECameraModeBase2.LJII.M.LIZIZ = i;
                    C1769190w1y c1769190w1yLJJJZ = tECameraModeBase2.LJJJZ(tECameraModeBase2.LIZJ);
                    if (!c1769190w1yLJJJZ.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setExposureCompensation failed: ");
                        sb2.append(c1769190w1yLJJJZ.LIZIZ);
                        C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
                        tECameraModeBase2.LJFF.LJI(-413, -413, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase2.LJIIIZ);
                    }
                    return c1769190w1yLJJJZ.LIZ;
                }
                tECameraModeBase2.LJFF.LIZLLL(tECameraModeBase2.LJII.b, -413, "setExposureCompensation : Capture Session is null", tECameraModeBase2.LJIIIZ);
                return false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Invalid exposure compensation value: ");
            sb3.append(i);
            sb3.append(", it must between [");
            sb3.append(this.LIZIZ.M.LIZJ);
            sb3.append(", ");
            sb3.append(this.LIZIZ.M.LIZ);
            sb3.append("].");
            String strRelease = StringBuilderCache.release(sb3);
            C1766350vxO.LJ("TECamera2", strRelease);
            this.LIZLLL.LJI(-415, -415, strRelease, this.LJJJIL);
            return false;
        }
        C1766350vxO.LIZIZ("TECamera2", "setExposureCompensation : camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -413, "setExposureCompensation : camera is null.", this.LJJJIL);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0113 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String LLD(int r17) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768800w1L.LLD(int):java.lang.String");
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJLIIIIJ(InterfaceC1768130w0G interfaceC1768130w0G, C1768190w0M c1768190w0M) {
        this.LJJJJI.LJIIIZ(c1768190w0M, this.LJIIIIZZ, interfaceC1768130w0G);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJLL(int i, int i2) {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase == null) {
            C1766350vxO.LIZIZ("TECamera2", "set picture size failed, no mode...");
        } else {
            tECameraModeBase.LJJJI(i, i2);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final TEFrameSizei LJJJJZI(float f, TEFrameSizei tEFrameSizei) {
        TEFrameSizei tEFrameSizeiLIZ;
        if (this.LJJIZ != 0 && this.LJJIZ != 1) {
            List<TEFrameSizei> listLJJLL = LJJLL();
            InterfaceC1768170w0K interfaceC1768170w0K = this.LJIILJJIL;
            if (interfaceC1768170w0K == null || (tEFrameSizeiLIZ = ((C1767810vzk) interfaceC1768170w0K).LIZ(listLJJLL)) == null) {
                if (tEFrameSizei != null) {
                    return C1766340vxN.LIZIZ(listLJJLL, tEFrameSizei, this.LIZIZ.l4);
                }
                return C1766340vxN.LIZJ(f, listLJJLL);
            }
            return tEFrameSizeiLIZ;
        }
        C1766350vxO.LIZIZ("TECamera2", "Camera is not opened, ignore getBestPreviewSize operation.");
        return null;
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJJLIIL(InterfaceC1768770w1I interfaceC1768770w1I, boolean z) {
        TECameraModeBase tECameraModeBase;
        CameraCharacteristics cameraCharacteristics;
        boolean z2;
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null && (cameraCharacteristics = tECameraModeBase.LIZ) != null) {
            if (this.LJJIL == null) {
                C1766350vxO.LIZIZ("TECamera2", "DeviceProxy is null!");
                this.LIZLLL.LIZLLL(this.LIZIZ.b, -420, "queryZoomAbility: DeviceProxy is null!", this.LJJJIL);
                return;
            }
            float fLIZLLL = C1768850w1Q.LIZLLL(cameraCharacteristics, this.LIZIZ.s);
            this.LJIIJJI = fLIZLLL;
            C1768850w1Q c1768850w1Q = this.LJJIL;
            CameraCharacteristics cameraCharacteristics2 = this.LJJJJI.LIZ;
            c1768850w1Q.getClass();
            Range rangeLJI = C1768850w1Q.LJI(cameraCharacteristics2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mMaxZoom: ");
            sb.append(this.LJIIJJI);
            sb.append(", factor = ");
            sb.append(this.LIZIZ.s);
            sb.append(" , minZoom is ");
            sb.append(rangeLJI.getLower());
            C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
            if (interfaceC1768770w1I != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(Integer.valueOf((int) (fLIZLLL * 100.0f)));
                arrayList.add(Integer.valueOf((int) (((Float) rangeLJI.getLower()).floatValue() * 100.0f)));
                int i = this.LIZIZ.b;
                if (fLIZLLL > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                interfaceC1768770w1I.onZoomSupport(i, z2, false, fLIZLLL, arrayList);
                return;
            }
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "queryZoomAbility: camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "queryZoomAbility: camera is null.", this.LJJJIL);
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final int LJJL(TECameraSettings tECameraSettings, Object obj) {
        Object obj2;
        int iLJLLLLLL;
        super.LJJL(tECameraSettings, obj);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open... cameraDevice=");
        if (this.LJJJIL != null) {
            obj2 = this.LJJJIL;
        } else {
            obj2 = "null";
        }
        sb.append(obj2);
        C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
        this.LJIJ = obj;
        this.LIZIZ = tECameraSettings;
        if (this.LJJIZ == 4) {
            LJLLI(obj);
        }
        try {
            LLF(1);
            int iLJLL = LJLL(obj);
            this.LJIIIIZZ = tECameraSettings.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("open: camera face = ");
            sb2.append(this.LJIIIIZZ);
            sb2.append(", deferred surface: ");
            sb2.append(tECameraSettings.L1);
            sb2.append(", ret: ");
            sb2.append(iLJLL);
            C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb2));
            if (iLJLL != 0) {
                LLF(0);
                LJLLI(obj);
                InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
                if (interfaceC1768760w1H != null) {
                    interfaceC1768760w1H.LJII(tECameraSettings.b, iLJLL, this, this.LJJJIL);
                    return -1;
                }
                return -1;
            }
            this.LJJJJJL = tECameraSettings.T;
            C1768300w0X.LIZIZ();
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttv2.TECamera2", "op", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("open: camera face = ");
            sb3.append(this.LJIIIIZZ);
            sb3.append(" failed: ");
            C1766350vxO.LIZJ("TECamera2", StringBuilderCache.release(sb3), th);
            if (th instanceof CameraAccessException) {
                iLJLLLLLL = LJLLLLLL(th);
            } else if (th instanceof IllegalArgumentException) {
                iLJLLLLLL = -405;
            } else if (th instanceof SecurityException) {
                iLJLLLLLL = -408;
            } else {
                iLJLLLLLL = -401;
            }
            LLF(4);
            LJLLI(obj);
            InterfaceC1768760w1H interfaceC1768760w1H2 = this.LIZLLL;
            if (interfaceC1768760w1H2 != null) {
                interfaceC1768760w1H2.LJII(tECameraSettings.b, iLJLLLLLL, this, this.LJJJIL);
            }
            return iLJLLLLLL;
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIJ(float f, InterfaceC1768770w1I interfaceC1768770w1I) {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ != 3) {
            C1766350vxO.LIZIZ("TECamera2", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: session is not running");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid state, state = ");
            sb.append(this.LJJIZ);
            this.LIZLLL.LJI(-420, -420, StringBuilderCache.release(sb), this.LJJJIL);
            return;
        }
        if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            if (Math.abs(tECameraModeBase.LJIIZILJ - f) >= 0.1f) {
                if (tECameraModeBase.LIZIZ != null && tECameraModeBase.LJIILIIL != null && tECameraModeBase.LIZLLL != null && tECameraModeBase.LIZJ != null) {
                    if (Build.VERSION.SDK_INT < 30) {
                        Rect rectLIZLLL = tECameraModeBase.LIZLLL(f);
                        if (rectLIZLLL == null) {
                            C1766350vxO.LIZIZ("TECameraModeBase", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: zoomRect is null");
                            tECameraModeBase.LJFF.LJI(-420, -420, "zoom rect is null.", tECameraModeBase.LJIIIZ);
                            return;
                        }
                        tECameraModeBase.LIZJ.set(CaptureRequest.SCALER_CROP_REGION, rectLIZLLL);
                    } else {
                        Range<Float> range = tECameraModeBase.LJIJ;
                        if (range != null) {
                            Float f2 = (Float) range.getUpper();
                            Float f3 = (Float) tECameraModeBase.LJIJ.getLower();
                            if (Float.compare(f, f2.floatValue()) >= 0) {
                                f = f2.floatValue();
                            } else if (Float.compare(f, f3.floatValue()) < 0) {
                                f = f3.floatValue();
                            }
                        }
                        tECameraModeBase.LIZJ.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f));
                    }
                    C1769190w1y c1769190w1yLJJJZ = tECameraModeBase.LJJJZ(tECameraModeBase.LIZJ);
                    if (!c1769190w1yLJJJZ.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: ");
                        sb2.append(c1769190w1yLJJJZ.LIZIZ);
                        C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
                        tECameraModeBase.LJFF.LJI(-420, -420, c1769190w1yLJJJZ.LIZIZ, tECameraModeBase.LJIIIZ);
                        return;
                    }
                    if (interfaceC1768770w1I != null) {
                        interfaceC1768770w1I.onChange(tECameraModeBase.LJII.b, f, true);
                    }
                    tECameraModeBase.LJIIZILJ();
                    tECameraModeBase.LJIIZILJ = f;
                    return;
                }
                C1766350vxO.LIZIZ("TECameraModeBase", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: camera is null");
                tECameraModeBase.LJFF.LJI(-420, -420, "startZoom : Env is null", tECameraModeBase.LJIIIZ);
                return;
            }
            return;
        }
        C1766350vxO.LIZIZ("TECamera2", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -439. Reason: camera is null");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "startZoom : Camera is null.", this.LJJJIL);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x015a  */
    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(float r14, X.InterfaceC1768770w1I r15) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768800w1L.LJJJJI(float, X.0w1I):void");
    }

    @Override // X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final void LJJIJIIJI(int i, int i2, InterfaceC1768430w0k interfaceC1768430w0k) {
        TECameraModeBase tECameraModeBase;
        if (this.LJJIZ == 1) {
            C1766350vxO.LIZ("TECamera2", "Camera is opening, ignore takePicture operation.");
            return;
        }
        if (this.LJJIZ == 2) {
            C1766350vxO.LIZ("TECamera2", "Camera is opened, ignore takePicture operation.");
        } else if (LJLJLLL() && (tECameraModeBase = this.LJJJJI) != null) {
            tECameraModeBase.LJJJJZ(interfaceC1768430w0k);
        } else {
            C1766350vxO.LIZIZ("TECamera2", "takePicture : camera is null.");
            this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "takePicture : camera is null.", this.LJJJIL);
        }
    }

    public static C1768800w1L create(int i, Context context, InterfaceC1768760w1H interfaceC1768760w1H, Handler handler, InterfaceC1766290vxI interfaceC1766290vxI) {
        return new C1768800w1L(i, context, interfaceC1768760w1H, handler, interfaceC1766290vxI);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0w1S] */
    public C1768800w1L(int i, Context context, InterfaceC1768760w1H interfaceC1768760w1H, Handler handler, InterfaceC1766290vxI interfaceC1766290vxI) {
        super(context, interfaceC1768760w1H, handler, interfaceC1766290vxI);
        this.LJJJJ = true;
        this.LJJJJZ = new ConditionVariable();
        this.LJJJJZI = new AtomicBoolean();
        this.LJJJLIIL = new CameraDevice.StateCallback() { // from class: X.0w1S
            public C1769260w25<CameraDevice> LIZ;
            public AsyncContext _async_context;

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onError(CameraDevice cameraDevice, int i2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(i2);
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
                    extraInfo.setHashTokenValue(-1911103873);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100200, "com/ss/android/ttvecamera/TECamera2$1", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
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

            {
                this.LIZ = new C1769260w25<>(this.LIZIZ);
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onClosed(CameraDevice cameraDevice) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onClosed, CameraDevice:");
                sb.append(cameraDevice);
                C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
            }

            public final void LIZ(final int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError: ");
                sb.append(i2);
                sb.append(" this = ");
                sb.append(this);
                C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
                this.LIZIZ.LL();
                C1769260w25<CameraDevice> c1769260w25 = this.LIZ;
                if (c1769260w25 == null) {
                    C1766350vxO.LIZIZ("TECamera2", "had called onError");
                    return;
                }
                final C1768800w1L c1768800w1L = c1769260w25.LIZ.get();
                if (c1768800w1L == null) {
                    C1766350vxO.LIZIZ("TECamera2", "onError...no camera holder");
                } else {
                    final int i3 = c1768800w1L.LJJIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("StateCallback::onError...");
                    sb2.append(i2);
                    sb2.append(", session code: ");
                    sb2.append(i3);
                    final String strRelease = StringBuilderCache.release(sb2);
                    C1766350vxO.LIZLLL("TECamera2", strRelease);
                    Runnable runnable = new Runnable() { // from class: X.0w1t
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4;
                            C1768800w1L c1768800w1L2 = c1768800w1L;
                            c1768800w1L2.LJLLI(c1768800w1L2.LJIJ);
                            C1768800w1L c1768800w1L3 = c1768800w1L;
                            InterfaceC1768760w1H interfaceC1768760w1H2 = c1768800w1L3.LIZLLL;
                            if (interfaceC1768760w1H2 != null) {
                                if (i3 == 3 && (i4 = i2) == 3) {
                                    interfaceC1768760w1H2.LIZLLL(c1768800w1L3.LIZIZ.b, i4, strRelease, c1768800w1L3.LJJJIL);
                                } else {
                                    interfaceC1768760w1H2.LJII(c1768800w1L3.LIZIZ.b, i2, c1768800w1L3, c1768800w1L3.LJJJIL);
                                }
                            }
                        }
                    };
                    if (c1768800w1L.LIZIZ.n) {
                        c1768800w1L.LJ.post(runnable);
                    } else {
                        runnable.run();
                    }
                    c1768800w1L.LLF(4);
                }
                this.LIZ = null;
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onDisconnected(CameraDevice cameraDevice) {
                C1766350vxO.LIZLLL("TECamera2", "onDisconnected: OpenCameraCallBack");
                this.LIZIZ.LL();
                C1769260w25<CameraDevice> c1769260w25 = this.LIZ;
                if (c1769260w25 != null) {
                    C1766350vxO.LIZIZ("TECamera2", "StateCallback::onDisconnected...");
                    final C1768800w1L c1768800w1L = c1769260w25.LIZ.get();
                    if (c1768800w1L != null) {
                        TECameraSettings tECameraSettings = c1768800w1L.LIZIZ;
                        if (tECameraSettings.y1) {
                            C1766350vxO.LIZIZ("TECamera2", "StateCallback::onDisconnected...ignore reset...");
                            c1768800w1L.LIZIZ.y1 = false;
                            return;
                        }
                        Runnable runnable = new Runnable() { // from class: X.0w1w
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1768800w1L c1768800w1L2 = c1768800w1L;
                                c1768800w1L2.LJLLI(c1768800w1L2.LJIJ);
                                C1768800w1L c1768800w1L3 = c1768800w1L;
                                InterfaceC1768760w1H interfaceC1768760w1H2 = c1768800w1L3.LIZLLL;
                                if (interfaceC1768760w1H2 != null) {
                                    interfaceC1768760w1H2.LIZLLL(c1768800w1L3.LIZIZ.b, -409, "Camera onDisconnected", c1768800w1L3.LJJJIL);
                                }
                            }
                        };
                        if (tECameraSettings.n) {
                            c1768800w1L.LJ.post(runnable);
                        } else {
                            runnable.run();
                        }
                    }
                }
            }

            public final void LIZIZ(CameraDevice cameraDevice) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpened: OpenCameraCallBack, facing=");
                sb.append(this.LIZIZ.LJII);
                sb.append(", cameraDevice=");
                sb.append(cameraDevice);
                C1766350vxO.LIZLLL("TECamera2", StringBuilderCache.release(sb));
                this.LIZIZ.LJLJI(107, "did start camera2");
                this.LIZIZ.LJJJIL = cameraDevice;
                this.LIZIZ.LJJJJI.LJJIZ(cameraDevice);
                this.LIZIZ.LL();
                C1769260w25<CameraDevice> c1769260w25 = this.LIZ;
                AtomicBoolean atomicBoolean = null;
                if (c1769260w25 != null) {
                    C1766350vxO.LIZLLL("TECamera2", "StateCallback::onOpened...");
                    final C1768800w1L c1768800w1L = c1769260w25.LIZ.get();
                    if (c1768800w1L != null) {
                        c1768800w1L.LIZIZ.y1 = false;
                        c1768800w1L.LLF(2);
                        Runnable runnable = new Runnable() { // from class: X.0w1s
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1768800w1L c1768800w1L2 = c1768800w1L;
                                InterfaceC1768760w1H interfaceC1768760w1H2 = c1768800w1L2.LIZLLL;
                                if (interfaceC1768760w1H2 != null) {
                                    interfaceC1768760w1H2.LJII(c1768800w1L2.LIZIZ.b, 0, c1768800w1L2, c1768800w1L2.LJJJIL);
                                } else {
                                    C1766350vxO.LIZIZ("TECamera2", "mCameraEvents is null!");
                                }
                            }
                        };
                        if (c1768800w1L.LIZIZ.n) {
                            c1768800w1L.LJ.post(runnable);
                        } else {
                            runnable.run();
                        }
                        c1768800w1L.LJJJJ = false;
                        C1768800w1L c1768800w1L2 = this.LIZIZ;
                        if (c1768800w1L2.LJJJJJL && c1768800w1L2.LJJJJJ) {
                            try {
                                Object obj = c1768800w1L2.LJIJ;
                                if (c1768800w1L2.LIZIZ.H3 > 0) {
                                    atomicBoolean = c1768800w1L2.LJJJJZI;
                                }
                                C1768990w1e.LIZ(obj, cameraDevice, atomicBoolean);
                                C1766350vxO.LJ("TECamera2", "onOpened: OpenCameraCallBack, but had camera close intent...");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECamera2$1", "com_ss_android_ttvecamera_TECamera2$1_fork_by_transmit_onOpened", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onOpened close camera error err:");
                                sb2.append(e.getMessage());
                                C1766350vxO.LIZIZ("TECamera2", StringBuilderCache.release(sb2));
                            }
                            InterfaceC1768760w1H interfaceC1768760w1H2 = this.LIZIZ.LIZLLL;
                            if (interfaceC1768760w1H2 != null) {
                                interfaceC1768760w1H2.LJIIIZ(2, this.LIZ.LIZ.get(), this.LIZIZ.LJJJIL);
                            }
                            this.LIZIZ.LJJJJJ = false;
                            return;
                        }
                        if (c1768800w1L2.LIZIZ.L1) {
                            try {
                                c1768800w1L2.LJJJJI.LJIILLIIL();
                                return;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.TECamera2$1", "com_ss_android_ttvecamera_TECamera2$1_fork_by_transmit_onOpened", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onOpened: createSessionByDeferredSurface, some bad case occur, close camera! exception msg: ");
                                sb3.append(e2.getMessage());
                                C1766350vxO.LJ("TECamera2", StringBuilderCache.release(sb3));
                                C1768800w1L c1768800w1L3 = this.LIZIZ;
                                c1768800w1L3.LIZIZ.L1 = false;
                                if (c1768800w1L3.LJJIZ != 3) {
                                    this.LIZIZ.startCapture();
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                }
                try {
                    C1768800w1L c1768800w1L4 = this.LIZIZ;
                    Object obj2 = c1768800w1L4.LJIJ;
                    if (c1768800w1L4.LIZIZ.H3 > 0) {
                        atomicBoolean = c1768800w1L4.LJJJJZI;
                    }
                    C1768990w1e.LIZ(obj2, cameraDevice, atomicBoolean);
                    C1766350vxO.LJ("TECamera2", "onOpened: OpenCameraCallBack, some bad case occur, close camera!");
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.ttv2.TECamera2$1", "com_ss_android_ttvecamera_TECamera2$1_fork_by_transmit_onOpened", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onOpened close camera err:");
                    sb4.append(e3.getMessage());
                    C1766350vxO.LIZIZ("TECamera2", StringBuilderCache.release(sb4));
                }
            }
        };
        this.LIZIZ = new TECameraSettings(context, i);
        boolean zBooleanValue = VEConfigCenter.getInstance().getValueIgnoreByteBench("veabtest_delay_init_gyro", false).booleanValue();
        this.LJJJJLL = zBooleanValue;
        if (!zBooleanValue) {
            this.LJJJJIZL = new C1768930w1Y(context);
        } else {
            C1766350vxO.LIZLLL("TECamera2", "not init gyro because delay init");
        }
        this.LJJIL = C1768850w1Q.LIZIZ(i, context);
    }
}
