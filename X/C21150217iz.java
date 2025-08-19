package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21150217iz implements InterfaceC1648420stB, C07VH {
    public final InterfaceC21150317j0 a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1648420stB
    public final void openRechargeDialog() {
        this.a.openRechargeDialog(C1419670mwE.LIZ(), new C21150417j1("click"));
    }

    public C21150217iz(InterfaceC21150317j0 walletService) {
        Intrinsics.checkNotNullParameter(walletService, "walletService");
        this.a = walletService;
    }
}
