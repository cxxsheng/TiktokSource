package X;

import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;

/* renamed from: X.0sPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630250sPs<T> extends Maybe<T> {
    public final MaybeSource<T> a;
    public final CompletableSource b;

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.LIZLLL(new C1630240sPr(this.b, interfaceC1629370sOS));
    }

    public C1630250sPs(Maybe maybe, CompletableSource completableSource) {
        this.a = maybe;
        this.b = completableSource;
    }
}
