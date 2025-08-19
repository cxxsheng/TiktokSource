package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0dyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075160dyZ implements Disposable {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.clear();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    public final void LIZ(Disposable disposable) {
        if (disposable != null) {
            this.a.add(disposable);
        }
    }
}
