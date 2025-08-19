package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X5B, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X5B implements C12BW {
    public final CompositeDisposable a = new CompositeDisposable();

    public final void LIZ() {
        this.a.clear();
    }

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.add(disposable);
    }
}
