package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.AbstractC20883216h1;
import X.C20523015Cf;
import X.C20883016gz;
import X.C20893216id;
import X.C20900316jm;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1641590siA;
import X.InterfaceC20883516h4;
import X.InterfaceC20887716hk;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAudienceLifeControlComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final InterfaceC1641590siA b;
    public final C20893216id c;
    public final C20883016gz d;
    public final CompositeDisposable e;
    public final String f;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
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
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(this.b.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new MultiAudienceLifeControlComponent$attach$1(this), 470)), this.e);
    }

    public static void LIZ(MultiAudienceLifeControlComponent multiAudienceLifeControlComponent, final String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiAudienceLinkWidget call finishInernal reqSrc=");
            sb.append(reqSrc);
            sb.append(", clearAfterSuccess=");
            sb.append(false);
            C21223317um.LJ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
            multiAudienceLifeControlComponent.c.Zk1().setValue(new AbstractC20883216h1(reqSrc) { // from class: X.16h0
                public final String LIZIZ;

                @Override // X.AbstractC20883216h1
                public final String toString() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZ);
                    sb2.append('_');
                    sb2.append(this.LIZIZ);
                    return StringBuilderCache.release(sb2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("Close");
                    Intrinsics.checkNotNullParameter(reqSrc, "source");
                    this.LIZIZ = reqSrc;
                }
            });
            multiAudienceLifeControlComponent.d.LIZIZ.LIZ();
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(multiAudienceLifeControlComponent);
            if (interfaceC20887716hkLJJIFFI != null) {
                interfaceC20887716hkLJJIFFI.o4(64, false, false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.lin.biz.aud64.mul81", "fin1int1", "java/lang/Throwable", ProfileManager.VERSION);
            String strLIZ = C20523015Cf.LIZ(multiAudienceLifeControlComponent);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MultiAudienceLifeControlComponent onDestroy crash with ");
            sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb2), null);
        }
    }

    public MultiAudienceLifeControlComponent(InterfaceC20900516jo context, InterfaceC1641590siA messageService, C20893216id linkContext, C20883016gz bizDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = messageService;
        this.c = linkContext;
        this.d = bizDataContext;
        this.e = new CompositeDisposable();
        this.f = "MultiAudienceLifeControlComponent";
    }
}
