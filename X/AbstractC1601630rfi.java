package X;

import android.graphics.Canvas;
import com.facebook.drawee.generic.RootDrawable;

/* renamed from: X.0rfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1601630rfi extends AbstractC1601660rfl implements InterfaceC1601730rfs {
    public Canvas LIZJ;

    @Override // X.AbstractC1601660rfl
    public final void LJFF() {
        Canvas canvas = this.LIZJ;
        if (canvas != null) {
            C1601620rfh c1601620rfh = (C1601620rfh) this;
            canvas.save();
            canvas.translate(c1601620rfh.LIZJ().LIZLLL.a, c1601620rfh.LIZJ().LIZLLL.b);
            RootDrawable rootDrawable = c1601620rfh.LJ;
            if (rootDrawable != null) {
                rootDrawable.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // X.InterfaceC1601730rfs
    public final void LIZ(Canvas canvas) {
        this.LIZJ = canvas;
    }
}
