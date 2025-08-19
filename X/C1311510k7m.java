package X;

import android.content.Context;
import android.widget.Scroller;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311510k7m extends Scroller {
    public final C1318610kJE LIZ;
    public int LIZIZ;

    public C1311510k7m(Context context) {
        C1318610kJE c1318610kJE = new C1318610kJE();
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, c1318610kJE);
        this.LIZ = c1318610kJE;
        this.LIZIZ = 600;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.LIZIZ);
    }
}
