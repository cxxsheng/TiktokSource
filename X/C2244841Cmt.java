package X;

import Y.AFunctionS479S0100000_48;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244841Cmt implements Function<Observable<Throwable>, Observable<Object>> {
    public final int a;
    public int b;

    public C2244841Cmt(int i) {
        this.a = i;
    }

    @Override // io.reactivex.functions.Function
    public final Observable<Object> apply(Observable<Throwable> observable) {
        Observable<Throwable> arg = observable;
        Intrinsics.checkNotNullParameter(arg, "arg");
        Observable<R> observableFlatMap = arg.flatMap(new AFunctionS479S0100000_48(this, 8));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
