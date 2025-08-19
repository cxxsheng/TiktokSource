package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20930516oe;
import X.C0PO9;
import X.C1627510sLS;
import X.C172M;
import X.C17AR;
import X.C17MI;
import X.C183P;
import X.C20900316jm;
import X.C20911216lX;
import X.C20959116tG;
import X.C20965916uM;
import X.C20966316uQ;
import X.InterfaceC1487320ohL;
import X.InterfaceC1702506eq;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20912116lg;
import X.InterfaceC20968316uk;
import Y.AObjectS24S0000000_15;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.impl.pk.breakthrough.BreakThroughBarImpl;
import com.bytedance.android.live.revlink.impl.pk.scopeservice.PkLynxInfoImpl;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleNativeComponent implements InterfaceC20523115Cg, C172M {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final BackgroundComponent c;
    public final PkBaseDataContext d;
    public final String e;
    public final CompositeDisposable f;
    public final List<String> g;
    public final List<String> h;
    public final List<String> i;
    public List<String> j;
    public PkLynxInfoImpl k;
    public BreakThroughBarImpl l;

    /* renamed from: m, reason: collision with root package name */
    public final C20966316uQ f6141m;
    public final LynxUIOperationImpl n;
    public final BreakThroughUIOperationImpl o;
    public boolean p;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public final void LIZ() {
        LIZLLL();
        LIZJ();
        this.p = false;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        LIZ();
        this.n.detach();
        this.o.detach();
        this.f.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        MutableLiveData mutableLiveData = this.d.y;
        DoubleNativeComponent$attach$1 doubleNativeComponent$attach$1 = new DoubleNativeComponent$attach$1(this);
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Disposable disposableLIZLLL = C17AR.LIZLLL(mutableLiveData, doubleNativeComponent$attach$1);
        doubleNativeComponent$attach$1.invoke((AbstractC20930516oe) mutableLiveData.getValue());
        DisposableKt.bind(disposableLIZLLL, this.f);
        DisposableKt.bind(C17AR.LIZLLL(this.d.w, new DoubleNativeComponent$attach$2(this)), this.f);
        Pair pairLIZ = C183P.LIZ(new AObjectS24S0000000_15(0));
        C0PO9 c0po9 = (C0PO9) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0po9.b.LIZ(c0po9, C0PO9.c[0])).LIZLLL(this);
        this.a.LLLLIIIILLL("IPkBaseWidgetService", (C1627510sLS) pairLIZ.getFirst());
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.f);
    }

    public final void LIZJ() {
        BreakThroughBarImpl breakThroughBarImpl = this.l;
        if (breakThroughBarImpl != null) {
            breakThroughBarImpl.b.Ia0().removeObserver(breakThroughBarImpl.s);
            breakThroughBarImpl.b.y6().removeObserver(breakThroughBarImpl.f6101t);
            breakThroughBarImpl.a.getPlayState().removeObserver(breakThroughBarImpl.u);
            breakThroughBarImpl.q.clear();
            C17MI c17mi = breakThroughBarImpl.l;
            if (c17mi != null) {
                c17mi.dispose();
            }
            breakThroughBarImpl.l = null;
            breakThroughBarImpl.o = false;
            breakThroughBarImpl.f6100m.clear();
            breakThroughBarImpl.n.clear();
        }
        this.l = null;
        this.o.LJIIJJI();
    }

    public final void LIZLLL() {
        PkLynxInfoImpl pkLynxInfoImpl = this.k;
        if (pkLynxInfoImpl != null) {
            pkLynxInfoImpl.a.n61().removeObserver(pkLynxInfoImpl.v);
            pkLynxInfoImpl.a.Ia0().removeObserver(pkLynxInfoImpl.w);
            pkLynxInfoImpl.a.cP0().removeObserver(pkLynxInfoImpl.y);
            pkLynxInfoImpl.b.bn0().removeObserver(pkLynxInfoImpl.A);
            pkLynxInfoImpl.c.Gg1().removeObserver(pkLynxInfoImpl.x);
            pkLynxInfoImpl.c.ms().removeObserver(pkLynxInfoImpl.B);
            pkLynxInfoImpl.c.XQ().removeObserver(pkLynxInfoImpl.D);
            pkLynxInfoImpl.c.I00().removeObserver(pkLynxInfoImpl.C);
            pkLynxInfoImpl.s.clear();
            C17MI c17mi = pkLynxInfoImpl.l;
            if (c17mi != null) {
                c17mi.dispose();
            }
            pkLynxInfoImpl.l = null;
            pkLynxInfoImpl.o = false;
            pkLynxInfoImpl.f6115m.clear();
            pkLynxInfoImpl.n.clear();
            pkLynxInfoImpl.q = PkLynxInfoImpl.LynxPkState.NONE;
            pkLynxInfoImpl.r = PkBaseResult.NOT_FINISH;
        }
        this.k = null;
        this.n.removeAll();
    }

    @Override // X.C172M
    public final void F6(C20911216lX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        BackgroundComponent backgroundComponent = this.c;
        backgroundComponent.getClass();
        backgroundComponent.d = params;
        backgroundComponent.LIZLLL();
    }

    @Override // X.C172M
    public final void H6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, "pk_hybrid")) {
            LIZLLL();
        } else {
            if (!Intrinsics.areEqual(tag, "pve_bar")) {
                return;
            }
            LIZJ();
        }
    }

    @Override // X.C172M
    public final void G6(String tag) {
        InterfaceC20912116lg interfaceC20912116lgLJJL;
        InterfaceC20905916kg interfaceC20905916kgLJIJI;
        Intrinsics.checkNotNullParameter(tag, "tag");
        List<String> list = this.j;
        if (list == null || !list.contains(tag) || (interfaceC20912116lgLJJL = C20900316jm.LJJL(this)) == null || (interfaceC20905916kgLJIJI = C20900316jm.LJIJI(this)) == null) {
            return;
        }
        if (Intrinsics.areEqual(tag, "pk_hybrid")) {
            LIZLLL();
            C20965916uM c20965916uMIB = interfaceC20905916kgLJIJI.IB();
            C20966316uQ c20966316uQ = this.f6141m;
            InterfaceC20901616jz interfaceC20901616jz = this.a;
            PkLynxInfoImpl pkLynxInfoImpl = new PkLynxInfoImpl(interfaceC20912116lgLJJL, interfaceC20905916kgLJIJI, c20965916uMIB, c20966316uQ, interfaceC20901616jz, this.n, interfaceC20901616jz.LLLLLL(), this.a.y(), this.b, new DoubleNativeComponent$loadWidgetByJsb$1(this.n));
            this.k = pkLynxInfoImpl;
            pkLynxInfoImpl.LIZIZ();
            return;
        }
        if (!Intrinsics.areEqual(tag, "pve_bar")) {
            return;
        }
        LIZJ();
        C20959116tG c20959116tGDc1 = interfaceC20912116lgLJJL.dc1();
        if (c20959116tGDc1 == null) {
            return;
        }
        BreakThroughBarImpl breakThroughBarImpl = new BreakThroughBarImpl(c20959116tGDc1, interfaceC20912116lgLJJL, interfaceC20905916kgLJIJI, this.f6141m, this.o, this.a, this.b, new DoubleNativeComponent$loadWidgetByJsb$2(this.o), this.a.LLLLLL(), this.a.y());
        this.l = breakThroughBarImpl;
        breakThroughBarImpl.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.16uQ] */
    public DoubleNativeComponent(final InterfaceC20901616jz context, InterfaceC1487320ohL roomService, BackgroundComponent backgroundComponent, PkBaseDataContext pkBaseDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(backgroundComponent, "backgroundComponent");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        this.a = context;
        this.b = roomService;
        this.c = backgroundComponent;
        this.d = pkBaseDataContext;
        this.e = "DoubleNativeComponent";
        this.f = new CompositeDisposable();
        this.g = CollectionsKt__CollectionsJVMKt.listOf("pk_hybrid");
        this.h = CollectionsKt__CollectionsJVMKt.listOf("pk_hybrid");
        this.i = CollectionsKt__CollectionsJVMKt.listOf("pve_bar");
        this.f6141m = new InterfaceC20968316uk(context) { // from class: X.16uQ
            public final InterfaceC20901616jz LIZ;

            @Override // X.InterfaceC20968316uk
            public final boolean isPortrait() {
                return C21034117Cu.LIZIZ();
            }

            @Override // X.InterfaceC20968316uk
            public final boolean LIZ() {
                if (C21034117Cu.LIZ() && !this.LIZ.LLLLLL()) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = context;
            }
        };
        LynxUIOperationImpl lynxUIOperationImpl = new LynxUIOperationImpl(context);
        lynxUIOperationImpl.LIZIZ();
        this.n = lynxUIOperationImpl;
        BreakThroughUIOperationImpl breakThroughUIOperationImpl = new BreakThroughUIOperationImpl(context);
        breakThroughUIOperationImpl.LIZIZ();
        this.o = breakThroughUIOperationImpl;
    }
}
