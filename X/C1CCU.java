package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CCU, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CCU implements InterfaceC21480718vC {
    public Surface LIZ;
    public SurfaceTexture LIZIZ;
    public final AtomicBoolean LIZJ;
    public final TextureView LIZLLL;

    @Override // X.InterfaceC21480718vC
    public final View getView() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21480718vC
    public final void release() {
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.LIZIZ = null;
        Surface surface = this.LIZ;
        if (surface != null) {
            surface.release();
        }
        this.LIZ = null;
    }

    public C1CCU(Context context, final TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.LIZJ = new AtomicBoolean(false);
        final TextureView textureView = new TextureView(context);
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.1CCT
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return !this.a.LIZJ.get();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                if (!this.a.LIZJ.get()) {
                    this.a.LIZ = new Surface(surface);
                    C1CCU c1ccu = this.a;
                    c1ccu.LIZIZ = surface;
                    engine.setSurface(c1ccu.LIZ);
                    this.a.LIZJ.set(true);
                    return;
                }
                try {
                    SurfaceTexture surfaceTexture = this.a.LIZIZ;
                    if (surfaceTexture == null) {
                        return;
                    }
                    textureView.setSurfaceTexture(surfaceTexture);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.vi.sur.TextureViewWrapper$realView$1$1", "onSurfaceTextureAvailable", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        this.LIZLLL = textureView;
    }
}
