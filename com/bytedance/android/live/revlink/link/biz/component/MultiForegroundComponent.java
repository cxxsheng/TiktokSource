package com.bytedance.android.live.revlink.link.biz.component;

import X.C0AHR;
import X.C20899516je;
import X.C20900316jm;
import X.C20971216vD;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1641590siA;
import X.InterfaceC20883616h5;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiForegroundComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final MultiRTCBizComponent b;
    public final C20899516je c;
    public final C20971216vD d;
    public final InterfaceC1641590siA e;
    public final String f;
    public final CompositeDisposable g;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.f;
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
        this.g.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(this.a.gd(new MultiForegroundComponent$attach$1(this), new MultiForegroundComponent$attach$2(this)), this.g);
        InterfaceC1641590siA interfaceC1641590siA = this.e;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        Lazy lazy = C2482809hP.LIZ;
        Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
        DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LIZLLL.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new MultiForegroundComponent$attach$3(this), 528)), this.g);
    }

    public final void LIZ(String str, boolean z) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorStateChanged ");
        sb.append(str);
        sb.append(' ');
        if (z) {
            str2 = "foreground";
        } else {
            str2 = "background";
        }
        sb.append(str2);
        C21223317um.LJ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
        if (this.b.c.isEngineOn() && str != null) {
            this.d.LJJJIL(str, z);
            this.d.LJJII();
        }
        if (str != C20900316jm.LJJIJLIJ(this).LIZJ()) {
            this.c.f4312m = !z ? 1 : 0;
        }
        InterfaceC20883616h5 interfaceC20883616h5Ji = this.a.ji();
        if (str == null) {
            str = "";
        }
        interfaceC20883616h5Ji.setStatus(str, z);
    }

    public MultiForegroundComponent(InterfaceC20900716jq context, MultiRTCBizComponent rtcBizComponent, C20899516je bizDataContext, C20971216vD streamMixManagerService, InterfaceC1641590siA messageService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcBizComponent, "rtcBizComponent");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        this.a = context;
        this.b = rtcBizComponent;
        this.c = bizDataContext;
        this.d = streamMixManagerService;
        this.e = messageService;
        this.f = "MultiForegroundComponent";
        this.g = new CompositeDisposable();
    }
}
