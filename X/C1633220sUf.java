package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.operators.observable.ObservableGroupBy;

/* renamed from: X.0sUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633220sUf<K, T> extends AbstractC359310Dw6<K, T> {
    public final ObservableGroupBy.State<T, K> b;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.b.subscribe(observer);
    }

    public C1633220sUf(K k, ObservableGroupBy.State<T, K> state) {
        new Observable<T>(k) { // from class: X.0Dw6
            public final K a;

            {
                this.a = k;
            }
        };
        this.b = state;
    }
}
