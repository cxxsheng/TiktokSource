package X;

import android.content.Context;
import android.widget.Scroller;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tEK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661530tEK extends Scroller {
    public final C1665670tL0 LIZ;
    public int LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    public C1661530tEK(Context context) {
        C1665670tL0 c1665670tL0 = new C1665670tL0();
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, c1665670tL0);
        this.LIZ = c1665670tL0;
        this.LIZIZ = 600;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(458));
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (this.LIZLLL) {
            super.startScroll(i, i2, i3, i4, this.LIZIZ);
        } else {
            super.startScroll(i, i2, i3, i4, (int) ((Number) this.LIZJ.getValue()).floatValue());
        }
    }
}
