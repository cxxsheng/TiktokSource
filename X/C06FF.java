package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.06FF, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FF extends C15875063i {
    public final MutableLiveData<C06FD> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Boolean> h;

    public C06FF() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.g = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.h = mutableLiveData2;
    }
}
