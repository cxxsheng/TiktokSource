package X;

import android.graphics.drawable.Drawable;
import com.bytedance.live.artist.render.RenderEntity;
import com.facebook.drawee.generic.RootDrawable;

/* renamed from: X.0rfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601620rfh<T> extends AbstractC1601630rfi {
    public final T LIZLLL;
    public RootDrawable LJ;

    @Override // X.AbstractC1601660rfl
    public final void LIZLLL() {
        C1599120rbf c1599120rbf;
        T t2 = this.LIZLLL;
        if ((t2 instanceof C1599120rbf) && (c1599120rbf = (C1599120rbf) t2) != null) {
            c1599120rbf.LJ = null;
        }
    }

    @Override // X.AbstractC1601660rfl
    public final void LJ() {
        Drawable drawable;
        RootDrawable rootDrawable;
        int i;
        int i2;
        C1599120rbf c1599120rbf;
        C959960ayl c959960ayl;
        C959960ayl c959960ayl2;
        C1599120rbf c1599120rbf2;
        T t2 = this.LIZLLL;
        boolean z = t2 instanceof C1599120rbf;
        C1599120rbf c1599120rbf3 = null;
        if (z && (c1599120rbf2 = (C1599120rbf) t2) != null) {
            drawable = c1599120rbf2.LJ;
        } else {
            drawable = null;
        }
        if (drawable instanceof RootDrawable) {
            rootDrawable = (RootDrawable) drawable;
        } else {
            rootDrawable = null;
        }
        this.LJ = rootDrawable;
        if (z) {
            c1599120rbf3 = (C1599120rbf) t2;
        }
        if (c1599120rbf3 != null && (c959960ayl2 = c1599120rbf3.LJFF) != null) {
            i = c959960ayl2.LIZ;
        } else {
            i = 0;
        }
        if (z && (c1599120rbf = (C1599120rbf) t2) != null && (c959960ayl = c1599120rbf.LJFF) != null) {
            i2 = c959960ayl.LIZIZ;
        } else {
            i2 = 0;
        }
        if (rootDrawable != null) {
            rootDrawable.setBounds(0, 0, i, i2);
        }
        RenderEntity renderEntityLIZJ = LIZJ();
        C1601790rfy c1601790rfy = new C1601790rfy(i, i2);
        C1601790rfy c1601790rfy2 = renderEntityLIZJ.LIZJ;
        c1601790rfy2.a = c1601790rfy.a;
        c1601790rfy2.b = c1601790rfy.b;
    }

    public C1601620rfh(T t2) {
        this.LIZLLL = t2;
    }
}
