package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20523015Cf;
import X.C20885516hO;
import X.C20891416iL;
import X.C20891516iM;
import X.C20891616iN;
import X.C20893216id;
import X.C20894116im;
import X.C20899516je;
import X.C20900316jm;
import X.C20906016kh;
import X.C20908716l8;
import X.C20941616qR;
import X.C20971216vD;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641590siA;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.link.biz.component.MultiNativeComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiOtherComponent;
import com.bytedance.android.live.revlink.link.biz.component.switchscenecompact.DoubleSceneCompactComponent;
import com.bytedance.android.live.revlink.link.biz.service.MultiPKComponent;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SwitchSceneCompactComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC1487320ohL b;
    public final BackgroundComponent c;
    public final PkBaseDataContext d;
    public final C20971216vD e;
    public final C20899516je f;
    public final InterfaceC20923716nY g;
    public final C20894116im h;
    public final C20891616iN i;
    public final C20908716l8 j;
    public final MultiRTCBizComponent k;
    public final InterfaceC1641590siA l;

    /* renamed from: m, reason: collision with root package name */
    public final RevLinkDomainAnchorService f6139m;
    public final C20893216id n;
    public final C20885516hO o;
    public final String p;
    public final CompositeDisposable q;
    public InterfaceC20888816hv r;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.p;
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
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detach scene=");
        sb.append(this.a.getScene());
        sb.append(", compactComponent=");
        sb.append(this.r);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        InterfaceC20888816hv interfaceC20888816hv = this.r;
        if (interfaceC20888816hv != null) {
            interfaceC20888816hv.detach();
        }
        this.r = null;
        this.q.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        int iOrdinal;
        IClientAttachedInfo iClientAttachedInfo;
        IBattleAttachedInfo iBattleAttachedInfo;
        DisposableKt.bind(this.a.m5().subscribe(new AConsumerS130S0100000_43((Function1) new SwitchSceneCompactComponent$attach$1(this), 529)), this.q);
        DisposableKt.bind(C17AR.LJI(this.a.LJJIII(), new SwitchSceneCompactComponent$attach$2(this)), this.q);
        LIZ();
        C20941616qR c20941616qRLJJIJIL = C20900316jm.LJJIJIL(this);
        if (c20941616qRLJJIJIL != null) {
            iOrdinal = c20941616qRLJJIJIL.LJIIIIZZ;
        } else {
            iOrdinal = BizType.None.ordinal();
        }
        if (!C20891516iM.LIZIZ(iOrdinal)) {
            C20906016kh c20906016khLJJIZ = C20900316jm.LJJIZ(this);
            C20891416iL c20891416iLLJJIJIIJIL = C20900316jm.LJJIJIIJIL(this);
            String str = null;
            if (c20891416iLLJJIJIIJIL != null) {
                iClientAttachedInfo = c20891416iLLJJIJIIJIL.LIZJ;
            } else {
                iClientAttachedInfo = null;
            }
            C20891416iL c20891416iLLJJIJIIJIL2 = C20900316jm.LJJIJIIJIL(this);
            if (c20891416iLLJJIJIIJIL2 != null) {
                iBattleAttachedInfo = c20891416iLLJJIJIIJIL2.LIZLLL;
            } else {
                iBattleAttachedInfo = null;
            }
            C20891416iL c20891416iLLJJIJIIJIL3 = C20900316jm.LJJIJIIJIL(this);
            if (c20891416iLLJJIJIIJIL3 != null) {
                str = c20891416iLLJJIJIIJIL3.LJ;
            }
            c20906016khLJJIZ.LIZ(iBattleAttachedInfo, iClientAttachedInfo, str);
        }
    }

    public final void LIZ() {
        InterfaceC20888816hv doubleSceneCompactComponent;
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwitchScene old compactComponent=");
        sb.append(this.r);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        InterfaceC20888816hv interfaceC20888816hv = this.r;
        if (interfaceC20888816hv != null) {
            interfaceC20888816hv.detach();
        }
        this.r = null;
        int scene = this.a.getScene();
        if (scene != 1) {
            if (scene != 7) {
                doubleSceneCompactComponent = null;
            } else {
                final InterfaceC20900716jq interfaceC20900716jq = this.a;
                final InterfaceC1487320ohL interfaceC1487320ohL = this.b;
                final PkBaseDataContext pkBaseDataContext = this.d;
                final C20894116im c20894116im = this.h;
                final MultiRTCBizComponent multiRTCBizComponent = this.k;
                final InterfaceC1641590siA interfaceC1641590siA = this.l;
                final RevLinkDomainAnchorService revLinkDomainAnchorService = this.f6139m;
                final C20899516je c20899516je = this.f;
                final C20893216id c20893216id = this.n;
                final C20908716l8 c20908716l8 = this.j;
                final C20885516hO c20885516hO = this.o;
                final C20971216vD c20971216vD = this.e;
                doubleSceneCompactComponent = new InterfaceC20888816hv(interfaceC20900716jq, interfaceC1487320ohL, pkBaseDataContext, c20894116im, multiRTCBizComponent, interfaceC1641590siA, revLinkDomainAnchorService, c20899516je, c20893216id, c20908716l8, c20885516hO, c20971216vD) { // from class: X.16iB
                    public final InterfaceC20900716jq a;
                    public final InterfaceC1487320ohL b;
                    public final C20894116im c;
                    public final InterfaceC1641590siA d;
                    public final String e;
                    public final MultiNativeComponent f;
                    public final MultiPKComponent g;
                    public final MultiOtherComponent h;
                    public final CompositeDisposable i;

                    @Override // X.InterfaceC20523115Cg
                    public final String LLIZ() {
                        return "RevenueLinkAnchorComponent";
                    }

                    @Override // X.InterfaceC20523115Cg
                    public final String getComponentName() {
                        return this.e;
                    }

                    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
                    public final InterfaceC20900716jq getContext() {
                        return this.a;
                    }

                    @Override // X.InterfaceC20873516fS
                    public final InterfaceC20901816k1 getLinkInstanceService() {
                        return this.a;
                    }

                    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
                    public final InterfaceC20901616jz getContext() {
                        return this.a;
                    }

                    @Override // X.InterfaceC20523115Cg
                    public final void detach() {
                        this.h.detach();
                        this.g.detach();
                        this.f.detach();
                        this.i.clear();
                        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "detach", null);
                    }

                    @Override // X.InterfaceC20523115Cg
                    public final void LIZIZ() {
                        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "attach", null);
                        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this.c.h, 161));
                        this.a.LLLLIIIILLL("PkMultiDataContext", (C1627510sLS) pairLIZ.getFirst());
                        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.i);
                        this.f.LIZIZ();
                        this.g.LIZIZ();
                        this.h.LIZIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC20900716jq, "context");
                        Intrinsics.checkNotNullParameter(interfaceC1487320ohL, "roomService");
                        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
                        Intrinsics.checkNotNullParameter(c20894116im, "pkContextHolder");
                        Intrinsics.checkNotNullParameter(multiRTCBizComponent, "rtcBizComponent");
                        Intrinsics.checkNotNullParameter(interfaceC1641590siA, "messageService");
                        Intrinsics.checkNotNullParameter(revLinkDomainAnchorService, "domainAnchorService");
                        Intrinsics.checkNotNullParameter(c20899516je, "bizDataContext");
                        Intrinsics.checkNotNullParameter(c20893216id, "linkContext");
                        Intrinsics.checkNotNullParameter(c20908716l8, "chorusComponent");
                        Intrinsics.checkNotNullParameter(c20885516hO, "multiPkScopeService");
                        Intrinsics.checkNotNullParameter(c20971216vD, "streamMixManagerService");
                        this.a = interfaceC20900716jq;
                        this.b = interfaceC1487320ohL;
                        this.c = c20894116im;
                        this.d = interfaceC1641590siA;
                        this.e = "MultiSceneCompactComponent";
                        MultiNativeComponent multiNativeComponent = new MultiNativeComponent(interfaceC20900716jq, pkBaseDataContext, interfaceC1487320ohL);
                        this.f = multiNativeComponent;
                        this.g = new MultiPKComponent(interfaceC20900716jq, interfaceC1487320ohL, multiNativeComponent);
                        this.h = new MultiOtherComponent(interfaceC20900716jq, multiRTCBizComponent, interfaceC20900716jq.y(), interfaceC1641590siA, revLinkDomainAnchorService, c20899516je, c20893216id, c20908716l8, c20885516hO, interfaceC1487320ohL, c20971216vD, c20894116im);
                        this.i = new CompositeDisposable();
                    }
                };
            }
        } else {
            doubleSceneCompactComponent = new DoubleSceneCompactComponent(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.j, this.i);
        }
        this.r = doubleSceneCompactComponent;
        String strLIZ2 = C20523015Cf.LIZ(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSwitchScene scene=");
        sb2.append(this.a.getScene());
        sb2.append(", compactComponent=");
        sb2.append(this.r);
        C21223317um.LIZJ(4, strLIZ2, StringBuilderCache.release(sb2), null);
        InterfaceC20888816hv interfaceC20888816hv2 = this.r;
        if (interfaceC20888816hv2 != null) {
            interfaceC20888816hv2.LIZIZ();
        }
    }

    public SwitchSceneCompactComponent(InterfaceC20900716jq context, InterfaceC1487320ohL roomService, BackgroundComponent backgroundComponent, PkBaseDataContext pkBaseDataContext, C20971216vD streamMixManagerService, C20899516je bizDataContext, InterfaceC20923716nY rtcManager, C20894116im multiPKContextHolder, C20891616iN doublePKAnchorDataContextHolder, C20908716l8 multiChorusComponent, MultiRTCBizComponent rtcBizComponent, InterfaceC1641590siA messageService, RevLinkDomainAnchorService domainAnchorService, C20893216id linkContext, C20885516hO multiPkScopeService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(backgroundComponent, "backgroundComponent");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(multiPKContextHolder, "multiPKContextHolder");
        Intrinsics.checkNotNullParameter(doublePKAnchorDataContextHolder, "doublePKAnchorDataContextHolder");
        Intrinsics.checkNotNullParameter(multiChorusComponent, "multiChorusComponent");
        Intrinsics.checkNotNullParameter(rtcBizComponent, "rtcBizComponent");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(domainAnchorService, "domainAnchorService");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(multiPkScopeService, "multiPkScopeService");
        this.a = context;
        this.b = roomService;
        this.c = backgroundComponent;
        this.d = pkBaseDataContext;
        this.e = streamMixManagerService;
        this.f = bizDataContext;
        this.g = rtcManager;
        this.h = multiPKContextHolder;
        this.i = doublePKAnchorDataContextHolder;
        this.j = multiChorusComponent;
        this.k = rtcBizComponent;
        this.l = messageService;
        this.f6139m = domainAnchorService;
        this.n = linkContext;
        this.o = multiPkScopeService;
        this.p = "SwitchSceneCompactComponent";
        this.q = new CompositeDisposable();
    }
}
