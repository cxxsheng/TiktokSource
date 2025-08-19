package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C17AR;
import X.C658270Pl8;
import X.InterfaceC20883516h4;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20938116ps;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleAudienceJoinComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final RevLinkDomainAudienceService b;
    public final BackgroundComponent c;
    public final String d;
    public final CompositeDisposable e;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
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
    public final void detach() {
        this.e.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.y().mf0(), new DoubleAudienceJoinComponent$attach$1(this)), this.e);
        DisposableKt.bind(C17AR.LJII(this.a.y().nw0(), new DoubleAudienceJoinComponent$attach$2(this)), this.e);
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.y().zN0(), new DoubleAudienceJoinComponent$attach$3(this)), this.e);
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.y().IF0(), new DoubleAudienceJoinComponent$attach$4(this)), this.e);
        DisposableKt.bind(C17AR.LIZLLL(this.a.y().hj0(), new DoubleAudienceJoinComponent$attach$5(this)), this.e);
        if (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).Cc1()) {
            this.a.LLJJIJIL().jP0();
        }
    }

    public DoubleAudienceJoinComponent(InterfaceC20900516jo context, RevLinkDomainAudienceService domainService, BackgroundComponent backgroundComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        Intrinsics.checkNotNullParameter(backgroundComponent, "backgroundComponent");
        this.a = context;
        this.b = domainService;
        this.c = backgroundComponent;
        this.d = "DoubleAudienceJoinComponent";
        this.e = new CompositeDisposable();
    }
}
