package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.026R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026R extends ViewModel {
    public final MutableLiveData<Boolean> a;

    public C026R() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        mutableLiveData.setValue(Boolean.FALSE);
    }
}
