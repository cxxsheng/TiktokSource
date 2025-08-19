package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.Padding;

/* renamed from: X.1F7N, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7N implements InterfaceC2305011F4e<InterfaceC2305051F4i, C1F7N>, C1F7T {
    public final C2304991F4c<InterfaceC2305051F4i> LIZ;

    @Override // X.InterfaceC2305011F4e
    public final C2304991F4c<InterfaceC2305051F4i> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJ() {
        C1F7P.LIZLLL(this);
    }

    @Override // X.InterfaceC2305011F4e
    public final InterfaceC2305011F4e LJIILLIIL() {
        return new C1F7N(new C2304991F4c());
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJI(Padding padding) {
        C1F7P.LIZ(this, padding);
    }

    @Override // X.C1F7U
    public final void LJIIJ(String str) {
        C2305001F4d.LIZLLL(this, str);
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJIILL(Padding padding) {
        C1F7P.LIZIZ(this, padding);
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJIJI(Padding padding) {
        C1F7P.LIZJ(this, padding);
    }

    public C1F7N(C2304991F4c<InterfaceC2305051F4i> actualBuilder) {
        Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
        this.LIZ = actualBuilder;
    }

    @Override // X.C1F7T
    public final void LIZIZ(C1F4H<? super InterfaceC2305051F4i> structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        this.LIZ.LIZ(structure);
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIIJJI(String str, Function1<? super C1F7N, Unit> function1) {
        C2305001F4d.LIZIZ(this, str, function1);
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIILJJIL(Function1<? super C1F7N, Unit>[] function1Arr, Function1<? super C1F7N, Unit> function1) {
        C2305001F4d.LIZ(this, function1Arr, function1);
    }
}
