package X;

import android.content.Context;
import android.widget.Scroller;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655620t4n extends Scroller {
    public final C1665650tKy LIZ;
    public int LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    public C1655620t4n(Context context) {
        C1665650tKy c1665650tKy = new C1665650tKy();
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, c1665650tKy);
        this.LIZ = c1665650tKy;
        this.LIZIZ = 600;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(367));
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
