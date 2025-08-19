package X;

import io.reactivex.MaybeSource;
import io.reactivex.functions.Predicate;

/* renamed from: X.0sOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629580sOn<T> extends AbstractC1629590sOo<T, T> {
    public final Predicate<? super T> b;

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.LIZLLL(new C1629410sOW(interfaceC1629370sOS, this.b));
    }

    public C1629580sOn(MaybeSource<T> maybeSource, Predicate<? super T> predicate) {
        super(maybeSource);
        this.b = predicate;
    }
}
