package X;

import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20893116ic implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final String c;
    public final C20893216id d;
    public final CompositeDisposable e;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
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

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.e.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f8  */
    @Override // X.InterfaceC20523115Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20893116ic.LIZIZ():void");
    }

    public C20893116ic(InterfaceC20901616jz context, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = context;
        this.b = roomService;
        this.c = "MultiLinkContextComponent";
        this.d = new C20893216id(context, roomService);
        this.e = new CompositeDisposable();
    }
}
