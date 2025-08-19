package X;

import android.content.Context;
import android.widget.Scroller;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660720tD1 extends Scroller {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public final C1665630tKw LIZLLL;

    @Override // android.widget.Scroller
    public final void abortAnimation() {
        super.abortAnimation();
    }

    @Override // android.widget.Scroller
    public final void setFinalY(int i) {
        super.setFinalY(i);
    }

    public C1660720tD1(Context context) {
        C1665630tKw c1665630tKw = new C1665630tKw();
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, c1665630tKw);
        this.LIZLLL = c1665630tKw;
        this.LIZ = 600;
        this.LIZIZ = 300;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4);
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (this.LIZJ) {
            super.startScroll(i, i2, i3, i4, this.LIZ);
        } else {
            super.startScroll(i, i2, i3, i4, this.LIZIZ);
        }
    }

    @Override // android.widget.Scroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        super.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }
}
