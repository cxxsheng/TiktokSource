package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TECameraSettings$PictureCallback$CC;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.framework.TECameraModeBase;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import t.TimonTransmit;

/* renamed from: X.0w1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1768810w1M extends TECameraModeBase {
    public static final TEFrameSizei LJLLL = new TEFrameSizei(3840, 2160);
    public static final TEFrameSizei LJLLLL = new TEFrameSizei(3328, 2496);
    public long LJJLIIIJILLIZJL;
    public final HandlerC1768970w1c LJJLIIIJJI;
    public ImageReader LJJLIIIJJIZ;
    public ImageReader LJJLIIIJL;
    public Surface LJJLIIIJLJLI;
    public int LJJLIIIJLLLLLLLZ;
    public final TEFrameSizei LJJLIIJ;
    public long LJJLIL;
    public int LJJLJ;
    public final TotalCaptureResult[] LJJLJLI;
    public TotalCaptureResult LJJLL;
    public volatile boolean LJJZ;
    public volatile long LJJZZI;
    public volatile boolean LJJZZIII;
    public volatile long LJL;
    public List<CaptureRequest.Key<?>> LJLI;
    public int LJLIIIL;
    public final Map<String, Integer> LJLIIL;
    public boolean LJLIL;
    public boolean LJLILLLLZI;
    public boolean LJLJI;
    public boolean LJLJJI;
    public int LJLJJL;
    public int LJLJJLL;
    public long LJLJL;
    public int LJLJLJ;
    public final Map<String, InterfaceC1768430w0k> LJLJLLL;
    public final Map<String, InterfaceC1768130w0G> LJLL;
    public int LJLLI;
    public long LJLLILLLL;
    public final List<Long> LJLLJ;

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJIL() {
        return 4;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJJIJIL() {
        throw null;
    }

    public void LJJLJLI(CaptureResult captureResult) {
    }

    public void LJJLL(CaptureResult captureResult) {
    }

    public void LJLIIL(CaptureRequest.Builder builder) {
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJJJLL() {
        LJJJLZIJ(this.LJJJJL);
        return super.LJJJLL();
    }

    public final boolean LJJLIIJ() {
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings != null && tECameraSettings.h == 4) {
            return true;
        }
        return false;
    }

    public final boolean LJJLIL() {
        if (this.LJII.h == 8) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int[] LJIJJ() {
        ImageReader imageReader = this.LJJLIIIJJIZ;
        if (imageReader == null) {
            return null;
        }
        int width = imageReader.getWidth();
        int height = this.LJJLIIIJJIZ.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        return new int[]{width, height};
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase, X.InterfaceC1769370w2G
    public final int LIZ() {
        CaptureRequest.Builder builder = this.LIZJ;
        if (builder == null) {
            this.LJFF.LIZLLL(this.LJII.b, -100, "rollbackMeteringSessionRequest : param is null.", this.LJIIIZ);
            return -100;
        }
        builder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
        return super.LIZ();
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int[] LJJIIJ() {
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings.o3) {
            TEFrameSizei tEFrameSizei = tECameraSettings.w;
            int[] iArr = {tEFrameSizei.a, tEFrameSizei.b};
            TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
            if (LJJLIL() && tECameraProviderManager != null) {
                AbstractC1768330w0a abstractC1768330w0aLIZLLL = tECameraProviderManager.LIZLLL();
                abstractC1768330w0aLIZLLL.getClass();
                TEFrameSizei tEFrameSizei2 = abstractC1768330w0aLIZLLL.LIZJ;
                TEFrameSizei tEFrameSizei3 = new TEFrameSizei(tEFrameSizei2.a, tEFrameSizei2.b);
                iArr[0] = tEFrameSizei3.a;
                iArr[1] = tEFrameSizei3.b;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPictureSize ");
            sb.append(iArr[0]);
            sb.append("x");
            sb.append(iArr[1]);
            C1765120vvP.LJI("TEImage2Mode", StringBuilderCache.release(sb));
            return iArr;
        }
        ImageReader imageReader = this.LJJLIIIJJIZ;
        if (imageReader == null) {
            C1765120vvP.LJIIIIZZ("TEImage2Mode", "getPictureSize fail reader is null");
            return null;
        }
        return new int[]{imageReader.getWidth(), this.LJJLIIIJJIZ.getHeight()};
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIIJ() throws CameraAccessException {
        int i;
        if (Build.VERSION.SDK_INT >= 28) {
            C1766350vxO.LIZLLL("TEImage2Mode", "checkDeferredSurfaceHasReady, mIsSurfaceReady: " + this.LJJJLIIL + ", outputs: " + ((ArrayList) this.LJJJLZIJ).size());
            if (((ArrayList) this.LJJJLZIJ).isEmpty()) {
                this.LJJJJZI = true;
                C1766350vxO.LJ("TEImage2Mode", "checkDeferredSurfaceHasReady, use real surface");
                return;
            }
            try {
                TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
                if (tECameraProviderManager != null) {
                    if (!this.LJJJLIIL && tECameraProviderManager.LIZJ() != null) {
                        ((OutputConfiguration) ((ArrayList) this.LJJJLZIJ).get(0)).addSurface(this.LJI.LJI.LIZJ());
                        this.LJJJLIIL = true;
                        C1766350vxO.LIZLLL("TEImage2Mode", "checkDeferredSurfaceHasReady, deferred surface has ready");
                    }
                    if (LJJLIIJ()) {
                        if (this.LJJLIIIJLJLI == null && this.LJJLIIIJLLLLLLLZ >= 0) {
                            TEFrameSizei tEFrameSizei = this.LJII.w;
                            LJLIIIL(tEFrameSizei.a, tEFrameSizei.b);
                        }
                        if (this.LJJLIIIJLJLI != null && (i = this.LJJLIIIJLLLLLLLZ) >= 0) {
                            ((OutputConfiguration) ((ArrayList) this.LJJJLZIJ).get(i)).addSurface(this.LJJLIIIJLJLI);
                            this.LJJLIIIJLLLLLLLZ = -1;
                        }
                    }
                }
                if (!this.LJJJJZI && this.LJJJLIIL) {
                    this.LIZLLL.finalizeOutputConfigurations(this.LJJJLZIJ);
                    this.LJJJJZI = true;
                    C1766350vxO.LIZ("TEImage2Mode", "checkDeferredSurfaceHasReady, finalizeOutputConfigurations");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.camera2.TEImage2Mode", "checkDeferredSurfaceHasReady", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIIL() {
        boolean zIsReleased;
        AbstractC1768330w0a abstractC1768330w0a;
        SurfaceTexture surfaceTextureLJII;
        this.LJLIIIL = 0;
        QmiHandler.removeCallbacksAndMessages2(this.LJJLIIIJJI, null);
        TransmitHandler transmitHandler = this.LJJIIJZLJL;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.LJJIJIIJI = 0L;
        this.LJJLIIIJILLIZJL = 0L;
        this.LJLJI = false;
        this.LJLJJL = 0;
        this.LJJJJL = -1;
        this.LJJLL = null;
        this.LJJIL = false;
        ImageReader imageReader = this.LJJLIIIJJIZ;
        if (imageReader != null) {
            imageReader.close();
            this.LJJLIIIJJIZ = null;
        }
        ImageReader imageReader2 = this.LJJLIIIJL;
        if (imageReader2 != null) {
            imageReader2.close();
            this.LJJLIIIJL = null;
        }
        Surface surface = this.LJJLIIIJLJLI;
        if (surface != null && surface.isValid()) {
            this.LJJLIIIJLJLI.release();
            this.LJJLIIIJLJLI = null;
        }
        TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
        if (tECameraProviderManager != null && Build.VERSION.SDK_INT >= 26 && (abstractC1768330w0a = tECameraProviderManager.LIZ) != null && (surfaceTextureLJII = abstractC1768330w0a.LJII()) != null) {
            zIsReleased = surfaceTextureLJII.isReleased();
        } else {
            zIsReleased = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Zsl surfaceTexture isReleased=");
        sb.append(zIsReleased);
        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
        ((ArrayList) this.LJJJLZIJ).clear();
        this.LJJJJZ = false;
        this.LJJJJZI = false;
        Arrays.fill(this.LJJLJLI, (Object) null);
        ((LinkedHashMap) this.LJLJLLL).clear();
        ((LinkedHashMap) this.LJLIIL).clear();
        ((LinkedHashMap) this.LJLL).clear();
        this.LIZJ = null;
        super.LJIIL();
    }

    public final void LJJLIIIJJI() {
        CaptureRequest.Builder builderLJIILJJIL;
        this.LJLJL = System.currentTimeMillis();
        this.LJLIIIL = 0;
        if (this.LJII.j) {
            if (Build.VERSION.SDK_INT >= 26) {
                builderLJIILJJIL = LJIILJJIL(2);
                if (builderLJIILJJIL != null) {
                    builderLJIILJJIL.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
                }
                C1766350vxO.LIZLLL("TEImage2Mode", "captureStillPicture set camera2 capture request enable zsl to true.");
            } else {
                builderLJIILJJIL = LJIILJJIL(5);
                C1766350vxO.LIZLLL("TEImage2Mode", "captureStillPicture use TEMPLATE_ZERO_SHUTTER_LAG to create capture request.");
            }
        } else {
            builderLJIILJJIL = LJIILJJIL(2);
        }
        boolean zLJJLIL = LJJLIL();
        if (builderLJIILJJIL == null) {
            if (!zLJJLIL) {
                LJJLJ(-1001, new Exception("capture build is null"));
            }
        } else {
            if (this.LJJLIIIJJIZ == null) {
                if (!zLJJLIL) {
                    LJJLJ(-1001, new Exception("image reader is null"));
                    return;
                }
                return;
            }
            LJLIIL(builderLJIILJJIL);
            builderLJIILJJIL.addTarget(this.LJJLIIIJJIZ.getSurface());
            LJJJJLL(builderLJIILJJIL);
            C1769190w1y c1769190w1yLJIIIIZZ = LJIIIIZZ(builderLJIILJJIL, new CameraCaptureSession.CaptureCallback() { // from class: X.0w1W
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                    super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                    C1766350vxO.LIZIZ("TEImage2Mode", "captureStillPicture, capture failed");
                    TECameraSettings tECameraSettings = this.LIZ.LJII;
                    tECameraSettings.g2 = 0;
                    if (tECameraSettings.h > 0) {
                        C1766350vxO.LIZIZ("TEImage2Mode", "onCaptureFailed, disable camera2 zsl");
                    }
                    C1768810w1M c1768810w1M = this.LIZ;
                    c1768810w1M.LJII.h = 0;
                    HandlerC1768970w1c handlerC1768970w1c = c1768810w1M.LJJLIIIJJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Capture failed: ");
                    sb.append(captureFailure.getReason());
                    handlerC1768970w1c.sendMessage(handlerC1768970w1c.obtainMessage(1003, new Exception(StringBuilderCache.release(sb))));
                    sendEmptyMessage(1002);
                }

                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                    this.LIZ.getClass();
                    TECameraModeBase.LJJJJ(totalCaptureResult);
                    C1768810w1M c1768810w1M = this.LIZ;
                    if (c1768810w1M.LIZJ == null) {
                        return;
                    }
                    c1768810w1M.LJJLL(totalCaptureResult);
                    C1768810w1M c1768810w1M2 = this.LIZ;
                    c1768810w1M2.LJJLL = totalCaptureResult;
                    Integer num = (Integer) c1768810w1M2.LIZJ.get(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER);
                    Integer num2 = (Integer) this.LIZ.LIZJ.get(CaptureRequest.CONTROL_AF_TRIGGER);
                    if ((num != null && num.intValue() == 1) || (num2 != null && num2.intValue() == 1)) {
                        C1766350vxO.LIZLLL("TEImage2Mode", "need cancel ae af trigger");
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                        C1768810w1M c1768810w1M3 = this.LIZ;
                        C1769190w1y c1769190w1yLJII = c1768810w1M3.LJII(c1768810w1M3.LIZJ, null, null);
                        if (!c1769190w1yLJII.LIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onCaptureSequenceCompleted: error = ");
                            sb.append(c1769190w1yLJII.LIZIZ);
                            C1766350vxO.LJ("TEImage2Mode", StringBuilderCache.release(sb));
                            return;
                        }
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                    }
                    C1768810w1M c1768810w1M4 = this.LIZ;
                    c1768810w1M4.LJJJZ(c1768810w1M4.LIZJ);
                }
            }, this.LJIIJJI, this.LJII.V2);
            if (!c1769190w1yLJIIIIZZ.LIZ) {
                LJJLJ(-1001, c1769190w1yLJIIIIZZ.LIZ());
            }
        }
    }

    public final void LJJLIIIJL() {
        CaptureRequest.Builder builderLJIILJJIL;
        this.LJLJL = System.currentTimeMillis();
        this.LJLIIIL = 0;
        if (this.LJII.j) {
            if (Build.VERSION.SDK_INT >= 26) {
                builderLJIILJJIL = LJIILJJIL(2);
                if (builderLJIILJJIL != null) {
                    builderLJIILJJIL.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
                }
                C1766350vxO.LIZLLL("TEImage2Mode", "doCaptureOnReady set camera2 capture request enable zsl to true.");
            } else {
                builderLJIILJJIL = LJIILJJIL(5);
                C1766350vxO.LIZLLL("TEImage2Mode", "doCaptureOnReady use TEMPLATE_ZERO_SHUTTER_LAG to create capture request.");
            }
        } else {
            builderLJIILJJIL = LJIILJJIL(2);
        }
        boolean zLJJLIL = LJJLIL();
        if (builderLJIILJJIL == null) {
            if (!zLJJLIL) {
                LJJLJ(-1001, new Exception("capture build is null"));
            }
        } else {
            if (this.LJJLIIIJJIZ == null) {
                if (!zLJJLIL) {
                    LJJLJ(-1001, new Exception("image reader is null"));
                    return;
                }
                return;
            }
            LJLIIL(builderLJIILJJIL);
            builderLJIILJJIL.addTarget(this.LJJLIIIJJIZ.getSurface());
            LJJJJLL(builderLJIILJJIL);
            C1769190w1y c1769190w1yLJIIIIZZ = LJIIIIZZ(builderLJIILJJIL, new CameraCaptureSession.CaptureCallback() { // from class: X.0w1b
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
                }

                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                    C1766350vxO.LIZLLL("TEImage2Mode", "onCaptureCompleted, do capture done");
                    sendEmptyMessage(1002);
                    C1768810w1M c1768810w1M = this.LIZ;
                    c1768810w1M.LJJLL = totalCaptureResult;
                    c1768810w1M.LJJLL(totalCaptureResult);
                    this.LIZ.getClass();
                    TECameraModeBase.LJJJJ(totalCaptureResult);
                }

                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                    C1766350vxO.LIZIZ("TEImage2Mode", "onCaptureCompleted, do capture failed");
                    TECameraSettings tECameraSettings = this.LIZ.LJII;
                    tECameraSettings.g2 = 0;
                    if (tECameraSettings.h > 0) {
                        C1766350vxO.LIZIZ("TEImage2Mode", "onCaptureFailed, disable camera2 zsl");
                    }
                    C1768810w1M c1768810w1M = this.LIZ;
                    c1768810w1M.LJII.h = 0;
                    HandlerC1768970w1c handlerC1768970w1c = c1768810w1M.LJJLIIIJJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Capture failed: ");
                    sb.append(captureFailure.getReason());
                    handlerC1768970w1c.sendMessage(handlerC1768970w1c.obtainMessage(1003, new Exception(StringBuilderCache.release(sb))));
                    sendEmptyMessage(1002);
                }
            }, null, this.LJII.V2);
            if (!c1769190w1yLJIIIIZZ.LIZ) {
                LJJLJ(-1001, c1769190w1yLJIIIIZZ.LIZ());
            }
        }
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIILLIIL() {
        Handler handlerLJIJJLI;
        if (Build.VERSION.SDK_INT >= 28) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createSessionByDeferredSurface, mIsSessionStarted: ");
            sb.append(this.LJJJJZ);
            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
            if (this.LJJJJZ) {
                return;
            }
            this.LJJJJZ = true;
            this.LJJJJZI = false;
            this.LJJJLIIL = false;
            ((ArrayList) this.LJJJLZIJ).clear();
            List<OutputConfiguration> list = this.LJJJLZIJ;
            TEFrameSizei tEFrameSizei = this.LJII.v;
            ((ArrayList) list).add(new OutputConfiguration(new Size(tEFrameSizei.a, tEFrameSizei.b), SurfaceTexture.class));
            if (this.LJJLIIIJJIZ == null) {
                TEFrameSizei tEFrameSizei2 = this.LJII.w;
                LJLI(tEFrameSizei2.a, tEFrameSizei2.b);
            }
            if (this.LJJLIIIJJIZ != null) {
                ((ArrayList) this.LJJJLZIJ).add(new OutputConfiguration(this.LJJLIIIJJIZ.getSurface()));
            }
            if (this.LJJLIIIJL != null) {
                ((ArrayList) this.LJJJLZIJ).add(new OutputConfiguration(this.LJJLIIIJL.getSurface()));
            }
            if (LJJLIIJ()) {
                TECameraSettings tECameraSettings = this.LJII;
                TEFrameSizei tEFrameSizei3 = tECameraSettings.w;
                TEFrameSizei tEFrameSizeiLJJIL = LJJIL(35, null, tEFrameSizei3.a, tEFrameSizei3.b, tECameraSettings.x);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select picture size: ");
                sb2.append(tEFrameSizeiLJJIL.a);
                sb2.append("x");
                sb2.append(tEFrameSizeiLJJIL.b);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
                TEFrameSizei tEFrameSizeiLJJLIIIJJIZ = LJJLIIIJJIZ(tEFrameSizeiLJJIL);
                this.LJJLIIIJLLLLLLLZ = ((ArrayList) this.LJJJLZIJ).size();
                TEFrameSizei tEFrameSizei4 = this.LJJLIIJ;
                tEFrameSizei4.a = tEFrameSizeiLJJLIIIJJIZ.a;
                tEFrameSizei4.b = tEFrameSizeiLJJLIIIJJIZ.b;
                List<OutputConfiguration> list2 = this.LJJJLZIJ;
                TEFrameSizei tEFrameSizei5 = this.LJJLIIJ;
                ((ArrayList) list2).add(new OutputConfiguration(new Size(tEFrameSizei5.a, tEFrameSizei5.b), SurfaceTexture.class));
                this.LJII.w = tEFrameSizeiLJJLIIIJJIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("select picture limit size: ");
                sb3.append(tEFrameSizeiLJJLIIIJJIZ.a);
                sb3.append("x");
                sb3.append(tEFrameSizeiLJJLIIIJJIZ.b);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb3));
            }
            this.LJJIJIIJIL = System.currentTimeMillis();
            if (this.LJII.n) {
                handlerLJIJJLI = LJIJJLI();
            } else {
                handlerLJIJJLI = this.LJIIJJI;
            }
            LJIILL(null, this.LJJLI, handlerLJIJJLI);
            if (this.LIZLLL == null) {
                LJJLIIIJ();
            }
            C1766350vxO.LIZLLL("TEImage2Mode", "createSessionByDeferredSurface end");
        }
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJJJJIZL() throws CameraAccessException {
        int iIntValue;
        boolean z;
        Surface[] surfaceArrLJIIJ;
        Handler handlerLJIJJLI;
        boolean z2;
        Surface[] surfaceArrLJIIIZ;
        C1768300w0X.LIZ("TEImage2Mode-startPreview");
        this.LJJIL = false;
        Float f = (Float) this.LIZ.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
        if (f == null) {
            iIntValue = 0;
        } else {
            iIntValue = f.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lensInfoMinFocusDistance = ");
        sb.append(iIntValue);
        C1766350vxO.LIZ("TEImage2Mode", StringBuilderCache.release(sb));
        if (iIntValue != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJLIL = z;
        TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
        if (this.LJIIIZ != null && tECameraProviderManager != null) {
            if (this.LJII.b2) {
                if (tECameraProviderManager.LIZLLL() != null) {
                    tECameraProviderManager.LIZLLL().LJIILLIIL();
                    C1766350vxO.LIZLLL("TEImage2Mode", "reallocate st...");
                } else {
                    C1766350vxO.LIZIZ("TEImage2Mode", "reallocate st...err");
                }
            }
            int iLJJIJIL = super.LJJIJIL();
            if (iLJJIJIL != 0) {
                return iLJJIJIL;
            }
            if (this.LJJLIIIJJIZ == null) {
                TEFrameSizei tEFrameSizei = this.LJII.w;
                LJLI(tEFrameSizei.a, tEFrameSizei.b);
            }
            if (this.LJJLIIIJLJLI == null && LJJLIIJ()) {
                TEFrameSizei tEFrameSizei2 = this.LJII.w;
                LJLIIIL(tEFrameSizei2.a, tEFrameSizei2.b);
            }
            if (this.LIZJ == null) {
                this.LIZJ = this.LJIIIZ.createCaptureRequest(1);
            }
            if (Build.VERSION.SDK_INT < 30) {
                Rect rect = this.LJIJJ;
                if (rect != null) {
                    this.LIZJ.set(CaptureRequest.SCALER_CROP_REGION, rect);
                }
            } else {
                this.LIZJ.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.LJIIZILJ));
            }
            ArrayList arrayList = new ArrayList();
            if (tECameraProviderManager.LIZLLL().LJIIL() == 8) {
                AbstractC1768330w0a abstractC1768330w0a = tECameraProviderManager.LIZ;
                if (abstractC1768330w0a != null) {
                    surfaceArrLJIIIZ = abstractC1768330w0a.LJIIIZ();
                } else {
                    surfaceArrLJIIIZ = null;
                }
                arrayList.addAll(Arrays.asList(surfaceArrLJIIIZ));
            } else if (tECameraProviderManager.LIZLLL().LJIIL() == 32) {
                int i = this.LJII.d;
                AbstractC1768330w0a abstractC1768330w0a2 = tECameraProviderManager.LIZ;
                if (abstractC1768330w0a2 != null) {
                    surfaceArrLJIIJ = abstractC1768330w0a2.LJIIJ(i);
                } else {
                    surfaceArrLJIIJ = null;
                }
                arrayList.addAll(Arrays.asList(surfaceArrLJIIJ));
            } else {
                arrayList.add(tECameraProviderManager.LIZJ());
            }
            ImageReader imageReader = this.LJJLIIIJL;
            if (imageReader != null) {
                arrayList.add(imageReader.getSurface());
            }
            if (!this.LJII.S && tECameraProviderManager.LIZLLL().LJ() != null && tECameraProviderManager.LIZLLL().LJFF() == TECameraProviderManager.SURFACE_OPERATION.ADD_SURFACE) {
                arrayList.add(tECameraProviderManager.LIZLLL().LJ());
            }
            if (this.LJJLIIIJLJLI != null) {
                if (LJJLIIJ()) {
                    arrayList.add(this.LJJLIIIJLJLI);
                } else {
                    this.LIZJ.removeTarget(this.LJJLIIIJLJLI);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.LIZJ.addTarget((Surface) it.next());
            }
            ImageReader imageReader2 = this.LJJLIIIJJIZ;
            if (imageReader2 != null) {
                arrayList.add(imageReader2.getSurface());
            }
            this.LIZJ.set(CaptureRequest.CONTROL_AF_MODE, 4);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 26 && this.LJII.j) {
                this.LIZJ.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
                C1766350vxO.LIZLLL("TEImage2Mode", "start preview, set camera2 preview request enable zsl to true");
            }
            TECameraSettings tECameraSettings = this.LJII;
            if (tECameraSettings.L0) {
                if (i2 >= 28) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    CameraCharacteristics cameraCharacteristics = this.LIZ;
                    if (cameraCharacteristics != null && this.LJLI == null) {
                        this.LJLI = cameraCharacteristics.getAvailableSessionKeys();
                    }
                    List<CaptureRequest.Key<?>> list = this.LJLI;
                    if (list != null) {
                        Iterator<CaptureRequest.Key<?>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE.getName().equals(it2.next().getName())) {
                                this.LJII.L0 = false;
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("check aeTargetFpsRange is session key: ");
                        sb2.append(z2);
                        sb2.append(", consume: ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
                    } else {
                        z2 = false;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("check aeTargetFpsRange is session key: ");
                        sb22.append(z2);
                        sb22.append(", consume: ");
                        sb22.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb22));
                    }
                } else {
                    tECameraSettings.L0 = false;
                }
            }
            this.LJLLILLLL = 0L;
            this.LJLLI = 0;
            this.LJLJJL = 0;
            this.LJJLJ = -1;
            int i3 = this.LJII.Z;
            this.LJLJJLL = i3;
            if (i3 > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("release camera metadata threshold: ");
                sb3.append(this.LJLJJLL);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb3));
            }
            this.LJLJJI = false;
            this.LJLIIIL = 0;
            this.LJJIJIIJIL = System.currentTimeMillis();
            if (this.LJII.n) {
                handlerLJIJJLI = LJIJJLI();
            } else {
                handlerLJIJJLI = this.LJIIJJI;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("startPreview, mIsSurfaceReady: ");
            sb4.append(this.LJJJLIIL);
            sb4.append(", outputs: ");
            sb4.append(((ArrayList) this.LJJJLZIJ).size());
            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb4));
            if (((ArrayList) this.LJJJLZIJ).isEmpty()) {
                this.LJJJJZ = true;
                this.LIZLLL = null;
                this.LJJJLL = true;
                LJIILL(arrayList, this.LJJLI, handlerLJIJJLI);
                if (this.LIZLLL == null) {
                    LJJLIIIJ();
                }
            } else if (Build.VERSION.SDK_INT >= 28) {
                if (!this.LJJJLIIL) {
                    ((OutputConfiguration) ((ArrayList) this.LJJJLZIJ).get(0)).addSurface((Surface) arrayList.get(0));
                    this.LJJJLIIL = true;
                    C1766350vxO.LIZLLL("TEImage2Mode", "deferred surface has ready");
                }
                if (this.LJJLIIIJLJLI != null && this.LJJLIIIJLLLLLLLZ >= 0 && LJJLIIJ()) {
                    ((OutputConfiguration) ((ArrayList) this.LJJJLZIJ).get(this.LJJLIIIJLLLLLLLZ)).addSurface(this.LJJLIIIJLJLI);
                    this.LJJLIIIJLLLLLLLZ = -1;
                } else {
                    int i4 = this.LJJLIIIJLLLLLLLZ;
                    if (i4 >= 0) {
                        ((ArrayList) this.LJJJLZIJ).remove(i4);
                        this.LJJLIIIJLLLLLLLZ = -1;
                    }
                }
                if (this.LIZLLL != null) {
                    this.LIZLLL.finalizeOutputConfigurations(this.LJJJLZIJ);
                    this.LJJJJZI = true;
                    C1766350vxO.LIZLLL("TEImage2Mode", "finalizeOutputConfigurations in startPreview");
                    LJJJLIIL();
                }
            }
            C1768300w0X.LIZIZ();
            return 0;
        }
        C1766350vxO.LIZIZ("TEImage2Mode", "CameraDevice or ProviderManager is null!");
        return -100;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJJZ(InterfaceC1768430w0k interfaceC1768430w0k) {
        LJJJJZI(interfaceC1768430w0k, this.LJII.d);
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJIJ(TEFocusSettings tEFocusSettings) {
        if (this.LJLIIIL != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("focus action discard, state = ");
            sb.append(this.LJLIIIL);
            C1766350vxO.LIZIZ("TEImage2Mode", StringBuilderCache.release(sb));
            return -108;
        }
        if (LJJLIL()) {
            C1766350vxO.LIZLLL("TEImage2Mode", "Maybe get result from focus callback.");
            this.LJIIIIZZ.LJFF(new CameraCaptureSession.CaptureCallback() { // from class: X.0w26
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                    this.LIZ.LJL(captureRequest, totalCaptureResult);
                    this.LIZ.LJJZZI(totalCaptureResult);
                }
            });
        } else {
            this.LJIIIIZZ.LJFF(null);
        }
        return super.LJIJ(tEFocusSettings);
    }

    public final TEFrameSizei LJJLIIIJJIZ(TEFrameSizei tEFrameSizei) {
        boolean z;
        boolean z2;
        boolean z3;
        TEFrameSizei tEFrameSizei2 = LJLLL;
        int i = tEFrameSizei.a;
        int i2 = i * 3;
        int i3 = tEFrameSizei.b;
        if (i2 == i3 * 4) {
            tEFrameSizei2 = LJLLLL;
        }
        if ((i > tEFrameSizei2.a || i3 > tEFrameSizei2.b) && i != i3) {
            Iterator it = ((ArrayList) C1766340vxN.LJFF(LJJ(35, null))).iterator();
            while (it.hasNext()) {
                TEFrameSizei tEFrameSizei3 = (TEFrameSizei) it.next();
                int i4 = tEFrameSizei3.a;
                int i5 = tEFrameSizei.b;
                int i6 = i4 * i5;
                int i7 = tEFrameSizei.a;
                int i8 = tEFrameSizei3.b;
                boolean z4 = true;
                if (i6 == i7 * i8) {
                    z = true;
                } else {
                    z = false;
                }
                int i9 = tEFrameSizei2.a;
                if (i4 <= i9 && i8 <= tEFrameSizei2.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i7 <= i9 && i5 <= tEFrameSizei2.b) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (i7 >= i4 && i5 >= i8) {
                    z4 = false;
                }
                if (z && z2 && (z3 || z4)) {
                    tEFrameSizei = tEFrameSizei3;
                }
            }
            return tEFrameSizei;
        }
        return tEFrameSizei;
    }

    public final Range<Integer> LJJLIIIJLJLI(Range<Integer>[] rangeArr) {
        int i;
        int i2;
        Range<Integer> range = null;
        if (rangeArr != null) {
            TECameraSettings tECameraSettings = this.LJII;
            if (tECameraSettings == null || (i = tECameraSettings.H0) < 30) {
                i = 30;
            }
            int i3 = 0;
            int i4 = 0;
            for (Range<Integer> range2 : rangeArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMaxDistanceFpsRange fps: ");
                sb.append(range2.toString());
                C1766350vxO.LIZ("TEImage2Mode", StringBuilderCache.release(sb));
                int iIntValue = ((Integer) range2.getUpper()).intValue();
                int iIntValue2 = ((Integer) range2.getLower()).intValue();
                if (iIntValue2 < 5) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getMaxDistanceFpsRange discard fps: ");
                    sb2.append(range2.toString());
                    C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
                } else {
                    if (iIntValue > i3) {
                        i3 = iIntValue;
                    }
                    if (iIntValue <= i && (i2 = iIntValue - iIntValue2) > i4) {
                        range = range2;
                        i4 = i2;
                    }
                }
            }
            if (i3 > 30) {
                C1767520vzH.LIZ(i3, "te_record_camera_max_fps");
            }
        }
        return range;
    }

    public final Range<Integer> LJJLIIIJLLLLLLLZ(Range<Integer>[] rangeArr) {
        int i;
        Range<Integer> range = null;
        if (rangeArr != null) {
            TECameraSettings tECameraSettings = this.LJII;
            int i2 = 30;
            if (tECameraSettings != null && (i = tECameraSettings.H0) >= 30) {
                i2 = i;
            }
            int i3 = 0;
            int i4 = 0;
            for (Range<Integer> range2 : rangeArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMaxFixFpsRange fps: ");
                sb.append(range2.toString());
                C1766350vxO.LIZ("TEImage2Mode", StringBuilderCache.release(sb));
                int iIntValue = ((Integer) range2.getUpper()).intValue();
                if (iIntValue > i3) {
                    i3 = iIntValue;
                }
                if (iIntValue <= i2 && iIntValue == ((Integer) range2.getLower()).intValue() && iIntValue > i4) {
                    range = range2;
                    i4 = iIntValue;
                }
            }
        }
        return range;
    }

    public final void LJJZZI(TotalCaptureResult totalCaptureResult) {
        int iIntValue;
        boolean z;
        if (totalCaptureResult != null) {
            if (totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY) == null) {
                iIntValue = -1;
            } else {
                iIntValue = ((Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY)).intValue();
            }
            this.LJJIIJ = iIntValue;
            TECameraSettings tECameraSettings = this.LJII;
            if (tECameraSettings != null && tECameraSettings.mEnableMonitorRuntimeInfo) {
                z = true;
            } else {
                z = false;
            }
            C1768800w1L c1768800w1L = this.LJI;
            if (c1768800w1L != null) {
                long jLongValue = 0;
                if (c1768800w1L.LJJII) {
                    c1768800w1L.LJJ = 0L;
                    c1768800w1L.LJJIFFI = 0L;
                    c1768800w1L.LJJII = false;
                }
                Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                if (l != null) {
                    jLongValue = l.longValue();
                }
                C1768800w1L c1768800w1L2 = this.LJI;
                long j = c1768800w1L2.LJJ;
                long j2 = c1768800w1L2.LJJIFFI;
                long j3 = (j * j2) + jLongValue;
                long j4 = 1 + j2;
                c1768800w1L2.LJJ = j3 / j4;
                if (z) {
                    c1768800w1L2.LJJI = (int) (((int) ((c1768800w1L2.LJJI * j2) + this.LJJIIJ)) / j4);
                }
                c1768800w1L2.LJJIFFI = j4;
            }
        }
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final Range<Integer> LJIILIIL(Range<Integer> range) {
        Range<Integer>[] rangeArr;
        Range<Integer> range2;
        Range<Integer> rangeLJJLIIIJLLLLLLLZ;
        CameraCharacteristics cameraCharacteristics = this.LIZ;
        if (cameraCharacteristics == null || !this.LJII.y2 || (rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) == null) {
            return range;
        }
        if (this.LJJ != null) {
            ArrayList arrayList = new ArrayList(rangeArr.length);
            for (Range<Integer> range3 : rangeArr) {
                arrayList.add(new int[]{((Integer) range3.getLower()).intValue(), ((Integer) range3.getUpper()).intValue()});
            }
            ((C1768110w0E) this.LJJ).LIZ.getClass();
        }
        if (this.LJII.Q == 4) {
            range2 = new Range<>(Integer.valueOf(this.LJII.c.a), Integer.valueOf(this.LJII.c.b));
            for (Range<Integer> range4 : rangeArr) {
                if (range2.equals(range4)) {
                    break;
                }
            }
            range2 = null;
        } else {
            range2 = null;
        }
        if (range2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configFps, select fps from user direct set: ");
            sb.append(range2);
            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
            return range2;
        }
        int i = this.LJLJLJ;
        if (i == 0) {
            rangeLJJLIIIJLLLLLLLZ = LJJLIIIJLJLI(rangeArr);
        } else {
            if (i == 1) {
                rangeLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(rangeArr);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("configFps, select fps: ");
            sb2.append(range);
            sb2.append("， mCurrentCameraScene = ");
            sb2.append(this.LJLJLJ);
            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
            return range;
        }
        if (rangeLJJLIIIJLLLLLLLZ != null) {
            range = rangeLJJLIIIJLLLLLLLZ;
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("configFps, select fps: ");
        sb22.append(range);
        sb22.append("， mCurrentCameraScene = ");
        sb22.append(this.LJLJLJ);
        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb22));
        return range;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(int r8) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768810w1M.LJJJIL(int):void");
    }

    public static void LJJLIIIJILLIZJL(TECameraFrame tECameraFrame, TotalCaptureResult totalCaptureResult) {
        if (tECameraFrame.LIZLLL == null) {
            tECameraFrame.LIZLLL = new C1764120vtn();
        }
        tECameraFrame.LIZLLL.LJI = TECameraModeBase.LJJIIZ(totalCaptureResult) ? 1 : 0;
        tECameraFrame.LIZLLL.LIZ = System.currentTimeMillis();
        tECameraFrame.LIZLLL.LIZIZ = totalCaptureResult;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJJIJIIJI(int i, String str) {
        this.LJLJLJ = 0;
        this.LJLI = null;
        if (this.LJJJJL == -1) {
            this.LJJJJL = 0;
        }
        return super.LJJIJIIJI(i, str);
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJI(int i, int i2) {
        TECameraSettings tECameraSettings = this.LJII;
        tECameraSettings.F = true;
        TEFrameSizei tEFrameSizei = tECameraSettings.w;
        tEFrameSizei.a = i;
        tEFrameSizei.b = i2;
        LJIIL();
        try {
            LJJJJIZL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.camera2.TEImage2Mode", "setPictureSize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJZZIII(long j, final TotalCaptureResult totalCaptureResult) {
        AbstractC1768330w0a abstractC1768330w0aLIZLLL;
        TECameraProviderManager tECameraProviderManager;
        this.LJJZZI = 0L;
        C1768800w1L c1768800w1L = this.LJI;
        if (c1768800w1L != null && (tECameraProviderManager = c1768800w1L.LJI) != null) {
            abstractC1768330w0aLIZLLL = tECameraProviderManager.LIZLLL();
        } else {
            abstractC1768330w0aLIZLLL = null;
        }
        TECameraModeBase.LJJJJ(totalCaptureResult);
        if (abstractC1768330w0aLIZLLL != null) {
            InterfaceC1768430w0k interfaceC1768430w0k = new InterfaceC1768430w0k() { // from class: X.0w0O
                @Override // X.InterfaceC1768430w0k
                public final /* synthetic */ void LIZJ(int i, Exception exc) {
                    TECameraSettings$PictureCallback$CC.$default$onTakenFail(this, exc, i);
                }

                @Override // X.InterfaceC1768430w0k
                public final /* synthetic */ void onShutter() {
                    TECameraSettings$PictureCallback$CC.$default$onShutter(this);
                }

                @Override // X.InterfaceC1768430w0k
                public final void LIZ(Exception exc) {
                    if (!this.LIZIZ.LJLJLLL.isEmpty()) {
                        Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.LIZIZ.LJLJLLL).entrySet().iterator().next();
                        Object key = entry.getKey();
                        ((InterfaceC1768430w0k) entry.getValue()).LIZ(exc);
                        this.LIZIZ.LJLIIL.remove(key);
                        this.LIZIZ.LJLJLLL.remove(key);
                    }
                }

                @Override // X.InterfaceC1768430w0k
                public final void LIZIZ(TECameraFrame tECameraFrame, AbstractC1768600w11 abstractC1768600w11) throws CameraAccessException {
                    C1768810w1M c1768810w1M = this.LIZIZ;
                    TECameraSettings tECameraSettings = c1768810w1M.LJII;
                    if (tECameraSettings != null && tECameraSettings.V2) {
                        c1768810w1M.LJJJJL();
                    }
                    if (!this.LIZIZ.LJLJLLL.isEmpty()) {
                        Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.LIZIZ.LJLJLLL).entrySet().iterator().next();
                        Object key = entry.getKey();
                        InterfaceC1768430w0k interfaceC1768430w0k2 = (InterfaceC1768430w0k) entry.getValue();
                        C1768810w1M c1768810w1M2 = this.LIZIZ;
                        TotalCaptureResult totalCaptureResult2 = totalCaptureResult;
                        c1768810w1M2.getClass();
                        C1768810w1M.LJJLIIIJILLIZJL(tECameraFrame, totalCaptureResult2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("takePicture...callback result ");
                        sb.append(tECameraFrame.LJII.LIZ.a);
                        sb.append("x");
                        sb.append(tECameraFrame.LJII.LIZ.b);
                        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
                        interfaceC1768430w0k2.LIZIZ(tECameraFrame, this.LIZIZ.LJI);
                        this.LIZIZ.LJLIIL.remove(key);
                        this.LIZIZ.LJLJLLL.remove(key);
                    }
                }
            };
            synchronized (abstractC1768330w0aLIZLLL.LJIIJJI) {
                abstractC1768330w0aLIZLLL.LJIIL = interfaceC1768430w0k;
                abstractC1768330w0aLIZLLL.LJIILIIL = j;
            }
            C1766350vxO.LIZLLL("TEImage2Mode", "takePicture...use single picture stream success");
            return;
        }
        C1766350vxO.LIZLLL("TEImage2Mode", "takePicture...use single picture stream fail");
        if (!this.LJLJLLL.isEmpty()) {
            Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.LJLJLLL).entrySet().iterator().next();
            Object key = entry.getKey();
            ((InterfaceC1768430w0k) entry.getValue()).LIZ(new NullPointerException(""));
            this.LJLIIL.remove(key);
            this.LJLJLLL.remove(key);
        }
    }

    public final void LJJLJ(int i, Exception exc) {
        String str;
        InterfaceC1768430w0k interfaceC1768430w0k;
        int iIntValue;
        if (!this.LJLJLLL.isEmpty()) {
            Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.LJLJLLL).entrySet().iterator().next();
            str = (String) entry.getKey();
            interfaceC1768430w0k = (InterfaceC1768430w0k) entry.getValue();
            iIntValue = ((Integer) ((LinkedHashMap) this.LJLIIL).get(str)).intValue();
            if (interfaceC1768430w0k != null) {
                if (this.LJI != null) {
                    exc = AbstractC1768600w11.LJLJJI(i, exc);
                }
                interfaceC1768430w0k.LIZ(exc);
                interfaceC1768430w0k.LIZJ(iIntValue, exc);
            }
            this.LJLJLLL.remove(str);
            this.LJLIIL.remove(str);
        } else {
            str = "";
            interfaceC1768430w0k = null;
            iIntValue = -1;
        }
        this.LJLIIIL = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCaptureFailed, err = ");
        sb.append(exc);
        sb.append(", errCode = ");
        sb.append(i);
        sb.append(", facing = ");
        sb.append(iIntValue);
        sb.append(" ,key = ");
        sb.append(str);
        sb.append(" ,callback is ");
        sb.append(interfaceC1768430w0k);
        C1766350vxO.LJ("TEImage2Mode", StringBuilderCache.release(sb));
    }

    public final void LJJZ(Image image, TotalCaptureResult totalCaptureResult) {
        int i;
        TECameraFrame.ETEPixelFormat eTEPixelFormat;
        int width = image.getWidth();
        int height = image.getHeight();
        if (!this.LJLJLLL.isEmpty()) {
            Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.LJLJLLL).entrySet().iterator().next();
            Object key = entry.getKey();
            InterfaceC1768430w0k interfaceC1768430w0k = (InterfaceC1768430w0k) entry.getValue();
            int iIntValue = ((Integer) ((LinkedHashMap) this.LJLIIL).get(key)).intValue();
            if (iIntValue == 1) {
                i = 270;
            } else {
                i = 90;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on image available, consume: ");
            sb.append(System.currentTimeMillis() - this.LJLJL);
            sb.append(", size: ");
            sb.append(width);
            sb.append("x");
            sb.append(height);
            sb.append(", format: ");
            sb.append(image.getFormat());
            sb.append(", rotation: ");
            sb.append(i);
            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
            C1764160vtr c1764160vtr = new C1764160vtr(image.getPlanes());
            if (image.getFormat() == 256) {
                eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG;
            } else {
                eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420;
            }
            TECameraFrame tECameraFrame = new TECameraFrame(c1764160vtr, eTEPixelFormat, width, height, i, iIntValue);
            LJJLIIIJILLIZJL(tECameraFrame, totalCaptureResult);
            if (image.getFormat() == 35) {
                byte[] bArr = new byte[((width * height) * 3) / 2];
                if (C1766340vxN.LJIILL(image, bArr)) {
                    tECameraFrame = new TECameraFrame(bArr, TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21, width, height, i, iIntValue);
                } else {
                    C1766350vxO.LJ("TEImage2Mode", "convert nv21 failed");
                }
            }
            interfaceC1768430w0k.LIZIZ(tECameraFrame, this.LJI);
            this.LJLIIL.remove(key);
            this.LJLJLLL.remove(key);
        }
    }

    public final void LJL(CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        long j;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        boolean z;
        boolean z2;
        boolean z3;
        Long l;
        long jLongValue;
        if (this.LJJZZI > 0) {
            if (!this.LJJZZIII || this.LJJIL) {
                if (this.LJJIL) {
                    j = 1600;
                } else {
                    j = 800;
                }
                Integer num = (Integer) captureRequest.get(CaptureRequest.CONTROL_AE_MODE);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = (Integer) captureRequest.get(CaptureRequest.FLASH_MODE);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num3 = (Integer) totalCaptureResult.get(TotalCaptureResult.CONTROL_AF_STATE);
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Integer num4 = (Integer) totalCaptureResult.get(TotalCaptureResult.CONTROL_AE_STATE);
                if (num4 != null) {
                    iIntValue4 = num4.intValue();
                } else {
                    iIntValue4 = 0;
                }
                if ((iIntValue3 == 4 || iIntValue3 == 2) && iIntValue4 == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (System.currentTimeMillis() - this.LJJZZI > j) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z && !z2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Process result aeMode=");
                    sb.append(iIntValue);
                    sb.append(", flashMode=");
                    sb.append(iIntValue2);
                    sb.append(", afState=");
                    sb.append(iIntValue3);
                    sb.append(", aeState=");
                    sb.append(iIntValue4);
                    sb.append(", isTimeout=");
                    sb.append(z2);
                    C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Skip result aeMode=");
                    sb2.append(iIntValue);
                    sb2.append(", flashMode=");
                    sb2.append(iIntValue2);
                    sb2.append(", afState=");
                    sb2.append(iIntValue3);
                    sb2.append(", aeState=");
                    sb2.append(iIntValue4);
                    sb2.append(", isTimeout=");
                    sb2.append(z2);
                    C1766350vxO.LIZ("TEImage2Mode", StringBuilderCache.release(sb2));
                    return;
                }
            }
            HandlerC1768970w1c handlerC1768970w1c = this.LJJLIIIJJI;
            if (handlerC1768970w1c != null) {
                QmiHandler.removeMessages2(handlerC1768970w1c, 1008);
                sendEmptyMessage(1002);
            }
            this.LJJLL = totalCaptureResult;
            if ((!this.LJJZZIII || this.LJJIL) && (l = (Long) totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP)) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            LJJZZIII(jLongValue, totalCaptureResult);
        }
    }

    public final void LJLI(int i, int i2) {
        TECameraSettings tECameraSettings;
        int i3;
        if (this.LJII.h == 8) {
            C1766350vxO.LJ("TEImage2Mode", "Skip setupImageReader cause by use preview to shot");
            return;
        }
        C1768800w1L c1768800w1L = this.LJI;
        boolean z = false;
        int i4 = 256;
        if ((c1768800w1L != null && c1768800w1L.LIZLLL()) || ((tECameraSettings = this.LJII) != null && tECameraSettings.h == 2)) {
            i3 = 35;
        } else {
            i3 = 256;
        }
        TEFrameSizei tEFrameSizeiLJJIL = LJJIL(i3, null, i, i2, this.LJII.x);
        if (tEFrameSizeiLJJIL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select picture size failed...format: ");
            sb.append(i3);
            C1766350vxO.LIZIZ("TEImage2Mode", StringBuilderCache.release(sb));
            return;
        }
        TECameraSettings tECameraSettings2 = this.LJII;
        tECameraSettings2.w = tEFrameSizeiLJJIL;
        int width = tEFrameSizeiLJJIL.a;
        int height = tEFrameSizeiLJJIL.b;
        if (tECameraSettings2.h == 2 && width <= 4096 && i3 == 35) {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(width, height, i3, 3);
            this.LJJLIIIJL = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0w0v
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    TotalCaptureResult totalCaptureResult;
                    Image imageAcquireNextImage = imageReader.acquireNextImage();
                    if (this.a.LJJZ) {
                        int i5 = 0;
                        this.a.LJJZ = false;
                        if (imageAcquireNextImage != null) {
                            long timestamp = imageAcquireNextImage.getTimestamp();
                            TotalCaptureResult[] totalCaptureResultArr = this.a.LJJLJLI;
                            int length = totalCaptureResultArr.length;
                            while (true) {
                                if (i5 < length) {
                                    totalCaptureResult = totalCaptureResultArr[i5];
                                    Long l = (Long) totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP);
                                    if (l != null && timestamp >= l.longValue()) {
                                        break;
                                    } else {
                                        i5++;
                                    }
                                } else {
                                    totalCaptureResult = null;
                                    break;
                                }
                            }
                            this.a.LJJZ(imageAcquireNextImage, totalCaptureResult);
                        } else {
                            this.a.LJJLJ(-1000, new Exception("no image data"));
                            return;
                        }
                    } else if (imageAcquireNextImage == null) {
                        return;
                    }
                    imageAcquireNextImage.close();
                }
            }, this.LJJJJLL);
            z = true;
            Iterator it = ((ArrayList) LJJ(256, null)).iterator();
            while (it.hasNext()) {
                Size size = (Size) it.next();
                if (size.getWidth() == width && size.getHeight() == height) {
                    width = size.getWidth();
                    height = size.getHeight();
                    break;
                }
            }
            Arrays.fill(this.LJJLJLI, (Object) null);
            this.LJJLIIIJL.setOnImageAvailableListener(null, null);
            this.LJJLIIIJL.close();
            this.LJJLIIIJL = null;
            i4 = i3;
        } else {
            i4 = i3;
        }
        this.LJJLIIIJJIZ = ImageReader.newInstance(width, height, i4, 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("image reader width: ");
        sb2.append(this.LJJLIIIJJIZ.getWidth());
        sb2.append(", height = ");
        sb2.append(this.LJJLIIIJJIZ.getHeight());
        sb2.append(", format: ");
        sb2.append(i4);
        sb2.append(", maxWidth: ");
        sb2.append(this.LJII.x);
        sb2.append(", hasZslYuvSurface: ");
        sb2.append(z);
        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
        this.LJJLIIIJJIZ.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0w0w
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                TotalCaptureResult totalCaptureResult;
                Image imageAcquireNextImage = imageReader.acquireNextImage();
                if (imageAcquireNextImage == null) {
                    this.a.LJJLJ(-1000, new Exception("no image data"));
                    return;
                }
                C1768810w1M c1768810w1M = this.a;
                if (imageAcquireNextImage.getFormat() != 256) {
                    totalCaptureResult = this.a.LJJLL;
                } else {
                    totalCaptureResult = null;
                }
                c1768810w1M.LJJZ(imageAcquireNextImage, totalCaptureResult);
                this.a.LJJLL = null;
                imageAcquireNextImage.close();
            }
        }, this.LJJJJLL);
    }

    public final void LJLIIIL(int i, int i2) {
        SurfaceTexture surfaceTextureLJII;
        if (this.LJII.h == 8) {
            C1766350vxO.LJ("TEImage2Mode", "Skip setupZslSurface cause by use preview to shot");
            return;
        }
        TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
        if (this.LJIIIZ != null && tECameraProviderManager != null) {
            AbstractC1768330w0a abstractC1768330w0a = tECameraProviderManager.LIZ;
            if (abstractC1768330w0a != null && (surfaceTextureLJII = abstractC1768330w0a.LJII()) != null) {
                TEFrameSizei tEFrameSizeiLJJIL = LJJIL(35, SurfaceTexture.class, i, i2, this.LJII.x);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select picture size: ");
                sb.append(tEFrameSizeiLJJIL.a);
                sb.append("x");
                sb.append(tEFrameSizeiLJJIL.b);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
                TEFrameSizei tEFrameSizeiLJJLIIIJJIZ = LJJLIIIJJIZ(tEFrameSizeiLJJIL);
                ImageReader imageReader = this.LJJLIIIJJIZ;
                if (imageReader != null && tEFrameSizeiLJJLIIIJJIZ.b < 1200 && tEFrameSizeiLJJLIIIJJIZ.a < imageReader.getWidth() && tEFrameSizeiLJJLIIIJJIZ.b < this.LJJLIIIJJIZ.getHeight()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Rollback buffer image reader strategy cause by low picture size(");
                    sb2.append(tEFrameSizeiLJJLIIIJJIZ);
                    sb2.append(", ");
                    sb2.append(this.LJJLIIIJJIZ.getWidth());
                    sb2.append("x");
                    sb2.append(this.LJJLIIIJJIZ.getHeight());
                    sb2.append(")");
                    C1766350vxO.LJ("TEImage2Mode", StringBuilderCache.release(sb2));
                    return;
                }
                TEFrameSizei tEFrameSizei = this.LJJLIIJ;
                tEFrameSizei.a = tEFrameSizeiLJJLIIIJJIZ.a;
                tEFrameSizei.b = tEFrameSizeiLJJLIIIJJIZ.b;
                this.LJII.w = tEFrameSizeiLJJLIIIJJIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("select picture limit size: ");
                sb3.append(tEFrameSizeiLJJLIIIJJIZ.a);
                sb3.append("x");
                sb3.append(tEFrameSizeiLJJLIIIJJIZ.b);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb3));
                TEFrameSizei tEFrameSizei2 = this.LJJLIIJ;
                surfaceTextureLJII.setDefaultBufferSize(tEFrameSizei2.a, tEFrameSizei2.b);
                TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTextureLJII, new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0w0j
                    public DelegateOnFrameAvailableListener _d_p;

                    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                        boolean zContains;
                        int i3;
                        int iLJIIJJI;
                        this.a.LJJLIL = System.currentTimeMillis();
                        if (this.a.LJJZ) {
                            long timestamp = surfaceTexture.getTimestamp();
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.a.LJL;
                            C1768810w1M c1768810w1M = this.a;
                            long j = c1768810w1M.LJII.i;
                            synchronized (c1768810w1M.LJLLJ) {
                                zContains = ((ArrayList) c1768810w1M.LJLLJ).contains(Long.valueOf(timestamp));
                            }
                            if (!zContains && jCurrentTimeMillis < j) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("isAFStateOk=false. skip frame ");
                                sb4.append(timestamp);
                                C1766350vxO.LJ("TEImage2Mode", StringBuilderCache.release(sb4));
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Capture zsl frame. isAFStateOk=");
                            sb5.append(zContains);
                            sb5.append(", delta=");
                            sb5.append(jCurrentTimeMillis);
                            sb5.append(", focusTimeoutMS=");
                            sb5.append(j);
                            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb5));
                            C1768810w1M c1768810w1M2 = this.a;
                            int i4 = c1768810w1M2.LJJLJ;
                            TECameraModeBase.LJJJJ(c1768810w1M2.LJJLJLI[i4]);
                            this.a.LJJZ = false;
                            this.a.LJL = Long.MAX_VALUE;
                            C1768810w1M c1768810w1M3 = this.a;
                            TECameraProviderManager tECameraProviderManager2 = c1768810w1M3.LJI.LJI;
                            if (!c1768810w1M3.LJLJLLL.isEmpty() && tECameraProviderManager2 != null) {
                                Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.a.LJLJLLL).entrySet().iterator().next();
                                Object key = entry.getKey();
                                InterfaceC1768430w0k interfaceC1768430w0k = (InterfaceC1768430w0k) entry.getValue();
                                int iIntValue = ((Integer) ((LinkedHashMap) this.a.LJLIIL).get(key)).intValue();
                                if (iIntValue == 1) {
                                    i3 = 270;
                                } else {
                                    i3 = 90;
                                }
                                TECameraFrame.ETEPixelFormat eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES;
                                TEFrameSizei tEFrameSizei3 = this.a.LJJLIIJ;
                                TECameraFrame tECameraFrame = new TECameraFrame(new byte[0], eTEPixelFormat, tEFrameSizei3.a, tEFrameSizei3.b, i3, iIntValue);
                                float[] fArr = new float[16];
                                surfaceTexture.getTransformMatrix(fArr);
                                AbstractC1768330w0a abstractC1768330w0a2 = tECameraProviderManager2.LIZ;
                                if (abstractC1768330w0a2 != null) {
                                    iLJIIJJI = abstractC1768330w0a2.LJIIJJI();
                                } else {
                                    iLJIIJJI = -1;
                                }
                                tECameraFrame.LJFF(iLJIIJJI, i3, fArr, eTEPixelFormat, iIntValue);
                                C1768810w1M.LJJLIIIJILLIZJL(tECameraFrame, this.a.LJJLJLI[i4]);
                                interfaceC1768430w0k.LIZIZ(tECameraFrame, this.a.LJI);
                                this.a.LJLJLLL.remove(key);
                                this.a.LJLIIL.remove(key);
                            }
                        }
                    }
                });
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Create mZslSurface surfaceTexture=");
                sb4.append(surfaceTextureLJII.hashCode());
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb4));
                this.LJJLIIIJLJLI = new Surface(surfaceTextureLJII);
                return;
            }
            C1766350vxO.LIZIZ("TEImage2Mode", "surfaceTexture is null");
            return;
        }
        C1766350vxO.LIZIZ("TEImage2Mode", "CameraDevice or ProviderManager is null!");
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJJZI(InterfaceC1768430w0k interfaceC1768430w0k, int i) {
        boolean z;
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("takePicture, cameraFacing = ");
        sb.append(i);
        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
        super.LJJJJZI(interfaceC1768430w0k, i);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        this.LJLJLLL.put(strValueOf, interfaceC1768430w0k);
        this.LJLIIL.put(strValueOf, Integer.valueOf(i));
        boolean z2 = false;
        this.LJLJI = false;
        this.LJLJL = System.currentTimeMillis();
        if (LJJLIL()) {
            this.LJJZZI = System.currentTimeMillis();
            z = true;
        } else {
            z = false;
        }
        long j2 = this.LJJLIL;
        if (j2 > 0 && this.LJLJL - j2 < 150) {
            z2 = true;
        }
        if ((this.LJJLIIIJL != null || (this.LJJLIIIJLJLI != null && z2)) && !this.LJJIL && !z) {
            this.LJLIIIL = 1;
            this.LJJZ = true;
            this.LJL = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("takePicture...use zsl buffer, mLastZslSurfaceTimestamp=");
            sb2.append(this.LJJLIL);
            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("takePicture...flash strategy: ");
        sb3.append(this.LJII.b1);
        sb3.append(", mCameraLightOn: ");
        sb3.append(this.LJJIL);
        sb3.append(", mLastZslSurfaceTimestamp=");
        sb3.append(this.LJJLIL);
        sb3.append(", takeBySingleStreamSuccess=");
        sb3.append(z);
        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb3));
        if (this.LJJIL) {
            j = 1600;
        } else {
            j = 800;
        }
        if (z) {
            sendEmptyMessageDelayed(1008, j / 2);
        }
        if (this.LJII.d == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("takePicture lightOn=");
            sb4.append(this.LJJIL);
            sb4.append(", autoFocus=");
            sb4.append(this.LJLIL);
            C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb4));
            int i2 = this.LJII.b1;
            if (i2 == 3) {
                if (this.LJJIL) {
                    this.LJJLIIIJILLIZJL = System.currentTimeMillis();
                    this.LJLIIIL = 2;
                    sendEmptyMessageDelayed(1001, j);
                    this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    this.LIZJ.set(CaptureRequest.FLASH_MODE, 2);
                    if (this.LJLIL) {
                        this.LIZJ.set(CaptureRequest.CONTROL_AF_MODE, 1);
                        this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                        this.LIZJ.setTag("CAPTURE_REQUEST_TAG_FOR_SHOT");
                        LJI(this.LIZJ);
                        this.LIZJ.setTag(null);
                        this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                        this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
                        C1769190w1y c1769190w1yLJJJZ = LJJJZ(this.LIZJ);
                        if (!c1769190w1yLJJJZ.LIZ) {
                            HandlerC1768970w1c handlerC1768970w1c = this.LJJLIIIJJI;
                            handlerC1768970w1c.sendMessage(handlerC1768970w1c.obtainMessage(1003, c1769190w1yLJJJZ.LIZ()));
                            return;
                        }
                        return;
                    }
                    sendEmptyMessageDelayed(1000, 300L);
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("doCaptureOnReady facing=");
                sb5.append(this.LJII.d);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb5));
                LJJLIIIJL();
                return;
            }
            if (i2 == 2) {
                if (!this.LJJIL && this.LJLJJI) {
                    C1766350vxO.LIZLLL("TEImage2Mode", "af converge, do capture...");
                    LJJLIIIJL();
                    return;
                }
                this.LJJLIIIJILLIZJL = System.currentTimeMillis();
                this.LJLIIIL = 2;
                sendEmptyMessageDelayed(1001, j);
                if (this.LJLIL) {
                    this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                }
                this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
                this.LIZJ.setTag("CAPTURE_REQUEST_TAG_FOR_SHOT");
                LJI(this.LIZJ);
                this.LIZJ.setTag(null);
                this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
                C1769190w1y c1769190w1yLJJJZ2 = LJJJZ(this.LIZJ);
                if (c1769190w1yLJJJZ2.LIZ) {
                    return;
                }
                HandlerC1768970w1c handlerC1768970w1c2 = this.LJJLIIIJJI;
                handlerC1768970w1c2.sendMessage(handlerC1768970w1c2.obtainMessage(1003, c1769190w1yLJJJZ2.LIZ()));
                return;
            }
            if (i2 == 0) {
                if (!this.LJJIL && this.LJLJJI) {
                    C1766350vxO.LIZLLL("TEImage2Mode", "af converge, do capture...");
                    LJJLIIIJJI();
                    return;
                }
                this.LJJLIIIJILLIZJL = System.currentTimeMillis();
                this.LJLIIIL = 1;
                sendEmptyMessageDelayed(1007, j);
                if (this.LJLIL) {
                    this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                }
                this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
                C1769190w1y c1769190w1yLJII = LJII(this.LIZJ, this.LJJLIIIIJ, this.LJIIJJI);
                if (c1769190w1yLJII.LIZ) {
                    return;
                }
                HandlerC1768970w1c handlerC1768970w1c3 = this.LJJLIIIJJI;
                handlerC1768970w1c3.sendMessage(handlerC1768970w1c3.obtainMessage(1003, c1769190w1yLJII.LIZ()));
                return;
            }
            if (i2 == 1) {
                this.LJLIIIL = 1;
                if (this.LJJIL) {
                    this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    this.LIZJ.set(CaptureRequest.FLASH_MODE, 2);
                }
                LJJLIIIJJI();
                return;
            }
            this.LJLIIIL = 1;
            LJJLIIIJL();
            return;
        }
        if (z) {
            return;
        }
        this.LJLIIIL = 1;
        LJJLIIIJL();
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIIIZ(C1768190w0M c1768190w0M, int i, InterfaceC1768130w0G interfaceC1768130w0G) {
        c1768190w0M.getClass();
        String strValueOf = String.valueOf(System.currentTimeMillis());
        this.LJLL.put(strValueOf, interfaceC1768130w0G);
        this.LJLIIL.put(strValueOf, Integer.valueOf(i));
        this.LJLJL = System.currentTimeMillis();
        final int width = this.LJJLIIIJJIZ.getWidth();
        final int height = this.LJJLIIIJJIZ.getHeight();
        new CameraCaptureSession.CaptureCallback(width, height) { // from class: X.0w1d
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                Object obj = totalCaptureResult.get(TotalCaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
                Object obj2 = totalCaptureResult.get(TotalCaptureResult.SENSOR_SENSITIVITY);
                Object obj3 = totalCaptureResult.get(TotalCaptureResult.SENSOR_EXPOSURE_TIME);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCaptureCompleted, aeExposure: ");
                sb.append(obj);
                sb.append(", iso: ");
                sb.append(obj2);
                sb.append(", exposureTime: ");
                sb.append(obj3);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("capture burst failed: ");
                sb.append(captureFailure.getReason());
                String strRelease = StringBuilderCache.release(sb);
                Object key = ((Map.Entry) ((LinkedHashMap) this.LIZ.LJLL).entrySet().iterator().next()).getKey();
                ((Integer) ((LinkedHashMap) this.LIZ.LJLIIL).get(key)).intValue();
                ((InterfaceC1768130w0G) ((LinkedHashMap) this.LIZ.LJLL).get(key)).LIZ();
                this.LIZ.LJLIIL.remove(key);
                this.LIZ.LJLL.remove(key);
                C1766350vxO.LIZLLL("TEImage2Mode", strRelease);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
                C1766350vxO.LIZLLL("TEImage2Mode", "capture burst buffer last...");
            }
        };
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List<android.hardware.camera2.params.OutputConfiguration>] */
    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public void LJIILL(List list, C1768900w1V c1768900w1V, final Handler handler) throws CameraAccessException {
        ?? arrayList;
        C1768300w0X.LIZ("TEImage2Mode-createSession");
        C1769160w1v c1769160w1v = this.LJIIJ;
        if (c1769160w1v != null) {
            c1769160w1v.LIZ(false);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if (!((ArrayList) this.LJJJLZIJ).isEmpty()) {
                arrayList = this.LJJJLZIJ;
            } else {
                arrayList = new ArrayList();
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new OutputConfiguration((Surface) it.next()));
                    }
                } else {
                    C1766350vxO.LIZIZ("TEImage2Mode", "create session err, no surface...");
                }
            }
            if (Build.VERSION.SDK_INT >= 28) {
                C1766350vxO.LIZLLL("TECameraModeBase", "getSessionType, create regular session.");
            } else {
                C1766350vxO.LIZLLL("TECameraModeBase", "getSessionType, create normal session.");
            }
            SessionConfiguration sessionConfiguration = new SessionConfiguration(0, arrayList, new Executor() { // from class: X.0w0x
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    Handler handler2 = handler;
                    if (handler2 != null) {
                        handler2.post(runnable);
                    } else {
                        C1766350vxO.LIZIZ("TEImage2Mode", "executor run, handler is null");
                    }
                }
            }, c1768900w1V);
            Range<Integer> rangeLJIILIIL = LJIILIIL(new Range<>(Integer.valueOf(this.LJJIII.a / this.LJII.c.c), Integer.valueOf(this.LJJIII.b / this.LJII.c.c)));
            if (this.LIZJ == null) {
                this.LIZJ = this.LJIIIZ.createCaptureRequest(1);
            }
            this.LIZJ.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeLJIILIIL);
            LJJJLZIJ(this.LJJJJL);
            sessionConfiguration.setSessionParameters(this.LIZJ.build());
            C1766350vxO.LIZLLL("TEImage2Mode", "createSession by sessionConfiguration");
            this.LJIIIZ.createCaptureSession(sessionConfiguration);
        } else {
            C1766350vxO.LIZLLL("TEImage2Mode", "createSession by normally");
            this.LJIIIZ.createCaptureSession(list, c1768900w1V, handler);
        }
        C1768300w0X.LIZIZ();
    }

    public C1768810w1M(C1768800w1L c1768800w1L, Context context, CameraManager cameraManager, Handler handler) {
        super(c1768800w1L, context, handler);
        this.LJJLIIIJLLLLLLLZ = -1;
        this.LJJLIIJ = new TEFrameSizei(0, 0);
        this.LJJLIL = -1L;
        this.LJJLJ = -1;
        this.LJJLJLI = new TotalCaptureResult[5];
        this.LJJLL = null;
        this.LJJZ = false;
        this.LJJZZI = 0L;
        this.LJJZZIII = false;
        this.LJL = Long.MAX_VALUE;
        this.LJLI = null;
        this.LJLIIIL = 0;
        this.LJLIIL = new LinkedHashMap();
        this.LJLIL = false;
        this.LJLILLLLZI = false;
        this.LJLJI = false;
        this.LJLJJI = false;
        this.LJLJJL = 0;
        this.LJLJJLL = 0;
        this.LJLJL = 0L;
        this.LJLJLJ = 0;
        this.LJLJLLL = new LinkedHashMap();
        this.LJLL = new LinkedHashMap();
        this.LJLLI = 0;
        this.LJLLILLLL = 0L;
        this.LJLLJ = new ArrayList();
        this.LJ = cameraManager;
        this.LJJZZIII = VEConfigCenter.getInstance().getValueIgnoreByteBench("veabtest_quick_result_for_single_stream_capture", false).booleanValue();
        if (this.LJII.p) {
            this.LJIIIIZZ = new C1769040w1j(this) { // from class: X.0w22
                @Override // X.InterfaceC1769210w20
                public final void LIZ(CaptureRequest.Builder builder) {
                    builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                    builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                }
            };
        } else {
            this.LJIIIIZZ = new C1769110w1q(this);
        }
        final Looper looper = handler.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0w1c
            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final void dispatchMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                super.dispatchMessage(message);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatch msg = ");
                sb.append(message.what);
                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
                switch (message.what) {
                    case 1000:
                    case 1001:
                        this.r.LJJLIIIJL();
                        break;
                    case 1002:
                        C1768810w1M c1768810w1M = this.r;
                        c1768810w1M.LJJIJL(c1768810w1M.LJLIL);
                        break;
                    case 1003:
                        this.r.LJJLJ(-1000, (Exception) message.obj);
                        break;
                    case 1004:
                        C1768810w1M c1768810w1M2 = this.r;
                        c1768810w1M2.LJJJZ(c1768810w1M2.LIZJ);
                        break;
                    case 1005:
                        this.r.LJFF();
                        break;
                    case 1006:
                    case 1007:
                        this.r.LJJLIIIJJI();
                        break;
                    case 1008:
                        C1766350vxO.LIZLLL("TEImage2Mode", "Process shot single stream timeout.");
                        C1768810w1M c1768810w1M3 = this.r;
                        c1768810w1M3.LJJZZIII(0L, c1768810w1M3.LJJLJLI[c1768810w1M3.LJJLJ]);
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TEImage2Mode_<init>_mHandHelper");
        this.LJJLIIIJJI = (HandlerC1768970w1c) transmitHandler;
        this.LJJLIIIIJ = new CameraCaptureSession.CaptureCallback() { // from class: X.0w1R
            public Integer LIZ = -1;
            public Integer LIZIZ = -1;
            public Integer LIZJ = -1;
            public Integer LIZLLL = -1;

            public final void LIZ(CaptureResult captureResult) {
                int iIntValue;
                boolean z;
                Integer num;
                int i = this.LJ.LJLIIIL;
                boolean z2 = true;
                if (i != 0) {
                    if (i == 1) {
                        Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_PRECAPTURE_TRIGGER);
                        Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                        if (num2 != null && num2.intValue() == 1) {
                            this.LJ.LJLILLLLZI = true;
                            C1766350vxO.LIZLLL("TEImage2Mode", "ae trigger start...");
                        }
                        if (this.LJ.LJLILLLLZI) {
                            if (num3 != null && num3.intValue() != 2 && num3.intValue() != 4) {
                                z2 = false;
                            } else {
                                this.LJ.LJLILLLLZI = false;
                                C1766350vxO.LIZLLL("TEImage2Mode", "ae converge, is shot can do");
                            }
                            if (!this.LIZLLL.equals(num3)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ae state:");
                                sb.append(num3);
                                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb));
                            }
                            this.LIZLLL = num3;
                            if (z2) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C1768810w1M c1768810w1M = this.LJ;
                                long j = jCurrentTimeMillis - c1768810w1M.LJJLIIIJILLIZJL;
                                c1768810w1M.LJLIIIL = 0;
                                c1768810w1M.LJLILLLLZI = false;
                                HandlerC1768970w1c handlerC1768970w1c = c1768810w1M.LJJLIIIJJI;
                                if (handlerC1768970w1c != null) {
                                    QmiHandler.removeMessages2(handlerC1768970w1c, 1007);
                                    sendEmptyMessage(1006);
                                    sendEmptyMessage(1005);
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("send-capture-command consume = ");
                                sb2.append(j);
                                C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                Integer num4 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = -1;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                C1768810w1M c1768810w1M2 = this.LJ;
                if (numValueOf.intValue() != -1 && numValueOf.intValue() != 2 && numValueOf.intValue() != 4) {
                    z = false;
                } else {
                    z = true;
                }
                c1768810w1M2.LJLJJI = z;
                CaptureRequest.Builder builder = this.LJ.LIZJ;
                if (builder == null || (num = (Integer) builder.get(CaptureRequest.CONTROL_AF_TRIGGER)) == null || num.intValue() != 1) {
                    return;
                }
                if (4 != numValueOf.intValue() && 5 != numValueOf.intValue() && -1 != numValueOf.intValue()) {
                    return;
                }
                builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                HandlerC1768970w1c handlerC1768970w1c2 = this.LJ.LJJLIIIJJI;
                if (handlerC1768970w1c2 == null) {
                    return;
                }
                handlerC1768970w1c2.sendEmptyMessage(1004);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
                LIZ(captureResult);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                if (this.LJ.LJLIIIL == 2 && "CAPTURE_REQUEST_TAG_FOR_SHOT".equals(captureRequest.getTag())) {
                    this.LJ.LJLJI = true;
                    C1766350vxO.LIZIZ("TEImage2Mode", "onCaptureFailed: ");
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                int iIntValue4;
                int iIntValue5;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1768810w1M c1768810w1M = this.LJ;
                if (jCurrentTimeMillis - c1768810w1M.LJLLILLLL > 1000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on frame arrived fps: ");
                    sb.append(this.LJ.LJLLI);
                    C1766350vxO.LIZ("TEImage2Mode", StringBuilderCache.release(sb));
                    C1768810w1M c1768810w1M2 = this.LJ;
                    c1768810w1M2.LJLLI = 0;
                    c1768810w1M2.LJLLILLLL = jCurrentTimeMillis;
                } else {
                    c1768810w1M.LJLLI++;
                }
                C1768810w1M c1768810w1M3 = this.LJ;
                c1768810w1M3.getClass();
                Object obj = totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
                if (obj != null) {
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                    if (num != null) {
                        iIntValue5 = num.intValue();
                    } else {
                        iIntValue5 = -1;
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue5);
                    if (numValueOf.intValue() == -1 || numValueOf.intValue() == 4 || numValueOf.intValue() == 5 || numValueOf.intValue() == 2) {
                        synchronized (c1768810w1M3.LJLLJ) {
                            if (((ArrayList) c1768810w1M3.LJLLJ).size() > 60) {
                                ((ArrayList) c1768810w1M3.LJLLJ).remove(0);
                            }
                            ((ArrayList) c1768810w1M3.LJLLJ).add(obj);
                        }
                    }
                }
                this.LJ.LJJLJLI(totalCaptureResult);
                LIZ(totalCaptureResult);
                this.LJ.LJJZZI(totalCaptureResult);
                if (!this.LJ.LJJIJ) {
                    this.LJ.LJJIJIIJIL();
                    this.LJ.LJJIJ = true;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C1768810w1M c1768810w1M4 = this.LJ;
                    long j = jCurrentTimeMillis2 - c1768810w1M4.LJJIJL;
                    long j2 = c1768810w1M4.LJJIJIIJI;
                    long j3 = 0;
                    if (j2 != 0) {
                        j3 = jCurrentTimeMillis2 - j2;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("first preview frame callback arrived! facing = ");
                    sb2.append(this.LJ.LJII.d);
                    sb2.append(" consume = ");
                    sb2.append(j);
                    sb2.append(", session consume: ");
                    sb2.append(this.LJ.LJJIJIL);
                    sb2.append(", camera whole consume: ");
                    sb2.append(j3);
                    C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb2));
                    C1767520vzH.LIZ(j, "te_record_camera2_set_repeating_request_cost");
                }
                if (this.LJ.LJLIIIL == 2) {
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE);
                    Integer num3 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                    Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE);
                    Integer num5 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                    if (num3 != null) {
                        iIntValue2 = num3.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    Integer numValueOf3 = Integer.valueOf(iIntValue2);
                    if (num4 != null) {
                        iIntValue3 = num4.intValue();
                    } else {
                        iIntValue3 = -1;
                    }
                    Integer numValueOf4 = Integer.valueOf(iIntValue3);
                    if (num5 != null) {
                        iIntValue4 = num5.intValue();
                    } else {
                        iIntValue4 = -1;
                    }
                    Integer numValueOf5 = Integer.valueOf(iIntValue4);
                    if (!this.LIZ.equals(numValueOf2) || !this.LIZIZ.equals(numValueOf3) || !this.LIZJ.equals(numValueOf4) || !this.LIZLLL.equals(numValueOf5)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[afMode=");
                        sb3.append(numValueOf2);
                        sb3.append(", afState=");
                        sb3.append(numValueOf3);
                        sb3.append(",aeMode=");
                        sb3.append(numValueOf4);
                        sb3.append(", aeState=");
                        sb3.append(numValueOf5);
                        sb3.append("]");
                        C1766350vxO.LIZ("TEImage2Mode", StringBuilderCache.release(sb3));
                    }
                    this.LIZ = numValueOf2;
                    this.LIZIZ = numValueOf3;
                    this.LIZJ = numValueOf4;
                    this.LIZLLL = numValueOf5;
                    if ("CAPTURE_REQUEST_TAG_FOR_SHOT".equals(totalCaptureResult.getRequest().getTag())) {
                        this.LJ.LJLJI = true;
                        C1766350vxO.LIZLLL("TEImage2Mode", "is shot can do");
                    }
                    if (!this.LJ.LJLJI) {
                        C1766350vxO.LIZ("TEImage2Mode", "discard previous callback");
                    } else if ((numValueOf3.intValue() == -1 || numValueOf3.intValue() == 4 || numValueOf3.intValue() == 5 || numValueOf3.intValue() == 2) && (numValueOf5.intValue() == -1 || numValueOf5.intValue() == 4 || numValueOf5.intValue() == 2)) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        C1768810w1M c1768810w1M5 = this.LJ;
                        long j4 = jCurrentTimeMillis3 - c1768810w1M5.LJJLIIIJILLIZJL;
                        QmiHandler.removeMessages2(c1768810w1M5.LJJLIIIJJI, 1001);
                        sendEmptyMessage(1000);
                        this.LJ.LJLJI = false;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("send-capture-command consume = ");
                        sb4.append(j4);
                        C1766350vxO.LIZLLL("TEImage2Mode", StringBuilderCache.release(sb4));
                        C1767520vzH.LIZ(j4, "te_record_send_capture_command_cost");
                    }
                }
                C1768810w1M c1768810w1M6 = this.LJ;
                int i = c1768810w1M6.LJLJJL + 1;
                c1768810w1M6.LJLJJL = i;
                int i2 = c1768810w1M6.LJLJJLL;
                if (i2 != 0 && i > i2) {
                    c1768810w1M6.LJLJJL = 0;
                    Runtime.getRuntime().gc();
                }
                C1768810w1M c1768810w1M7 = this.LJ;
                int i3 = c1768810w1M7.LJJLJ + 1;
                c1768810w1M7.LJJLJ = i3;
                if (i3 % 5 == 0) {
                    c1768810w1M7.LJJLJ = 0;
                }
                TotalCaptureResult[] totalCaptureResultArr = c1768810w1M7.LJJLJLI;
                if (totalCaptureResultArr != null) {
                    totalCaptureResultArr[c1768810w1M7.LJJLJ] = totalCaptureResult;
                }
                c1768810w1M7.LJL(captureRequest, totalCaptureResult);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
                if (this.LJ.LJLIIIL == 2 && "CAPTURE_REQUEST_TAG_FOR_SHOT".equals(captureRequest.getTag())) {
                    this.LJ.LJLJI = true;
                    C1766350vxO.LIZIZ("TEImage2Mode", "onCaptureBufferLost: ");
                }
            }
        };
    }
}
