package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697270u9y extends AbstractC1697240u9v implements InterfaceC1697110u9i {
    public final InterfaceC1697150u9m LJIIJJI;
    public InterfaceC1697150u9m LJIIL;

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697200u9r
    public final InterfaceC1697150u9m LJIIIIZZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697200u9r
    public final void LJIJJ(InterfaceC1697150u9m interfaceC1697150u9m) {
        this.LJIIL = interfaceC1697150u9m;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJFF(InterfaceC1697150u9m newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        return newContext;
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJI(String str) {
        return new C1697270u9y(str, this.LJIIJJI);
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final Map<String, String> LJIIL(boolean z, boolean z2) {
        return super.LJIIL(z, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1697270u9y(String str, InterfaceC1697150u9m parentContext) {
        super(str);
        Intrinsics.checkNotNullParameter(parentContext, "parentContext");
        this.LJIIJJI = parentContext;
        LJIJI("sub_enter_from", str);
    }
}
