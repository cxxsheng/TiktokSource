package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.04ZS, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04ZS extends ViewModel {
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public boolean k;
    public MutableLiveData<Boolean> a = new MutableLiveData<>();
    public C09B5<Boolean> b = new C09B5<>();
    public C09B5<Integer> c = new C09B5<>();
    public C09B5<Boolean> d = new C09B5<>();
    public C09B5<Boolean> g = new C09B5<>();
    public MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();

    public final boolean Yk1() {
        return this.i;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    public final void Zk1() {
        this.g.setValue(Boolean.TRUE);
    }
}
