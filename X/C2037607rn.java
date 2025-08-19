package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.07rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2037607rn extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final MutableLiveData<Integer> a = new MutableLiveData<>(0);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.setValue(0);
    }
}
