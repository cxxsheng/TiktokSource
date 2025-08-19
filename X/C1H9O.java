package X;

import rx.Observable;
import rx.Subscriber;
import rx.internal.operators.BufferUntilSubscriber;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H9O, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9O<T> implements Observable.OnSubscribe<T> {
    public final BufferUntilSubscriber.State<T> a;

    public C1H9O(BufferUntilSubscriber.State<T> state) {
        this.a = state;
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        boolean z;
        Subscriber subscriber = (Subscriber) obj;
        if (this.a.casObserverRef(null, subscriber)) {
            subscriber.add(new C1H9X(new C1H48() { // from class: X.1H9R
                @Override // X.C1H48
                public final void call() {
                    this.a.a.set(BufferUntilSubscriber.c);
                }
            }));
            synchronized (this.a.guard) {
                BufferUntilSubscriber.State<T> state = this.a;
                if (!state.emitting) {
                    z = true;
                    state.emitting = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                return;
            }
            while (true) {
                Object objPoll = this.a.buffer.poll();
                if (objPoll != null) {
                    NotificationLite.LIZ(this.a.get(), objPoll);
                } else {
                    synchronized (this.a.guard) {
                        if (this.a.buffer.isEmpty()) {
                            this.a.emitting = false;
                            return;
                        }
                    }
                }
            }
        } else {
            subscriber.onError(new IllegalStateException("Only one subscriber allowed!"));
        }
    }
}
