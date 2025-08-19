package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.internal.format.SignedFormatStructure;

/* renamed from: X.1F7K, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7K implements InterfaceC2305011F4e<C1F7A, C1F7K>, InterfaceC2305841F7j {
    public final C2304991F4c<C1F7A> LIZ;

    @Override // X.InterfaceC2305011F4e
    public final C2304991F4c<C1F7A> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2305011F4e
    public final InterfaceC2305011F4e LJIILLIIL() {
        return new C1F7K(new C2304991F4c());
    }

    @Override // X.C1F7U
    public final void LJIIJ(String str) {
        C2305001F4d.LIZLLL(this, str);
    }

    public C1F7K(C2304991F4c<C1F7A> actualBuilder) {
        Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
        this.LIZ = actualBuilder;
    }

    public final void LJIL(C1F4H<? super C1F7A> structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        this.LIZ.LIZ(structure);
    }

    @Override // X.InterfaceC2305841F7j
    public final void LIZLLL(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        LJIL(new C1F4P(new C1F7F(padding)));
    }

    @Override // X.InterfaceC2305841F7j
    public final void LJIIZILJ(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        LJIL(new C1F4P(new C1F7G(padding)));
    }

    @Override // X.InterfaceC2305841F7j
    public final void LJIJJLI(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        LJIL(new SignedFormatStructure(new C1F4P(new C1F7J(padding))));
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIIJJI(String str, Function1<? super C1F7K, Unit> function1) {
        C2305001F4d.LIZIZ(this, str, function1);
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIILJJIL(Function1<? super C1F7K, Unit>[] function1Arr, Function1<? super C1F7K, Unit> function1) {
        C2305001F4d.LIZ(this, function1Arr, function1);
    }
}
