package X;

import androidx.lifecycle.ViewModel;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0bUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C979760bUh extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
    }
}
