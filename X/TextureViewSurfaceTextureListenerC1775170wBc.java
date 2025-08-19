package X;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* renamed from: X.0wBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class TextureViewSurfaceTextureListenerC1775170wBc implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C1775120wBX a;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public TextureViewSurfaceTextureListenerC1775170wBc(C1775120wBX c1775120wBX) {
        this.a = c1775120wBX;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C1775120wBX c1775120wBX = this.a;
        c1775120wBX.p = new C1775060wBR(i, i2);
        c1775120wBX.LJI();
    }
}
