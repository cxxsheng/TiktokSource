package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.0At2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280970At2 implements C08V1 {
    public final MutableLiveData<AbstractC280870Ass> LIZ;
    public final MutableLiveData LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final MutableLiveData LIZLLL;

    @Override // X.C08V1
    public final MutableLiveData LIZ() {
        return this.LIZLLL;
    }

    @Override // X.C08V1
    public final MutableLiveData getLoadState() {
        return this.LIZIZ;
    }

    public C280970At2() {
        MutableLiveData<AbstractC280870Ass> mutableLiveData = new MutableLiveData<>();
        this.LIZ = mutableLiveData;
        this.LIZIZ = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.LIZJ = mutableLiveData2;
        this.LIZLLL = mutableLiveData2;
    }
}
