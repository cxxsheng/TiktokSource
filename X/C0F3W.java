package X;

import androidx.compose.foundation.layout.Direction;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.UnspecifiedConstraintsElement;
import androidx.compose.foundation.layout.WrapContentElement;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F3W, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F3W {
    public static final FillElement LIZ = new FillElement(Direction.Horizontal, 1.0f);
    public static final FillElement LIZIZ = new FillElement(Direction.Vertical, 1.0f);
    public static final FillElement LIZJ = new FillElement(Direction.Both, 1.0f);
    public static final WrapContentElement LIZLLL;
    public static final WrapContentElement LJ;
    public static final WrapContentElement LJFF;
    public static final WrapContentElement LJI;
    public static final WrapContentElement LJII;
    public static final WrapContentElement LJIIIIZZ;

    static {
        C0F24.LIZ.getClass();
        LIZLLL = WrapContentElement.Companion.LIZJ(C0F1O.LJIILIIL, false);
        LJ = WrapContentElement.Companion.LIZJ(C0F1O.LJIIL, false);
        LJFF = WrapContentElement.Companion.LIZ(C0F1O.LJIIJ, false);
        LJI = WrapContentElement.Companion.LIZ(C0F1O.LJIIIZ, false);
        LJII = WrapContentElement.Companion.LIZIZ(C0F1O.LJFF, false);
        LJIIIIZZ = WrapContentElement.Companion.LIZIZ(C0F1O.LIZIZ, false);
    }

    public static InterfaceC387190Ezy LIZIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return interfaceC387190Ezy.LJIIIZ(LIZIZ);
    }

    public static InterfaceC387190Ezy LIZJ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return interfaceC387190Ezy.LJIIIZ(LIZJ);
    }

    public static InterfaceC387190Ezy LIZLLL(InterfaceC387190Ezy interfaceC387190Ezy) {
        return interfaceC387190Ezy.LJIIIZ(LIZ);
    }

    public static final InterfaceC387190Ezy LJ(InterfaceC387190Ezy interfaceC387190Ezy, float f) {
        return interfaceC387190Ezy.LJIIIZ(new SizeElement(0.0f, f, 0.0f, f, InspectableValueKt.LIZ, 5));
    }

    public static final InterfaceC387190Ezy LJFF(InterfaceC387190Ezy interfaceC387190Ezy, float f) {
        return interfaceC387190Ezy.LJIIIZ(new SizeElement(f, f, f, f, false, (Function1) InspectableValueKt.LIZ));
    }

    public static final InterfaceC387190Ezy LJII(InterfaceC387190Ezy interfaceC387190Ezy, float f) {
        return interfaceC387190Ezy.LJIIIZ(new SizeElement(f, f, f, f, true, (Function1) InspectableValueKt.LIZ));
    }

    public static final InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy, float f) {
        return interfaceC387190Ezy.LJIIIZ(new SizeElement(f, 0.0f, f, 0.0f, InspectableValueKt.LIZ, 10));
    }

    public static InterfaceC387190Ezy LJIIJ(InterfaceC387190Ezy interfaceC387190Ezy, float f) {
        return interfaceC387190Ezy.LJIIIZ(new SizeElement(Float.NaN, 0.0f, f, 0.0f, InspectableValueKt.LIZ, 10));
    }

    public static final InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, float f, float f2) {
        return interfaceC387190Ezy.LJIIIZ(new UnspecifiedConstraintsElement(f, f2));
    }

    public static final InterfaceC387190Ezy LJI(InterfaceC387190Ezy interfaceC387190Ezy, float f, float f2) {
        return interfaceC387190Ezy.LJIIIZ(new SizeElement(f, f2, f, f2, false, (Function1) InspectableValueKt.LIZ));
    }

    public static final InterfaceC387190Ezy LJIIIIZZ(InterfaceC387190Ezy interfaceC387190Ezy, float f, float f2) {
        return interfaceC387190Ezy.LJIIIZ(new SizeElement(f, f2, f, f2, true, (Function1) InspectableValueKt.LIZ));
    }

    public static InterfaceC387190Ezy LJIIJJI(InterfaceC387190Ezy interfaceC387190Ezy, C0F1S c0f1s, int i) {
        WrapContentElement wrapContentElementLIZ;
        if ((i & 1) != 0) {
            C0F24.LIZ.getClass();
            c0f1s = C0F1O.LJIIJ;
        }
        C0F24.LIZ.getClass();
        if (Intrinsics.areEqual(c0f1s, C0F1O.LJIIJ)) {
            wrapContentElementLIZ = LJFF;
        } else if (Intrinsics.areEqual(c0f1s, C0F1O.LJIIIZ)) {
            wrapContentElementLIZ = LJI;
        } else {
            wrapContentElementLIZ = WrapContentElement.Companion.LIZ(c0f1s, false);
        }
        return interfaceC387190Ezy.LJIIIZ(wrapContentElementLIZ);
    }

    public static InterfaceC387190Ezy LJIIL(InterfaceC387190Ezy interfaceC387190Ezy, C0F1P c0f1p, int i) {
        WrapContentElement wrapContentElementLIZIZ;
        if ((i & 1) != 0) {
            C0F24.LIZ.getClass();
            c0f1p = C0F1O.LJFF;
        }
        C0F24.LIZ.getClass();
        if (Intrinsics.areEqual(c0f1p, C0F1O.LJFF)) {
            wrapContentElementLIZIZ = LJII;
        } else if (Intrinsics.areEqual(c0f1p, C0F1O.LIZIZ)) {
            wrapContentElementLIZIZ = LJIIIIZZ;
        } else {
            wrapContentElementLIZIZ = WrapContentElement.Companion.LIZIZ(c0f1p, false);
        }
        return interfaceC387190Ezy.LJIIIZ(wrapContentElementLIZIZ);
    }

    public static InterfaceC387190Ezy LJIILIIL(InterfaceC387190Ezy interfaceC387190Ezy, C0F1R c0f1r, int i) {
        WrapContentElement wrapContentElementLIZJ;
        if ((i & 1) != 0) {
            C0F24.LIZ.getClass();
            c0f1r = C0F1O.LJIILIIL;
        }
        C0F24.LIZ.getClass();
        if (Intrinsics.areEqual(c0f1r, C0F1O.LJIILIIL)) {
            wrapContentElementLIZJ = LIZLLL;
        } else if (Intrinsics.areEqual(c0f1r, C0F1O.LJIIL)) {
            wrapContentElementLIZJ = LJ;
        } else {
            wrapContentElementLIZJ = WrapContentElement.Companion.LIZJ(c0f1r, false);
        }
        return interfaceC387190Ezy.LJIIIZ(wrapContentElementLIZJ);
    }
}
