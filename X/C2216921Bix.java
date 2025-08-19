package X;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: X.1Bix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216921Bix extends Scroller {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C2216921Bix(Context context) {
        super(context);
    }

    public C2216921Bix(Context context, int i) {
        super(context, null);
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4);
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5);
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    @Override // android.widget.Scroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        super.fling(i, i2, i3, i4, i5, i6, i7, i8);
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
