package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiDataContext;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20894116im implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC1641590siA c;
    public final InterfaceC1628390sMs d;
    public final BackgroundComponent e;
    public final String f;
    public final CompositeDisposable g;
    public final PkMultiDataContext h;

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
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

    public C20894116im(InterfaceC20901616jz context, InterfaceC1487320ohL revRoomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, BackgroundComponent backgroundComponent) {
        C20871616f9 c20871616f9LJJJI;
        PkBaseDataContext pkBaseDataContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        this.a = context;
        this.b = revRoomService;
        this.c = messageService;
        this.d = messageManagerService;
        this.e = backgroundComponent;
        this.f = "MultiPKContextHolder";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        C17G4 roomContext = revRoomService.getRoomContext();
        C20892916ia c20892916iaLIZIZ = C20900316jm.LIZIZ(this);
        if (c20892916iaLIZIZ != null) {
            c20871616f9LJJJI = C20900316jm.LJJJI(c20892916iaLIZIZ);
        } else {
            c20871616f9LJJJI = null;
        }
        InterfaceC20896516jA interfaceC20896516jAY = context.y();
        InterfaceC20888916hw interfaceC20888916hwLLJJIJIL = context.LLJJIJIL();
        InterfaceC20897816jN interfaceC20897816jNLLLIIIIL = context.LLLIIIIL();
        InterfaceC20912116lg interfaceC20912116lgU1 = context.U1();
        if (interfaceC20912116lgU1 instanceof PkBaseDataContext) {
            pkBaseDataContext = (PkBaseDataContext) interfaceC20912116lgU1;
        } else {
            pkBaseDataContext = null;
        }
        PkMultiDataContext pkMultiDataContext = new PkMultiDataContext(roomContext, c20871616f9LJJJI, interfaceC20896516jAY, interfaceC20888916hwLLJJIJIL, revRoomService, context, messageService, interfaceC20897816jNLLLIIIIL, context, pkBaseDataContext, new AObjectS521S0100000_43(this, 140));
        pkMultiDataContext.LIZIZ();
        DisposableKt.bind(Disposables.INSTANCE.fromAction(new AObjectS521S0100000_43(pkMultiDataContext, 141)), compositeDisposable);
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(pkMultiDataContext, 142)).getSecond(), compositeDisposable);
        if (!C20864816e3.LIZ()) {
            context.LLLLIIIILLL("PkMultiDataContext", pkMultiDataContext);
        }
        this.h = pkMultiDataContext;
    }
}
