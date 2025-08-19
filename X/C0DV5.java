package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DV5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DV5 implements InterfaceC362410E2q {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.clear();
    }

    public final void LIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }
}
