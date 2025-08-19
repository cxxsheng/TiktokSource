package X;

import java.util.concurrent.atomic.AtomicInteger;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356971H8a<T> extends Subscriber<Observable<T>> {
    public final Subscriber<? super T> a;
    public final InterfaceC1358280lLD<Integer, Throwable, Boolean> b;
    public final C1HAL c;
    public final C2357211H8y d;
    public final C2356591H6o e;
    public final AtomicInteger f = new AtomicInteger();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        this.c.LIZIZ(new C2357071H8k(this, (Observable) obj));
    }

    public C2356971H8a(Subscriber<? super T> subscriber, InterfaceC1358280lLD<Integer, Throwable, Boolean> interfaceC1358280lLD, C1HAL c1hal, C2357211H8y c2357211H8y, C2356591H6o c2356591H6o) {
        this.a = subscriber;
        this.b = interfaceC1358280lLD;
        this.c = c1hal;
        this.d = c2357211H8y;
        this.e = c2356591H6o;
    }
}
