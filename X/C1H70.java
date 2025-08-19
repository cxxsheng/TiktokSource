package X;

import java.util.concurrent.atomic.AtomicLong;
import rx.Notification;
import rx.Subscriber;

/* renamed from: X.1H70, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H70<T> extends Subscriber<T> {
    public final Subscriber<? super Notification<T>> a;
    public volatile Notification<T> b;
    public final AtomicLong c = new AtomicLong();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.b = (Notification<T>) Notification.LIZLLL;
        LIZ();
    }

    @Override // rx.Subscriber
    public final void onStart() {
        request(0L);
    }

    public final void LIZ() {
        synchronized (this) {
        }
        AtomicLong atomicLong = this.c;
        if (!this.a.isUnsubscribed()) {
            Notification<T> notification = this.b;
            if (notification != null && atomicLong.get() > 0) {
                this.b = null;
                this.a.onNext(notification);
                if (!this.a.isUnsubscribed()) {
                    this.a.onCompleted();
                    return;
                }
                return;
            }
            synchronized (this) {
            }
        }
    }

    public C1H70(Subscriber<? super Notification<T>> subscriber) {
        this.a = subscriber;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.b = new Notification<>(Notification.Kind.OnError, null, th);
        C2356161H4x.LIZ(th);
        LIZ();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        long j;
        this.a.onNext(new Notification(Notification.Kind.OnNext, t2, null));
        AtomicLong atomicLong = this.c;
        do {
            j = atomicLong.get();
            if (j == Long.MAX_VALUE) {
                return;
            }
        } while (!atomicLong.compareAndSet(j, j - 1));
    }
}
