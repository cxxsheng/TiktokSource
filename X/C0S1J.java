package X;

import Y.AObserverS388S0200000_17;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;

/* renamed from: X.0S1J, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S1J<T> extends MutableLiveData<T> {
    public T a;

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        super.setValue(t2);
        this.a = t2;
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, C0S1K<T> c0s1k) {
        super.observe(lifecycleOwner, new AObserverS388S0200000_17(this, c0s1k, 1));
    }
}
