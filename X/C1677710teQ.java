package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677710teQ extends ViewModel implements InterfaceC987503mo {
    public final MutableLiveData<Integer> a;
    public final MutableLiveData<Integer> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Unit> g;
    public final QArchLiveData<Pair<Integer, Integer>> h;
    public View i;
    public final MutableLiveData j;
    public final MutableLiveData k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData f3632m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public boolean q;
    public final QArchLiveData<Pair<Integer, Integer>> r;

    @Override // X.InterfaceC987503mo
    public final View K50() {
        return this.i;
    }

    @Override // X.InterfaceC987503mo
    public final QArchLiveData<Pair<Integer, Integer>> QG() {
        return this.r;
    }

    @Override // X.InterfaceC987503mo
    public final MutableLiveData Y00() {
        return this.p;
    }

    @Override // X.InterfaceC987503mo
    public final MutableLiveData e91() {
        return this.l;
    }

    @Override // X.InterfaceC987503mo
    public final MutableLiveData g90() {
        return this.j;
    }

    @Override // X.InterfaceC987503mo
    public final MutableLiveData pv0() {
        return this.k;
    }

    @Override // X.InterfaceC987503mo
    public final MutableLiveData u80() {
        return this.f3632m;
    }

    @Override // X.InterfaceC987503mo
    public final MutableLiveData vm0() {
        return this.o;
    }

    @Override // X.InterfaceC987503mo
    public final boolean wk0() {
        return this.q;
    }

    @Override // X.InterfaceC987503mo
    public final MutableLiveData zQ0() {
        return this.n;
    }

    @Override // X.InterfaceC987503mo
    public final void Qj() {
        this.g.setValue(Unit.INSTANCE);
    }

    public C1677710teQ() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>(Boolean.FALSE);
        this.c = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.d = mutableLiveData4;
        new MutableLiveData();
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.e = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.f = mutableLiveData6;
        MutableLiveData<Unit> mutableLiveData7 = new MutableLiveData<>();
        this.g = mutableLiveData7;
        QArchLiveData<Pair<Integer, Integer>> qArchLiveData = new QArchLiveData<>();
        this.h = qArchLiveData;
        this.j = mutableLiveData;
        this.k = mutableLiveData2;
        this.l = mutableLiveData5;
        this.f3632m = mutableLiveData6;
        this.n = mutableLiveData3;
        this.o = mutableLiveData4;
        this.p = mutableLiveData7;
        this.r = qArchLiveData;
    }

    @Override // X.InterfaceC987503mo
    public final void MH(boolean z) {
        this.q = z;
    }

    @Override // X.InterfaceC987503mo
    public final void yc1(View view) {
        this.i = view;
    }

    @Override // X.InterfaceC987503mo
    public final void xI(Pair<Integer, Integer> whPair) {
        Intrinsics.checkNotNullParameter(whPair, "whPair");
        this.h.setValue(whPair);
    }

    @Override // X.InterfaceC987503mo
    public final void d01(boolean z) {
        if (Intrinsics.areEqual(this.f.getValue(), Boolean.valueOf(z))) {
            return;
        }
        this.f.setValue(Boolean.valueOf(z));
    }
}
