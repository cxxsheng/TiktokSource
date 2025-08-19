package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.DateFields;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.internal.format.SignedIntFieldFormatDirective;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: X.1F7Q, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7Q {
    public static void LIZ(C1F7S c1f7s, final Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        c1f7s.LJIIL(new C1F4P(new UnsignedIntFieldFormatDirective<C1F78>(padding) { // from class: X.1F7E
            public final Padding LJ;

            public final int hashCode() {
                return this.LJ.hashCode();
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C1F7E) && this.LJ == ((C1F7E) obj).LJ) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                int i;
                Integer num;
                Intrinsics.checkNotNullParameter(padding, "padding");
                C1F4V<C1F78, Integer> c1f4v = DateFields.LIZ;
                C1F4U<C1F78> c1f4u = DateFields.LIZJ;
                if (padding == Padding.ZERO) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (padding == Padding.SPACE) {
                    num = 2;
                } else {
                    num = null;
                }
                super(c1f4u, i, num);
                this.LJ = padding;
            }
        }));
    }

    public static void LIZIZ(C1F7S c1f7s, final Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        c1f7s.LJIIL(new C1F4P(new UnsignedIntFieldFormatDirective<C1F78>(padding) { // from class: X.1F7D
            public final Padding LJ;

            public final int hashCode() {
                return this.LJ.hashCode();
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C1F7D) && this.LJ == ((C1F7D) obj).LJ) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                int i;
                Integer num;
                Intrinsics.checkNotNullParameter(padding, "padding");
                C1F4V<C1F78, Integer> c1f4v = DateFields.LIZ;
                C1F4U<C1F78> c1f4u = DateFields.LIZIZ;
                if (padding == Padding.ZERO) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (padding == Padding.SPACE) {
                    num = 2;
                } else {
                    num = null;
                }
                super(c1f4u, i, num);
                this.LJ = padding;
            }
        }));
    }

    public static void LIZJ(C1F7S c1f7s, final Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        c1f7s.LJIIL(new C1F4P(new SignedIntFieldFormatDirective<C1F78>(padding) { // from class: X.1F7C
            public final Padding LJFF;
            public final boolean LJI;

            public final int hashCode() {
                int i;
                int iHashCode = this.LJFF.hashCode() * 31;
                if (this.LJI) {
                    i = 1231;
                } else {
                    i = 1237;
                }
                return iHashCode + i;
            }

            public final boolean equals(Object obj) {
                if (obj instanceof C1F7C) {
                    C1F7C c1f7c = (C1F7C) obj;
                    if (this.LJFF == c1f7c.LJFF && this.LJI == c1f7c.LJI) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                int i;
                Integer num;
                Intrinsics.checkNotNullParameter(padding, "padding");
                C1F4V<C1F78, Integer> c1f4v = DateFields.LIZ;
                if (padding == Padding.ZERO) {
                    i = 4;
                } else {
                    i = 1;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (padding == Padding.SPACE) {
                    num = 4;
                } else {
                    num = null;
                }
                super(c1f4v, numValueOf, num, 4);
                this.LJFF = padding;
                this.LJI = false;
            }
        }));
    }
}
