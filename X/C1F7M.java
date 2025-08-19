package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.format.Padding;

/* renamed from: X.1F7M, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7M implements InterfaceC2305011F4e<Object, C1F7M>, C1F7S, C1F7T, C1F7V {
    public final C2304991F4c<Object> LIZ;

    @Override // X.InterfaceC2305011F4e
    public final C2304991F4c<Object> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJ() {
        C1F7P.LIZLLL(this);
    }

    @Override // X.InterfaceC2305011F4e
    public final InterfaceC2305011F4e LJIILLIIL() {
        return new C1F7M(new C2304991F4c());
    }

    @Override // X.C1F7U
    public final void LJIIJ(String str) {
        C2305001F4d.LIZLLL(this, str);
    }

    public C1F7M(C2304991F4c<Object> actualBuilder) {
        Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
        this.LIZ = actualBuilder;
    }

    @Override // X.InterfaceC2305781F7d
    public final void LIZ(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        C1F7Q.LIZIZ(this, padding);
    }

    @Override // X.C1F7T
    public final void LIZIZ(C1F4H<? super InterfaceC2305051F4i> structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        LJIL(structure);
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJI(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        C1F7P.LIZ(this, padding);
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJIIIIZZ(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        C1F7Q.LIZJ(this, padding);
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJIIIZ(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        C1F7Q.LIZ(this, padding);
    }

    @Override // X.C1F7S
    public final void LJIIL(C1F4H<? super C1F78> structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        LJIL(structure);
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJIILL(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        C1F7P.LIZIZ(this, padding);
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJIJ(C2305761F7b format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format instanceof C2305761F7b) {
            LIZIZ(format.LIZ);
        }
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJIJI(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        C1F7P.LIZJ(this, padding);
    }

    public final void LJIL(C1F4H<Object> structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        this.LIZ.LIZ(structure);
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJIILIIL(InterfaceC1760100vnJ<LocalDate> format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format instanceof C1F7Z) {
            LJIIL(((C1F7Z) format).LIZ);
        }
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIIJJI(String str, Function1<? super C1F7M, Unit> function1) {
        C2305001F4d.LIZIZ(this, str, function1);
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIILJJIL(Function1<? super C1F7M, Unit>[] function1Arr, Function1<? super C1F7M, Unit> function1) {
        C2305001F4d.LIZ(this, function1Arr, function1);
    }
}
