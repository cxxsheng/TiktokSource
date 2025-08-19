package X;

import android.content.Context;
import android.widget.Scroller;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323720kRT extends Scroller {
    public int LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1323720kRT(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 1500;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, this.LIZ);
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.LIZ);
    }
}
