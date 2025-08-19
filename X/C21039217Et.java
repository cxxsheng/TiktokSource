package X;

import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21039217Et implements C17EV, C17ES {
    public final RevenueDataScope a;
    public final InterfaceC20896516jA b;
    public final C21039317Eu c;
    public final Lazy d;
    public boolean e;
    public boolean f;
    public RevSeiFrame g;
    public final CompositeDisposable h;
    public final C17F0 i;
    public Disposable j;
    public final PublishSubject<C17EU> k;
    public C17F3 l;

    @Override // X.C17ES
    public final void LIZ(int i) {
        this.c.LIZ(i);
    }

    @Override // X.C17ES
    public final void LIZIZ(boolean z) {
        this.c.LIZIZ(z);
    }

    @Override // X.C17ES
    public final void LIZJ(boolean z) {
        this.c.LIZJ(z);
    }

    @Override // X.C17ES
    public final void LIZLLL(boolean z) {
        this.c.LIZLLL(z);
    }

    @Override // X.C17ES
    public final void LJII(int i) {
        this.c.LJII(i);
    }

    @Override // X.C17ES
    public final void LJIIIIZZ(boolean z) {
        this.c.LJIIIIZZ(z);
    }

    @Override // X.C17ES
    public final void LJIIIZ(C21031617Bv c21031617Bv) {
        this.c.LJIIIZ(c21031617Bv);
    }

    @Override // X.C17ES
    public final void LJIIJ(int i) {
        this.c.LJIIJ(i);
    }

    @Override // X.C17ES
    public final void LJIIJJI(boolean z) {
        this.c.LJIIJJI(z);
    }

    @Override // X.C17ES
    public final void LJIILIIL(boolean z) {
        this.c.LJIILIIL(z);
    }

    @Override // X.C17ES
    public final void LJIILJJIL(C17CN c17cn) {
        this.c.LJIILJJIL(c17cn);
    }

    @Override // X.C17ES
    public final void LJIILL(boolean z) {
        this.c.LJIILL(z);
    }

    @Override // X.C17ES
    public final void LJIILLIIL(LiveMode liveMode) {
        this.c.LJIILLIIL(liveMode);
    }

    @Override // X.C17ES
    public final void LJIIZILJ(int i) {
        this.c.LJIIZILJ(i);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17EV
    public final PublishSubject Ta1() {
        return this.k;
    }

    public final InterfaceC20888916hw LJIJI() {
        RevenueDataScope revenueDataScope = this.a;
        if (revenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            return (InterfaceC20888916hw) ((C07VH) ScopeManager.LJFF(revenueDataScope, InterfaceC20888916hw.class));
        }
        return null;
    }

    public final void LJIJJ() {
        NextLiveData<IMultiAnchorEvent> nextLiveDataQj1;
        NextLiveData<IMultiAnchorEvent> nextLiveDataQj12;
        IMultiAnchorEvent value;
        InterfaceC20896516jA interfaceC20896516jA = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMultiAnchorEventChange with event: ");
        C21031617Bv c21031617Bv = null;
        if (interfaceC20896516jA != null) {
            nextLiveDataQj1 = interfaceC20896516jA.qj1();
        } else {
            nextLiveDataQj1 = null;
        }
        sb.append(nextLiveDataQj1);
        C21223317um.LIZJ(4, "RevenueLayoutCore", StringBuilderCache.release(sb), null);
        if (interfaceC20896516jA != null && (nextLiveDataQj12 = interfaceC20896516jA.qj1()) != null && (value = nextLiveDataQj12.getValue()) != null) {
            C21039317Eu c21039317Eu = this.c;
            if (value.LIZIZ() == 1) {
                c21031617Bv = new C21031617Bv(new C903360ZPf(value.getTransForPkBar(), Integer.valueOf(value.LIZJ())), new C21031317Bs(value.getTransForTopReserve(), value.LIZ()));
            }
            c21039317Eu.LJIIIZ(c21031617Bv);
        }
    }

    @Override // X.C17EV
    public final void Oi() {
        NextLiveData<C21031117Bq> nextLiveDataYe0;
        if (!this.e) {
            return;
        }
        InterfaceC20896516jA interfaceC20896516jA = this.b;
        if (this.f) {
            this.f = false;
            if (interfaceC20896516jA != null) {
                NextLiveData<Boolean> nextLiveDataZk0 = interfaceC20896516jA.Zk0();
                if (nextLiveDataZk0 != null) {
                    nextLiveDataZk0.setValue(Boolean.FALSE);
                }
                NextLiveData<Integer> nextLiveDataOm0 = interfaceC20896516jA.om0();
                if (nextLiveDataOm0 != null) {
                    nextLiveDataOm0.setValue(0);
                }
            }
            if (!this.c.i) {
                InterfaceC20888916hw interfaceC20888916hwLJIJI = LJIJI();
                if (interfaceC20888916hwLJIJI != null) {
                    interfaceC20888916hwLJIJI.Ai0(false);
                }
                InterfaceC20888916hw interfaceC20888916hwLJIJI2 = LJIJI();
                if (interfaceC20888916hwLJIJI2 != null) {
                    interfaceC20888916hwLJIJI2.r60(0);
                }
            }
        }
        this.e = false;
        if (interfaceC20896516jA != null && (nextLiveDataYe0 = interfaceC20896516jA.Ye0()) != null) {
            nextLiveDataYe0.setValue(null);
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
        this.c.b = true;
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        this.g = RevSeiFrame.LJJIIJ.getValue();
        C17F3 c17f3 = this.l;
        if (c17f3 != null) {
            c17f3.LIZJ(0);
        }
    }

    @Override // X.C17ES
    public final void LJFF(Function1<? super C21031017Bp, Unit> function1) {
        this.c.p = function1;
    }

    @Override // X.C17EV
    public final void JS(C17ET controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (this.l == null) {
            this.l = controller;
        }
    }

    public final void LJIL(RevSeiFrame revSeiFrame) {
        String str;
        C17EU c17euLJIJ;
        if (revSeiFrame != null && (str = revSeiFrame.LIZ) != null && str.length() != 0 && (c17euLJIJ = LJIJ(str)) != null) {
            this.k.onNext(c17euLJIJ);
        }
    }

    @Override // X.C17EV
    public final boolean W2(String sei) {
        LiveMode liveMode;
        int i;
        Intrinsics.checkNotNullParameter(sei, "sei");
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        Integer numLJIIL = C284150AyA.LIZ(sei, false, 6).LJIIL();
        if (numLJIIL == null || ((numLJIIL.intValue() != 2 && numLJIIL.intValue() != 6 && numLJIIL.intValue() != 19) || (liveMode = this.c.o) == null || (((i = C04PK.LIZ[liveMode.ordinal()]) != 1 && i != 2 && i != 3 && i != 4 && i != 5) || (C17DP.LIZ((DeviceType) this.d.getValue()) && !C21034117Cu.LIZ())))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    @Override // X.C17EV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C17EU db(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21039217Et.db(java.lang.String):X.17EU");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x03e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C17EU LJIJ(java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 1267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21039217Et.LJIJ(java.lang.String):X.17EU");
    }

    public C21039217Et(RevenueDataScope revenueDataScope, InterfaceC20896516jA interfaceC20896516jA) {
        C21039317Eu c21039317Eu = new C21039317Eu();
        this.a = revenueDataScope;
        this.b = interfaceC20896516jA;
        this.c = c21039317Eu;
        this.d = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(2));
        c21039317Eu.a = new AObjectS521S0100000_43(this, 0);
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        this.g = RevSeiFrame.LJJIIJ.getValue();
        this.h = new CompositeDisposable();
        this.i = new C17F0();
        PublishSubject<C17EU> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.k = publishSubjectCreate;
    }
}
