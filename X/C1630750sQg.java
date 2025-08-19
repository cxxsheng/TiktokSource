package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import org.reactivestreams.Publisher;

/* renamed from: X.0sQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630750sQg<T> extends Observable<T> {
    public final Publisher<? extends T> a;

    public C1630750sQg(Publisher<? extends T> publisher) {
        this.a = publisher;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.a.subscribe(new C1630740sQf(observer));
    }
}
