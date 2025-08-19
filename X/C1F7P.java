package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.format.TimeFields;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: X.1F7P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7P {
    public static void LIZLLL(C1F7T c1f7t) {
        c1f7t.LIZIZ(new C1F4P(new C2305021F4f(0)));
    }

    public static void LIZ(C1F7T c1f7t, final Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        c1f7t.LIZIZ(new C1F4P(new UnsignedIntFieldFormatDirective<InterfaceC2305051F4i>(padding) { // from class: X.1F7R
            public final Padding LJ;

            public final int hashCode() {
                return this.LJ.hashCode();
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C1F7R) && this.LJ == ((C1F7R) obj).LJ) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                int i;
                Integer num;
                Intrinsics.checkNotNullParameter(padding, "padding");
                C1F4U<InterfaceC2305051F4i> c1f4u = TimeFields.LIZ;
                C1F4U<InterfaceC2305051F4i> c1f4u2 = TimeFields.LIZ;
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
                super(c1f4u2, i, num);
                this.LJ = padding;
            }
        }));
    }

    public static void LIZIZ(C1F7T c1f7t, final Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        c1f7t.LIZIZ(new C1F4P(new UnsignedIntFieldFormatDirective<InterfaceC2305051F4i>(padding) { // from class: X.1F7H
            public final Padding LJ;

            public final int hashCode() {
                return this.LJ.hashCode();
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C1F7H) && this.LJ == ((C1F7H) obj).LJ) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                int i;
                Integer num;
                Intrinsics.checkNotNullParameter(padding, "padding");
                C1F4U<InterfaceC2305051F4i> c1f4u = TimeFields.LIZ;
                C1F4U<InterfaceC2305051F4i> c1f4u2 = TimeFields.LIZIZ;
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
                super(c1f4u2, i, num);
                this.LJ = padding;
            }
        }));
    }

    public static void LIZJ(C1F7T c1f7t, final Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        c1f7t.LIZIZ(new C1F4P(new UnsignedIntFieldFormatDirective<InterfaceC2305051F4i>(padding) { // from class: X.1F7I
            public final Padding LJ;

            public final int hashCode() {
                return this.LJ.hashCode();
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C1F7I) && this.LJ == ((C1F7I) obj).LJ) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                int i;
                Integer num;
                Intrinsics.checkNotNullParameter(padding, "padding");
                C1F4U<InterfaceC2305051F4i> c1f4u = TimeFields.LIZ;
                C1F4U<InterfaceC2305051F4i> c1f4u2 = TimeFields.LIZJ;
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
                super(c1f4u2, i, num);
                this.LJ = padding;
            }
        }));
    }
}
