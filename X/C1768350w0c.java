package X;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.view.Surface;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0w0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768350w0c extends AbstractC1768330w0a {
    public Surface LJIILLIIL;
    public Surface LJIIZILJ;
    public SurfaceTexture LJIJ;
    public final float[] LJIJI;
    public final int LJIJJ;

    @Override // X.AbstractC1768330w0a
    public final int LJIIL() {
        return 16;
    }

    @Override // X.AbstractC1768330w0a
    public final Surface LIZIZ() {
        return this.LJIILLIIL;
    }

    @Override // X.AbstractC1768330w0a
    public final Surface LIZJ() {
        return this.LJIIZILJ;
    }

    @Override // X.AbstractC1768330w0a
    public final SurfaceTexture LJI() {
        return this.LJIJ;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIIZILJ() {
        super.LJIIZILJ();
        Surface surface = this.LJIIZILJ;
        if (surface != null) {
            surface.release();
            this.LJIIZILJ = null;
        }
        Surface surface2 = this.LJIILLIIL;
        if (surface2 != null) {
            surface2.release();
            this.LJIILLIIL = null;
        }
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIILLIIL() {
        Surface surface = this.LJIIZILJ;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.LJIJ;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.LJIJ = new SurfaceTexture(this.LJIJJ);
        this.LJIIZILJ = new Surface(this.LJIJ);
        this.LIZ.onNewSurfaceTexture(this.LJIJ);
    }

    @Override // X.AbstractC1768330w0a
    public final int LJIILIIL(StreamConfigurationMap streamConfigurationMap, TEFrameSizei tEFrameSizei) {
        LJIILJJIL(AbstractC1768330w0a.LIZ(streamConfigurationMap.getOutputSizes(SurfaceTexture.class)), tEFrameSizei);
        return 0;
    }

    public C1768350w0c(C1767700vzZ c1767700vzZ, InterfaceC1767730vzc interfaceC1767730vzc) {
        super(c1767700vzZ, interfaceC1767730vzc);
        this.LJIJI = new float[16];
        this.LJIJ = c1767700vzZ.LIZLLL;
        this.LJIJJ = c1767700vzZ.LJ;
        this.LJIIZILJ = new Surface(c1767700vzZ.LIZLLL);
        this.LJIILLIIL = c1767700vzZ.LJI;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIILJJIL(List list, TEFrameSizei tEFrameSizei) {
        if (list != null && ((ArrayList) list).size() > 0) {
            this.LIZJ = C1766340vxN.LIZIZ(list, this.LIZJ, this.LJ.LIZ().l4);
        }
        SurfaceTexture surfaceTexture = this.LJIJ;
        TEFrameSizei tEFrameSizei2 = this.LIZJ;
        surfaceTexture.setDefaultBufferSize(tEFrameSizei2.a, tEFrameSizei2.b);
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.LJIJ, new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0w0U
            public DelegateOnFrameAvailableListener _d_p;

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                C1768350w0c c1768350w0c = this.a;
                if (c1768350w0c.LJ == null) {
                    return;
                }
                surfaceTexture2.getTransformMatrix(c1768350w0c.LJIJI);
                TEFrameSizei tEFrameSizei3 = this.a.LIZJ;
                TECameraFrame tECameraFrame = new TECameraFrame(tEFrameSizei3.a, tEFrameSizei3.b, surfaceTexture2.getTimestamp());
                C1768350w0c c1768350w0c2 = this.a;
                int i = c1768350w0c2.LJIJJ;
                int frameRotation = c1768350w0c2.LJ.getFrameRotation();
                C1768350w0c c1768350w0c3 = this.a;
                tECameraFrame.LJFF(i, frameRotation, c1768350w0c3.LJIJI, c1768350w0c3.LIZIZ, c1768350w0c3.LJ.LJL());
                this.a.LJIILL(tECameraFrame);
            }
        }, this.LJ.getHandler());
    }
}
