package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20890216i9 implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC1641590siA c;
    public final InterfaceC1628390sMs d;
    public final String e;
    public final CompositeDisposable f;
    public final PkDoubleAudienceDataContext g;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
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

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.f.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        if (((Boolean) C21000716zy.LJJIJIIJIL.getValue(c21000716zy, C21000716zy.LIZIZ[32])).booleanValue()) {
            this.g.LIZIZ();
        }
    }

    public C20890216i9(InterfaceC20900516jo context, InterfaceC1487320ohL roomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService) {
        String str;
        PkBaseDataContext pkBaseDataContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        this.a = context;
        this.b = roomService;
        this.c = messageService;
        this.d = messageManagerService;
        this.e = "DoublePKAudienceDataContextHolder";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        long channelID = context.getChannelID();
        C20892016iR c20892016iRLJIIZILJ = C20900316jm.LJIIZILJ(this);
        if (c20892016iRLJIIZILJ != null) {
            str = c20892016iRLJIIZILJ.LIZIZ;
        } else {
            str = null;
        }
        C20892016iR c20892016iRLJIIZILJ2 = C20900316jm.LJIIZILJ(this);
        InterfaceC20896516jA interfaceC20896516jAY = context.y();
        InterfaceC20888916hw interfaceC20888916hwLLJJIJIL = context.LLJJIJIL();
        InterfaceC20897816jN interfaceC20897816jNLLLIIIIL = context.LLLIIIIL();
        InterfaceC20912116lg interfaceC20912116lgU1 = context.U1();
        if (interfaceC20912116lgU1 instanceof PkBaseDataContext) {
            pkBaseDataContext = (PkBaseDataContext) interfaceC20912116lgU1;
        } else {
            pkBaseDataContext = null;
        }
        PkDoubleAudienceDataContext pkDoubleAudienceDataContext = new PkDoubleAudienceDataContext(channelID, str, c20892016iRLJIIZILJ2, interfaceC20896516jAY, interfaceC20888916hwLLJJIJIL, roomService, context, messageService, messageManagerService, interfaceC20897816jNLLLIIIIL, context, pkBaseDataContext);
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(pkDoubleAudienceDataContext, 164)).getSecond(), compositeDisposable);
        PkDoubleDataContext pkDoubleDataContext = pkDoubleAudienceDataContext.i;
        PkBaseDataContext pkBaseDataContext2 = pkDoubleDataContext.l;
        if (!C20864816e3.LIZ()) {
            pkDoubleAudienceDataContext.g.LLLLIIIILLL("PkBaseDataContext", pkBaseDataContext2);
            pkDoubleAudienceDataContext.g.LLLLIIIILLL("PkDoubleDataContext", pkDoubleDataContext);
            pkDoubleAudienceDataContext.g.LLLLIIIILLL("IPkAudienceDataService", pkDoubleAudienceDataContext);
        }
        this.g = pkDoubleAudienceDataContext;
    }
}
