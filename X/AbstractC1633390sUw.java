package X;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* renamed from: X.0sUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1633390sUw<T, R> implements InterfaceC1630820sQn<T>, InterfaceC1630650sQW<R> {
    public final InterfaceC1631510sRu<? super R> a;
    public Subscription b;
    public InterfaceC1630650sQW<T> c;
    public boolean d;
    public int e;

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.b.cancel();
    }

    @Override // X.InterfaceC1630070sPa
    public final void clear() {
        this.c.clear();
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // X.InterfaceC1631510sRu
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    public AbstractC1633390sUw(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
        this.a = interfaceC1631510sRu;
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        this.b.request(j);
    }

    public final void LIZ(Throwable th) throws Throwable {
        C19882812k3.LIZ(th);
        this.b.cancel();
        onError(th);
    }

    public final int LIZIZ(int i) {
        InterfaceC1630650sQW<T> interfaceC1630650sQW = this.c;
        if (interfaceC1630650sQW != null && (i & 4) == 0) {
            int iRequestFusion = interfaceC1630650sQW.requestFusion(i);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion;
            }
            return iRequestFusion;
        }
        return 0;
    }

    @Override // X.InterfaceC1631510sRu
    public void onError(Throwable th) {
        if (this.d) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.b, subscription)) {
            this.b = subscription;
            if (subscription instanceof InterfaceC1630650sQW) {
                this.c = (InterfaceC1630650sQW) subscription;
            }
            this.a.onSubscribe(this);
        }
    }
}
