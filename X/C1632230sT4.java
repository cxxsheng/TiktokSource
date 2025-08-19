package X;

import Y.AFunctionS464S0100000_32;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* renamed from: X.0sT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632230sT4 implements Function<Flowable<Throwable>, Publisher<?>> {
    public final long a;
    public final long b;
    public final TimeUnit c;
    public int d;

    public C1632230sT4(TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.a = 3L;
        this.b = 1L;
        this.c = timeUnit;
    }

    @Override // io.reactivex.functions.Function
    public final Publisher<?> apply(Flowable<Throwable> flowable) {
        Flowable<Throwable> t2 = flowable;
        Intrinsics.checkNotNullParameter(t2, "t");
        Publisher publisherLJIILL = t2.LJIILL(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 993), 53));
        Intrinsics.checkNotNullExpressionValue(publisherLJIILL, "flatMap(...)");
        return publisherLJIILL;
    }
}
