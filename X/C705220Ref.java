package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ref, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705220Ref {
    public final Function0<TextureView> LIZ;
    public final LinkedList<InterfaceC705260Rej> LIZIZ;
    public Surface LIZJ;
    public boolean LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C705220Ref(Function0<? extends TextureView> textureViewProvider) {
        Intrinsics.checkNotNullParameter(textureViewProvider, "textureViewProvider");
        this.LIZ = textureViewProvider;
        this.LIZIZ = new LinkedList<>();
        ((TextureView) textureViewProvider.invoke()).setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0Reg
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                C705220Ref c705220Ref = this.a;
                c705220Ref.LIZLLL = true;
                synchronized (c705220Ref.LIZIZ) {
                    Iterator<InterfaceC705260Rej> it = c705220Ref.LIZIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC705260Rej next = it.next();
                        Intrinsics.checkNotNull(c705220Ref.LIZJ);
                        next.onSurfaceDestroyed();
                    }
                }
                Surface surface2 = this.a.LIZJ;
                Intrinsics.checkNotNull(surface2);
                surface2.release();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                C705220Ref c705220Ref = this.a;
                c705220Ref.LIZLLL = false;
                c705220Ref.LIZJ = new Surface(surface);
                C705220Ref c705220Ref2 = this.a;
                synchronized (c705220Ref2.LIZIZ) {
                    Iterator<InterfaceC705260Rej> it = c705220Ref2.LIZIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC705260Rej next = it.next();
                        Surface surface2 = c705220Ref2.LIZJ;
                        Intrinsics.checkNotNull(surface2);
                        next.LIZIZ(surface2);
                    }
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                C705220Ref c705220Ref = this.a;
                synchronized (c705220Ref.LIZIZ) {
                    Iterator<InterfaceC705260Rej> it = c705220Ref.LIZIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC705260Rej next = it.next();
                        Surface surface2 = c705220Ref.LIZJ;
                        Intrinsics.checkNotNull(surface2);
                        next.LIZ(surface2, i, i2);
                    }
                }
            }
        });
        this.LIZLLL = false;
    }
}
