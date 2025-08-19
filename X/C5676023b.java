package X;

import androidx.lifecycle.ViewModel;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.023b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C5676023b extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }
}
