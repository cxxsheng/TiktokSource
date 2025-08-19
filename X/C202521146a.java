package X;

import android.content.Context;
import android.widget.Scroller;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.146a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202521146a extends Scroller {
    public final C1665680tL1 LIZ;
    public final int LIZIZ;
    public boolean LIZJ;

    public C202521146a(Context context) {
        C1665680tL1 c1665680tL1 = new C1665680tL1();
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, c1665680tL1);
        this.LIZ = c1665680tL1;
        this.LIZIZ = 600;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (this.LIZJ) {
            super.startScroll(i, i2, i3, i4, this.LIZIZ);
        } else {
            super.startScroll(i, i2, i3, i4, 600);
        }
    }
}
