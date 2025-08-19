package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.AbstractC20975316vs;
import X.C17AR;
import X.C20523015Cf;
import X.C20870016et;
import X.C20870216ev;
import X.C20883016gz;
import X.C20890216i9;
import X.C20894116im;
import X.C20900316jm;
import X.C21223317um;
import X.C970720bG7;
import X.InterfaceC1487320ohL;
import X.InterfaceC20883516h4;
import X.InterfaceC20887716hk;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiNativeComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceOtherComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudiencePKComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleNativeComponent;
import com.bytedance.android.live.revlink.link.biz.service.MultiPKComponent;
import com.bytedance.android.live.revlink.link.core.UILayoutServerIndex;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SwitchSceneAudienceCompactComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final InterfaceC1487320ohL b;
    public final BackgroundComponent c;
    public final PkBaseDataContext d;
    public final C20883016gz e;
    public final C20894116im f;
    public final C20890216i9 g;
    public final String h;
    public final CompositeDisposable i;
    public InterfaceC20883516h4 j;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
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
        InterfaceC20883516h4 interfaceC20883516h4 = this.j;
        if (interfaceC20883516h4 != null) {
            interfaceC20883516h4.detach();
        }
        this.j = null;
        this.i.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(this.a.m5().subscribe(new AConsumerS130S0100000_43((Function1) new SwitchSceneAudienceCompactComponent$attach$1(this), 476)), this.i);
        DisposableKt.bind(C17AR.LJI(this.a.LJJIII(), new SwitchSceneAudienceCompactComponent$attach$2(this)), this.i);
        DisposableKt.bind(C17AR.LJII(this.a.getUiLayout(), new SwitchSceneAudienceCompactComponent$attach$3(this)), this.i);
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJIIZ = C20900316jm.LJJIIZ(this);
        SwitchSceneAudienceCompactComponent$attach$4 switchSceneAudienceCompactComponent$attach$4 = new SwitchSceneAudienceCompactComponent$attach$4(this);
        anchorLinkUserCenterV2LJJIIZ.getClass();
        DisposableKt.bind(anchorLinkUserCenterV2LJJIIZ.LJ(new C970720bG7(switchSceneAudienceCompactComponent$attach$4)), this.i);
        LIZ();
    }

    public final void LIZ() {
        InterfaceC20883516h4 interfaceC20883516h4;
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwitchScene scene: ");
        sb.append(this.a.getScene());
        sb.append(", current compact component ");
        sb.append(this.j);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        InterfaceC20883516h4 interfaceC20883516h42 = this.j;
        if (interfaceC20883516h42 != null) {
            interfaceC20883516h42.detach();
        }
        this.j = null;
        int scene = this.a.getScene();
        if (scene != 1) {
            if (scene != 7) {
                interfaceC20883516h4 = null;
            } else {
                final InterfaceC20900516jo interfaceC20900516jo = this.a;
                final InterfaceC1487320ohL interfaceC1487320ohL = this.b;
                final PkBaseDataContext pkBaseDataContext = this.d;
                final C20894116im c20894116im = this.f;
                interfaceC20883516h4 = new InterfaceC20883516h4(interfaceC20900516jo, interfaceC1487320ohL, pkBaseDataContext, c20894116im) { // from class: X.16iA
                    public final InterfaceC20900516jo a;
                    public final InterfaceC1487320ohL b;
                    public final C20894116im c;
                    public final String d;
                    public final MultiNativeComponent e;
                    public final MultiPKComponent f;
                    public final CompositeDisposable g;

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

                    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
                    public final InterfaceC20900516jo getContext() {
                        return this.a;
                    }

                    @Override // X.InterfaceC20523115Cg
                    public final void detach() {
                        this.f.detach();
                        this.e.detach();
                        this.g.clear();
                    }

                    @Override // X.InterfaceC20523115Cg
                    public final void LIZIZ() {
                        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this.c.h, 132));
                        this.a.LLLLIIIILLL("PkMultiDataContext", (C1627510sLS) pairLIZ.getFirst());
                        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.g);
                        this.e.LIZIZ();
                        this.f.LIZIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC20900516jo, "context");
                        Intrinsics.checkNotNullParameter(interfaceC1487320ohL, "roomService");
                        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
                        Intrinsics.checkNotNullParameter(c20894116im, "pkContextHolder");
                        this.a = interfaceC20900516jo;
                        this.b = interfaceC1487320ohL;
                        this.c = c20894116im;
                        this.d = "MultiSceneAudienceCompactComponent";
                        MultiNativeComponent multiNativeComponent = new MultiNativeComponent(interfaceC20900516jo, pkBaseDataContext, interfaceC1487320ohL);
                        this.e = multiNativeComponent;
                        this.f = new MultiPKComponent(interfaceC20900516jo, interfaceC1487320ohL, multiNativeComponent);
                        this.g = new CompositeDisposable();
                    }
                };
            }
        } else {
            final InterfaceC20900516jo interfaceC20900516jo2 = this.a;
            final InterfaceC1487320ohL interfaceC1487320ohL2 = this.b;
            final BackgroundComponent backgroundComponent = this.c;
            final PkBaseDataContext pkBaseDataContext2 = this.d;
            final C20883016gz c20883016gz = this.e;
            final C20890216i9 c20890216i9 = this.g;
            interfaceC20883516h4 = new InterfaceC20883516h4(interfaceC20900516jo2, interfaceC1487320ohL2, backgroundComponent, pkBaseDataContext2, c20883016gz, c20890216i9) { // from class: X.16i7
                public final InterfaceC20900516jo a;
                public final InterfaceC1487320ohL b;
                public final C20890216i9 c;
                public final String d;
                public final DoubleNativeComponent e;
                public final DoubleAudienceOtherComponent f;
                public final DoubleAudiencePKComponent g;
                public final CompositeDisposable h;

                @Override // X.InterfaceC20523115Cg
                public final String LLIZ() {
                    return "RevenueLinkAudienceComponent";
                }

                @Override // X.InterfaceC20523115Cg
                public final String getComponentName() {
                    return this.d;
                }

                @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
                public final InterfaceC20900516jo getContext() {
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
                    this.g.detach();
                    this.f.detach();
                    this.e.detach();
                    this.h.clear();
                }

                @Override // X.InterfaceC20523115Cg
                public final void LIZIZ() {
                    PkDoubleAudienceDataContext pkDoubleAudienceDataContext = this.c.g;
                    Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(pkDoubleAudienceDataContext, 130));
                    this.a.LLLLIIIILLL("IPkAudienceDataService", (C1627510sLS) pairLIZ.getFirst());
                    DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.h);
                    Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(pkDoubleAudienceDataContext.i, 131));
                    this.a.LLLLIIIILLL("PkDoubleDataContext", (C1627510sLS) pairLIZ2.getFirst());
                    DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.h);
                    this.e.LIZIZ();
                    this.f.LIZIZ();
                    this.g.LIZIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC20900516jo2, "context");
                    Intrinsics.checkNotNullParameter(interfaceC1487320ohL2, "roomService");
                    Intrinsics.checkNotNullParameter(backgroundComponent, "backgroundComponent");
                    Intrinsics.checkNotNullParameter(pkBaseDataContext2, "pkBaseDataContext");
                    Intrinsics.checkNotNullParameter(c20883016gz, "bizDataContext");
                    Intrinsics.checkNotNullParameter(c20890216i9, "pkAudienceDataContextHolder");
                    this.a = interfaceC20900516jo2;
                    this.b = interfaceC1487320ohL2;
                    this.c = c20890216i9;
                    this.d = "DoubleSceneAudienceCompactComponent";
                    this.e = new DoubleNativeComponent(interfaceC20900516jo2, interfaceC1487320ohL2, backgroundComponent, pkBaseDataContext2);
                    this.f = new DoubleAudienceOtherComponent(interfaceC20900516jo2, c20883016gz);
                    this.g = new DoubleAudiencePKComponent(interfaceC20900516jo2, interfaceC1487320ohL2, c20883016gz);
                    this.h = new CompositeDisposable();
                }
            };
        }
        this.j = interfaceC20883516h4;
        String strLIZ2 = C20523015Cf.LIZ(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSwitchScene scene: ");
        sb2.append(this.a.getScene());
        sb2.append(", attach component ");
        sb2.append(this.j);
        C21223317um.LIZJ(4, strLIZ2, StringBuilderCache.release(sb2), null);
        InterfaceC20883516h4 interfaceC20883516h43 = this.j;
        if (interfaceC20883516h43 != null) {
            interfaceC20883516h43.LIZIZ();
        }
    }

    public final void LIZJ() {
        int size;
        boolean z;
        AbstractC20975316vs value = this.a.getUiLayout().getValue();
        if (value == null || (size = ((CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ).size()) == 0) {
            return;
        }
        if (value.LIZ.LIZIZ == UILayoutServerIndex.Normal.ordinal() && size <= 2) {
            z = true;
        } else {
            z = false;
        }
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUILayoutChange scene: ");
        sb.append(this.a.getScene());
        sb.append(", uiLayout: ");
        sb.append(value);
        sb.append(", uiLayoutIndex: ");
        sb.append(value.LIZ);
        sb.append("  indexOrdinal:");
        sb.append(value.LIZ.LIZIZ);
        sb.append(" isClassicDouble:");
        sb.append(z);
        sb.append(' ');
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        if (this.a.getScene() != 1 && z) {
            C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "onUILayoutChange call switch double", null);
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
            if (interfaceC20887716hkLJJIFFI != null) {
                interfaceC20887716hkLJJIFFI.Od(4, new C20870016et(null, null, null, null, null, new C20870216ev(1, this.a.getChannelID(), 0, 0, null, null, null, null, ReportExperiment.MASK_REPORT), 31));
                return;
            }
            return;
        }
        if (this.a.getScene() == 7 || z) {
            return;
        }
        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "onUILayoutChange call switch multi", null);
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI2 = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI2 == null) {
            return;
        }
        interfaceC20887716hkLJJIFFI2.Od(64, new C20870016et(null, null, null, null, null, new C20870216ev(7, this.a.getChannelID(), 0, 0, null, null, null, null, ReportExperiment.MASK_REPORT), 31));
    }

    public SwitchSceneAudienceCompactComponent(InterfaceC20900516jo context, InterfaceC1487320ohL roomService, BackgroundComponent backgroundComponent, PkBaseDataContext pkBaseDataContext, C20883016gz bizDataContext, C20894116im multiPKContextHolder, C20890216i9 pkAudienceDataContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(backgroundComponent, "backgroundComponent");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(multiPKContextHolder, "multiPKContextHolder");
        Intrinsics.checkNotNullParameter(pkAudienceDataContextHolder, "pkAudienceDataContextHolder");
        this.a = context;
        this.b = roomService;
        this.c = backgroundComponent;
        this.d = pkBaseDataContext;
        this.e = bizDataContext;
        this.f = multiPKContextHolder;
        this.g = pkAudienceDataContextHolder;
        this.h = "SwitchSceneCompactComponent";
        this.i = new CompositeDisposable();
    }
}
