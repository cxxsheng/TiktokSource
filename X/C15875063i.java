package X;

import androidx.lifecycle.ViewModel;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.063i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C15875063i extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
        super.onCleared();
    }
}
