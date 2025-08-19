package X;

import Y.AFunctionS479S0100000_48;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244851Cmu implements Function<Observable<Throwable>, Observable<Object>> {
    public final int a;
    public final long b;
    public int c;

    @Override // io.reactivex.functions.Function
    public final Observable<Object> apply(Observable<Throwable> observable) {
        Observable<Throwable> arg = observable;
        Intrinsics.checkNotNullParameter(arg, "arg");
        Observable<R> observableFlatMap = arg.flatMap(new AFunctionS479S0100000_48(this, 34));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public C2244851Cmu(int i, long j) {
        this.a = i;
        this.b = j;
    }
}
