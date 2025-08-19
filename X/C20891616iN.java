package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20891616iN implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC1641590siA c;
    public final InterfaceC1628390sMs d;
    public final String e;
    public final CompositeDisposable f;
    public final PkDoubleAnchorDataContext g;

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
    }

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

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.f.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    public C20891616iN(InterfaceC20900716jq context, InterfaceC1487320ohL roomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService) {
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
        this.e = "DoublePKAnchorDataContextHolder";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        long channelID = context.getChannelID();
        C20892516iW c20892516iWLJJJLZIJ = C20900316jm.LJJJLZIJ(this);
        if (c20892516iWLJJJLZIJ != null) {
            str = c20892516iWLJJJLZIJ.LIZIZ;
        } else {
            str = null;
        }
        C20892516iW c20892516iWLJJJLZIJ2 = C20900316jm.LJJJLZIJ(this);
        InterfaceC20896516jA interfaceC20896516jAY = context.y();
        InterfaceC20888916hw interfaceC20888916hwLLJJIJIL = getContext().LLJJIJIL();
        InterfaceC20897816jN interfaceC20897816jNLLLIIIIL = context.LLLIIIIL();
        InterfaceC20912116lg interfaceC20912116lgU1 = context.U1();
        if (interfaceC20912116lgU1 instanceof PkBaseDataContext) {
            pkBaseDataContext = (PkBaseDataContext) interfaceC20912116lgU1;
        } else {
            pkBaseDataContext = null;
        }
        PkDoubleAnchorDataContext pkDoubleAnchorDataContext = new PkDoubleAnchorDataContext(channelID, str, c20892516iWLJJJLZIJ2, interfaceC20896516jAY, interfaceC20888916hwLLJJIJIL, roomService, context, messageService, messageManagerService, interfaceC20897816jNLLLIIIIL, context, pkBaseDataContext);
        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "init success", null);
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(pkDoubleAnchorDataContext, 165)).getSecond(), compositeDisposable);
        PkDoubleDataContext pkDoubleDataContextEl1 = pkDoubleAnchorDataContext.el1();
        PkBaseDataContext pkBaseDataContext2 = pkDoubleAnchorDataContext.el1().l;
        if (!C20864816e3.LIZ()) {
            pkDoubleAnchorDataContext.getContext().LLLLIIIILLL("PkBaseDataContext", pkBaseDataContext2);
            pkDoubleAnchorDataContext.getContext().LLLLIIIILLL("PkDoubleDataContext", pkDoubleDataContextEl1);
            pkDoubleAnchorDataContext.getContext().LLLLIIIILLL("ttlive_PkDoubleAnchorDataContext", pkDoubleAnchorDataContext);
        }
        this.g = pkDoubleAnchorDataContext;
    }
}
