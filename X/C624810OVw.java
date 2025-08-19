package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624810OVw implements InterfaceC623690ORo {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // X.InterfaceC623690ORo
    public final void clearDisposable() {
        this.a.clear();
    }

    @Override // X.InterfaceC623690ORo
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // X.InterfaceC623690ORo
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }
}
