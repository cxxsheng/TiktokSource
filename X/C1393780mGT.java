package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393780mGT {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(C1393790mGU data) {
        float f;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZ) {
            int i2 = data.LJFF;
            if (i2 >= 0) {
                f = i2 / 50.0f;
                i = data.LIZJ;
            } else {
                f = i2 / (-50.0f);
                i = data.LIZLLL;
            }
            return f * i;
        }
        int i3 = data.LIZJ;
        return (((i3 - r2) / 100.0f) * data.LJFF) + data.LIZLLL;
    }

    public static C1393790mGU LIZIZ(C1393790mGU data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1393790mGU c1393790mGU = new C1393790mGU(false, 0, 0, 0.0f, 0, 0.0f, 2047);
        boolean z = true;
        if (data.LIZ) {
            c1393790mGU.LIZIZ = 50;
            float f = data.LJ;
            if (f >= 0.0f) {
                c1393790mGU.LJFF = (int) (((f / data.LIZJ) * 50.0f) + 0.5f);
            } else {
                c1393790mGU.LJFF = -((int) (((f / data.LIZLLL) * 50.0f) + 0.5f));
            }
            float f2 = data.LJI;
            if (f2 >= 0.0f) {
                c1393790mGU.LJII = (int) (((f2 / data.LIZJ) * 50.0f) + 0.5f);
            } else {
                c1393790mGU.LJII = -((int) (((f2 / data.LIZLLL) * 50.0f) + 0.5f));
            }
            if (c1393790mGU.LJFF != 0) {
                z = false;
            }
            c1393790mGU.LJIIIIZZ = z;
            return c1393790mGU;
        }
        c1393790mGU.LIZIZ = 100;
        float f3 = data.LJ;
        int i = data.LIZLLL;
        float f4 = i;
        float f5 = data.LIZJ - i;
        int i2 = (int) ((((f3 - f4) / f5) * 100.0f) + 0.5f);
        c1393790mGU.LJFF = i2;
        c1393790mGU.LJII = (int) ((((data.LJI - f4) / f5) * 100.0f) + 0.5f);
        if (i2 != 0) {
            z = false;
        }
        c1393790mGU.LJIIIIZZ = z;
        return c1393790mGU;
    }
}
