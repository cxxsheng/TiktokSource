package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import io.reactivex.disposables.Disposable;

/* renamed from: X.118e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194933118e extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public Disposable a;
    public final MutableLiveData<Integer> b = new MutableLiveData<>(-1);
    public AnonymousClass0213 c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable;
        super.onCleared();
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
    }
}
