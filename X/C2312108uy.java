package X;

import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.08uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2312108uy extends QViewModel {
    public static final ExecutorService H3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(3);
    public final MutableLiveData<Boolean> A;
    public final MutableLiveData<List<String>> B;
    public final MutableLiveData<Boolean> C;
    public final MutableLiveData<Boolean> C1;
    public final NextLiveData<Pair<String, Boolean>> C2;
    public final MutableLiveData<Boolean> C3;
    public final MutableLiveData<Boolean> D;
    public boolean E;
    public final MutableLiveData<Boolean> F;
    public final MutableLiveData<Boolean> G;
    public final NextLiveData<Pair<String, Boolean>> G2;
    public final Queue<Pair<CharSequence, Integer>> G3;
    public boolean H;
    public final MutableLiveData<Boolean> H0;
    public final MutableLiveData<Boolean> H1;
    public final NextLiveData<Pair<Runnable, Boolean>> H2;
    public final MutableLiveData<Boolean> I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Integer> f1298J;
    public final C09B0<Unit> K;
    public final MutableLiveData<Boolean> L;
    public final MutableLiveData<Integer> L0;
    public final MutableLiveData<Boolean> L1;
    public final MutableLiveData<Integer> M;
    public final MutableLiveData<String> N;

    /* renamed from: O, reason: collision with root package name */
    public final NextLiveData<C2311008un> f1299O;
    public final MutableLiveData<Boolean> P;
    public final MutableLiveData<Float> P0;
    public final C09B0<Boolean> P1;
    public final MutableLiveData<Boolean> P2;
    public final MutableLiveData<Boolean> Q;
    public final MutableLiveData<Boolean> R;
    public final MutableLiveData<Integer> S;
    public final MutableLiveData<Integer> T;
    public final C09B0<Boolean> T1;
    public final MutableStateFlow<C2296908sW> T2;
    public final MutableLiveData<MotionEvent> U;
    public final MutableLiveData<MotionEvent> V;
    public final MutableLiveData<Boolean> V0;
    public final C09B0<Pair<Integer, ChapterInfo>> V1;
    public final MutableLiveData<InterfaceC2302008tL> V2;
    public final MutableLiveData<Unit> W;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<Pair<Integer, Boolean>> f1300X;

    /* renamed from: Y, reason: collision with root package name */
    public final MutableLiveData<Boolean> f1301Y;
    public final MutableLiveData<Boolean> Z;
    public QUIManager a;
    public final MutableLiveData<Boolean> b1;
    public final C09B0<Pair<Integer, EpisodeHighlight>> b2;
    public final MutableLiveData<C2324908x2> g1;
    public final MutableLiveData<Boolean> g2;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f1302m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<InterfaceC2312308v0> o3;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData<Integer> p1;
    public final MutableLiveData<Boolean> p2;
    public final MutableLiveData<Boolean> q;
    public final MutableLiveData<Integer> r;
    public final MutableLiveData<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Integer> f1303t;
    public final MutableLiveData<Integer> u;
    public final MutableLiveData<Boolean> u1;
    public final MutableLiveData<Boolean> u2;
    public final MutableLiveData<Boolean> v;
    public final MutableLiveData<C2302508tQ> v1;
    public final MutableLiveData<Integer> v2;
    public final MutableLiveData<LandscapeFeedItem> w;
    public final MutableLiveData<Boolean> x;
    public final MutableLiveData<Pair<Float, Float>> x1;
    public final MutableLiveData<Boolean> x2;
    public final MutableLiveData<Boolean> y;
    public final MutableLiveData<C2334608yb> y1;
    public final MutableLiveData<Float> y2;
    public final MutableLiveData<Boolean> z;
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<Integer> c = new MutableLiveData<>();
    public final MutableLiveData<Float> d = new MutableLiveData<>();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    public final boolean Yk1() {
        InterfaceC2302008tL value;
        Boolean value2 = this.y.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value2, bool) && !Intrinsics.areEqual(this.A.getValue(), bool) && !Intrinsics.areEqual(this.k.getValue(), bool) && !Intrinsics.areEqual(this.h.getValue(), bool) && !Intrinsics.areEqual(this.x.getValue(), bool) && !Intrinsics.areEqual(this.C.getValue(), bool) && !Intrinsics.areEqual(this.D.getValue(), bool) && !Intrinsics.areEqual(this.R.getValue(), bool) && !Intrinsics.areEqual(this.o.getValue(), bool) && !Intrinsics.areEqual(this.i.getValue(), bool) && !Intrinsics.areEqual(this.l.getValue(), bool) && !Intrinsics.areEqual(this.n.getValue(), bool) && !Intrinsics.areEqual(this.f1302m.getValue(), bool) && !Intrinsics.areEqual(this.z.getValue(), bool) && ((value = this.V2.getValue()) == null || value.getType() <= 0)) {
            return false;
        }
        return true;
    }

    public C2312108uy() {
        new MutableLiveData();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f1302m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f1303t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
        this.w = new MutableLiveData<>();
        this.x = new MutableLiveData<>();
        this.y = new MutableLiveData<>();
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.C = new MutableLiveData<>();
        this.D = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.f1298J = new MutableLiveData<>();
        this.K = new C09B0<>();
        new C09B0();
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.N = new MutableLiveData<>();
        this.f1299O = new NextLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.R = new MutableLiveData<>();
        this.S = new MutableLiveData<>();
        this.T = new MutableLiveData<>();
        this.U = new MutableLiveData<>();
        this.V = new MutableLiveData<>();
        this.W = new MutableLiveData<>();
        this.f1300X = new MutableLiveData<>();
        this.f1301Y = new MutableLiveData<>();
        this.Z = new MutableLiveData<>();
        this.H0 = new MutableLiveData<>();
        this.L0 = new MutableLiveData<>();
        this.P0 = new MutableLiveData<>();
        this.V0 = new MutableLiveData<>();
        this.b1 = new MutableLiveData<>();
        this.g1 = new MutableLiveData<>();
        this.p1 = new MutableLiveData<>();
        this.u1 = new MutableLiveData<>();
        this.v1 = new MutableLiveData<>();
        this.x1 = new MutableLiveData<>();
        this.y1 = new MutableLiveData<>();
        this.C1 = new MutableLiveData<>();
        this.H1 = new MutableLiveData<>();
        this.L1 = new MutableLiveData<>();
        this.P1 = new C09B0<>();
        this.T1 = new C09B0<>();
        this.V1 = new C09B0<>();
        this.b2 = new C09B0<>();
        this.g2 = new MutableLiveData<>();
        this.p2 = new MutableLiveData<>();
        this.u2 = new MutableLiveData<>();
        this.v2 = new MutableLiveData<>();
        this.x2 = new MutableLiveData<>();
        this.y2 = new MutableLiveData<>();
        this.C2 = new NextLiveData<>();
        this.G2 = new NextLiveData<>();
        this.H2 = new NextLiveData<>();
        this.P2 = new MutableLiveData<>();
        this.T2 = StateFlowKt.MutableStateFlow(null);
        this.V2 = new MutableLiveData<>();
        this.o3 = new MutableLiveData<>();
        this.C3 = new MutableLiveData<>();
        this.G3 = new LinkedList();
    }
}
