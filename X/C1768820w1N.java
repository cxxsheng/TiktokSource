package X;

import android.content.Context;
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
import android.hardware.camera2.params.StreamConfigurationMap;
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
import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0w1N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1768820w1N extends TECameraModeBase {
    public final TransmitHandler LJJLIIIJILLIZJL;
    public InterfaceC1768430w0k LJJLIIIJJI;
    public int LJJLIIIJJIZ;
    public boolean LJJLIIIJL;
    public boolean LJJLIIIJLJLI;
    public int LJJLIIIJLLLLLLLZ;
    public final HandlerC1768950w1a LJJLIIJ;
    public boolean LJJLIL;
    public long LJJLJ;
    public boolean LJJLJLI;
    public long LJJLL;
    public ImageReader LJJZ;
    public TotalCaptureResult LJJZZI;
    public volatile long LJJZZIII;
    public volatile boolean LJL;
    public int LJLI;
    public final TotalCaptureResult[] LJLIIIL;
    public Integer LJLIIL;
    public Integer LJLIL;
    public Integer LJLILLLLZI;
    public Integer LJLJI;

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJIL() {
        return 3;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJJJ() {
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJJJL() {
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJJII() {
        return this.LJII.V0;
    }

    public final boolean LJJLIIIJJIZ() {
        if (this.LJII.h == 8) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int[] LJIJJ() {
        ImageReader imageReader = this.LJJZ;
        if (imageReader == null) {
            return null;
        }
        int width = imageReader.getWidth();
        int height = this.LJJZ.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        return new int[]{width, height};
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public void LJIIL() {
        this.LJJLIIIJLLLLLLLZ = 0;
        QmiHandler.removeCallbacksAndMessages2(this.LJJLIIJ, null);
        this.LJJLJ = 0L;
        this.LJJZZI = null;
        this.LJJLIIIJL = false;
        ImageReader imageReader = this.LJJZ;
        if (imageReader != null) {
            imageReader.close();
            this.LJJZ = null;
        }
        Arrays.fill(this.LJLIIIL, (Object) null);
        this.LJJLIIIJJI = null;
        super.LJIIL();
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int[] LJJIIJ() {
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings.o3) {
            TEFrameSizei tEFrameSizei = tECameraSettings.w;
            int[] iArr = {tEFrameSizei.a, tEFrameSizei.b};
            TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
            if (LJJLIIIJJIZ() && tECameraProviderManager != null) {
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
            C1765120vvP.LJI("TEVideo2Mode", StringBuilderCache.release(sb));
            return iArr;
        }
        ImageReader imageReader = this.LJJZ;
        if (imageReader == null) {
            return null;
        }
        return new int[]{imageReader.getWidth(), this.LJJZ.getHeight()};
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIILLIIL() {
        Handler handlerLJIJJLI;
        TECameraSettings tECameraSettings;
        if (Build.VERSION.SDK_INT >= 28 && this.LJIIIZ != null) {
            ((ArrayList) this.LJJJLZIJ).clear();
            TECameraSettings tECameraSettings2 = this.LJII;
            if (tECameraSettings2.H == 0 && tECameraSettings2.b == 2) {
                List<OutputConfiguration> list = this.LJJJLZIJ;
                TEFrameSizei tEFrameSizei = this.LJII.v;
                ((ArrayList) list).add(new OutputConfiguration(new Size(tEFrameSizei.a, tEFrameSizei.b), SurfaceTexture.class));
                if (this.LJJZ == null && (tECameraSettings = this.LJII) != null && tECameraSettings.C3) {
                    TEFrameSizei tEFrameSizei2 = tECameraSettings.w;
                    LJJLIL(tEFrameSizei2.a, tEFrameSizei2.b);
                }
                if (this.LJJZ != null) {
                    ((ArrayList) this.LJJJLZIJ).add(new OutputConfiguration(this.LJJZ.getSurface()));
                }
                if (this.LJII.n) {
                    handlerLJIJJLI = LJIJJLI();
                } else {
                    handlerLJIJJLI = this.LJIIJJI;
                }
                if (this.LJIIIZ != null) {
                    if (this.LIZJ == null) {
                        if (this.LJII.f8346J.getBoolean("enablePreviewTemplate")) {
                            this.LIZJ = this.LJIIIZ.createCaptureRequest(1);
                        } else {
                            this.LIZJ = this.LJIIIZ.createCaptureRequest(3);
                        }
                    }
                    this.LIZJ.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, new Range(Integer.valueOf(this.LJJIII.a / this.LJII.c.c), Integer.valueOf(this.LJJIII.b / this.LJII.c.c)));
                    LJIILL(null, this.LJJLI, handlerLJIJJLI);
                }
            }
            this.LJJJJZI = false;
            this.LJJJLIIL = false;
        }
    }

    public final void LJJLIIIJILLIZJL() {
        CaptureRequest.Builder builderLJIILJJIL;
        this.LJJLL = System.currentTimeMillis();
        this.LJJLIIIJLLLLLLLZ = 0;
        if (this.LJII.j) {
            if (Build.VERSION.SDK_INT >= 26) {
                builderLJIILJJIL = LJIILJJIL(2);
                if (builderLJIILJJIL != null) {
                    builderLJIILJJIL.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
                }
                C1766350vxO.LIZLLL("TEVideo2Mode", "captureStillPicture set camera2 capture request enable zsl to true.");
            } else {
                builderLJIILJJIL = LJIILJJIL(5);
                C1766350vxO.LIZLLL("TEVideo2Mode", "captureStillPicture use TEMPLATE_ZERO_SHUTTER_LAG to create capture request.");
            }
        } else {
            builderLJIILJJIL = LJIILJJIL(2);
        }
        boolean zLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (builderLJIILJJIL == null) {
            if (!zLJJLIIIJJIZ) {
                LJJLIIIJL(-1001, new Exception("capture build is null"));
                return;
            }
            return;
        }
        ImageReader imageReader = this.LJJZ;
        if (imageReader == null) {
            if (!zLJJLIIIJJIZ) {
                LJJLIIIJL(-1001, new Exception("image reader is null"));
            }
        } else {
            builderLJIILJJIL.addTarget(imageReader.getSurface());
            LJJJJLL(builderLJIILJJIL);
            C1769190w1y c1769190w1yLJIIIIZZ = LJIIIIZZ(builderLJIILJJIL, new CameraCaptureSession.CaptureCallback() { // from class: X.0w1X
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                    super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                    C1766350vxO.LIZIZ("TEVideo2Mode", "captureStillPicture, capture failed");
                    TECameraSettings tECameraSettings = this.LIZ.LJII;
                    tECameraSettings.g2 = 0;
                    if (tECameraSettings.h > 0) {
                        C1766350vxO.LIZIZ("TEVideo2Mode", "onCaptureFailed, disable camera2 zsl");
                    }
                    C1768820w1N c1768820w1N = this.LIZ;
                    c1768820w1N.LJII.h = 0;
                    HandlerC1768950w1a handlerC1768950w1a = c1768820w1N.LJJLIIJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Capture failed: ");
                    sb.append(captureFailure.getReason());
                    handlerC1768950w1a.sendMessage(handlerC1768950w1a.obtainMessage(1003, new Exception(StringBuilderCache.release(sb))));
                    sendEmptyMessage(1002);
                }

                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                    this.LIZ.getClass();
                    TECameraModeBase.LJJJJ(totalCaptureResult);
                    C1768820w1N c1768820w1N = this.LIZ;
                    CaptureRequest.Builder builder = c1768820w1N.LIZJ;
                    if (builder == null) {
                        return;
                    }
                    c1768820w1N.LJJZZI = totalCaptureResult;
                    Integer num = (Integer) builder.get(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER);
                    Integer num2 = (Integer) this.LIZ.LIZJ.get(CaptureRequest.CONTROL_AF_TRIGGER);
                    if ((num != null && num.intValue() == 1) || (num2 != null && num2.intValue() == 1)) {
                        C1766350vxO.LIZLLL("TEVideo2Mode", "need cancel ae af trigger");
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                        C1768820w1N c1768820w1N2 = this.LIZ;
                        C1769190w1y c1769190w1yLJIIIIZZ2 = c1768820w1N2.LJIIIIZZ(c1768820w1N2.LIZJ, null, null, false);
                        if (!c1769190w1yLJIIIIZZ2.LIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onCaptureSequenceCompleted: error = ");
                            sb.append(c1769190w1yLJIIIIZZ2.LIZIZ);
                            C1766350vxO.LJ("TEVideo2Mode", StringBuilderCache.release(sb));
                            return;
                        }
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
                        this.LIZ.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                    }
                    C1768820w1N c1768820w1N3 = this.LIZ;
                    c1768820w1N3.LJJJZ(c1768820w1N3.LIZJ);
                }
            }, this.LJIIJJI, false);
            if (!c1769190w1yLJIIIIZZ.LIZ) {
                LJJLIIIJL(-1001, c1769190w1yLJIIIIZZ.LIZ());
            }
        }
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public int LJJJJIZL() throws CameraAccessException {
        int iIntValue;
        boolean z;
        Surface surfaceLIZLLL;
        Handler handlerLJIJJLI;
        Surface[] surfaceArrLJIIIZ;
        TECameraSettings tECameraSettings;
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
        C1766350vxO.LIZ("TEVideo2Mode", StringBuilderCache.release(sb));
        if (iIntValue != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJJLIL = z;
        this.LJLI = 0;
        TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
        if (this.LJIIIZ != null && tECameraProviderManager != null) {
            int iLJJIJIL = LJJIJIL();
            if (iLJJIJIL != 0) {
                return iLJJIJIL;
            }
            if (this.LJJZ == null && (tECameraSettings = this.LJII) != null && tECameraSettings.C3) {
                TEFrameSizei tEFrameSizei = tECameraSettings.w;
                LJJLIL(tEFrameSizei.a, tEFrameSizei.b);
            }
            TECameraSettings tECameraSettings2 = this.LJII;
            if (!tECameraSettings2.L1 || this.LIZJ == null) {
                if (tECameraSettings2.f8346J.getBoolean("enablePreviewTemplate")) {
                    this.LIZJ = this.LJIIIZ.createCaptureRequest(1);
                } else {
                    this.LIZJ = this.LJIIIZ.createCaptureRequest(3);
                }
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
            } else if (tECameraProviderManager.LIZLLL().LJIIL() == 16) {
                arrayList.add(tECameraProviderManager.LIZJ());
                arrayList.add(tECameraProviderManager.LIZLLL().LIZIZ());
            } else if (tECameraProviderManager.LIZLLL().LJIIL() == 32) {
                int i = this.LJII.d;
                AbstractC1768330w0a abstractC1768330w0a2 = tECameraProviderManager.LIZ;
                if (abstractC1768330w0a2 != null) {
                    surfaceLIZLLL = abstractC1768330w0a2.LIZLLL(i);
                } else {
                    surfaceLIZLLL = null;
                }
                arrayList.add(surfaceLIZLLL);
            } else {
                arrayList.add(tECameraProviderManager.LIZJ());
            }
            if (!this.LJII.S && tECameraProviderManager.LIZLLL().LJ() != null && tECameraProviderManager.LIZLLL().LJFF() == TECameraProviderManager.SURFACE_OPERATION.ADD_SURFACE) {
                arrayList.add(tECameraProviderManager.LIZLLL().LJ());
            }
            Iterator it = arrayList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Surface surface = (Surface) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startPreview, add surface = ");
                sb2.append(surface);
                C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb2));
                this.LIZJ.addTarget(surface);
                if (!surface.isValid()) {
                    z2 = true;
                }
            }
            ImageReader imageReader = this.LJJZ;
            if (imageReader != null) {
                arrayList.add(imageReader.getSurface());
            }
            this.LIZJ.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, new Range(Integer.valueOf(this.LJJIII.a / this.LJII.c.c), Integer.valueOf(this.LJJIII.b / this.LJII.c.c)));
            if (z2) {
                C1766350vxO.LIZIZ("TEVideo2Mode", "start preview may be failed, surface invalid...");
            }
            this.LJJIJ = false;
            this.LJJLJLI = false;
            this.LJJLIIIJLLLLLLLZ = 0;
            this.LJJIJIIJIL = System.currentTimeMillis();
            if (this.LJII.n) {
                handlerLJIJJLI = LJIJJLI();
            } else {
                handlerLJIJJLI = this.LJIIJJI;
            }
            if (!this.LJII.L1) {
                this.LIZLLL = null;
                LJIILL(arrayList, this.LJJLI, handlerLJIJJLI);
            } else {
                if (!((ArrayList) this.LJJJLZIJ).isEmpty() && !this.LJJJLIIL) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ((OutputConfiguration) ((ArrayList) this.LJJJLZIJ).get(i2)).addSurface((Surface) arrayList.get(i2));
                        this.LJJJLIIL = true;
                    }
                }
                if (Build.VERSION.SDK_INT >= 28 && this.LIZLLL != null) {
                    this.LIZLLL.finalizeOutputConfigurations(this.LJJJLZIJ);
                    this.LJJJJZI = true;
                    C1766350vxO.LIZ("TEVideo2Mode", "finalizeOutputConfigurations in startPreview");
                    LJJJLIIL();
                }
            }
            if (this.LIZLLL == null) {
                LJJLIIIJ();
            }
            return 0;
        }
        C1766350vxO.LIZ("TEVideo2Mode", "CameraDevice or ProviderManager is null!");
        return -100;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJIJ(CaptureResult captureResult) {
        LJJLIIIJLJLI(captureResult);
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJJZ(InterfaceC1768430w0k interfaceC1768430w0k) {
        LJJJJZI(interfaceC1768430w0k, this.LJII.d);
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final int LJIJ(TEFocusSettings tEFocusSettings) {
        if (this.LJJLIIIJLLLLLLLZ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("focus action discard, state = ");
            sb.append(this.LJJLIIIJLLLLLLLZ);
            C1766350vxO.LIZIZ("TEVideo2Mode", StringBuilderCache.release(sb));
            return -108;
        }
        if (LJJLIIIJJIZ()) {
            C1766350vxO.LIZLLL("TEVideo2Mode", "Maybe get result from focus callback.");
            this.LJIIIIZZ.LJFF(new CameraCaptureSession.CaptureCallback() { // from class: X.0w29
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                    this.LIZ.LJJLIIJ(captureRequest, totalCaptureResult);
                }
            });
        } else {
            this.LJIIIIZZ.LJFF(null);
        }
        return super.LJIJ(tEFocusSettings);
    }

    public final void LJJLIIIJJI(boolean z) {
        CaptureRequest.Builder builderLJIILJJIL;
        this.LJJLL = System.currentTimeMillis();
        this.LJJLIIIJLLLLLLLZ = 0;
        if (this.LJII.j) {
            if (Build.VERSION.SDK_INT >= 26) {
                builderLJIILJJIL = LJIILJJIL(2);
                if (builderLJIILJJIL != null) {
                    builderLJIILJJIL.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
                }
                C1766350vxO.LIZLLL("TEVideo2Mode", "doCaptureOnReady set camera2 capture request enable zsl to true.");
            } else {
                builderLJIILJJIL = LJIILJJIL(5);
                C1766350vxO.LIZLLL("TEVideo2Mode", "doCaptureOnReady use TEMPLATE_ZERO_SHUTTER_LAG to create capture request.");
            }
        } else {
            builderLJIILJJIL = LJIILJJIL(2);
        }
        boolean zLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (builderLJIILJJIL == null) {
            if (!zLJJLIIIJJIZ) {
                LJJLIIIJL(-1001, new Exception("capture build is null"));
                return;
            }
            return;
        }
        ImageReader imageReader = this.LJJZ;
        if (imageReader == null) {
            if (!zLJJLIIIJJIZ) {
                LJJLIIIJL(-1001, new Exception("image reader is null"));
                return;
            }
            return;
        }
        builderLJIILJJIL.addTarget(imageReader.getSurface());
        LJJJJLL(builderLJIILJJIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCaptureOnReady capture, isStopRepeating=");
        sb.append(z);
        C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb));
        C1769190w1y c1769190w1yLJIIIIZZ = LJIIIIZZ(builderLJIILJJIL, new CameraCaptureSession.CaptureCallback() { // from class: X.0w1Z
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                C1766350vxO.LIZLLL("TEVideo2Mode", "onCaptureCompleted, do capture done");
                sendEmptyMessage(1002);
                this.LIZ.LJJZZI = totalCaptureResult;
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                C1766350vxO.LIZIZ("TEVideo2Mode", "onCaptureCompleted, do capture failed");
                TECameraSettings tECameraSettings = this.LIZ.LJII;
                tECameraSettings.g2 = 0;
                if (tECameraSettings.h > 0) {
                    C1766350vxO.LIZIZ("TEVideo2Mode", "onCaptureFailed, disable camera2 zsl");
                }
                C1768820w1N c1768820w1N = this.LIZ;
                c1768820w1N.LJII.h = 0;
                HandlerC1768950w1a handlerC1768950w1a = c1768820w1N.LJJLIIJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Capture failed: ");
                sb2.append(captureFailure.getReason());
                handlerC1768950w1a.sendMessage(handlerC1768950w1a.obtainMessage(1003, new Exception(StringBuilderCache.release(sb2))));
                sendEmptyMessage(1002);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
                if (this.LIZ.LJII.f8346J.getBoolean("enableShutterSound")) {
                    this.LIZ.LJJLIIIJJI.onShutter();
                }
            }
        }, null, z);
        if (!c1769190w1yLJIIIIZZ.LIZ) {
            LJJLIIIJL(-1001, c1769190w1yLJIIIIZZ.LIZ());
        }
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJJLI(int i) {
        int i2;
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings != null && tECameraSettings.C3) {
            tECameraSettings.V0 = i;
            super.LJJJJLI(i);
            return;
        }
        CaptureRequest.Builder builder = this.LIZJ;
        int i3 = 1;
        if (builder == null) {
            C1766350vxO.LIZIZ("TEVideo2Mode", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -100. Reason: mCaptureRequestBuilder is null");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchFlashMode: ");
            sb.append("CaptureRequest.Builder is null");
            C1766350vxO.LIZIZ("TEVideo2Mode", StringBuilderCache.release(sb));
            InterfaceC1768760w1H interfaceC1768760w1H = this.LJFF;
            int i4 = this.LJII.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchFlashMode:");
            sb2.append("CaptureRequest.Builder is null");
            interfaceC1768760w1H.LIZLLL(i4, -100, StringBuilderCache.release(sb2), this.LJIIIZ);
            InterfaceC1768760w1H interfaceC1768760w1H2 = this.LJFF;
            if (i == 0) {
                i3 = 0;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("switchFlashMode:");
            sb3.append("CaptureRequest.Builder is null");
            interfaceC1768760w1H2.LJFF(i3, StringBuilderCache.release(sb3));
            return;
        }
        if (i != 0) {
            if (i != 2) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -100. Reason: not support flash mode ");
                sb4.append(i);
                C1766350vxO.LIZIZ("TEVideo2Mode", StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Video Mode not support this mode : ");
                sb5.append(i);
                C1766350vxO.LJ("TEVideo2Mode", StringBuilderCache.release(sb5));
                InterfaceC1768760w1H interfaceC1768760w1H3 = this.LJFF;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Video Mode not support this mode : ");
                sb6.append(i);
                interfaceC1768760w1H3.LJFF(-1, StringBuilderCache.release(sb6));
                return;
            }
            builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            this.LIZJ.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            this.LIZJ.set(CaptureRequest.FLASH_MODE, 0);
        }
        this.LJII.V0 = i;
        InterfaceC1768760w1H interfaceC1768760w1H4 = this.LJFF;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("camera2 will change flash mode ");
        sb7.append(i);
        interfaceC1768760w1H4.LJI(104, 0, StringBuilderCache.release(sb7), null);
        C1769190w1y c1769190w1yLJJJZ = LJJJZ(this.LIZJ);
        InterfaceC1768760w1H interfaceC1768760w1H5 = this.LJFF;
        if (c1769190w1yLJJJZ.LIZ) {
            i2 = 0;
        } else {
            i2 = -418;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("camera2 did change flash mode ");
        sb8.append(i);
        interfaceC1768760w1H5.LJI(105, i2, StringBuilderCache.release(sb8), null);
        if (!c1769190w1yLJJJZ.LIZ) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -418. Reason: ");
            sb9.append(c1769190w1yLJJJZ.LIZIZ);
            C1766350vxO.LIZIZ("TEVideo2Mode", StringBuilderCache.release(sb9));
            InterfaceC1768760w1H interfaceC1768760w1H6 = this.LJFF;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("switch flash failed.");
            sb10.append(c1769190w1yLJJJZ.LIZIZ);
            interfaceC1768760w1H6.LJI(-418, -418, StringBuilderCache.release(sb10), this.LJIIIZ);
            InterfaceC1768760w1H interfaceC1768760w1H7 = this.LJFF;
            if (i == 0) {
                i3 = 0;
            }
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("switch flash failed.");
            sb11.append(c1769190w1yLJJJZ.LIZIZ);
            interfaceC1768760w1H7.LJFF(i3, StringBuilderCache.release(sb11));
            return;
        }
        InterfaceC1768760w1H interfaceC1768760w1H8 = this.LJFF;
        if (i == 0) {
            i3 = 0;
        }
        interfaceC1768760w1H8.LJ(i3, "torch success");
    }

    public final void LJJLIIIJLJLI(CaptureResult captureResult) {
        int iIntValue;
        boolean z;
        Integer num;
        int i = this.LJJLIIIJLLLLLLLZ;
        boolean z2 = true;
        if (i != 0) {
            if (i == 1) {
                Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_PRECAPTURE_TRIGGER);
                Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num2 != null && num2.intValue() == 1) {
                    this.LJJLIIIJLJLI = true;
                    C1766350vxO.LIZLLL("TEVideo2Mode", "ae trigger start...");
                }
                if (this.LJJLIIIJLJLI) {
                    if (num3 != null && num3.intValue() != 2 && num3.intValue() != 4) {
                        z2 = false;
                    } else {
                        this.LJJLIIIJLJLI = false;
                        C1766350vxO.LIZLLL("TEVideo2Mode", "ae converge, is shot can do");
                    }
                    if (!this.LJLJI.equals(num3)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ae state:");
                        sb.append(num3);
                        C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb));
                    }
                    this.LJLJI = num3;
                    if (z2) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJLJ;
                        this.LJJLIIIJLLLLLLLZ = 0;
                        this.LJJLIIIJLJLI = false;
                        HandlerC1768950w1a handlerC1768950w1a = this.LJJLIIJ;
                        if (handlerC1768950w1a != null) {
                            QmiHandler.removeMessages2(handlerC1768950w1a, 1007);
                            sendEmptyMessage(1006);
                            sendEmptyMessage(1005);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("send-capture-command consume = ");
                        sb2.append(jCurrentTimeMillis);
                        C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb2));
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
        if (numValueOf.intValue() != -1 && numValueOf.intValue() != 2 && numValueOf.intValue() != 4) {
            z = false;
        } else {
            z = true;
        }
        this.LJJLJLI = z;
        CaptureRequest.Builder builder = this.LIZJ;
        if (builder == null || (num = (Integer) builder.get(CaptureRequest.CONTROL_AF_TRIGGER)) == null || num.intValue() != 1) {
            return;
        }
        if (4 != numValueOf.intValue() && 5 != numValueOf.intValue() && -1 != numValueOf.intValue()) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        HandlerC1768950w1a handlerC1768950w1a2 = this.LJJLIIJ;
        if (handlerC1768950w1a2 == null) {
            return;
        }
        handlerC1768950w1a2.sendEmptyMessage(1004);
    }

    public final void LJJLIIIJL(int i, Exception exc) {
        if (this.LJJLIIIJJI != null) {
            if (this.LJI != null) {
                exc = AbstractC1768600w11.LJLJJI(i, exc);
            }
            this.LJJLIIIJJI.LIZ(exc);
            this.LJJLIIIJJI.LIZJ(this.LJJLIIIJJIZ, exc);
        }
        this.LJJLIIIJLLLLLLLZ = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCaptureFailed, err = ");
        sb.append(exc);
        sb.append(", errCode = ");
        sb.append(i);
        sb.append(", facing = ");
        sb.append(this.LJJLIIIJJIZ);
        C1766350vxO.LJ("TEVideo2Mode", StringBuilderCache.release(sb));
    }

    public final void LJJLIIIJLLLLLLLZ(long j, TotalCaptureResult totalCaptureResult) {
        AbstractC1768330w0a abstractC1768330w0aLIZLLL;
        TECameraProviderManager tECameraProviderManager;
        this.LJJZZIII = 0L;
        C1768800w1L c1768800w1L = this.LJI;
        if (c1768800w1L != null && (tECameraProviderManager = c1768800w1L.LJI) != null) {
            abstractC1768330w0aLIZLLL = tECameraProviderManager.LIZLLL();
        } else {
            abstractC1768330w0aLIZLLL = null;
        }
        boolean zLJJIIZ = TECameraModeBase.LJJIIZ(totalCaptureResult);
        TECameraModeBase.LJJJJ(totalCaptureResult);
        if (abstractC1768330w0aLIZLLL != null) {
            final int i = zLJJIIZ ? 1 : 0;
            InterfaceC1768430w0k interfaceC1768430w0k = new InterfaceC1768430w0k() { // from class: X.0w0N
                @Override // X.InterfaceC1768430w0k
                public final /* synthetic */ void LIZJ(int i2, Exception exc) {
                    TECameraSettings$PictureCallback$CC.$default$onTakenFail(this, exc, i2);
                }

                @Override // X.InterfaceC1768430w0k
                public final /* synthetic */ void onShutter() {
                    TECameraSettings$PictureCallback$CC.$default$onShutter(this);
                }

                @Override // X.InterfaceC1768430w0k
                public final void LIZ(Exception exc) {
                    InterfaceC1768430w0k interfaceC1768430w0k2 = this.LIZIZ.LJJLIIIJJI;
                    if (interfaceC1768430w0k2 != null) {
                        interfaceC1768430w0k2.LIZ(exc);
                    }
                }

                @Override // X.InterfaceC1768430w0k
                public final void LIZIZ(TECameraFrame tECameraFrame, AbstractC1768600w11 abstractC1768600w11) throws CameraAccessException {
                    C1768820w1N c1768820w1N = this.LIZIZ;
                    TECameraSettings tECameraSettings = c1768820w1N.LJII;
                    if (tECameraSettings != null && tECameraSettings.V2) {
                        c1768820w1N.LJJJJL();
                    }
                    if (this.LIZIZ.LJJLIIIJJI != null) {
                        if (tECameraFrame.LIZLLL == null) {
                            tECameraFrame.LIZLLL = new C1764120vtn();
                        }
                        C1764120vtn c1764120vtn = tECameraFrame.LIZLLL;
                        c1764120vtn.LJI = i;
                        c1764120vtn.LIZ = System.currentTimeMillis();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("takePicture...callback result ");
                        sb.append(tECameraFrame.LJII.LIZ.a);
                        sb.append("x");
                        sb.append(tECameraFrame.LJII.LIZ.b);
                        sb.append(", rotation=");
                        sb.append(tECameraFrame.LJII.LIZLLL);
                        C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb));
                        C1768820w1N c1768820w1N2 = this.LIZIZ;
                        c1768820w1N2.LJJLIIIJJI.LIZIZ(tECameraFrame, c1768820w1N2.LJI);
                    }
                }
            };
            synchronized (abstractC1768330w0aLIZLLL.LJIIJJI) {
                abstractC1768330w0aLIZLLL.LJIIL = interfaceC1768430w0k;
                abstractC1768330w0aLIZLLL.LJIILIIL = j;
            }
            C1766350vxO.LIZLLL("TEVideo2Mode", "takePicture...use single picture stream success");
            return;
        }
        C1766350vxO.LIZLLL("TEVideo2Mode", "takePicture...use single picture stream fail");
        InterfaceC1768430w0k interfaceC1768430w0k2 = this.LJJLIIIJJI;
        if (interfaceC1768430w0k2 != null) {
            interfaceC1768430w0k2.LIZ(new NullPointerException(""));
        }
    }

    public final void LJJLIL(int i, int i2) {
        if (this.LJII.h == 8) {
            C1766350vxO.LJ("TEVideo2Mode", "Skip setupImageReader cause by use preview to shot");
            return;
        }
        C1768800w1L c1768800w1L = this.LJI;
        int i3 = 256;
        if (c1768800w1L != null && c1768800w1L.LIZLLL()) {
            C1766350vxO.LIZLLL("TEVideo2Mode", "Can use YUV_420_888 picture format.");
            StreamConfigurationMap streamConfigurationMap = this.LJIIL;
            if (streamConfigurationMap != null && streamConfigurationMap.isOutputSupportedFor(256)) {
                C1766350vxO.LIZLLL("TEVideo2Mode", "Support & set YUV_420_888 picture format.");
                i3 = 35;
            }
        }
        TEFrameSizei tEFrameSizeiLJJIL = LJJIL(i3, null, i, i2, this.LJII.x);
        if (tEFrameSizeiLJJIL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select picture size failed...format: ");
            sb.append(i3);
            C1766350vxO.LIZIZ("TEVideo2Mode", StringBuilderCache.release(sb));
            return;
        }
        this.LJII.w = tEFrameSizeiLJJIL;
        this.LJJZ = ImageReader.newInstance(tEFrameSizeiLJJIL.a, tEFrameSizeiLJJIL.b, i3, 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("image reader width: ");
        sb2.append(this.LJJZ.getWidth());
        sb2.append(", height = ");
        sb2.append(this.LJJZ.getHeight());
        sb2.append(", format: ");
        sb2.append(i3);
        sb2.append(", maxWidth: ");
        sb2.append(this.LJII.x);
        C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb2));
        this.LJJZ.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0w0P
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                TotalCaptureResult totalCaptureResult;
                int i4;
                TECameraFrame.ETEPixelFormat eTEPixelFormat;
                Image imageAcquireNextImage = imageReader.acquireNextImage();
                if (imageAcquireNextImage == null) {
                    this.a.LJJLIIIJL(-1000, new Exception("no image data"));
                    return;
                }
                C1768820w1N c1768820w1N = this.a;
                if (imageAcquireNextImage.getFormat() != 256) {
                    totalCaptureResult = this.a.LJJZZI;
                } else {
                    totalCaptureResult = null;
                }
                c1768820w1N.getClass();
                int width = imageAcquireNextImage.getWidth();
                int height = imageAcquireNextImage.getHeight();
                if (c1768820w1N.LJJLIIIJJIZ == 1) {
                    i4 = 270;
                } else {
                    i4 = 90;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("on image available, consume: ");
                sb3.append(System.currentTimeMillis() - c1768820w1N.LJJLL);
                sb3.append(", size: ");
                sb3.append(width);
                sb3.append("x");
                sb3.append(height);
                sb3.append(", format: ");
                sb3.append(imageAcquireNextImage.getFormat());
                sb3.append(", rotation: ");
                sb3.append(i4);
                C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb3));
                if (c1768820w1N.LJJLIIIJJI != null) {
                    try {
                        C1764160vtr c1764160vtr = new C1764160vtr(imageAcquireNextImage.getPlanes());
                        if (imageAcquireNextImage.getFormat() == 256) {
                            eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG;
                        } else {
                            eTEPixelFormat = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420;
                        }
                        TECameraFrame tECameraFrame = tECameraFrame;
                        TECameraFrame tECameraFrame2 = new TECameraFrame(c1764160vtr, eTEPixelFormat, width, height, i4, c1768820w1N.LJJLIIIJJIZ);
                        C1764120vtn c1764120vtn = new C1764120vtn();
                        c1764120vtn.LJI = TECameraModeBase.LJJIIZ(totalCaptureResult) ? 1 : 0;
                        tECameraFrame.LIZLLL = c1764120vtn;
                        if (imageAcquireNextImage.getFormat() == 35) {
                            c1764120vtn.LIZ = System.currentTimeMillis();
                            c1764120vtn.LIZIZ = totalCaptureResult;
                            byte[] bArr = new byte[((width * height) * 3) / 2];
                            if (C1766340vxN.LJIILL(imageAcquireNextImage, bArr)) {
                                tECameraFrame = new TECameraFrame(bArr, TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21, width, height, i4, c1768820w1N.LJJLIIIJJIZ);
                            } else {
                                C1766350vxO.LJ("TEVideo2Mode", "convert nv21 failed");
                            }
                        }
                        c1768820w1N.LJJLIIIJJI.LIZIZ(tECameraFrame, c1768820w1N.LJI);
                    } catch (RuntimeException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttv2.camera2.TEVideo2Mode", "processCaptureFrame", "java/lang/RuntimeException", ProfileManager.VERSION);
                        c1768820w1N.LJJLIIIJL(-1000, e);
                    }
                }
                this.a.LJJZZI = null;
                imageAcquireNextImage.close();
            }
        }, this.LJJLIIIJILLIZJL);
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final boolean LJJIIZI(CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        TotalCaptureResult totalCaptureResult2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        LJJLIIIJLJLI(totalCaptureResult);
        if (this.LJJLIIIJLLLLLLLZ == 2) {
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE);
            Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
            Integer num3 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE);
            Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = -1;
            }
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = -1;
            }
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            } else {
                iIntValue4 = -1;
            }
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            if (!this.LJLIIL.equals(numValueOf) || !this.LJLIL.equals(numValueOf2) || !this.LJLILLLLZI.equals(numValueOf3) || !this.LJLJI.equals(numValueOf4)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[afMode=");
                sb.append(numValueOf);
                sb.append(", afState=");
                sb.append(numValueOf2);
                sb.append(",aeMode=");
                sb.append(numValueOf3);
                sb.append(", aeState=");
                sb.append(numValueOf4);
                sb.append("]");
                C1766350vxO.LIZ("TEVideo2Mode", StringBuilderCache.release(sb));
            }
            this.LJLIIL = numValueOf;
            this.LJLIL = numValueOf2;
            this.LJLILLLLZI = numValueOf3;
            this.LJLJI = numValueOf4;
            if ("CAPTURE_REQUEST_TAG_FOR_SHOT".equals(totalCaptureResult.getRequest().getTag())) {
                this.LJJLIIIJL = true;
                C1766350vxO.LIZLLL("TEVideo2Mode", "is shot can do");
            }
            if (!this.LJJLIIIJL) {
                C1766350vxO.LIZ("TEVideo2Mode", "discard previous callback");
            } else if ((numValueOf2.intValue() == -1 || numValueOf2.intValue() == 4 || numValueOf2.intValue() == 5 || numValueOf2.intValue() == 2) && (numValueOf4.intValue() == -1 || numValueOf4.intValue() == 4 || numValueOf4.intValue() == 2)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJLJ;
                QmiHandler.removeMessages2(this.LJJLIIJ, 1001);
                sendEmptyMessage(1000);
                this.LJJLIIIJL = false;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("send-capture-command consume = ");
                sb2.append(jCurrentTimeMillis);
                C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb2));
                C1767520vzH.LIZ(jCurrentTimeMillis, "te_record_send_capture_command_cost");
            }
        }
        int i = this.LJLI + 1;
        this.LJLI = i;
        if (i % 5 <= 0) {
            this.LJLI = 0;
            i = 0;
        }
        TotalCaptureResult[] totalCaptureResultArr = this.LJLIIIL;
        if (totalCaptureResultArr != null) {
            if (this.LJIILL && (totalCaptureResult2 = totalCaptureResultArr[i]) != null) {
                this.LJIILL = C1766340vxN.LJII(totalCaptureResult2);
            }
            this.LJLIIIL[i] = totalCaptureResult;
        }
        LJJLIIJ(captureRequest, totalCaptureResult);
        return false;
    }

    public final void LJJLIIJ(CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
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
        if (this.LJJZZIII > 0) {
            if (!this.LJL || this.LJJIL) {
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
                if (System.currentTimeMillis() - this.LJJZZIII > j) {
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
                    C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb));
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
                    C1766350vxO.LIZ("TEVideo2Mode", StringBuilderCache.release(sb2));
                    return;
                }
            }
            HandlerC1768950w1a handlerC1768950w1a = this.LJJLIIJ;
            if (handlerC1768950w1a != null) {
                QmiHandler.removeMessages2(handlerC1768950w1a, 1008);
                sendEmptyMessage(1002);
            }
            this.LJJZZI = totalCaptureResult;
            if ((!this.LJL || this.LJJIL) && (l = (Long) totalCaptureResult.get(TotalCaptureResult.SENSOR_TIMESTAMP)) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            LJJLIIIJLLLLLLLZ(jLongValue, totalCaptureResult);
        }
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJJJJZI(InterfaceC1768430w0k interfaceC1768430w0k, int i) {
        boolean z;
        long j;
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings != null && tECameraSettings.C3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("takePicture, cameraFacing = ");
            sb.append(i);
            C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb));
            super.LJJJJZI(interfaceC1768430w0k, i);
            this.LJJLIIIJJI = interfaceC1768430w0k;
            this.LJJLIIIJJIZ = i;
            this.LJJLIIIJL = false;
            if (LJJLIIIJJIZ()) {
                this.LJJZZIII = System.currentTimeMillis();
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("takePicture...flash strategy: ");
            sb2.append(this.LJII.b1);
            sb2.append(", mCameraLightOn: ");
            sb2.append(this.LJJIL);
            sb2.append(", takeBySingleStreamSuccess=");
            sb2.append(z);
            C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb2));
            if (this.LJJIL) {
                j = 1600;
            } else {
                j = 800;
            }
            if (z) {
                sendEmptyMessageDelayed(1008, j / 2);
            }
            TECameraSettings tECameraSettings2 = this.LJII;
            if (tECameraSettings2.d == 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("takePicture lightOn=");
                sb3.append(this.LJJIL);
                sb3.append(", autoFocus=");
                sb3.append(this.LJJLIL);
                C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb3));
                TECameraSettings tECameraSettings3 = this.LJII;
                int i2 = tECameraSettings3.b1;
                if (i2 == 3) {
                    if (this.LJJIL) {
                        this.LJJLJ = System.currentTimeMillis();
                        this.LJJLIIIJLLLLLLLZ = 2;
                        sendEmptyMessageDelayed(1001, j);
                        this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
                        this.LIZJ.set(CaptureRequest.FLASH_MODE, 2);
                        if (this.LJJLIL) {
                            this.LIZJ.set(CaptureRequest.CONTROL_AF_MODE, 1);
                            this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                            this.LIZJ.setTag("CAPTURE_REQUEST_TAG_FOR_SHOT");
                            LJI(this.LIZJ);
                            this.LIZJ.setTag(null);
                            this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                            this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
                            C1769190w1y c1769190w1yLJJJZ = LJJJZ(this.LIZJ);
                            if (!c1769190w1yLJJJZ.LIZ) {
                                HandlerC1768950w1a handlerC1768950w1a = this.LJJLIIJ;
                                handlerC1768950w1a.sendMessage(handlerC1768950w1a.obtainMessage(1003, c1769190w1yLJJJZ.LIZ()));
                                return;
                            }
                            return;
                        }
                        sendEmptyMessageDelayed(1000, 300L);
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("doCaptureOnReady facing=");
                    sb4.append(this.LJII.d);
                    C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb4));
                    LJJLIIIJJI(this.LJII.V2);
                    return;
                }
                if (i2 == 2) {
                    if (!this.LJJIL && this.LJJLJLI) {
                        C1766350vxO.LIZLLL("TEVideo2Mode", "af converge, do capture...");
                        LJJLIIIJJI(this.LJII.V2);
                        return;
                    }
                    this.LJJLJ = System.currentTimeMillis();
                    this.LJJLIIIJLLLLLLLZ = 2;
                    sendEmptyMessageDelayed(1001, j);
                    if (this.LJJLIL) {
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
                    HandlerC1768950w1a handlerC1768950w1a2 = this.LJJLIIJ;
                    handlerC1768950w1a2.sendMessage(handlerC1768950w1a2.obtainMessage(1003, c1769190w1yLJJJZ2.LIZ()));
                    return;
                }
                if (i2 == 0) {
                    if (!this.LJJIL && this.LJJLJLI) {
                        C1766350vxO.LIZLLL("TEVideo2Mode", "af converge, do capture...");
                        LJJLIIIJILLIZJL();
                        return;
                    }
                    this.LJJLJ = System.currentTimeMillis();
                    this.LJJLIIIJLLLLLLLZ = 1;
                    sendEmptyMessageDelayed(1007, j);
                    if (this.LJJLIL) {
                        this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                    }
                    this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
                    C1769190w1y c1769190w1yLJIIIIZZ = LJIIIIZZ(this.LIZJ, this.LJJLIIIIJ, this.LJIIJJI, false);
                    if (c1769190w1yLJIIIIZZ.LIZ) {
                        return;
                    }
                    HandlerC1768950w1a handlerC1768950w1a3 = this.LJJLIIJ;
                    handlerC1768950w1a3.sendMessage(handlerC1768950w1a3.obtainMessage(1003, c1769190w1yLJIIIIZZ.LIZ()));
                    return;
                }
                if (i2 == 1) {
                    this.LJJLIIIJLLLLLLLZ = 1;
                    if (this.LJJIL) {
                        this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
                        this.LIZJ.set(CaptureRequest.FLASH_MODE, 2);
                    }
                    LJJLIIIJILLIZJL();
                    return;
                }
                this.LJJLIIIJLLLLLLLZ = 1;
                LJJLIIIJJI(tECameraSettings3.V2);
                return;
            }
            if (z) {
                return;
            }
            this.LJJLIIIJLLLLLLLZ = 1;
            LJJLIIIJJI(tECameraSettings2.V2);
            return;
        }
        C1766350vxO.LJ("TEVideo2Mode", "takePicture not enable. Please enable by VECameraSetting.Builder.setEnableTakePicture4VideoMode");
    }

    public C1768820w1N(C1768800w1L c1768800w1L, Context context, CameraManager cameraManager, Handler handler) {
        super(c1768800w1L, context, handler);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TEVideo2Mode_<init>_mUiHandler");
        this.LJJLIIIJILLIZJL = transmitHandler;
        this.LJJLIIIJL = false;
        this.LJJLIIIJLJLI = false;
        this.LJJLIIIJLLLLLLLZ = 0;
        this.LJJLIL = false;
        this.LJJLJ = 0L;
        this.LJJLJLI = false;
        this.LJJLL = 0L;
        this.LJJZZI = null;
        this.LJJZZIII = 0L;
        this.LJL = false;
        this.LJLI = 0;
        this.LJLIIIL = new TotalCaptureResult[5];
        this.LJLIIL = -1;
        this.LJLIL = -1;
        this.LJLILLLLZI = -1;
        this.LJLJI = -1;
        this.LJ = cameraManager;
        this.LJL = VEConfigCenter.getInstance().getValueIgnoreByteBench("veabtest_quick_result_for_single_stream_capture", false).booleanValue();
        if (this.LJII.p) {
            this.LJIIIIZZ = new C1769040w1j(this) { // from class: X.0w23
                @Override // X.InterfaceC1769210w20
                public final void LIZ(CaptureRequest.Builder builder) {
                    builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                    builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                }
            };
        } else {
            this.LJIIIIZZ = new C1769120w1r(this);
        }
        final Looper looper = handler.getLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looper) { // from class: X.0w1a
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
                C1766350vxO.LIZLLL("TEVideo2Mode", StringBuilderCache.release(sb));
                switch (message.what) {
                    case 1000:
                    case 1001:
                        C1768820w1N c1768820w1N = this.r;
                        c1768820w1N.LJJLIIIJJI(c1768820w1N.LJII.V2);
                        break;
                    case 1002:
                        C1768820w1N c1768820w1N2 = this.r;
                        c1768820w1N2.LJJIJL(c1768820w1N2.LJJLIL);
                        break;
                    case 1003:
                        this.r.LJJLIIIJL(-1000, (Exception) message.obj);
                        break;
                    case 1004:
                        C1768820w1N c1768820w1N3 = this.r;
                        c1768820w1N3.LJJJZ(c1768820w1N3.LIZJ);
                        break;
                    case 1005:
                        this.r.LJFF();
                        break;
                    case 1006:
                    case 1007:
                        this.r.LJJLIIIJILLIZJL();
                        break;
                    case 1008:
                        C1766350vxO.LIZLLL("TEVideo2Mode", "Process shot single stream timeout.");
                        int i = this.r.LJLI;
                        if (i % 5 <= 0) {
                            C1766350vxO.LJ("TEVideo2Mode", "Maybe get wrong capture result.");
                            i = 0;
                        }
                        C1768820w1N c1768820w1N4 = this.r;
                        c1768820w1N4.LJJLIIIJLLLLLLLZ(0L, c1768820w1N4.LJLIIIL[i]);
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "TEVideo2Mode_<init>_mHandHelper");
        this.LJJLIIJ = (HandlerC1768950w1a) transmitHandler2;
    }
}
