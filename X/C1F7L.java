package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.format.DateFields;
import kotlinx.datetime.format.DayOfWeekNames;
import kotlinx.datetime.format.MonthNames;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective;
import kotlinx.datetime.internal.format.SignedFormatStructure;

/* renamed from: X.1F7L, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7L implements InterfaceC2305011F4e<C2305971F7w, C1F7L>, C1F7S, C1F7T, C1F7V, InterfaceC2305841F7j, C1F7W {
    public final C2304991F4c<C2305971F7w> LIZ;

    @Override // X.InterfaceC2305011F4e
    public final C2304991F4c<C2305971F7w> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2305821F7h
    public final void LJ() {
        C1F7P.LIZLLL(this);
    }

    @Override // X.InterfaceC2305011F4e
    public final InterfaceC2305011F4e LJIILLIIL() {
        return new C1F7L(new C2304991F4c());
    }

    @Override // X.C1F7U
    public final void LJIIJ(String str) {
        C2305001F4d.LIZLLL(this, str);
    }

    public C1F7L(C2304991F4c<C2305971F7w> actualBuilder) {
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

    @Override // X.InterfaceC2305841F7j
    public final void LJFF(C2305751F7a format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format instanceof C2305751F7a) {
            LJJ(format.LIZ);
        }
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

    public final void LJJ(C1F4H<? super C1F7A> structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        this.LIZ.LIZ(structure);
    }

    @Override // X.InterfaceC2305841F7j
    public final void LIZLLL(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        LJJ(new C1F4P(new C1F7F(padding)));
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJII(final MonthNames names) {
        Intrinsics.checkNotNullParameter(names, "names");
        LJIL(new C1F4P(new NamedUnsignedIntFieldFormatDirective<C1F78>(names) { // from class: X.1F77
            public final MonthNames LIZLLL;

            public final int hashCode() {
                return this.LIZLLL.LIZ.hashCode();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(DateFields.LIZIZ, names.LIZ, "monthName");
                Intrinsics.checkNotNullParameter(names, "names");
                this.LIZLLL = names;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C1F77) && Intrinsics.areEqual(this.LIZLLL.LIZ, ((C1F77) obj).LIZLLL.LIZ)) {
                    return true;
                }
                return false;
            }
        }));
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJIILIIL(InterfaceC1760100vnJ<LocalDate> format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format instanceof C1F7Z) {
            LJIIL(((C1F7Z) format).LIZ);
        }
    }

    @Override // X.InterfaceC2305841F7j
    public final void LJIIZILJ(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        LJJ(new C1F4P(new C1F7G(padding)));
    }

    @Override // X.InterfaceC2305781F7d
    public final void LJIJJ(final DayOfWeekNames names) {
        Intrinsics.checkNotNullParameter(names, "names");
        LJIL(new C1F4P(new NamedUnsignedIntFieldFormatDirective<C1F78>(names) { // from class: X.1F76
            public final DayOfWeekNames LIZLLL;

            public final int hashCode() {
                return this.LIZLLL.LIZ.hashCode();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(DateFields.LIZLLL, names.LIZ, "dayOfWeekName");
                Intrinsics.checkNotNullParameter(names, "names");
                this.LIZLLL = names;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C1F76) && Intrinsics.areEqual(this.LIZLLL.LIZ, ((C1F76) obj).LIZLLL.LIZ)) {
                    return true;
                }
                return false;
            }
        }));
    }

    @Override // X.InterfaceC2305841F7j
    public final void LJIJJLI(Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        LJJ(new SignedFormatStructure(new C1F4P(new C1F7J(padding))));
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIIJJI(String str, Function1<? super C1F7L, Unit> function1) {
        C2305001F4d.LIZIZ(this, str, function1);
    }

    @Override // X.InterfaceC2305011F4e
    public final void LJIILJJIL(Function1<? super C1F7L, Unit>[] function1Arr, Function1<? super C1F7L, Unit> function1) {
        C2305001F4d.LIZ(this, function1Arr, function1);
    }
}
