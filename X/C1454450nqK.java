package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.0nqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454450nqK extends ViewModel {
    public Long a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<Integer> e;

    public C1454450nqK() {
        Boolean bool = Boolean.FALSE;
        this.b = new MutableLiveData<>(bool);
        this.c = new MutableLiveData<>(bool);
        this.d = new MutableLiveData<>(2);
        this.e = new MutableLiveData<>();
    }
}
