package com.bytedance.android.live.revlink.link.biz.component;

import X.C1614380s0H;
import X.C17MI;
import X.C20887916hm;
import X.C20959116tG;
import X.C20965516uI;
import X.C21120817eF;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20896516jA;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20966416uR;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiNativeComponent implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final PkBaseDataContext b;
    public final InterfaceC1487320ohL c;
    public final String d;
    public C20965516uI e;
    public final BreakThroughBarUIOperation f;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        this.f.LIZIZ();
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        LIZJ();
        this.f.detach();
    }

    public final void LIZJ() {
        MutableLiveData mutableLiveData;
        C20965516uI c20965516uI = this.e;
        if (c20965516uI != null) {
            c20965516uI.LIZIZ.Ia0().removeObserver(c20965516uI.LJIILLIIL);
            C20959116tG c20959116tGDc1 = c20965516uI.LIZIZ.dc1();
            if (c20959116tGDc1 != null && (mutableLiveData = c20959116tGDc1.j) != null) {
                mutableLiveData.removeObserver(c20965516uI.LJIIZILJ);
            }
            c20965516uI.LIZ.getPlayState().removeObserver(c20965516uI.LJIJ);
            c20965516uI.LIZ.resetState();
            c20965516uI.LJIILJJIL.clear();
            C17MI c17mi = c20965516uI.LJIIIZ;
            if (c17mi != null) {
                c17mi.dispose();
            }
            c20965516uI.LJIIIZ = null;
            c20965516uI.LJIIL = false;
            c20965516uI.LJIIJ.clear();
        }
        this.e = null;
        this.f.LJIIIIZZ();
    }

    public final void LIZ(InterfaceC20966416uR breakThroughViewModel) {
        NextLiveData<Integer> cleanMode;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(breakThroughViewModel, "breakThroughViewModel");
        LIZJ();
        PkBaseDataContext pkBaseDataContext = this.b;
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        InterfaceC20901616jz interfaceC20901616jz = this.a;
        C20965516uI c20965516uI = new C20965516uI(breakThroughViewModel, pkBaseDataContext, interfaceC1487320ohL, interfaceC20901616jz, interfaceC20901616jz.y(), new MultiNativeComponent$loadBreakThroughBar$1(this.f), this.f);
        this.e = c20965516uI;
        c20965516uI.LJII = c20965516uI.LIZJ.getRoomContext().Qv();
        c20965516uI.LIZIZ.Ia0().observeForever(c20965516uI.LJIILLIIL);
        C20959116tG c20959116tGDc1 = c20965516uI.LIZIZ.dc1();
        if (c20959116tGDc1 != null && (mutableLiveData = c20959116tGDc1.j) != null) {
            mutableLiveData.observeForever(c20965516uI.LJIIZILJ);
        }
        c20965516uI.LIZ.getPlayState().observeForever(c20965516uI.LJIJ);
        if (C20887916hm.LIZ.LIZ()) {
            C21120817eF.LIZ(0L, false, true, new AObjectS521S0100000_43(c20965516uI, 224), 3);
        } else {
            c20965516uI.LIZ("onCreate");
        }
        InterfaceC20896516jA interfaceC20896516jA = c20965516uI.LJ;
        if (interfaceC20896516jA != null && (cleanMode = interfaceC20896516jA.getCleanMode()) != null && (observableLIZ = C1614380s0H.LIZ(cleanMode)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20965516uI, 466), 805))) != null) {
            DisposableKt.bind(disposableSubscribe, c20965516uI.LJIILJJIL);
        }
    }

    public MultiNativeComponent(InterfaceC20901616jz context, PkBaseDataContext pkBaseDataContext, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = context;
        this.b = pkBaseDataContext;
        this.c = roomService;
        this.d = "MultiNativeComponent";
        this.f = new BreakThroughBarUIOperation(context);
    }
}
