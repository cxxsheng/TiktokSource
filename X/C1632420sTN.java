package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632420sTN<T, U> extends AbstractObservableWithUpstream<T, U> {
    public final Function<? super T, ? extends U> a;

    @Override // io.reactivex.Observable
    public final void subscribeActual(final Observer<? super U> observer) {
        ObservableSource<T> observableSource = this.source;
        final Function<? super T, ? extends U> function = this.a;
        observableSource.subscribe(new AbstractC1633460sV3<T, U>(observer, function) { // from class: X.0sV5
            public final Function<? super T, ? extends U> f;

            @Override // X.InterfaceC1630070sPa
            public final U poll() {
                T tPoll = this.c.poll();
                if (tPoll != null) {
                    U uApply = this.f.apply(tPoll);
                    ObjectHelper.requireNonNull(uApply, "The mapper function returned a null value.");
                    return uApply;
                }
                return null;
            }

            @Override // X.InterfaceC1632100sSr
            public final int requestFusion(int i) {
                return LIZIZ(i);
            }

            @Override // io.reactivex.Observer
            public final void onNext(T t2) {
                if (this.d) {
                    return;
                }
                if (this.e != 0) {
                    this.a.onNext(null);
                    return;
                }
                try {
                    U uApply = this.f.apply(t2);
                    ObjectHelper.requireNonNull(uApply, "The mapper function returned a null value.");
                    this.a.onNext(uApply);
                } catch (Throwable th) {
                    LIZ(th);
                }
            }

            {
                this.f = function;
            }
        });
    }

    public C1632420sTN(ObservableSource<T> observableSource, Function<? super T, ? extends U> function) {
        super(observableSource);
        this.a = function;
    }
}
