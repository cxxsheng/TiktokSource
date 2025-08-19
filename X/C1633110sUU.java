package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

/* renamed from: X.0sUU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633110sUU<T> implements InterfaceC1630820sQn<T>, Subscription {
    public final InterfaceC1631510sRu<? super T> a;
    public final long b;
    public final TimeUnit c;
    public final AbstractC1633840sVf d;
    public final boolean e;
    public Subscription f;

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.f.cancel();
        this.d.dispose();
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        this.d.LIZJ(new Runnable() { // from class: X.0sUW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.a.a.onComplete();
                } finally {
                    this.a.d.dispose();
                }
            }
        }, this.b, this.c);
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        this.f.request(j);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(final T t2) {
        this.d.LIZJ(new Runnable(t2) { // from class: X.0sUX
            public CallbackRunnable _d_p;
            public final T a;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                this.b.a.onNext(this.a);
            }

            {
                this.a = t2;
            }
        }, this.b, this.c);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.f, subscription)) {
            this.f = subscription;
            this.a.onSubscribe(this);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(final Throwable th) {
        long j;
        AbstractC1633840sVf abstractC1633840sVf = this.d;
        Runnable runnable = new Runnable(th) { // from class: X.0sUV
            public CallbackRunnable _d_p;
            public final Throwable a;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.b.a.onError(this.a);
                } finally {
                    this.b.d.dispose();
                }
            }

            {
                this.a = th;
            }
        };
        if (this.e) {
            j = this.b;
        } else {
            j = 0;
        }
        abstractC1633840sVf.LIZJ(runnable, j, this.c);
    }

    public C1633110sUU(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, TimeUnit timeUnit, AbstractC1633840sVf abstractC1633840sVf, boolean z) {
        this.a = interfaceC1631510sRu;
        this.b = j;
        this.c = timeUnit;
        this.d = abstractC1633840sVf;
        this.e = z;
    }
}
