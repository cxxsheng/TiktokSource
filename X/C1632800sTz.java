package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632800sTz<T, K> extends AbstractObservableWithUpstream<T, T> {
    public final Function<? super T, K> a;
    public final BiPredicate<? super K, ? super K> b;

    @Override // io.reactivex.Observable
    public final void subscribeActual(final Observer<? super T> observer) {
        ObservableSource<T> observableSource = this.source;
        final Function<? super T, K> function = this.a;
        final BiPredicate<? super K, ? super K> biPredicate = this.b;
        observableSource.subscribe(new AbstractC1633460sV3<T, T>(observer, function, biPredicate) { // from class: X.0sV2
            public final Function<? super T, K> f;
            public final BiPredicate<? super K, ? super K> g;
            public K h;
            public boolean i;

            @Override // X.InterfaceC1630070sPa
            public final T poll() {
                while (true) {
                    T tPoll = this.c.poll();
                    if (tPoll == null) {
                        return null;
                    }
                    K kApply = this.f.apply(tPoll);
                    if (!this.i) {
                        this.i = true;
                        this.h = kApply;
                        return tPoll;
                    }
                    if (!this.g.test(this.h, kApply)) {
                        this.h = kApply;
                        return tPoll;
                    }
                    this.h = kApply;
                }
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
                    this.a.onNext(t2);
                    return;
                }
                try {
                    K kApply = this.f.apply(t2);
                    if (this.i) {
                        boolean zTest = this.g.test(this.h, kApply);
                        this.h = kApply;
                        if (zTest) {
                            return;
                        }
                    } else {
                        this.i = true;
                        this.h = kApply;
                    }
                    this.a.onNext(t2);
                } catch (Throwable th) {
                    LIZ(th);
                }
            }

            {
                this.f = function;
                this.g = biPredicate;
            }
        });
    }

    public C1632800sTz(ObservableSource<T> observableSource, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
        super(observableSource);
        this.a = function;
        this.b = biPredicate;
    }
}
