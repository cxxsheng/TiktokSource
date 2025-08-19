package X;

import android.text.Editable;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.HeaderState;
import java.lang.ref.SoftReference;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071660dsv extends ViewModel implements InterfaceC1064490dhM {
    public final C1072130dtg<Unit> A;
    public final C1072130dtg<Integer> B;
    public final C1072130dtg<Boolean> C;
    public final C1072130dtg<Boolean> D;
    public final C1072130dtg<Integer> E;
    public final C1072130dtg<Integer> F;
    public SoftReference<View> d;
    public int e;
    public boolean j;

    /* renamed from: m, reason: collision with root package name */
    public int f2896m;
    public int n;
    public final C1072130dtg<Boolean> o;
    public final C1072130dtg<Integer> p;
    public final C1072130dtg<Boolean> q;
    public final C1072130dtg<Boolean> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C1072130dtg<Integer> f2897t;
    public final C1072130dtg<Editable> u;
    public final C1072130dtg<Object> v;
    public int w;
    public final HashSet<Integer> x;
    public String y;
    public final C1072130dtg<SoftReference<InterfaceC1056080dTn>> z;
    public C1068860doP a = C1071670dsw.LIZ;
    public final C1072130dtg<Object> b = new C1072130dtg<>();
    public final C1072130dtg<Object> c = new C1072130dtg<>();
    public boolean f = true;
    public final C1072130dtg<Object> g = new C1072130dtg<>();
    public final C1072130dtg<String> h = new C1072130dtg<>();
    public final C1072130dtg<Pair<Integer, KeyEvent>> i = new C1072130dtg<>();
    public final C1072130dtg<Boolean> k = new C1072130dtg<>(Boolean.TRUE);
    public final C1072130dtg<HeaderState> l = new C1072130dtg<>(HeaderState.ONLY_ICONS);

    @Override // X.InterfaceC1064490dhM
    public final C1072130dtg kV0() {
        return this.g;
    }

    public final View Yk1() {
        SoftReference<View> softReference = this.d;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        SoftReference<InterfaceC1056080dTn> value = this.z.getValue();
        if (value != null) {
            value.clear();
        }
    }

    public C1071660dsv() {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.o = new C1072130dtg<>();
        this.p = new C1072130dtg<>(0);
        this.q = new C1072130dtg<>();
        this.r = new C1072130dtg<>();
        this.f2897t = new C1072130dtg<>(0);
        this.u = new C1072130dtg<>();
        this.v = new C1072130dtg<>();
        this.x = new HashSet<>();
        this.z = new C1072130dtg<>();
        this.A = new C1072130dtg<>();
        this.B = new C1072130dtg<>();
        this.C = new C1072130dtg<>();
        this.D = new C1072130dtg<>();
        this.E = new C1072130dtg<>();
        this.F = new C1072130dtg<>();
    }

    public final void Zk1(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.h.setValue(method);
    }

    @Override // X.InterfaceC1064490dhM
    public final void xX0(int i) {
        this.E.setValue(Integer.valueOf(i));
    }

    public final void onKeyEvent(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.i.setValue(TuplesKt.to(Integer.valueOf(i), event));
    }
}
