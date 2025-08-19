package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;

/* renamed from: X.0vzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1767700vzZ {
    public final boolean LIZ;
    public final TEFrameSizei LIZIZ;
    public final InterfaceC1767590vzO LIZJ;
    public SurfaceTexture LIZLLL;
    public int LJ;
    public final int LJFF;
    public final Surface LJI;
    public final TECameraProviderManager.SURFACE_OPERATION LJII;
    public final Surface LJIIIIZZ;
    public final TECameraFrame.ETEPixelFormat LJIIIZ;
    public boolean LJIIJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProviderSettings: [mIsPreview = ");
        sb.append(this.LIZ);
        sb.append(", mSize = ");
        sb.append(this.LIZIZ);
        sb.append(", mListener = ");
        sb.append(this.LIZJ);
        sb.append(", mSurfaceTexture = ");
        sb.append(this.LIZLLL);
        sb.append(", mTextureOES = ");
        sb.append(this.LJ);
        sb.append(", mImageReaderCount = ");
        sb.append(this.LJFF);
        sb.append(", mPrimary=");
        sb.append(this.LJIIJ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public C1767700vzZ(C1767700vzZ c1767700vzZ) {
        this.LIZ = true;
        this.LJII = TECameraProviderManager.SURFACE_OPERATION.NONE;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_Count;
        this.LJIIJ = true;
        this.LIZ = c1767700vzZ.LIZ;
        this.LIZIZ = c1767700vzZ.LIZIZ;
        this.LIZJ = c1767700vzZ.LIZJ;
        this.LIZLLL = c1767700vzZ.LIZLLL;
        this.LJ = c1767700vzZ.LJ;
        this.LJFF = c1767700vzZ.LJFF;
    }

    public final boolean LIZ(C1767700vzZ c1767700vzZ) {
        if (c1767700vzZ != null && this.LIZ == c1767700vzZ.LIZ) {
            TEFrameSizei tEFrameSizei = this.LIZIZ;
            int i = tEFrameSizei.a;
            TEFrameSizei tEFrameSizei2 = c1767700vzZ.LIZIZ;
            if (i == tEFrameSizei2.a && tEFrameSizei.b == tEFrameSizei2.b && this.LIZJ == c1767700vzZ.LIZJ && this.LIZLLL == c1767700vzZ.LIZLLL && this.LJ == c1767700vzZ.LJ && this.LJFF == c1767700vzZ.LJFF && this.LJIIJ == c1767700vzZ.LJIIJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1767700vzZ(TEFrameSizei tEFrameSizei, InterfaceC1767590vzO interfaceC1767590vzO, SurfaceTexture surfaceTexture, TECameraFrame.ETEPixelFormat eTEPixelFormat) {
        this.LIZ = true;
        this.LJII = TECameraProviderManager.SURFACE_OPERATION.NONE;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_Count;
        this.LJIIJ = true;
        this.LIZIZ = tEFrameSizei;
        this.LIZJ = interfaceC1767590vzO;
        this.LIZLLL = surfaceTexture;
        this.LIZ = false;
        this.LJIIIZ = eTEPixelFormat;
    }

    public C1767700vzZ(InterfaceC1764050vtg interfaceC1764050vtg, SurfaceTexture surfaceTexture, int i, Surface surface, TECameraProviderManager.SURFACE_OPERATION surface_operation) {
        this.LIZ = true;
        this.LJII = TECameraProviderManager.SURFACE_OPERATION.NONE;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_Count;
        this.LJIIJ = true;
        this.LIZJ = interfaceC1764050vtg;
        this.LIZLLL = surfaceTexture;
        this.LJII = surface_operation;
        this.LJIIIIZZ = surface;
        this.LJ = i;
    }

    public C1767700vzZ(TEFrameSizei tEFrameSizei, InterfaceC1767590vzO interfaceC1767590vzO, boolean z, SurfaceTexture surfaceTexture, int i) {
        this.LIZ = true;
        this.LJII = TECameraProviderManager.SURFACE_OPERATION.NONE;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_Count;
        this.LJIIJ = true;
        this.LIZIZ = tEFrameSizei;
        this.LIZJ = interfaceC1767590vzO;
        this.LIZLLL = surfaceTexture;
        this.LJ = i;
        this.LIZ = z;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES;
    }

    public C1767700vzZ(TEFrameSizei tEFrameSizei, InterfaceC1764050vtg interfaceC1764050vtg, boolean z, SurfaceTexture surfaceTexture, TECameraFrame.ETEPixelFormat eTEPixelFormat, int i) {
        this.LIZ = true;
        this.LJII = TECameraProviderManager.SURFACE_OPERATION.NONE;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_Count;
        this.LJIIJ = true;
        this.LIZIZ = tEFrameSizei;
        this.LIZJ = interfaceC1764050vtg;
        this.LIZLLL = surfaceTexture;
        this.LIZ = z;
        this.LJIIIZ = eTEPixelFormat;
        this.LJFF = i;
    }

    public C1767700vzZ(TEFrameSizei tEFrameSizei, InterfaceC1764050vtg interfaceC1764050vtg, boolean z, SurfaceTexture surfaceTexture, int i, Surface surface) {
        this.LIZ = true;
        this.LJII = TECameraProviderManager.SURFACE_OPERATION.NONE;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_Count;
        this.LJIIJ = true;
        this.LIZIZ = tEFrameSizei;
        this.LIZJ = interfaceC1764050vtg;
        this.LIZLLL = surfaceTexture;
        this.LJ = i;
        this.LIZ = z;
        this.LJIIIZ = TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES;
        this.LJI = surface;
    }
}
