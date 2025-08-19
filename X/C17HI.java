package X;

import X.C17HH;
import Y.ARunnableS174S0200000_43;
import Y.ARunnableS92S0300000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17HI, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HI<INPUT, OUTPUT, T extends C17HH<INPUT, OUTPUT>> implements C17HK<OUTPUT, T> {
    public final C17HK<OUTPUT, T> LIZ;

    public C17HI(C17HE delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    @Override // X.C17HK
    public final void LIZ(T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C539901wo.LIZ(new ARunnableS174S0200000_43(this, task, 4));
    }

    @Override // X.C17HK
    public final void LIZIZ(T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C539901wo.LIZ(new ARunnableS174S0200000_43(this, task, 3));
    }

    @Override // X.C17HK
    public final void LIZJ(T task, C14SL<? extends OUTPUT, ? extends Exception> result) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(result, "result");
        C539901wo.LIZ(new ARunnableS92S0300000_43(this, task, result, 0));
    }
}
