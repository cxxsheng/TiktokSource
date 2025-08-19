package X;

import androidx.lifecycle.ViewModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1334770kjI extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.a.clear();
    }

    public final void Yk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.add(disposable);
    }
}
