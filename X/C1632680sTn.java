package X;

/* renamed from: X.0sTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632680sTn<T> extends AbstractC1632670sTm<T> {
    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.a == null) {
            this.b = th;
        }
        countDown();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.a == null) {
            this.a = t2;
            this.c.dispose();
            countDown();
        }
    }
}
