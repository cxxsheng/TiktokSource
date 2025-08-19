package X;

import org.reactivestreams.Subscription;

/* renamed from: X.0sTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632390sTK<T> implements Subscription {
    public final InterfaceC1631510sRu<? super T> a;
    public final T b;
    public boolean c;

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        if (j > 0 && !this.c) {
            this.c = true;
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.a;
            interfaceC1631510sRu.onNext(this.b);
            interfaceC1631510sRu.onComplete();
        }
    }

    public C1632390sTK(T t2, InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b = t2;
        this.a = interfaceC1631510sRu;
    }
}
