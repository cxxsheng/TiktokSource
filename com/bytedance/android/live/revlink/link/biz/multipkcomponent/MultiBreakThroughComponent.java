package com.bytedance.android.live.revlink.link.biz.multipkcomponent;

import X.AnonymousClass1702;
import X.C1627510sLS;
import X.C17AR;
import X.C183P;
import X.C20523015Cf;
import X.C20900316jm;
import X.C20909616lH;
import X.C20909916lK;
import X.C20910916lU;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20911116lW;
import X.InterfaceC20912116lg;
import X.InterfaceC20966416uR;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.link.biz.component.MultiNativeComponent;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiBreakThroughComponent implements InterfaceC20523115Cg, InterfaceC20911116lW {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20912116lg c;
    public final C20909616lH d;
    public final InterfaceC20966416uR e;
    public final MultiNativeComponent f;
    public final String g;
    public final C20909916lK h;
    public final CompositeDisposable i;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20911116lW
    public final Map<String, String> LIZ() {
        return this.h.LIZJ.LIZ();
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.f.LIZJ();
        C20909916lK c20909916lK = this.h;
        c20909916lK.LIZJ.LIZIZ(new AObjectS332S0100000_43(c20909916lK, 543), this.a.LLLLLL());
        C20900316jm.LJJJJLI(this).LJIJJ("individual_pk");
        this.i.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC20966416uR interfaceC20966416uR;
        AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
        anonymousClass1702.getClass();
        if (((Boolean) AnonymousClass1702.LJ.getValue(anonymousClass1702, AnonymousClass1702.LIZIZ[2])).booleanValue() && (interfaceC20966416uR = this.e) != null) {
            this.f.LIZ(interfaceC20966416uR);
        }
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 180));
        ((C20910916lU) pairLIZ.getFirst()).d = this.b.getRoomContext();
        ((C20910916lU) pairLIZ.getFirst()).e = this.d;
        this.a.LLLLIIIILLL("MultiCommonPkDataContext", (C1627510sLS) pairLIZ.getFirst());
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.i);
        Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(this, 181));
        this.a.LLLLIIIILLL(C20523015Cf.LIZ(this), (C1627510sLS) pairLIZ2.getFirst());
        DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.i);
        DisposableKt.bind(C17AR.LIZLLL(this.c.n61(), new MultiBreakThroughComponent$attach$5(this)), this.i);
        this.h.LIZJ.LIZJ(new AObjectS134S0000000_43(268), this.a.LLLLLL());
        C20900316jm.LJJJJLI(this).LJIJJLI("individual_pk");
        C21223317um.LJ("ttlive_anchor_link_multi_pk", "PersonalPK loaded", null);
    }

    public MultiBreakThroughComponent(InterfaceC20901616jz context, InterfaceC1487320ohL roomService, InterfaceC20912116lg pkBaseService, C20909616lH startParam, InterfaceC20966416uR interfaceC20966416uR, MultiNativeComponent nativeComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(nativeComponent, "nativeComponent");
        this.a = context;
        this.b = roomService;
        this.c = pkBaseService;
        this.d = startParam;
        this.e = interfaceC20966416uR;
        this.f = nativeComponent;
        this.g = "MultiBreakThroughComponent";
        this.h = new C20909916lK(context, roomService);
        this.i = new CompositeDisposable();
    }
}
