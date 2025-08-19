package X;

import rx.Observable;
import rx.internal.operators.CachedObservable;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H8Q, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8Q<T> extends C2357191H8w implements InterfaceC2355561H2p<T> {
    public static final CachedObservable.ReplayProducer<?>[] j = new CachedObservable.ReplayProducer[0];
    public final Observable<? extends T> f;
    public final C2357211H8y g;
    public volatile CachedObservable.ReplayProducer<?>[] h;
    public boolean i;

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        if (!this.i) {
            this.i = true;
            LIZ(NotificationLite.LIZ);
            this.g.unsubscribe();
            for (CachedObservable.ReplayProducer<?> replayProducer : this.h) {
                replayProducer.replay();
            }
        }
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        if (!this.i) {
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            LIZ(t2);
            for (CachedObservable.ReplayProducer<?> replayProducer : this.h) {
                replayProducer.replay();
            }
        }
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        if (!this.i) {
            this.i = true;
            LIZ(new NotificationLite.OnErrorSentinel(th));
            this.g.unsubscribe();
            for (CachedObservable.ReplayProducer<?> replayProducer : this.h) {
                replayProducer.replay();
            }
        }
    }

    public C1H8Q(Observable<? extends T> observable, int i) {
        super(i);
        this.f = observable;
        this.h = j;
        this.g = new C2357211H8y();
    }
}
