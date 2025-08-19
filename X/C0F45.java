package X;

import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0F45, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0F45 {
    public abstract LayoutDirection LIZ();

    public abstract int LIZIZ();

    public static void LJ(C0FCX c0fcx, long j, float f) {
        long j2 = c0fcx.e;
        c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (j >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(j) + C387380F0r.LIZJ(j2)), f, null);
    }

    public static void LIZJ(C0FCX c0fcx, int i, int i2, float f) {
        long jLIZ = C371070EZy.LIZ(i, i2);
        long j = c0fcx.e;
        c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (j >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(j)), f, null);
    }

    public static void LJI(C0F45 c0f45, C0FCX c0fcx, int i, int i2) {
        c0f45.getClass();
        long jLIZ = C371070EZy.LIZ(i, i2);
        if (c0f45.LIZ() != LayoutDirection.Ltr && c0f45.LIZIZ() != 0) {
            long jLIZ2 = C371070EZy.LIZ((c0f45.LIZIZ() - c0fcx.a) - ((int) (jLIZ >> 32)), C387380F0r.LIZJ(jLIZ));
            long j = c0fcx.e;
            c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (jLIZ2 >> 32)) + ((int) (j >> 32)), C387380F0r.LIZJ(jLIZ2) + C387380F0r.LIZJ(j)), 0.0f, null);
        } else {
            long j2 = c0fcx.e;
            c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(j2)), 0.0f, null);
        }
    }

    public static void LJII(C0F45 c0f45, C0FCX c0fcx, int i, int i2) {
        Function1<InterfaceC389360F8h, Unit> function1 = PlaceableKt.LIZ;
        c0f45.getClass();
        long jLIZ = C371070EZy.LIZ(i, i2);
        if (c0f45.LIZ() != LayoutDirection.Ltr && c0f45.LIZIZ() != 0) {
            long jLIZ2 = C371070EZy.LIZ((c0f45.LIZIZ() - c0fcx.a) - ((int) (jLIZ >> 32)), C387380F0r.LIZJ(jLIZ));
            long j = c0fcx.e;
            c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (jLIZ2 >> 32)) + ((int) (j >> 32)), C387380F0r.LIZJ(jLIZ2) + C387380F0r.LIZJ(j)), 0.0f, function1);
        } else {
            long j2 = c0fcx.e;
            c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(j2)), 0.0f, function1);
        }
    }

    public static void LJIIIZ(C0FCX c0fcx, int i, int i2, float f, Function1 function1) {
        long jLIZ = C371070EZy.LIZ(i, i2);
        long j = c0fcx.e;
        c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (j >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(j)), f, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJJI(C0F45 c0f45, C0FCX c0fcx, long j, Function1 function1, int i) {
        if ((i & 4) != 0) {
            function1 = PlaceableKt.LIZ;
        }
        c0f45.getClass();
        long j2 = c0fcx.e;
        c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (j >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(j) + C387380F0r.LIZJ(j2)), 0.0f, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(C0F45 c0f45, C0FCX c0fcx, long j, Function1 function1, int i) {
        if ((i & 4) != 0) {
            function1 = PlaceableKt.LIZ;
        }
        if (c0f45.LIZ() != LayoutDirection.Ltr && c0f45.LIZIZ() != 0) {
            long jLIZ = C371070EZy.LIZ((c0f45.LIZIZ() - c0fcx.a) - ((int) (j >> 32)), C387380F0r.LIZJ(j));
            long j2 = c0fcx.e;
            c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(j2)), 0.0f, function1);
        } else {
            long j3 = c0fcx.e;
            c0fcx.LJJJJLL(C371070EZy.LIZ(((int) (j >> 32)) + ((int) (j3 >> 32)), C387380F0r.LIZJ(j) + C387380F0r.LIZJ(j3)), 0.0f, function1);
        }
    }
}
