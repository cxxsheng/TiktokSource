package X;

import rx.Observable;
import rx.internal.operators.OperatorGroupBy;

/* renamed from: X.1H6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356501H6f<K, T> extends C2356111H4s<K, T> {
    public final OperatorGroupBy.State<T, K> b;

    public C2356501H6f(K k, OperatorGroupBy.State<T, K> state) {
        new Observable<T>(k, state) { // from class: X.1H4s
            public final K a;

            {
                super(state);
                this.a = k;
            }
        };
        this.b = state;
    }
}
