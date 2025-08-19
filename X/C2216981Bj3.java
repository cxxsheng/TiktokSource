package X;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: X.1Bj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216981Bj3 extends Scroller {
    public C2216981Bj3(Context context) {
        super(context);
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4);
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 200) {
            i5 = 600;
        }
        super.startScroll(i, i2, i3, i4, i5);
    }
}
