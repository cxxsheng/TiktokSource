package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21159617kV<T, R> implements InterfaceC21157917kE<R> {
    public final InterfaceC21157917kE<T> LIZ;
    public final Function1<T, R> LIZIZ;

    @Override // X.InterfaceC21157917kE
    public final R getValue() {
        return (R) this.LIZIZ.invoke(this.LIZ.getValue());
    }

    @Override // X.InterfaceC21157917kE
    public final Disposable LIZ(final InterfaceC21158017kF<R> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC21157917kE<T> interfaceC21157917kE = this.LIZ;
        final Function1<T, R> function1 = this.LIZIZ;
        return interfaceC21157917kE.LIZ(new InterfaceC21158017kF<T>(listener, function1) { // from class: X.17kW
            public final InterfaceC21158017kF<R> LIZ;
            public final Function1<T, R> LIZIZ;

            @Override // X.InterfaceC21158017kF
            public final void LIZ(T t2) {
                this.LIZ.LIZ(this.LIZIZ.invoke(t2));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(listener, "original");
                Intrinsics.checkNotNullParameter(function1, "mapper");
                this.LIZ = listener;
                this.LIZIZ = function1;
            }
        });
    }

    public C21159617kV(C21158117kG original, Function1 mapper) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.LIZ = original;
        this.LIZIZ = mapper;
    }
}
