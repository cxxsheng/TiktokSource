package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.07md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005607md extends ViewModel {
    public final MutableLiveData<Integer> a;
    public final MutableLiveData<Integer> b;

    public C2005607md() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        mutableLiveData.setValue(10);
        mutableLiveData2.setValue(0);
    }
}
