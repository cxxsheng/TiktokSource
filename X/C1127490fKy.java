package X;

import Y.AConsumerS112S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127490fKy {
    public static boolean LIZ;
    public static C1127480fKx LIZIZ;

    public static void LIZ() {
        boolean z;
        if (LIZIZ == null) {
            C1127480fKx c1127480fKx = new C1127480fKx();
            LIZIZ = c1127480fKx;
            C1127440fKt c1127440fKt = C1127440fKt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startTimer ");
            if (c1127480fKx.LIZIZ == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            c1127440fKt.LIZIZ("TimerSecondTick", StringBuilderCache.release(sb));
            if (c1127480fKx.LIZIZ == null) {
                Observable<Long> observableInterval = Observable.interval(1000L, TimeUnit.MILLISECONDS);
                final ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(c1127480fKx, 211);
                c1127480fKx.LIZIZ = observableInterval.filter(new Predicate(aLambdaS909S0100000_25) { // from class: X.0fKz
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS909S0100000_25, "function");
                        this.a = aLambdaS909S0100000_25;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(c1127480fKx, 212), 119), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(c1127480fKx, 213), 119));
            }
            if (LIZ) {
                C1127480fKx c1127480fKx2 = LIZIZ;
                if (c1127480fKx2 != null) {
                    c1127480fKx2.LIZIZ();
                    return;
                }
                return;
            }
            C1127480fKx c1127480fKx3 = LIZIZ;
            if (c1127480fKx3 == null) {
                return;
            }
            c1127480fKx3.LIZ();
        }
    }
}
