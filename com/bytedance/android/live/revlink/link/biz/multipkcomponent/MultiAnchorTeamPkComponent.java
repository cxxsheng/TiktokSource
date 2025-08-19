package com.bytedance.android.live.revlink.link.biz.multipkcomponent;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1627510sLS;
import X.C17AR;
import X.C183P;
import X.C20523015Cf;
import X.C20900316jm;
import X.C20909616lH;
import X.C20909816lJ;
import X.C20910916lU;
import X.C20936016pX;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20867216eR;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20911116lW;
import X.InterfaceC20912116lg;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorTeamPkComponent implements InterfaceC20523115Cg, InterfaceC20911116lW {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20912116lg c;
    public final C20909616lH d;
    public final String e;
    public final C20909816lJ f;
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
        C20900316jm.LJJJJLI(this).LJIJJ("team_pk");
        this.f.LIZIZ(this.a.LLLLLL());
        this.g.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC20908616l7 interfaceC20908616l7Q;
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 178));
        ((C20910916lU) pairLIZ.getFirst()).d = this.b.getRoomContext();
        ((C20910916lU) pairLIZ.getFirst()).e = this.d;
        this.a.LLLLIIIILLL("MultiCommonPkDataContext", (C1627510sLS) pairLIZ.getFirst());
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.g);
        Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(this, 179));
        this.a.LLLLIIIILLL(C20523015Cf.LIZ(this), (C1627510sLS) pairLIZ2.getFirst());
        DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.g);
        DisposableKt.bind(C17AR.LIZLLL(this.c.n61(), new MultiAnchorTeamPkComponent$attach$5(this)), this.g);
        C20909816lJ c20909816lJ = this.f;
        boolean zLLLLLL = this.a.LLLLLL();
        c20909816lJ.getClass();
        if (zLLLLLL) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c20909816lJ.LIZ());
            InterfaceC20901816k1 interfaceC20901816k1 = c20909816lJ.LIZIZ;
            if (interfaceC20901816k1 != null && (interfaceC20908616l7Q = interfaceC20901816k1.Q()) != null) {
                interfaceC20908616l7Q.OF(false);
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_start", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        C20900316jm.LJJJJLI(this).LJIJJLI("team_pk");
        C21223317um.LJ("ttlive_anchor_link_multi_pk", "TeamPK loaded", null);
    }

    public MultiAnchorTeamPkComponent(InterfaceC20901616jz context, InterfaceC1487320ohL roomService, InterfaceC20912116lg pkBaseService, C20909616lH startParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        this.a = context;
        this.b = roomService;
        this.c = pkBaseService;
        this.d = startParam;
        this.e = "MultiAnchorTeamPkComponent";
        this.f = new C20909816lJ(context, roomService);
        this.g = new CompositeDisposable();
    }
}
