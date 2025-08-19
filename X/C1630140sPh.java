package X;

import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630140sPh<T, U> implements Function<T, ObservableSource<U>> {
    public final Function<? super T, ? extends Iterable<? extends U>> a;

    public C1630140sPh(Function<? super T, ? extends Iterable<? extends U>> function) {
        this.a = function;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        Iterable<? extends U> iterableApply = this.a.apply(obj);
        ObjectHelper.requireNonNull(iterableApply, "The mapper returned a null Iterable");
        return new C1629760sP5(iterableApply);
    }
}
