package X;

import Y.AObjectS521S0100000_43;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* renamed from: X.16sE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20952716sE implements InterfaceC20900816jr, C07VH {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 123));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 124));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 125));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20900816jr
    public final InterfaceC20862716di LJJZZIII() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("anchor_linker_rtc_service");
        if (!(c1627510sLSLJFF instanceof AbstractC20952916sG)) {
            c1627510sLSLJFF = null;
        }
        return (AbstractC20952916sG) c1627510sLSLJFF;
    }

    @Override // X.InterfaceC20900816jr
    public final InterfaceC20952416sB LJLILLLLZI() {
        return (C20952316sA) this.b.getValue();
    }

    @Override // X.InterfaceC20900816jr
    public final InterfaceC20920216mz LJZ() {
        Object objLJFF = C183P.LJFF("connect_data_context");
        if (!(objLJFF instanceof AbstractC20952816sF)) {
            objLJFF = null;
        }
        return (InterfaceC20920216mz) objLJFF;
    }

    @Override // X.InterfaceC20900816jr
    public final InterfaceC20945216r1 LLFII() {
        return (C20990016yF) this.c.getValue();
    }

    @Override // X.InterfaceC20900816jr
    public final InterfaceC20938316pu LLILIL() {
        return (C20952516sC) this.a.getValue();
    }
}
