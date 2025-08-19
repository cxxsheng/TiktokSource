package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319610kKq extends ViewModel {
    public final MutableLiveData<HotSearchListResponse> A;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Integer> d = new MutableLiveData<>(0);
    public final MutableLiveData<Integer> e = new MutableLiveData<>(0);
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final MutableLiveData<Boolean> k = new MutableLiveData<>();
    public final MutableLiveData<Aweme> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Pair<Boolean, Integer>> f3161m = new MutableLiveData<>();
    public final MutableLiveData<HashMap<String, String>> n;
    public final MutableLiveData<Integer> o;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData<Boolean> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3162t;
    public final MutableLiveData<Pair<Integer, Integer>> u;
    public final MutableLiveData<String> v;
    public final MutableLiveData<HotSearchItem> w;
    public final MutableLiveData<AbstractC1320090kLc> x;
    public final MutableLiveData<HotSpotBoardTabStruct> y;
    public final MutableLiveData<Integer> z;

    public C1319610kKq() {
        new MutableLiveData();
        MutableLiveData<HashMap<String, String>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new HashMap<>());
        this.n = mutableLiveData;
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f3162t = new MutableLiveData<>();
        this.u = new MutableLiveData<>(TuplesKt.to(0, 0));
        this.v = new MutableLiveData<>();
        this.w = new MutableLiveData<>();
        this.x = new MutableLiveData<>();
        this.y = new MutableLiveData<>();
        this.z = new MutableLiveData<>();
        new MutableLiveData();
        this.A = new MutableLiveData<>();
    }

    public final void Yk1(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
        this.f.setValue(Boolean.TRUE);
    }

    public final void Zk1(boolean z) {
        if (z) {
            Boolean value = this.h.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(this.c.getValue(), bool)) {
                return;
            }
        }
        this.i.setValue(Boolean.valueOf(z));
    }
}
