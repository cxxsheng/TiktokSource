package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328270Cn8 implements InterfaceC325100Ci1 {
    public CompositeDisposable a;

    public final void LIZ() {
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // X.InterfaceC325100Ci1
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
