package X;

import android.view.SurfaceView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377880lqp extends ViewModel {
    public static final /* synthetic */ int C = 0;
    public final MutableLiveData<Boolean> A;
    public final MutableLiveData B;
    public InterfaceC1097720eYx a;
    public C1377920lqt b;
    public InterfaceC1378070lr8 c;
    public InterfaceC1377840lql d;
    public SurfaceView e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final MutableLiveData<Pair<Boolean, Long>> i;
    public final MutableLiveData j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Pair<Boolean, Boolean>> f3286m;
    public final MutableLiveData n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData p;
    public final MutableLiveData<Pair<Boolean, Long>> q;
    public final MutableLiveData r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3287t;
    public final MutableLiveData<Boolean> u;
    public final MutableLiveData v;
    public final MutableLiveData<Long> w;
    public final MutableLiveData x;
    public final MutableLiveData<C757000Tfz> y;
    public final MutableLiveData z;

    public final C1377920lqt Zk1() {
        C1377920lqt c1377920lqt = this.b;
        if (c1377920lqt != null) {
            return c1377920lqt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    public final InterfaceC1378070lr8 al1() {
        InterfaceC1378070lr8 interfaceC1378070lr8 = this.c;
        if (interfaceC1378070lr8 != null) {
            return interfaceC1378070lr8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("toolHelper");
        return null;
    }

    public final InterfaceC1097720eYx bl1() {
        InterfaceC1097720eYx interfaceC1097720eYx = this.a;
        if (interfaceC1097720eYx != null) {
            return interfaceC1097720eYx;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoPresenter");
        return null;
    }

    public final int Yk1() {
        int iLIZ = C0WQY.LIZ(58.0f);
        if (this.b == null) {
            return iLIZ;
        }
        if (!Zk1().LJIILL) {
            return 0;
        }
        if (Zk1().LJIILLIIL == 0) {
            return iLIZ;
        }
        return Zk1().LJIILLIIL;
    }

    public C1377880lqp() {
        MutableLiveData<Pair<Boolean, Long>> mutableLiveData = new MutableLiveData<>();
        this.i = mutableLiveData;
        this.j = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.k = mutableLiveData2;
        this.l = mutableLiveData2;
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData3 = new MutableLiveData<>();
        this.f3286m = mutableLiveData3;
        this.n = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.o = mutableLiveData4;
        this.p = mutableLiveData4;
        MutableLiveData<Pair<Boolean, Long>> mutableLiveData5 = new MutableLiveData<>();
        this.q = mutableLiveData5;
        this.r = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.s = mutableLiveData6;
        this.f3287t = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        this.u = mutableLiveData7;
        this.v = mutableLiveData7;
        MutableLiveData<Long> mutableLiveData8 = new MutableLiveData<>();
        this.w = mutableLiveData8;
        this.x = mutableLiveData8;
        MutableLiveData<C757000Tfz> mutableLiveData9 = new MutableLiveData<>();
        this.y = mutableLiveData9;
        this.z = mutableLiveData9;
        MutableLiveData<Boolean> mutableLiveData10 = new MutableLiveData<>();
        this.A = mutableLiveData10;
        this.B = mutableLiveData10;
    }

    public final void cl1(boolean z, boolean z2) {
        this.f3286m.setValue(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }
}
