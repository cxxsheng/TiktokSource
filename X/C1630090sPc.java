package X;

import Y.AFunctionS464S0100000_32;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630090sPc<T, U> extends C1630110sPe<T, U> implements InterfaceC1162204Zt<U> {
    public final InterfaceC1162204Zt<T> LIZIZ;
    public final Function1<T, U> LIZJ;
    public final Function1<U, T> LIZLLL;

    @Override // X.InterfaceC1162304Zu
    public final U getValue() {
        return LJ(this.LIZIZ.getValue(), this.LIZJ);
    }

    @Override // X.InterfaceC1162204Zt, X.InterfaceC1162304Zu
    public final Observable onValueChanged() {
        Observable<R> map = this.LIZIZ.onValueChanged().map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, (C1630090sPc<Object, Object>) 952), 51));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1162304Zu
    public final void setValue(U value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = null;
        this.LIZIZ.setValue(this.LIZLLL.invoke(value));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1630090sPc(InterfaceC1162204Zt<T> original, Function1<? super T, ? extends U> transformer, Function1<? super U, ? extends T> inverseTransformer) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(inverseTransformer, "inverseTransformer");
        this.LIZIZ = original;
        this.LIZJ = transformer;
        this.LIZLLL = inverseTransformer;
    }
}
