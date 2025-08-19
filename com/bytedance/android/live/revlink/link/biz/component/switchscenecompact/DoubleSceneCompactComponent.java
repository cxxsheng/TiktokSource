package com.bytedance.android.live.revlink.link.biz.component.switchscenecompact;

import X.C1627510sLS;
import X.C183P;
import X.C20891616iN;
import X.C20894216in;
import X.C20899516je;
import X.C20905816kf;
import X.C20908716l8;
import X.C20971216vD;
import X.InterfaceC1487320ohL;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleNativeComponent;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleSceneCompactComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final C20891616iN b;
    public final String c;
    public final DoubleNativeComponent d;
    public final C20894216in e;
    public final C20905816kf f;
    public final CompositeDisposable g;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.f.detach();
        this.d.detach();
        this.e.detach();
        this.g.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        PkDoubleAnchorDataContext pkDoubleAnchorDataContext = this.b.g;
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(pkDoubleAnchorDataContext, 159));
        this.a.LLLLIIIILLL("ttlive_PkDoubleAnchorDataContext", (C1627510sLS) pairLIZ.getFirst());
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.g);
        Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(pkDoubleAnchorDataContext.el1(), BalanceExecutionNormalLow.ID));
        this.a.LLLLIIIILLL("PkDoubleDataContext", (C1627510sLS) pairLIZ2.getFirst());
        DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.g);
        this.d.LIZIZ();
        this.e.LIZIZ();
        this.f.getClass();
    }

    public DoubleSceneCompactComponent(InterfaceC20900716jq context, InterfaceC1487320ohL roomService, BackgroundComponent backgroundComponent, PkBaseDataContext pkBaseDataContext, C20971216vD streamMixManagerService, C20899516je bizDataContext, InterfaceC20923716nY rtcManager, C20908716l8 chorusComponent, C20891616iN doublePKAnchorDataContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(backgroundComponent, "backgroundComponent");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(chorusComponent, "chorusComponent");
        Intrinsics.checkNotNullParameter(doublePKAnchorDataContextHolder, "doublePKAnchorDataContextHolder");
        this.a = context;
        this.b = doublePKAnchorDataContextHolder;
        this.c = "DoubleCompactComponent";
        this.d = new DoubleNativeComponent(context, roomService, backgroundComponent, pkBaseDataContext);
        this.e = new C20894216in(context, streamMixManagerService, bizDataContext, rtcManager);
        this.f = new C20905816kf(context, roomService, new DoubleSceneCompactComponent$doubleEventTrackComponent$1(chorusComponent), bizDataContext, new AObjectS521S0100000_43(bizDataContext, 157), new AObjectS521S0100000_43(bizDataContext, 158));
        this.g = new CompositeDisposable();
    }
}
