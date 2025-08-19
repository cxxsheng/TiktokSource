package com.bytedance.android.live.revlink.link.biz.multipkcomponent;

import X.C1627510sLS;
import X.C17AR;
import X.C183P;
import X.C20523015Cf;
import X.C20900316jm;
import X.C20909616lH;
import X.C20910916lU;
import X.C20911616lb;
import X.C20974916vo;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20911116lW;
import X.InterfaceC20911916le;
import X.InterfaceC20912116lg;
import Y.AObjectS134S0000000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiSurvivalBattleComponent implements InterfaceC20523115Cg, InterfaceC20911116lW {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20912116lg c;
    public final C20909616lH d;
    public final String e;
    public final C20911616lb f;
    public final CompositeDisposable g;
    public InterfaceC20911916le h;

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
        return this.f.LIZJ.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    @Override // X.InterfaceC20523115Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void detach() {
        /*
            r6 = this;
            X.16lb r5 = r6.f
            X.16jz r0 = r6.a
            boolean r4 = r0.LLLLLL()
            X.16le r2 = r6.h
            r1 = 1
            if (r2 == 0) goto L43
            X.16ge r0 = X.C20900316jm.LJJLIIIJLJLI(r6)
            java.lang.String r0 = r0.LIZJ()
            if (r0 != 0) goto L19
            java.lang.String r0 = ""
        L19:
            boolean r0 = r2.LIZ(r0)
            if (r0 != r1) goto L43
            r0 = 1
        L20:
            r3 = r0 ^ 1
            boolean r0 = r5.LIZLLL
            if (r0 != 0) goto L34
            r5.LIZLLL = r1
            X.16lI r2 = r5.LIZJ
            Y.AObjectS2S0010000_43 r1 = new Y.AObjectS2S0010000_43
            r0 = 19
            r1.<init>(r3, r0)
            r2.LIZIZ(r1, r4)
        L34:
            X.16ll r1 = X.C20900316jm.LJJJJLI(r6)
            java.lang.String r0 = "individual_pk"
            r1.LJIJJ(r0)
            io.reactivex.disposables.CompositeDisposable r0 = r6.g
            r0.clear()
            return
        L43:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiSurvivalBattleComponent.detach():void");
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        PkMultiSurvivalBattleContext pkMultiSurvivalBattleContext;
        C20974916vo c20974916voLl0;
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 182));
        ((C20910916lU) pairLIZ.getFirst()).d = this.b.getRoomContext();
        ((C20910916lU) pairLIZ.getFirst()).e = this.d;
        this.a.LLLLIIIILLL("MultiCommonPkDataContext", (C1627510sLS) pairLIZ.getFirst());
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.g);
        Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(this, 183));
        this.a.LLLLIIIILLL(C20523015Cf.LIZ(this), (C1627510sLS) pairLIZ2.getFirst());
        DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.g);
        InterfaceC20908616l7 interfaceC20908616l7LJJJJLL = C20900316jm.LJJJJLL(this);
        if (interfaceC20908616l7LJJJJLL != null && (c20974916voLl0 = interfaceC20908616l7LJJJJLL.ll0()) != null) {
            pkMultiSurvivalBattleContext = c20974916voLl0.LJFF;
        } else {
            pkMultiSurvivalBattleContext = null;
        }
        this.h = pkMultiSurvivalBattleContext;
        DisposableKt.bind(C17AR.LIZLLL(this.c.n61(), new MultiSurvivalBattleComponent$attach$5(this)), this.g);
        this.f.LIZJ.LIZJ(new AObjectS134S0000000_43(269), this.a.LLLLLL());
        C20900316jm.LJJJJLI(this).LJIJJLI("individual_pk");
        C21223317um.LJ("ttlive_anchor_link_multi_pk", "PersonalPK loaded", null);
    }

    public MultiSurvivalBattleComponent(InterfaceC20901616jz context, InterfaceC1487320ohL roomService, InterfaceC20912116lg pkBaseService, C20909616lH startParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        this.a = context;
        this.b = roomService;
        this.c = pkBaseService;
        this.d = startParam;
        this.e = "MultiSurvivalBattleComponent";
        this.f = new C20911616lb(context, roomService);
        this.g = new CompositeDisposable();
    }
}
