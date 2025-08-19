package X;

import Y.ARunnableS371S0100000_35;
import android.graphics.SurfaceTexture;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.camera.ICameraPreview;
import com.ss.android.vesdk.frame.TETextureCapturePipeline;

/* renamed from: X.0vtc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764010vtc extends AbstractC705570RfE implements ICameraPreview {
    public VECameraSettings c;
    public VESize d = new VESize(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public int e = 0;
    public PthreadHandlerThreadV2 f;
    public TransmitHandler g;
    public byte[] h;
    public int i;
    public int j;

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final void LJIILL(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final boolean LJIILLIIL() {
        return true;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final void LJIJ(Object obj, int i) {
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final TECameraSettings getCameraParams() {
        return null;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final VECameraSettings LIZ() {
        return this.c;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final VESize LJIILJJIL() {
        return this.d;
    }

    public final synchronized int LJIL() {
        this.b = false;
        TransmitHandler transmitHandler = this.g;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, new ARunnableS371S0100000_35(this, 23));
            this.g = null;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.f;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
            this.f = null;
        }
        return 0;
    }

    public final synchronized int LJIJJLI() {
        if (this.b) {
            return -2;
        }
        if (this.f == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("VEMockCapture");
            this.f = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.f.getLooper());
            QmiHandler.setName2(transmitHandler, "VEMockCapture_startCapture_handler");
            this.g = transmitHandler;
        }
        this.b = true;
        this.g.post(new ARunnableS371S0100000_35(this, 23));
        return 0;
    }

    public final int LJIILIIL(VECameraSettings vECameraSettings) {
        this.c = vECameraSettings;
        this.d = vECameraSettings.getPreviewSize();
        this.e = Math.min(this.c.getFps(), 60);
        return 0;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final int LJIJI(C1763750vtC<C1764030vte> c1763750vtC) {
        synchronized (this) {
            this.a.LIZIZ();
            for (int i = 0; i < c1763750vtC.LIZJ().size(); i++) {
                this.a.LIZ(c1763750vtC.LIZJ().get(i));
            }
        }
        return LJIJJLI();
    }

    public static void LJIJJ(C1764010vtc c1764010vtc) {
        TECameraFrame tECameraFrame;
        synchronized (c1764010vtc) {
            if (c1764010vtc.b) {
                c1764010vtc.g.postDelayed(new ARunnableS371S0100000_35(c1764010vtc, 23), 1000 / c1764010vtc.e);
            }
            for (int i = 0; i < c1764010vtc.a.LIZJ().size(); i++) {
                C1764030vte c1764030vte = c1764010vtc.a.LIZJ().get(i);
                if (c1764030vte instanceof TETextureCapturePipeline) {
                    int i2 = ((TETextureCapturePipeline) c1764030vte).LJI;
                    InterfaceC1764050vtg interfaceC1764050vtg = c1764030vte.LIZJ;
                    if (interfaceC1764050vtg != null) {
                        if (c1764010vtc.h != null) {
                            tECameraFrame = new TECameraFrame(c1764010vtc.j, c1764010vtc.i, System.nanoTime());
                            tECameraFrame.LJ = false;
                            tECameraFrame.LJFF = true;
                            tECameraFrame.LJ(c1764010vtc.h, 0, TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_ARGB8, 0);
                            c1764010vtc.c.setOutPutMode(VECameraSettings.CAMERA_OUTPUT_MODE.FRAME);
                        } else {
                            VESize vESize = c1764010vtc.d;
                            tECameraFrame = new TECameraFrame(vESize.width, vESize.height, System.nanoTime());
                            tECameraFrame.LJ = false;
                            tECameraFrame.LJFF = true;
                            tECameraFrame.LJFF(i2, 0, null, TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES, 0);
                        }
                        interfaceC1764050vtg.onFrameCaptured(tECameraFrame);
                    }
                }
            }
        }
    }
}
