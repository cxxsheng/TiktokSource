package X;

import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21061917Nm implements C07VH {
    public final C21206317s2 a;
    public final CompositeDisposable b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.dispose();
    }

    public C21061917Nm(C21206317s2 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        this.b = new CompositeDisposable();
    }
}
