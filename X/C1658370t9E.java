package X;

import Y.AObjectS162S0100000_24;
import Y.AObjectS170S0100000_33;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t9E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658370t9E extends ViewModel implements InterfaceC1658360t9D {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3569m = 0;
    public final QArchLiveData<MotionEvent> a = new QArchLiveData<>();
    public final MutableLiveData<Unit> b = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, Boolean>> c = new MutableLiveData<>();
    public final MutableLiveData<Integer> d = new MutableLiveData<>();
    public final MutableLiveData<Unit> e = new MutableLiveData<>();
    public final MutableLiveData<Unit> f = new MutableLiveData<>();
    public final MutableLiveData<String> g = new MutableLiveData<>();
    public final MutableLiveData<Unit> h = new MutableLiveData<>();
    public final MutableLiveData<String> i = new MutableLiveData<>();
    public final MutableLiveData<C854520XXj> j = new MutableLiveData<>();
    public final QArchLiveData<Integer> k = new QArchLiveData<>();
    public final C395500FVx<Boolean> l = new C395500FVx<>();

    @Override // X.InterfaceC1658360t9D
    public final void uX0() {
    }

    @Override // X.InterfaceC1658360t9D
    public final void Cf0() {
        this.e.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1658360t9D
    public final void uG0() {
        this.b.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1658360t9D
    public final void va0() {
        this.f.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1658360t9D
    public final void zl() {
        this.h.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1658360t9D
    public final void MP0(String str) {
        this.i.setValue(str);
    }

    @Override // X.InterfaceC1658360t9D
    public final void Sy0(C854520XXj c854520XXj) {
        this.j.setValue(c854520XXj);
    }

    @Override // X.InterfaceC1658360t9D
    public final void D91(int i) {
        this.d.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1658360t9D
    public final void Uj0(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.g.setValue(reason);
    }

    @Override // X.InterfaceC1658360t9D
    public final void as(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        this.a.setValue(motionEvent);
    }

    @Override // X.InterfaceC1658360t9D
    public final void bV0(Pair<String, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.c.setValue(pair);
    }

    @Override // X.InterfaceC1658360t9D
    public final void p31(Fragment fragment) {
        Observer<? super Boolean> observer = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0t9G
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Boolean bool = (Boolean) obj;
                Intrinsics.checkNotNull(bool);
                C1658820t9x.LJFF = bool.booleanValue();
                if (bool.booleanValue()) {
                    C1658820t9x.LJ = System.nanoTime();
                } else {
                    if (C1658820t9x.LJ <= 0) {
                        return;
                    }
                    C1658820t9x.LJI += System.nanoTime() - C1658820t9x.LJ;
                    C1658820t9x.LJ = 0L;
                }
            }
        };
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.l.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void sN(int i) {
        this.k.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1658360t9D
    public final void A90(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.f.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void FR0(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.d.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void JC0(Fragment fragment, AObjectS162S0100000_24 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.i.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void Ki1(LifecycleOwner lifecycleOwner, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.g.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void O80(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.a.observe(fragment, observer, false);
    }

    @Override // X.InterfaceC1658360t9D
    public final void UD(Fragment fragment, com.ss.android.ugc.aweme.compat.nullable.Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.b.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void c4(Fragment fragment, com.ss.android.ugc.aweme.compat.nullable.Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.c.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void j31(Fragment fragment, com.ss.android.ugc.aweme.compat.nullable.Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.k.observe(fragment, observer, false);
    }

    @Override // X.InterfaceC1658360t9D
    public final void nG(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.h.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void pm0(Fragment fragment, com.ss.android.ugc.aweme.compat.nullable.Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.e.observe(fragment, observer);
    }

    @Override // X.InterfaceC1658360t9D
    public final void yw(Fragment fragment, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment == null) {
            return;
        }
        this.j.observe(fragment, observer);
    }
}
