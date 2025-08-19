package X;

/* renamed from: X.0sTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632660sTl<T> extends AbstractC1632670sTm<T> {
    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.a = t2;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a = null;
        this.b = th;
        countDown();
    }
}
