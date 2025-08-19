package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626440sJj {
    public final Runnable LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public final Lazy LJ;

    public C1626440sJj(RunnableC1626460sJl runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = runnable;
        this.LIZIZ = 1;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 126));
    }
}
