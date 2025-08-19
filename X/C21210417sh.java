package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.17sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21210417sh {
    public static final C1478970oTs LJII(C19898712mc c19898712mc) {
        Intrinsics.checkNotNullParameter(c19898712mc, "<this>");
        return new C1478970oTs(c19898712mc.LIZIZ().intValue(), c19898712mc.LIZJ().intValue());
    }

    public static final float LIZLLL(C1478970oTs c1478970oTs) {
        Intrinsics.checkNotNullParameter(c1478970oTs, "<this>");
        return (float) Math.sqrt((c1478970oTs.LIZIZ().floatValue() * c1478970oTs.LIZIZ().floatValue()) + (c1478970oTs.LIZJ().floatValue() * c1478970oTs.LIZJ().floatValue()));
    }

    public static final C19898712mc LJFF(C1478970oTs c1478970oTs) {
        Intrinsics.checkNotNullParameter(c1478970oTs, "<this>");
        return new C19898712mc(MathKt__MathJVMKt.roundToInt(c1478970oTs.LIZIZ().floatValue()), MathKt__MathJVMKt.roundToInt(c1478970oTs.LIZJ().floatValue()));
    }

    public static final float LIZ(C1478970oTs a, C1478970oTs b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        C1478970oTs c1478970oTsLIZIZ = LIZIZ(b, a);
        float f = c1478970oTsLIZIZ.LIZ;
        float f2 = c1478970oTsLIZIZ.LIZIZ;
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public static final C1478970oTs LIZIZ(C1478970oTs c1478970oTs, C1478970oTs rhs) {
        Intrinsics.checkNotNullParameter(c1478970oTs, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C1478970oTs(c1478970oTs.LIZIZ().floatValue() - rhs.LIZIZ().floatValue(), c1478970oTs.LIZJ().floatValue() - rhs.LIZJ().floatValue());
    }

    public static final C19898712mc LIZJ(C19898712mc c19898712mc, C19898712mc rhs) {
        Intrinsics.checkNotNullParameter(c19898712mc, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C19898712mc(c19898712mc.LIZIZ().intValue() - rhs.LIZIZ().intValue(), c19898712mc.LIZJ().intValue() - rhs.LIZJ().intValue());
    }

    public static final C1478970oTs LJ(C1478970oTs c1478970oTs, C1478970oTs rhs) {
        Intrinsics.checkNotNullParameter(c1478970oTs, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C1478970oTs(c1478970oTs.LIZIZ().floatValue() + rhs.LIZIZ().floatValue(), c1478970oTs.LIZJ().floatValue() + rhs.LIZJ().floatValue());
    }

    public static final int LJI(C19898712mc c19898712mc, C19898712mc rhs) {
        Intrinsics.checkNotNullParameter(c19898712mc, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return (c19898712mc.LIZIZ().intValue() * rhs.LIZIZ().intValue()) + (c19898712mc.LIZJ().intValue() * rhs.LIZJ().intValue());
    }
}
