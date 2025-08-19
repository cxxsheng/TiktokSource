package X;

import android.graphics.SurfaceTexture;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;

/* renamed from: X.0vte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1764030vte {
    public final TECameraFrame.ETEPixelFormat LIZ;
    public TEFrameSizei LIZIZ;
    public InterfaceC1764050vtg LIZJ;
    public final boolean LIZLLL;
    public SurfaceTexture LJ;
    public boolean LJFF;

    public SurfaceTexture LIZ() {
        return this.LJ;
    }

    public boolean LIZIZ() {
        TEFrameSizei tEFrameSizei = this.LIZIZ;
        if (tEFrameSizei != null && tEFrameSizei.a > 0 && tEFrameSizei.b > 0 && this.LIZJ != null) {
            return true;
        }
        return false;
    }

    public void LIZJ(SurfaceTexture surfaceTexture) {
        this.LJ = surfaceTexture;
    }

    public C1764030vte(TECameraFrame.ETEPixelFormat eTEPixelFormat, SurfaceTexture surfaceTexture) {
        this.LJFF = true;
        this.LIZ = eTEPixelFormat;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = surfaceTexture;
    }

    public C1764030vte(TECameraFrame.ETEPixelFormat eTEPixelFormat, TEFrameSizei tEFrameSizei, InterfaceC1765820vwX interfaceC1765820vwX, boolean z, SurfaceTexture surfaceTexture) {
        this.LJFF = true;
        this.LIZ = eTEPixelFormat;
        this.LIZIZ = tEFrameSizei;
        this.LIZJ = interfaceC1765820vwX;
        this.LIZLLL = z;
        this.LJ = surfaceTexture;
    }
}
