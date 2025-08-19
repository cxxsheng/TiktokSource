package X;

import io.reactivex.functions.Function;
import java.util.concurrent.Callable;

/* renamed from: X.0sPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class CallableC1630120sPf<T, U> implements Callable<U>, Function<T, U> {
    public final U a;

    @Override // java.util.concurrent.Callable
    public final U call() {
        return this.a;
    }

    @Override // io.reactivex.functions.Function
    public final U apply(T t2) {
        return this.a;
    }

    public CallableC1630120sPf(U u) {
        this.a = u;
    }
}
