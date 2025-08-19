package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.1Adg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188171Adg extends C1363370lTQ implements InterfaceC2187691Acu {
    public C2188161Adf c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData e;
    public final MutableLiveData<C2188161Adf> f;
    public final MutableLiveData g;
    public final MutableLiveData<C2188161Adf> h;
    public final MutableLiveData i;
    public final MutableLiveData<C2188161Adf> j;
    public final MutableLiveData k;

    @Override // X.InterfaceC2187691Acu
    public final void nW0() {
    }

    @Override // X.InterfaceC2187691Acu
    public final void Qa() {
        this.h.postValue(this.c);
    }

    @Override // X.InterfaceC2187691Acu
    public final void pe() {
        this.j.postValue(this.c);
    }

    public C2188171Adg() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        MutableLiveData<C2188161Adf> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        MutableLiveData<C2188161Adf> mutableLiveData3 = new MutableLiveData<>();
        this.h = mutableLiveData3;
        this.i = mutableLiveData3;
        MutableLiveData<C2188161Adf> mutableLiveData4 = new MutableLiveData<>();
        this.j = mutableLiveData4;
        this.k = mutableLiveData4;
    }
}
