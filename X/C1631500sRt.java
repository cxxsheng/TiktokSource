package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import org.reactivestreams.Subscription;

/* renamed from: X.0sRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631500sRt<T> implements InterfaceC1629260sOH, Subscription {
    public final InterfaceC1631510sRu<? super T> a;
    public Disposable b;

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.b.dispose();
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        this.a.onComplete();
    }

    public C1631500sRt(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.a = interfaceC1631510sRu;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
