package X;

import io.reactivex.functions.Function;

/* renamed from: X.0sRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631130sRI<T, U> implements Function<T, U> {
    public final Class<U> a;

    public C1631130sRI(Class<U> cls) {
        this.a = cls;
    }

    @Override // io.reactivex.functions.Function
    public final U apply(T t2) {
        return this.a.cast(t2);
    }
}
