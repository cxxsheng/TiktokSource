package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.1CiC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241931CiC extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public boolean a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData e;
    public int f;

    public C2241931CiC() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        this.d = mutableLiveData2;
        this.e = mutableLiveData2;
        this.f = -1;
    }
}
