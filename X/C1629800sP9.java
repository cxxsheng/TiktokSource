package X;

import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;

/* renamed from: X.0sP9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629800sP9<T> extends AbstractC1629590sOo<T, T> {
    public final Consumer<? super Disposable> b;
    public final Consumer<? super T> c;
    public final Consumer<? super Throwable> d;
    public final Action e;
    public final Action f;
    public final Action g;

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.LIZLLL(new C1629790sP8(interfaceC1629370sOS, this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1629800sP9(MaybeSource maybeSource, Consumer consumer, Consumer consumer2, Consumer consumer3, Action action, Action action2) {
        super(maybeSource);
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        this.b = consumer;
        this.c = consumer2;
        this.d = consumer3;
        this.e = action;
        this.f = c934070aJ0;
        this.g = action2;
    }
}
