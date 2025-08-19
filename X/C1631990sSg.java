package X;

import io.reactivex.Emitter;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;

/* renamed from: X.0sSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631990sSg<T, S> implements BiFunction<S, Emitter<T>, S> {
    public final BiConsumer<S, Emitter<T>> LIZ;

    public C1631990sSg(BiConsumer<S, Emitter<T>> biConsumer) {
        this.LIZ = biConsumer;
    }

    @Override // io.reactivex.functions.BiFunction
    public final Object apply(Object obj, Object obj2) {
        this.LIZ.accept(obj, obj2);
        return obj;
    }
}
