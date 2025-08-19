package X;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;

/* renamed from: X.0wBN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775020wBN {
    public final SurfaceHolder LIZ;
    public final SurfaceTexture LIZIZ;

    public C1775020wBN(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            this.LIZIZ = surfaceTexture;
            return;
        }
        throw new IllegalArgumentException("surfaceTexture may not be null");
    }

    public C1775020wBN(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null) {
            this.LIZ = surfaceHolder;
            return;
        }
        throw new IllegalArgumentException("surfaceHolder may not be null");
    }
}
