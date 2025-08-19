package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.Padding;

/* renamed from: X.1F7O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7O implements InterfaceC2305011F4e<C1F78, C1F7O>, C1F7S {
    public final C2304991F4c<C1F78> LIZ;

    @Override // X.InterfaceC2305011F4e
    public final C2304991F4c<C1F78> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2305011F4e
    public final InterfaceC2305011F4e LJIILLIIL() {
        return new C1F7O(new C2304991F4c());
    }

    @Override // X.InterfaceC2305781F7d
    public final void LIZ(Padding padding) {
        C1F7Q.LIZIZ(this, padding);
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJIIIIZZ(Padding padding) {
        C1F7Q.LIZJ(this, padding);
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJIIIZ(Padding padding) {
        C1F7Q.LIZ(this, padding);
    }

    @Override // X.C1F7U
    public final void LJIIJ(String str) {
        C2305001F4d.LIZLLL(this, str);
    }

    public C1F7O(C2304991F4c<C1F78> actualBuilder) {
        Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
        this.LIZ = actualBuilder;
    }

    @Override // X.C1F7S
    public final void LJIIL(C1F4H<? super C1F78> structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        this.LIZ.LIZ(structure);
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIIJJI(String str, Function1<? super C1F7O, Unit> function1) {
        C2305001F4d.LIZIZ(this, str, function1);
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIILJJIL(Function1<? super C1F7O, Unit>[] function1Arr, Function1<? super C1F7O, Unit> function1) {
        C2305001F4d.LIZ(this, function1Arr, function1);
    }
}
