package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.single.SingleZipArray;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* renamed from: X.0sQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630530sQK<T, R> extends Single<R> {
    public final Iterable<? extends SingleSource<? extends T>> a;
    public final Function<? super Object[], ? extends R> b;

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) throws Throwable {
        SingleSource[] singleSourceArr = new SingleSource[8];
        try {
            int i = 0;
            for (SingleSource<? extends T> singleSource : this.a) {
                if (singleSource == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), singleObserver);
                    return;
                }
                if (i == singleSourceArr.length) {
                    singleSourceArr = (SingleSource[]) Arrays.copyOf(singleSourceArr, (i >> 2) + i);
                }
                singleSourceArr[i] = singleSource;
                i++;
            }
            if (i == 0) {
                EmptyDisposable.error(new NoSuchElementException(), singleObserver);
                return;
            }
            if (i == 1) {
                singleSourceArr[0].subscribe(new C1630510sQI(singleObserver, new Function<T, R>() { // from class: X.0sQM
                    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.Object[]] */
                    @Override // io.reactivex.functions.Function
                    public final R apply(T t2) {
                        R rApply = this.a.b.apply(new Object[]{t2});
                        ObjectHelper.requireNonNull(rApply, "The zipper returned a null value");
                        return rApply;
                    }
                }));
                return;
            }
            SingleZipArray.ZipCoordinator zipCoordinator = new SingleZipArray.ZipCoordinator(singleObserver, i, this.b);
            singleObserver.onSubscribe(zipCoordinator);
            for (int i2 = 0; i2 < i && !zipCoordinator.isDisposed(); i2++) {
                singleSourceArr[i2].subscribe(zipCoordinator.observers[i2]);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptyDisposable.error(th, singleObserver);
        }
    }

    public C1630530sQK(Iterable<? extends SingleSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        this.a = iterable;
        this.b = function;
    }
}
