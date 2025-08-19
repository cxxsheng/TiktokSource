package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21081617Vb implements C07VH, InterfaceC1610706Cg {
    public final C17AI a;
    public final InterfaceC21082417Vj b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21081617Vb(C17AI hybridService, InterfaceC21082417Vj krossContainerService) {
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        Intrinsics.checkNotNullParameter(krossContainerService, "krossContainerService");
        this.a = hybridService;
        this.b = krossContainerService;
    }
}
