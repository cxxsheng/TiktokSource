package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;

/* renamed from: X.0z28, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884610z28 implements InterfaceC1884700z2H {
    public CloseableReference<CloseableImage> LIZ;
    public Drawable LIZIZ;
    public final SlcAsyncImageElementView LIZJ;
    public final C1884660z2D LIZLLL;

    @Override // X.InterfaceC1884700z2H
    public final void onFailure() {
        C1884660z2D c1884660z2D = this.LIZLLL;
        c1884660z2D.getClass();
        SlcDebug.assertMainThread();
        if (!c1884660z2D.LIZ) {
            this.LIZJ.LIZ(!r1.a);
        }
    }

    public C1884610z28(SlcAsyncImageElementView slcAsyncImageElementView, C1884660z2D c1884660z2D) {
        this.LIZJ = slcAsyncImageElementView;
        this.LIZLLL = c1884660z2D;
    }

    @Override // X.InterfaceC1884700z2H
    public final void LIZ(CloseableReference<CloseableImage> closeableReference, Drawable drawable) {
        C1884660z2D c1884660z2D = this.LIZLLL;
        c1884660z2D.getClass();
        SlcDebug.assertMainThread();
        if (!c1884660z2D.LIZ) {
            this.LIZ = closeableReference;
            this.LIZIZ = drawable;
            this.LIZJ.LIZLLL(closeableReference, drawable);
        }
    }
}
