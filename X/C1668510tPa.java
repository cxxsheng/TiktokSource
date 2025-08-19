package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Pair;
import kotlin.Unit;

/* renamed from: X.0tPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668510tPa extends ViewModel implements InterfaceC1406630mbC {
    public final MutableLiveData A;
    public final MutableLiveData B;
    public final MutableLiveData C;
    public final MutableLiveData D;
    public String E;
    public final MutableLiveData F;
    public final MutableLiveData<String> a;
    public final MutableLiveData<String> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<C871930Y2i> e;
    public final MutableLiveData<String> f;
    public final MutableLiveData<Pair<Integer, Integer>> g;
    public final MutableLiveData<Pair<Integer, Integer>> h;
    public final MutableLiveData<Unit> i;
    public final MutableLiveData<String> j;
    public final MutableLiveData<String> k;
    public final MutableLiveData<C968760bCx> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f3605m;
    public final MutableLiveData<String> n;
    public final MutableLiveData<String> o;
    public final MutableLiveData<C1665480tKh> p;
    public boolean q;
    public int r;
    public final MutableLiveData s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData f3606t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final MutableLiveData y;
    public final MutableLiveData z;

    @Override // X.InterfaceC1406630mbC
    public final MutableLiveData cu0() {
        return this.w;
    }

    @Override // X.InterfaceC1406630mbC
    public final MutableLiveData qk1() {
        return this.A;
    }

    public C1668510tPa() {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.c = mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4 = new MutableLiveData<>();
        this.d = mutableLiveData4;
        MutableLiveData<C871930Y2i> mutableLiveData5 = new MutableLiveData<>();
        this.e = mutableLiveData5;
        MutableLiveData<String> mutableLiveData6 = new MutableLiveData<>();
        this.f = mutableLiveData6;
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData7 = new MutableLiveData<>();
        this.j = mutableLiveData7;
        MutableLiveData<String> mutableLiveData8 = new MutableLiveData<>();
        this.k = mutableLiveData8;
        MutableLiveData<C968760bCx> mutableLiveData9 = new MutableLiveData<>();
        this.l = mutableLiveData9;
        MutableLiveData<String> mutableLiveData10 = new MutableLiveData<>();
        this.f3605m = mutableLiveData10;
        MutableLiveData<String> mutableLiveData11 = new MutableLiveData<>();
        this.n = mutableLiveData11;
        MutableLiveData<String> mutableLiveData12 = new MutableLiveData<>();
        this.o = mutableLiveData12;
        MutableLiveData<C1665480tKh> mutableLiveData13 = new MutableLiveData<>();
        this.p = mutableLiveData13;
        this.s = mutableLiveData;
        this.f3606t = mutableLiveData2;
        this.u = mutableLiveData6;
        this.v = mutableLiveData3;
        this.w = mutableLiveData4;
        this.x = mutableLiveData5;
        this.y = mutableLiveData7;
        this.z = mutableLiveData8;
        this.A = mutableLiveData9;
        this.B = mutableLiveData11;
        this.C = mutableLiveData10;
        this.D = mutableLiveData12;
        this.F = mutableLiveData13;
    }

    public final void Yk1(int i) {
        this.d.setValue(Integer.valueOf(i));
    }
}
