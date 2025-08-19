package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697280u9z extends AbstractC1697240u9v implements InterfaceC1697310uA2 {
    public final InterfaceC1697110u9i LJIIJJI;

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJFF(InterfaceC1697150u9m newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        return newContext;
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJI(String str) {
        return new C1697280u9z(str, this.LJIIJJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1697280u9z(String str, InterfaceC1697110u9i parentContext) {
        super(str);
        Intrinsics.checkNotNullParameter(parentContext, "parentContext");
        this.LJIIJJI = parentContext;
        LJIJI("third_enter_from", str);
    }
}
