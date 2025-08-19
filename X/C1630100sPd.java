package X;

import Y.AFunctionS464S0100000_32;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630100sPd<T, U> extends C1630110sPe<T, U> implements InterfaceC1162704Zy<U> {
    public final InterfaceC1162704Zy<T> LIZIZ;
    public final Function1<T, U> LIZJ;
    public final Function1<U, T> LIZLLL;

    @Override // X.InterfaceC1162304Zu
    public final U getValue() {
        U uLJ;
        T value = this.LIZIZ.getValue();
        if (value == null || (uLJ = LJ(value, this.LIZJ)) == null) {
            this.LIZ = null;
            return null;
        }
        return uLJ;
    }

    @Override // X.InterfaceC1162704Zy, X.InterfaceC1162304Zu
    public final Observable onValueChanged() {
        Observable<R> map = this.LIZIZ.onValueChanged().map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, (C1630100sPd<Object, Object>) 953), 51));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1162304Zu
    public final void setValue(U u) {
        T tInvoke = null;
        this.LIZ = null;
        InterfaceC1162704Zy<T> interfaceC1162704Zy = this.LIZIZ;
        if (u != null) {
            tInvoke = this.LIZLLL.invoke(u);
        }
        interfaceC1162704Zy.setValue(tInvoke);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1630100sPd(InterfaceC1162704Zy<T> original, Function1<? super T, ? extends U> transformer, Function1<? super U, ? extends T> inverseTransformer) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(inverseTransformer, "inverseTransformer");
        this.LIZIZ = original;
        this.LIZJ = transformer;
        this.LIZLLL = inverseTransformer;
    }
}
