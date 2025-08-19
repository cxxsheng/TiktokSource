package X;

import android.content.Context;
import android.widget.Scroller;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EXP, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EXP extends Scroller {
    public final C1EXR LIZ;
    public final int LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EXP(Context context, C1EXR interpolator) {
        super(context, interpolator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.LIZIZ = 600;
        this.LIZ = interpolator;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (this.LIZJ) {
            i5 = this.LIZIZ;
        }
        super.startScroll(i, i2, i3, i4, i5);
    }
}
