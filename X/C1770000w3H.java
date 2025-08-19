package X;

import X.C1770000w3H;
import X.InterfaceC1769620w2f;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770000w3H implements InterfaceC1769900w37 {
    public final InterfaceC1769620w2f LIZ;
    public final TextureView.SurfaceTextureListener LIZIZ;
    public final boolean LIZJ;
    public final TextureView LIZLLL;
    public Surface LJ;

    @Override // X.InterfaceC1769900w37
    public final Surface LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1769900w37
    public final View LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1769900w37
    public final void release() {
        this.LIZLLL.setSurfaceTextureListener(null);
    }

    public C1770000w3H(Context context, InterfaceC1769620w2f previewController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewController, "previewController");
        this.LIZ = previewController;
        this.LIZIZ = null;
        this.LIZJ = true;
        TextureView textureView = new TextureView(context);
        this.LIZLLL = textureView;
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.bytedance.creativex.litecam.preview.PreviewTextureViewHandler$listener$1
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture texture) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.LIZIZ;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(texture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                C1770000w3H c1770000w3H = this.a;
                c1770000w3H.LIZ.LJ(AFLambdaS365S0000000_12.get$arr$(81), c1770000w3H.LIZJ);
                C1770000w3H c1770000w3H2 = this.a;
                c1770000w3H2.LJ = null;
                TextureView.SurfaceTextureListener surfaceTextureListener = c1770000w3H2.LIZIZ;
                if (surfaceTextureListener != null) {
                    return surfaceTextureListener.onSurfaceTextureDestroyed(texture);
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture texture, int i, int i2) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.LIZIZ;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(texture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture texture, int i, int i2) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.LIZIZ;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(texture, i, i2);
                }
                Surface surface = new Surface(texture);
                C1770000w3H c1770000w3H = this.a;
                c1770000w3H.LJ = surface;
                InterfaceC1769620w2f interfaceC1769620w2f = c1770000w3H.LIZ;
                String DEVICE = Build.DEVICE;
                Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                interfaceC1769620w2f.LJIIJJI(surface, DEVICE, AFLambdaS365S0000000_12.get$arr$(80));
            }
        });
    }
}
