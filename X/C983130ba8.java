package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;

/* renamed from: X.0ba8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983130ba8 extends ViewModel {
    public final MutableLiveData<Unit> a;
    public final MutableLiveData b;
    public final MutableLiveData<Unit> c;
    public final MutableLiveData d;
    public final MutableLiveData<Triple<Integer, Integer, Integer>> e;
    public final MutableLiveData<Pair<Integer, Integer>> f;
    public final MutableLiveData<Unit> g;
    public final MutableLiveData h;

    public C983130ba8() {
        MutableLiveData<Unit> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        MutableLiveData<Unit> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        this.d = mutableLiveData2;
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        MutableLiveData<Unit> mutableLiveData3 = new MutableLiveData<>();
        this.g = mutableLiveData3;
        this.h = mutableLiveData3;
    }

    public final void Yk1(int i, int i2) {
        this.f.setValue(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
    }
}
