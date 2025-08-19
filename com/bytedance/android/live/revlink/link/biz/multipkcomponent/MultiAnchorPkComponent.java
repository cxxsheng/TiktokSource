package com.bytedance.android.live.revlink.link.biz.multipkcomponent;

import X.C1627510sLS;
import X.C17AR;
import X.C183P;
import X.C20523015Cf;
import X.C20900316jm;
import X.C20909616lH;
import X.C20909716lI;
import X.C20910916lU;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20911116lW;
import X.InterfaceC20912116lg;
import Y.AObjectS521S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorPkComponent implements InterfaceC20523115Cg, InterfaceC20911116lW {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20912116lg c;
    public final C20909616lH d;
    public final String e;
    public final C20909716lI f;
    public final CompositeDisposable g;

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

    @Override // X.InterfaceC20911116lW
    public final Map<String, String> LIZ() {
        return this.f.LIZ();
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        C20900316jm.LJJJJLI(this).LJIJJ("individual_pk");
        this.f.LIZIZ(null, this.a.LLLLLL());
        this.g.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 176));
        ((C20910916lU) pairLIZ.getFirst()).d = this.b.getRoomContext();
        ((C20910916lU) pairLIZ.getFirst()).e = this.d;
        this.a.LLLLIIIILLL("MultiCommonPkDataContext", (C1627510sLS) pairLIZ.getFirst());
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.g);
        Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(this, 177));
        this.a.LLLLIIIILLL(C20523015Cf.LIZ(this), (C1627510sLS) pairLIZ2.getFirst());
        DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.g);
        DisposableKt.bind(C17AR.LIZLLL(this.c.n61(), new MultiAnchorPkComponent$attach$5(this)), this.g);
        this.f.LIZJ(null, this.a.LLLLLL());
        C20900316jm.LJJJJLI(this).LJIJJLI("individual_pk");
        C21223317um.LJ("ttlive_anchor_link_multi_pk", "PersonalPK loaded", null);
    }

    public MultiAnchorPkComponent(InterfaceC20901616jz context, InterfaceC1487320ohL roomService, InterfaceC20912116lg pkBaseService, C20909616lH startParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        this.a = context;
        this.b = roomService;
        this.c = pkBaseService;
        this.d = startParam;
        this.e = "MultiAnchorPkComponent";
        this.f = new C20909716lI(context, roomService);
        this.g = new CompositeDisposable();
    }
}
