package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H7L, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H7L<T> implements InterfaceC2356021H4j<C550601yX<T>, T> {
    public final Scheduler a;

    public C1H7L(Scheduler scheduler) {
        this.a = scheduler;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H7M
            public long a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                long jNow = this.c.a.now();
                subscriber.onNext(new Object(jNow - this.a, obj2) { // from class: X.01yX
                    public final long LIZ;
                    public final T LIZIZ;

                    public final int hashCode() {
                        int iHashCode;
                        long j = this.LIZ;
                        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
                        T t2 = this.LIZIZ;
                        if (t2 == null) {
                            iHashCode = 0;
                        } else {
                            iHashCode = t2.hashCode();
                        }
                        return i + iHashCode;
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TimeInterval [intervalInMilliseconds=");
                        sb.append(this.LIZ);
                        sb.append(", value=");
                        sb.append(this.LIZIZ);
                        sb.append("]");
                        return StringBuilderCache.release(sb);
                    }

                    public final boolean equals(Object obj3) {
                        if (this == obj3) {
                            return true;
                        }
                        if (obj3 == null || C550601yX.class != obj3.getClass()) {
                            return false;
                        }
                        C550601yX c550601yX = (C550601yX) obj3;
                        if (this.LIZ != c550601yX.LIZ) {
                            return false;
                        }
                        T t2 = this.LIZIZ;
                        if (t2 == null) {
                            if (c550601yX.LIZIZ != null) {
                                return false;
                            }
                        } else if (!t2.equals(c550601yX.LIZIZ)) {
                            return false;
                        }
                        return true;
                    }

                    {
                        this.LIZIZ = obj2;
                        this.LIZ = j;
                    }
                });
                this.a = jNow;
            }

            {
                this.a = this.c.a.now();
            }
        };
    }
}
