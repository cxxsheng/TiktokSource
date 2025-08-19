package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792050wcq implements InterfaceC1792010wcm {
    public InterfaceC1792040wcp LIZ;
    public Surface LIZIZ;

    @Override // X.InterfaceC1792010wcm
    public final Surface getSurface() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1792010wcm
    public final void LIZ(InterfaceC1792040wcp callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    public C1792050wcq(TextureView textureView) {
        Surface surface;
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            surface = new Surface(surfaceTexture);
        } else {
            surface = null;
        }
        this.LIZIZ = surface;
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0wcr
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture2) {
                Intrinsics.checkNotNullParameter(surfaceTexture2, "surfaceTexture");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture2) {
                Intrinsics.checkNotNullParameter(surfaceTexture2, "surfaceTexture");
                C1792050wcq c1792050wcq = this.a;
                c1792050wcq.LIZIZ = null;
                InterfaceC1792040wcp interfaceC1792040wcp = c1792050wcq.LIZ;
                if (interfaceC1792040wcp != null) {
                    interfaceC1792040wcp.LIZ(c1792050wcq);
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture2, int i, int i2) {
                Intrinsics.checkNotNullParameter(surfaceTexture2, "surfaceTexture");
                C1792050wcq c1792050wcq = this.a;
                InterfaceC1792040wcp interfaceC1792040wcp = c1792050wcq.LIZ;
                if (interfaceC1792040wcp != null) {
                    interfaceC1792040wcp.LIZIZ(c1792050wcq, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture2, int i, int i2) {
                Intrinsics.checkNotNullParameter(surfaceTexture2, "surfaceTexture");
                this.a.LIZIZ = new Surface(surfaceTexture2);
                C1792050wcq c1792050wcq = this.a;
                InterfaceC1792040wcp interfaceC1792040wcp = c1792050wcq.LIZ;
                if (interfaceC1792040wcp != null) {
                    interfaceC1792040wcp.LIZJ(c1792050wcq);
                }
            }
        });
    }
}
