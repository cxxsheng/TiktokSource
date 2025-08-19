package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20882816gx;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1641590siA;
import X.InterfaceC20883516h4;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleAudienceBizLifeControlComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final InterfaceC1641590siA b;
    public final C20882816gx c;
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
        InterfaceC1641590siA interfaceC1641590siA = this.b;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        DisposableKt.bind(interfaceC1641590siA.i91(C2482809hP.LIZIZ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new DoubleAudienceBizLifeControlComponent$attach$1(this), 627)), this.e);
        DisposableKt.bind(this.b.i91(C2482809hP.LIZ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new DoubleAudienceBizLifeControlComponent$attach$2(this), 628)), this.e);
    }

    public DoubleAudienceBizLifeControlComponent(InterfaceC20900516jo context, InterfaceC1641590siA messageService, C20882816gx operationComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(operationComponent, "operationComponent");
        this.a = context;
        this.b = messageService;
        this.c = operationComponent;
        this.d = "DoubleAudienceBizLifeControlComponent";
        this.e = new CompositeDisposable();
    }
}
