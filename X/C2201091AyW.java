package X;

import Y.AFunctionS477S0100000_46;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201091AyW implements Function<Observable<? extends Throwable>, Observable<?>> {
    public static final /* synthetic */ int e = 0;
    public final int a;
    public final long b;
    public final WeakReference<Function1<Throwable, Boolean>> c;
    public final AtomicInteger d;

    @Override // io.reactivex.functions.Function
    public final Observable<?> apply(Observable<? extends Throwable> observable) {
        Observable<? extends Throwable> attempts = observable;
        Intrinsics.checkNotNullParameter(attempts, "attempts");
        Observable observableFlatMap = attempts.flatMap(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this, 555), 25));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public C2201091AyW(int i) {
        AFLambdaS356S0000000_4 doRetry = AFLambdaS356S0000000_4.get$arr$(441);
        Intrinsics.checkNotNullParameter(doRetry, "doRetry");
        this.a = i;
        this.b = 1000L;
        this.c = new WeakReference<>(doRetry);
        this.d = new AtomicInteger(0);
    }
}
