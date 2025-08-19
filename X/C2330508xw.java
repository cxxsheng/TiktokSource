package X;

import android.content.res.Configuration;
import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;

/* renamed from: X.08xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2330508xw extends QViewModel {
    public List<Float> P;
    public boolean Q;
    public final QArchLiveData<Boolean> a = new QArchLiveData<>();
    public final QArchLiveData<Pair<String, Boolean>> b = new QArchLiveData<>();
    public final MutableLiveData<Integer> c = new MutableLiveData<>(0);
    public final C09B0<Pair<Float, Integer>> d = new C09B0<>();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Unit> g = new MutableLiveData<>();
    public final MutableLiveData<Unit> h = new MutableLiveData<>();
    public final C09B0<Boolean> i = new C09B0<>();
    public final C09B0<Boolean> j = new C09B0<>();
    public final C09B0<Long> k = new C09B0<>();
    public final C09B0<Pair<String, Long>> l = new C09B0<>();

    /* renamed from: m, reason: collision with root package name */
    public final C09B0<Integer> f1306m = new C09B0<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<Unit> o = new MutableLiveData<>();
    public final MutableLiveData<Unit> p = new MutableLiveData<>();
    public final MutableLiveData<Unit> q = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f1307t = new MutableLiveData<>();
    public final MutableLiveData<Boolean> u = new MutableLiveData<>();
    public final MutableLiveData<Boolean> v = new MutableLiveData<>();
    public final MutableLiveData<Configuration> w = new MutableLiveData<>();
    public final MutableLiveData<Boolean> x = new MutableLiveData<>();
    public final MutableLiveData<Boolean> y = new MutableLiveData<>();
    public final C09B0<Integer> z = new C09B0<>();
    public final MutableLiveData<Boolean> A = new MutableLiveData<>();
    public final MutableLiveData<Boolean> B = new MutableLiveData<>();
    public final MutableLiveData<Boolean> C = new MutableLiveData<>(Boolean.TRUE);
    public final MutableLiveData<MotionEvent> D = new MutableLiveData<>();
    public final MutableLiveData<Boolean> E = new MutableLiveData<>();
    public final MutableLiveData<Boolean> F = new MutableLiveData<>();
    public final MutableLiveData<Boolean> G = new MutableLiveData<>();
    public final MutableLiveData<C09C4> H = new MutableLiveData<>();
    public final MutableLiveData<Boolean> I = new MutableLiveData<>();

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Boolean> f1304J = new MutableLiveData<>();
    public final MutableLiveData<Boolean> K = new MutableLiveData<>();
    public final MutableLiveData<Integer> L = new MutableLiveData<>();
    public final QArchLiveData<Boolean> M = new QArchLiveData<>();
    public final MutableLiveData<Boolean> N = new MutableLiveData<>();

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Boolean> f1305O = new MutableLiveData<>();

    public final void Yk1() {
        this.s.postValue(Boolean.TRUE);
    }

    public final void al1() {
        this.s.postValue(Boolean.FALSE);
    }

    public final void Zk1() {
        if (!this.Q) {
            this.d.setValue(TuplesKt.to(Float.valueOf(1.0f), 0));
        } else {
            this.Q = false;
        }
    }
}
