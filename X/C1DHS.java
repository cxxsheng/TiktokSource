package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DHS, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DHS implements InterfaceC2257401DHb {
    public final WeakReference<InterfaceC2257401DHb> a;

    public C1DHS(InterfaceC2257401DHb handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = new WeakReference<>(handler);
    }

    @Override // X.InterfaceC2257401DHb
    public final void LIZJ(C1DIW whatResult) {
        Intrinsics.checkNotNullParameter(whatResult, "whatResult");
        InterfaceC2257401DHb interfaceC2257401DHb = this.a.get();
        if (interfaceC2257401DHb != null) {
            interfaceC2257401DHb.LIZJ(whatResult);
        }
    }
}
