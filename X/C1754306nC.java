package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06nC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1754306nC implements InterfaceC1706806fX, C07VH {
    public final InterfaceC1774706qU a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1754306nC(InterfaceC1774706qU interactionFragment) {
        Intrinsics.checkNotNullParameter(interactionFragment, "interactionFragment");
        this.a = interactionFragment;
    }

    @Override // X.InterfaceC1706806fX
    public final void LIZ(C070G data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.showProfileData(data);
    }
}
