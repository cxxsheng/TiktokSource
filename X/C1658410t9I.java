package X;

import Y.AObjectS144S0100000_4;
import Y.AObjectS170S0100000_33;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayComponent;
import com.ss.android.ugc.aweme.pinch.experiment.JXPinchLayoutOpt;
import com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailActivity;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* renamed from: X.0t9I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658410t9I extends ViewModel implements IPinchViewModel {
    public static final /* synthetic */ int g1 = 0;
    public final QArchLiveData<Boolean> A;
    public final QArchLiveData<Boolean> B;
    public final QArchLiveData<Pair<Integer, Integer>> C;
    public final QArchLiveData<MotionEvent> D;
    public final MutableLiveData<String> E;
    public final MutableLiveData<String> F;
    public final MutableLiveData<Boolean> G;
    public Aweme H;
    public boolean H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final List<InterfaceC1658420t9J> f3570J;
    public final MutableLiveData<C1655700t4v> K;
    public final MutableLiveData<String> L;
    public final MutableLiveData<Boolean> L0;
    public String M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final QArchLiveData<Pair<Integer, Integer>> f3571O;
    public boolean P;
    public boolean P0;
    public final MutableLiveData<Boolean> Q;
    public final MutableLiveData<Boolean> R;
    public final MutableLiveData<Boolean> S;
    public final MutableLiveData<Boolean> T;
    public final QArchLiveData<Pair<Integer, Aweme>> U;
    public boolean V;
    public Aweme V0;
    public Bitmap W;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<View> f3572X;

    /* renamed from: Y, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3573Y;
    public boolean Z;
    public boolean a;
    public boolean b1;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f3574m;
    public final MutableLiveData<Unit> n;
    public final QArchLiveData<C1363840lUB> o;
    public final MutableLiveData<Pair<Integer, Float>> p;
    public final MutableLiveData<Pair<Integer, Boolean>> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<C854520XXj> s;

    /* renamed from: t, reason: collision with root package name */
    public final QArchLiveData<Triple<String, String, Boolean>> f3575t;
    public final MutableLiveData<Aweme> u;
    public final QArchLiveData<Boolean> v;
    public final QArchLiveData<Boolean> w;
    public final QArchLiveData<Pair<Boolean, String>> x;
    public final QArchLiveData<Boolean> y;
    public final QArchLiveData<Pair<String, Boolean>> z;
    public final MutableLiveData<Triple<Integer, Boolean, Float>> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Boolean>> d = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Boolean>> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Th1() {
        this.P0 = false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void ft0() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean xJ0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean EQ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean G70() {
        return this.H0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean GJ0() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean MI() {
        return this.P0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final Bitmap We0() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final Aweme bB() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean cB() {
        return this.Z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean isSelectedByGallery() {
        return this.N;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final String qX() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean qr() {
        return this.V;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean tk1() {
        return this.b1;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void FP() {
        this.T.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Fg0() {
        this.F.setValue("click");
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Hx() {
        this.A.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Jp() {
        this.f.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Qw() {
        this.n.setValue(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void T81() {
        ((ArrayList) this.f3570J).clear();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void fA() {
        this.f3574m.setValue(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void io0() {
        this.i.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void iw0() {
        this.c.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void mG0() {
        this.k.setValue(Boolean.TRUE);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.W = null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void pI0() {
        this.g.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final Aweme y91() {
        Aweme aweme = C1658870tA2.LJFF;
        if (aweme == null) {
            return C1658870tA2.LIZIZ;
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final String Al() {
        String value = this.E.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean Do0() {
        return Intrinsics.areEqual(this.L0.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final C1363840lUB OC0() {
        return this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean OX() {
        return Intrinsics.areEqual(this.j.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final String Ru() {
        String value = this.F.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean YM0() {
        return Intrinsics.areEqual(this.w.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean Zj() {
        return Intrinsics.areEqual(this.f.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean iL() {
        return Intrinsics.areEqual(this.h.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean rU0() {
        return Intrinsics.areEqual(this.k.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean tg0() {
        return !Intrinsics.areEqual(this.g.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean Eg1() {
        Boolean value = this.v.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean HU0() {
        Boolean value = this.S.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Is() {
        Iterator<InterfaceC1658420t9J> it = this.f3570J.iterator();
        while (it.hasNext()) {
            it.next().LJJLIIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final Pair<Integer, Integer> Rs0() {
        Pair<Integer, Integer> value = this.f3571O.getValue();
        if (value == null) {
            return new Pair<>(1, 1);
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean Sf0() {
        Pair<Boolean, String> value = this.x.getValue();
        if (value != null) {
            return value.getFirst().booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean XA0() {
        Triple<Integer, Boolean, Float> value = this.b.getValue();
        if (value != null) {
            return value.getSecond().booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean XL() {
        Boolean value = this.r.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean by0() {
        Boolean value = this.G.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean s30() {
        Pair<String, Boolean> value = this.z.getValue();
        if (value != null) {
            return value.getSecond().booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean t6() {
        if (this.I && Eg1() && HU0()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean uC() {
        Boolean value = this.y.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public C1658410t9I() {
        Boolean bool = Boolean.FALSE;
        this.j = new MutableLiveData<>(bool);
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f3574m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new QArchLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>(bool);
        this.s = new MutableLiveData<>();
        this.f3575t = new QArchLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new QArchLiveData<>();
        this.w = new QArchLiveData<>();
        this.x = new QArchLiveData<>();
        this.y = new QArchLiveData<>();
        this.z = new QArchLiveData<>();
        this.A = new QArchLiveData<>();
        this.B = new QArchLiveData<>();
        this.C = new QArchLiveData<>();
        this.D = new QArchLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.f3570J = new ArrayList();
        this.K = new MutableLiveData<>();
        this.L = new MutableLiveData<>();
        this.f3571O = new QArchLiveData<>();
        this.Q = new MutableLiveData<>();
        this.R = new MutableLiveData<>();
        this.S = new MutableLiveData<>();
        this.T = new MutableLiveData<>();
        this.U = new QArchLiveData<>();
        new QArchLiveData();
        this.f3572X = new MutableLiveData<>();
        this.f3573Y = new MutableLiveData<>();
        new MutableLiveData(Float.valueOf(1.0f));
        this.L0 = new MutableLiveData<>();
        this.P0 = true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void B90(Aweme aweme) {
        this.H = aweme;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void JI0(String str) {
        this.M = str;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void L61(boolean z) {
        this.I = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void LM(boolean z) {
        this.H0 = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void OG(boolean z) {
        this.V = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void QM(boolean z) {
        this.a = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Zb0(boolean z) {
        this.Z = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void hW(boolean z) {
        this.P = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void qX0(Aweme aweme) {
        this.V0 = aweme;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void setIsSelectedByGallery(boolean z) {
        this.N = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void t20(boolean z) {
        this.b1 = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void ze1(Bitmap bitmap) {
        this.W = bitmap;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void KV0(PinchBgPlayComponent pinchBgPlayComponent) {
        ((ArrayList) this.f3570J).add(pinchBgPlayComponent);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void sk0(Aweme aweme) {
        this.u.setValue(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void tS(View view) {
        this.f3572X.postValue(view);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void DB0(boolean z) {
        this.f3573Y.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void JT0(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.F.postValue(source);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Md0(Observer<C1655700t4v> obs) {
        Intrinsics.checkNotNullParameter(obs, "obs");
        PT0(obs);
        this.K.observeForever(obs);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void N01(boolean z) {
        this.L0.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void NB(AObjectS144S0100000_4 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.U.observeForever(observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void No0(boolean z) {
        this.G.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void PT0(Observer<C1655700t4v> obs) {
        Intrinsics.checkNotNullParameter(obs, "obs");
        this.K.removeObserver(obs);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void TM(Observer<Triple<Integer, Boolean, Float>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.removeObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Tx(boolean z) {
        this.q.setValue(TuplesKt.to(null, Boolean.valueOf(z)));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void UW(boolean z) {
        this.S.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void VJ(boolean z) {
        this.B.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Yq0(boolean z) {
        this.w.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void cx(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.D.setValue(event);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void hB(boolean z) {
        this.j.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void iH0(C854520XXj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.s.setValue(event);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void m20(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.L.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void nE(Boolean bool) {
        this.s.setValue(new C854520XXj(bool, ""));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void oN0(Observer<Pair<Boolean, String>> observe) {
        Intrinsics.checkNotNullParameter(observe, "observe");
        this.x.removeObserver(observe);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void oe1(Observer<Triple<String, String, Boolean>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f3575t.removeObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void r00(Integer num) {
        this.d.setValue(new Pair<>(num, Boolean.TRUE));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void rM0(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.f3571O.setValue(pair);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void tF0(Pair<Integer, Integer> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.C.setValue(event);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void uh1(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void vq(Pair<Boolean, String> isScaleFixed) {
        Intrinsics.checkNotNullParameter(isScaleFixed, "isScaleFixed");
        this.x.setValue(isScaleFixed);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void vv(Observer<Pair<Boolean, String>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.x.observeForever(observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void xe1(AObjectS170S0100000_33 observe) {
        Intrinsics.checkNotNullParameter(observe, "observe");
        this.v.removeObserver(observe);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void y41(boolean z) {
        this.y.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void yZ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.E.setValue(enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Ig1(C1655700t4v c1655700t4v) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.K.setValue(c1655700t4v);
        } else {
            this.K.postValue(c1655700t4v);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void MP(boolean z) {
        this.v.setValue(Boolean.valueOf(z));
        if (z) {
            C1658430t9K.LIZ++;
        } else {
            C1658430t9K.LIZ--;
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void pS(C1363840lUB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        QArchLiveData<C1363840lUB> qArchLiveData = this.o;
        Intrinsics.checkNotNullParameter(qArchLiveData, "<this>");
        if (!Intrinsics.areEqual(params, qArchLiveData.getValue())) {
            qArchLiveData.postValue(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean LC0(String str) {
        String aid;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (Zj()) {
            if (!C1658870tA2.LJII) {
                return false;
            }
            Aweme awemeY91 = y91();
            if (awemeY91 != null) {
                aid = awemeY91.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(str, aid)) {
                return false;
            }
            return true;
        }
        return Intrinsics.areEqual(this.L.getValue(), str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean Su(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.V0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",  ");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Aweme aweme2 = this.V0;
        if (aweme2 != null && !TextUtils.equals(aweme2.getAid(), str)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Bg0(ChainLifecycleOwner chainLifecycleOwner, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (chainLifecycleOwner == null) {
            return;
        }
        this.e.observe(chainLifecycleOwner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void CM0(Fragment fragment, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.p.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Da0(Fragment fragment, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.T.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void E80(int i, Aweme aweme) {
        this.U.postValue(new Pair<>(Integer.valueOf(i), aweme));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void EX0(float f, Integer num) {
        this.p.setValue(TuplesKt.to(num, Float.valueOf(f)));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void FC0(LifecycleOwner owner, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.i.observe(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void IS(LifecycleOwner lifecycleOwner, Observer<Pair<Integer, Integer>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.C.observe(lifecycleOwner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Jg0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.R.observe(lifecycleOwner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void KC(Fragment fragment, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.l.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void NR(String str, boolean z) {
        this.z.setValue(TuplesKt.to(str, Boolean.valueOf(z)));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Nj(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.f3573Y.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void TI0(LifecycleOwner lifecycleOwner, Observer<Triple<Integer, Boolean, Float>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.b.observe(lifecycleOwner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void V30(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.v.observe(lifecycleOwner, observer, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Ws(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.B.observe(lifecycleOwner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void ZG0(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.q.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Zj1(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.f3572X.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Zs0(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.G.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void c4(Fragment fragment, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.u.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void cE0(Fragment fragment, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.s.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void kk1(LifecycleOwner lifecycleOwner, Observer<Pair<Boolean, String>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.x.observe(lifecycleOwner, observer, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void ox0(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.y.observe(fragment, observer, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void rr0(Integer num, boolean z) {
        this.e.setValue(TuplesKt.to(num, Boolean.valueOf(z)));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void sV(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.w.observe(lifecycleOwner, observer, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void tK(Fragment fragment, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.c.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void ta0(LifecycleOwner lifecycleOwner, Observer<Pair<String, Boolean>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        this.z.observe(lifecycleOwner, observer, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void xA0(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.h.observe(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void bi0(String str, String str2, boolean z) {
        this.f3575t.setValue(new Triple<>(str, str2, Boolean.valueOf(z)));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void iE(Fragment fragment, Observer observer, boolean z) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.f3575t.observe(fragment, observer, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final void Vy(float f, Integer num, boolean z) {
        this.b.setValue(new Triple<>(num, Boolean.valueOf(z), Float.valueOf(f)));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel
    public final boolean JK(FragmentActivity activity, Aweme aweme, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof PinchDetailActivity) && !Zj() && !TextUtils.equals(str, "livesdk_co_play") && !C21629519e6.LJJJIL(aweme) && !FollowUpPlaybackSequenceExperiment.LIZ(str, str2)) {
            if (FamiliarFeedService.INSTANCE.isPinchMixAweme(aweme, str) && !JXPinchLayoutOpt.LIZ()) {
                IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                if (!iPadMultiScreenDelegate.LJIIJJI() || iPadMultiScreenDelegate.LJJIIJZLJL(activity)) {
                    return true;
                }
            }
            if (IRelatedVideoService.Companion.get().LJIIJJI(str) || PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIZILJ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
