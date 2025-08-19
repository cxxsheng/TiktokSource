package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355851H3s<T> implements InterfaceC2355971H4e {
    public final Subscriber<? super T> a;
    public final T b;
    public boolean c;

    @Override // X.InterfaceC2355971H4e
    public final void request(long j) throws Throwable {
        if (this.c) {
            return;
        }
        if (j >= 0) {
            if (j == 0) {
                return;
            }
            this.c = true;
            Subscriber<? super T> subscriber = this.a;
            if (subscriber.isUnsubscribed()) {
                return;
            }
            T t2 = this.b;
            try {
                subscriber.onNext(t2);
                if (subscriber.isUnsubscribed()) {
                    return;
                }
                subscriber.onCompleted();
                return;
            } catch (Throwable th) {
                Exceptions.throwOrReport(th, subscriber, t2);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n >= required but it was ");
        sb.append(j);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public C2355851H3s(Subscriber<? super T> subscriber, T t2) {
        this.a = subscriber;
        this.b = t2;
    }
}
