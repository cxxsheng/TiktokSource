package X;

import android.graphics.SurfaceTexture;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;

/* renamed from: X.0vtf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764040vtf extends C1764030vte {
    public final SurfaceTexture LJI;
    public final int LJII;

    @Override // X.C1764030vte
    public final SurfaceTexture LIZ() {
        return this.LJI;
    }

    @Override // X.C1764030vte
    public final boolean LIZIZ() {
        return super.LIZIZ();
    }

    public C1764040vtf(int i, SurfaceTexture surfaceTexture, TEFrameSizei tEFrameSizei, InterfaceC1765820vwX interfaceC1765820vwX) {
        super(TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_BUFFER, tEFrameSizei, interfaceC1765820vwX, true, surfaceTexture);
        this.LJI = surfaceTexture;
        this.LJII = i;
    }
}
