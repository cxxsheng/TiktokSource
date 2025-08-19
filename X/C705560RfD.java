package X;

import Y.ARunnableS352S0100000_16;
import android.graphics.SurfaceTexture;
import com.bytedance.memoryx.StringBuilderCache;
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

/* renamed from: X.0RfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705560RfD extends AbstractC705570RfE implements ICameraPreview {
    public VECameraSettings c;
    public VESize d = new VESize(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public int e = 30;
    public int f = 8;
    public int g = 30;
    public float h = 1.0f;
    public long i = 0;
    public long j = 0;
    public PthreadHandlerThreadV2 k;
    public TransmitHandler l;

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final void LJIILL(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final /* synthetic */ boolean LJIILLIIL() {
        return ICameraPreview.CC.$default$isMockCapture(this);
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

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final int LJIJI(C1763750vtC<C1764030vte> c1763750vtC) {
        this.a.LIZIZ();
        for (int i = 0; i < c1763750vtC.LIZJ().size(); i++) {
            this.a.LIZ(c1763750vtC.LIZJ().get(i));
        }
        if (this.b) {
            return -2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIEffect: start mock capture, fps: ");
        sb.append(this.e);
        C1765120vvP.LJI("VEMockFixedFrameCapture", StringBuilderCache.release(sb));
        if (this.k == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("VEMockFixedFrameCapture");
            this.k = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.k.getLooper());
            QmiHandler.setName2(transmitHandler, "VEMockFixedFrameCapture_startCapture_handler");
            this.l = transmitHandler;
        }
        this.b = true;
        this.l.post(new ARunnableS352S0100000_16(this, 25));
        return 0;
    }

    public static void LJIILIIL(C705560RfD c705560RfD) {
        int i;
        float f;
        int i2;
        int i3;
        synchronized (c705560RfD) {
            i = c705560RfD.e;
            f = c705560RfD.h;
            i2 = c705560RfD.f;
            i3 = c705560RfD.g;
        }
        if (c705560RfD.b) {
            c705560RfD.l.postDelayed(new ARunnableS352S0100000_16(c705560RfD, 25), 1000 / i);
        }
        long jNanoTime = System.nanoTime();
        long jMin = c705560RfD.i;
        if (c705560RfD.j != 0 && i >= 200) {
            if (i == 200) {
                jMin += Math.min(Math.max((long) (f * (jNanoTime - r3)), (long) ((1.0d / i3) * 1.0E9d)), (long) ((1.0d / i2) * 1.0E9d));
            }
        } else {
            jMin = jNanoTime;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIEffect: pts: ");
        sb.append(jMin / 1000000);
        C1765120vvP.LIZ("VEMockFixedFrameCapture", StringBuilderCache.release(sb));
        for (int i4 = 0; i4 < c705560RfD.a.LIZJ().size(); i4++) {
            InterfaceC1764050vtg interfaceC1764050vtg = c705560RfD.a.LIZJ().get(i4).LIZJ;
            if (interfaceC1764050vtg != null) {
                TECameraFrame tECameraFrame = new TECameraFrame(0, 0, jMin);
                tECameraFrame.LJ = false;
                interfaceC1764050vtg.onFrameCaptured(tECameraFrame);
            }
        }
        c705560RfD.i = jMin;
        c705560RfD.j = jNanoTime;
    }
}
