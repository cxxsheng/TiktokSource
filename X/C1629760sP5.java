package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;

/* renamed from: X.0sP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629760sP5<T> extends Observable<T> {
    public final Iterable<? extends T> a;

    public C1629760sP5(Iterable<? extends T> iterable) {
        this.a = iterable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) throws Throwable {
        try {
            Iterator<? extends T> it = this.a.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(observer);
                    return;
                }
                C1629750sP4 c1629750sP4 = new C1629750sP4(observer, it);
                observer.onSubscribe(c1629750sP4);
                if (!c1629750sP4.d) {
                    while (!c1629750sP4.c) {
                        try {
                            T next = c1629750sP4.b.next();
                            ObjectHelper.requireNonNull(next, "The iterator returned a null value");
                            c1629750sP4.a.onNext(next);
                            if (!c1629750sP4.c) {
                                try {
                                    if (!c1629750sP4.b.hasNext()) {
                                        if (!c1629750sP4.c) {
                                            c1629750sP4.a.onComplete();
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    C19882812k3.LIZ(th);
                                    c1629750sP4.a.onError(th);
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            C19882812k3.LIZ(th2);
                            c1629750sP4.a.onError(th2);
                            return;
                        }
                    }
                }
            } catch (Throwable th3) {
                C19882812k3.LIZ(th3);
                EmptyDisposable.error(th3, observer);
            }
        } catch (Throwable th4) {
            C19882812k3.LIZ(th4);
            EmptyDisposable.error(th4, observer);
        }
    }
}
