package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGA implements C0OGQ {
    public CompositeDisposable a;

    @Override // X.C0OGQ
    public final void LJLLILLLL() {
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // X.C0OGQ
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable == null) {
            compositeDisposable = new CompositeDisposable();
        }
        this.a = compositeDisposable;
        compositeDisposable.add(disposable);
        return disposable;
    }
}
