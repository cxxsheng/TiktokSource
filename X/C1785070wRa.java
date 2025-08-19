package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* renamed from: X.0wRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785070wRa extends C1785150wRi {
    public final Surface LJ;

    public C1785070wRa(C1785100wRd c1785100wRd, Surface surface) {
        super(c1785100wRd);
        if (this.LIZIZ == null) {
            this.LIZIZ = c1785100wRd.LIZ.LJFF(surface);
            this.LJ = surface;
            return;
        }
        throw new IllegalStateException("surface already created");
    }

    public C1785070wRa(C1785100wRd c1785100wRd, SurfaceTexture surfaceTexture) {
        super(c1785100wRd);
        if (this.LIZIZ == null) {
            this.LIZIZ = c1785100wRd.LIZ.LJFF(surfaceTexture);
            return;
        }
        throw new IllegalStateException("surface already created");
    }
}
