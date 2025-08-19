package X;

import Y.AActionS418S0200000_43;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21158117kG<T> implements InterfaceC21159217kR<T> {
    public final CopyOnWriteArrayList<InterfaceC21158017kF<T>> LIZ = new CopyOnWriteArrayList<>();
    public volatile T LIZIZ;

    @Override // X.InterfaceC21159217kR, X.InterfaceC21157917kE
    public final T getValue() {
        return this.LIZIZ;
    }

    public C21158117kG(T t2) {
        this.LIZIZ = t2;
    }

    @Override // X.InterfaceC21157917kE
    public final Disposable LIZ(InterfaceC21158017kF<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.add(listener);
        Disposable disposableLIZ = Disposables.LIZ(new AActionS418S0200000_43(this, listener, 14));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    @Override // X.InterfaceC21159217kR
    public final void setValue(T t2) {
        this.LIZIZ = t2;
        Iterator<InterfaceC21158017kF<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(t2);
        }
    }
}
