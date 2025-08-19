package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import kotlin.Pair;

/* renamed from: X.0tL7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665740tL7 extends ViewModel implements InterfaceC1665780tLB {
    public final MutableLiveData<Pair<String, String>> a = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Integer>> b = new MutableLiveData<>();
    public final MutableLiveData<C01JL> c = new MutableLiveData<>();
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData<Pair<String, String>> g;
    public final MutableLiveData<Pair<String, String>> h;
    public final MutableLiveData<Pair<String, String>> i;
    public final MutableLiveData<Pair<String, String>> j;
    public final MutableLiveData<MusicProgressParams> k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData f3601m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;

    public C1665740tL7() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        MutableLiveData<MusicProgressParams> mutableLiveData3 = new MutableLiveData<>();
        this.k = mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4 = new MutableLiveData<>();
        this.l = mutableLiveData4;
        this.f3601m = mutableLiveData;
        this.n = mutableLiveData2;
        this.o = mutableLiveData3;
        this.p = mutableLiveData4;
    }
}
