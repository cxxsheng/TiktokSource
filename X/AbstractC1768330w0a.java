package X;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Surface;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0w0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1768330w0a {
    public InterfaceC1767590vzO LIZ;
    public TECameraFrame.ETEPixelFormat LIZIZ;
    public TEFrameSizei LIZJ;
    public final TEFrameSizei LIZLLL;
    public final InterfaceC1767730vzc LJ;
    public final boolean LJFF;
    public final int LJI;
    public C1764120vtn LJII;
    public InterfaceC1768430w0k LJIIL;
    public boolean LJIIIIZZ = false;
    public InterfaceC1768170w0K LJIIIZ = null;
    public InterfaceC1766290vxI LJIIJ = null;
    public final Object LJIIJJI = new Object();
    public long LJIILIIL = 0;
    public final C1768400w0h LJIILJJIL = new InterfaceC1767590vzO() { // from class: X.0w0h
        @Override // X.InterfaceC1767590vzO
        public final void onFrameCaptured(TECameraFrame tECameraFrame) {
        }

        @Override // X.InterfaceC1767590vzO
        public final void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
        }
    };
    public final C1768410w0i LJIILL = new InterfaceC1767580vzN() { // from class: X.0w0i
        @Override // X.InterfaceC1767580vzN
        public final void LIZJ(SurfaceTexture surfaceTexture, boolean z) {
        }

        @Override // X.InterfaceC1767590vzO
        public final void onFrameCaptured(TECameraFrame tECameraFrame) {
        }

        @Override // X.InterfaceC1767590vzO
        public final void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
        }
    };

    public Surface LIZIZ() {
        return null;
    }

    public abstract Surface LIZJ();

    public Surface LIZLLL(int i) {
        return null;
    }

    public Surface LJ() {
        return null;
    }

    public TECameraProviderManager.SURFACE_OPERATION LJFF() {
        return null;
    }

    public abstract SurfaceTexture LJI();

    public SurfaceTexture LJII() {
        return null;
    }

    public SurfaceTexture LJIIIIZZ() {
        return null;
    }

    public Surface[] LJIIIZ() {
        return null;
    }

    public Surface[] LJIIJ(int i) {
        return null;
    }

    public int LJIIJJI() {
        return -1;
    }

    public abstract int LJIIL();

    public int LJIILIIL(StreamConfigurationMap streamConfigurationMap, TEFrameSizei tEFrameSizei) {
        return -1;
    }

    public abstract void LJIILJJIL(List list, TEFrameSizei tEFrameSizei);

    public abstract void LJIILLIIL();

    public void LJIJ() {
    }

    public void LJIJI() {
    }

    public void LJIJJ() {
    }

    public void LJIL(Surface surface, TECameraProviderManager.SURFACE_OPERATION surface_operation) {
    }

    public void LJJ(int i, SurfaceTexture surfaceTexture, int i2) {
    }

    public void LJJI(SurfaceTexture surfaceTexture, TECameraProviderManager.SURFACE_OPERATION surface_operation) {
    }

    public void LJJIFFI(int i, Object obj) {
    }

    public void LJIIZILJ() {
        if (this.LIZ instanceof InterfaceC1767580vzN) {
            this.LIZ = this.LJIILL;
        } else {
            this.LIZ = this.LJIILJJIL;
        }
    }

    public void LJIJJLI(InterfaceC1767590vzO interfaceC1767590vzO) {
        this.LIZ = interfaceC1767590vzO;
    }

    public static List<TEFrameSizei> LIZ(Size[] sizeArr) {
        if (sizeArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            arrayList.add(new TEFrameSizei(size.getWidth(), size.getHeight()));
        }
        return arrayList;
    }

    public final void LJIILL(TECameraFrame tECameraFrame) {
        InterfaceC1767590vzO interfaceC1767590vzO = this.LIZ;
        if (interfaceC1767590vzO != null) {
            interfaceC1767590vzO.onFrameCaptured(tECameraFrame);
        }
        synchronized (this.LJIIJJI) {
            InterfaceC1768430w0k interfaceC1768430w0k = this.LJIIL;
            if (interfaceC1768430w0k != null) {
                long j = tECameraFrame.LIZJ;
                long j2 = this.LJIILIIL;
                if (j >= j2 && j2 >= 0) {
                    interfaceC1768430w0k.LIZIZ(tECameraFrame, null);
                    this.LJIIL = null;
                    this.LJIILIIL = -1L;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0w0h] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0w0i] */
    public AbstractC1768330w0a(C1767700vzZ c1767700vzZ, InterfaceC1767730vzc interfaceC1767730vzc) {
        this.LIZJ = new TEFrameSizei();
        this.LJFF = true;
        this.LJI = 1;
        this.LIZIZ = c1767700vzZ.LJIIIZ;
        this.LIZ = c1767700vzZ.LIZJ;
        if (c1767700vzZ.LIZIZ != null) {
            TEFrameSizei tEFrameSizei = c1767700vzZ.LIZIZ;
            this.LIZLLL = new TEFrameSizei(tEFrameSizei.a, tEFrameSizei.b);
        } else {
            this.LIZLLL = new TEFrameSizei(1920, 1080);
        }
        this.LIZJ = c1767700vzZ.LIZIZ;
        this.LJ = interfaceC1767730vzc;
        this.LJFF = c1767700vzZ.LIZ;
        this.LJI = c1767700vzZ.LJFF;
    }
}
