package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0kSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324150kSA extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();
    public final MutableLiveData<C2459209db> b = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.dispose();
    }

    public C1324150kSA() {
        new NextLiveData();
    }
}
