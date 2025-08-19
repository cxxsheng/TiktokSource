package X;

import Y.AFunctionS462S0100000_29;
import android.text.TextUtils;
import com.ss.android.ugc.rx.MaxRetryException;
import com.ss.android.ugc.rx.RefuseRetryExeption;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;

/* renamed from: X.0lLX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358480lLX implements Function<Observable<? extends Throwable>, Observable<?>> {
    @Override // io.reactivex.functions.Function
    public final Observable<?> apply(Observable<? extends Throwable> observable) {
        return observable.zipWith(Observable.range(0, 2), new BiFunction<Throwable, Integer, Object>() { // from class: X.0lLW
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Throwable th, Integer num) {
                Throwable th2 = th;
                Integer num2 = num;
                if (!(th2 instanceof RefuseRetryExeption)) {
                    int iIntValue = num2.intValue();
                    this.LIZ.getClass();
                    if (iIntValue == 1) {
                        this.LIZ.getClass();
                        if (TextUtils.isEmpty("超过最大重试")) {
                            return new MaxRetryException(th2.getMessage(), th2);
                        }
                        this.LIZ.getClass();
                        return new MaxRetryException("超过最大重试", th2);
                    }
                    return num2;
                }
                return th2;
            }
        }).flatMap(new AFunctionS462S0100000_29(this, 38));
    }
}
