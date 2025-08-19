package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534690KrI {
    public static final Integer[] LIZ = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    public static final Integer[] LIZIZ = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public static double LIZJ(double d) {
        return 23.4393d - (d * 0.013d);
    }

    public static double LJFF(double d) {
        return (d * 35999.05d) + 357.528d;
    }

    public static double LJII(double d) {
        return (d * 36000.77d) + 280.46d;
    }

    public static double LJIIJJI(double d, int i) {
        return (i + (d / 360)) / 36525;
    }

    public static String LJ(double d) {
        double d2 = (d / 15) + 8;
        int i = (int) d2;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf((int) ((d2 - i) * 60)), Locale.US}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static double LJIIJ(double d, double d2) {
        return Math.toDegrees(Math.asin(Math.sin(Math.toRadians(d)) * Math.sin(Math.toRadians(d2))));
    }

    public static double LIZIZ(double d, double d2) {
        return Math.toDegrees(Math.acos((Math.sin(Math.toRadians(-0.833d)) - (Math.sin(Math.toRadians(d)) * Math.sin(Math.toRadians(d2)))) / (Math.cos(Math.toRadians(d)) * Math.cos(Math.toRadians(d2)))));
    }

    public static double LIZLLL(double d, double d2) {
        return d + (Math.sin(Math.toRadians(d2)) * 1.915d) + (Math.sin(2 * Math.toRadians(d2)) * 0.02d);
    }

    public static int LIZ(int i, int i2, int i3) {
        int iSumOfInt;
        int i4;
        int i5 = 0;
        for (int i6 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL; i6 < i; i6++) {
            if (i6 % 400 == 0 || (i6 % 100 != 0 && i6 % 4 == 0)) {
                i4 = 366;
            } else {
                i4 = 365;
            }
            i5 += i4;
        }
        if (i % 400 == 0 || (i % 100 != 0 && i % 4 == 0)) {
            iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(ArraysKt___ArraysKt.take(LIZIZ, i2 - 1));
        } else {
            iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(ArraysKt___ArraysKt.take(LIZ, i2 - 1));
        }
        return i5 + iSumOfInt + i3;
    }

    public static double LJI(double d, double d2, double d3) {
        double d4 = 2;
        return ((((d - 180) - (Math.sin(Math.toRadians(d2)) * 1.915d)) - (Math.sin(Math.toRadians(d2) * d4) * 0.02d)) + (Math.sin(d4 * Math.toRadians(d3)) * 2.466d)) - (Math.sin(4 * Math.toRadians(d3)) * 0.053d);
    }

    public static double LJIIIIZZ(double d, double d2, double d3, double d4, int i, int i2, int i3) {
        if (Math.abs(d - d2) < 0.1d) {
            return d;
        }
        return LJIIIIZZ(d - ((LJI(d, LJFF(LJIIJJI(d, LIZ(i, i2, i3))), LIZLLL(LJII(LJIIJJI(d, LIZ(i, i2, i3))), LJFF(LJIIJJI(d, LIZ(i, i2, i3))))) + d3) + LIZIZ(d4, LJIIJ(LIZJ(LJIIJJI(d, LIZ(i, i2, i3))), LIZLLL(LJII(LJIIJJI(d, LIZ(i, i2, i3))), LJFF(LJIIJJI(d, LIZ(i, i2, i3))))))), d, d3, d4, i, i2, i3);
    }

    public static double LJIIIZ(double d, double d2, double d3, double d4, int i, int i2, int i3) {
        if (Math.abs(d - d2) < 0.1d) {
            return d;
        }
        return LJIIIZ(d - ((LJI(d, LJFF(LJIIJJI(d, LIZ(i, i2, i3))), LIZLLL(LJII(LJIIJJI(d, LIZ(i, i2, i3))), LJFF(LJIIJJI(d, LIZ(i, i2, i3))))) + d3) - LIZIZ(d4, LJIIJ(LIZJ(LJIIJJI(d, LIZ(i, i2, i3))), LIZLLL(LJII(LJIIJJI(d, LIZ(i, i2, i3))), LJFF(LJIIJJI(d, LIZ(i, i2, i3))))))), d, d3, d4, i, i2, i3);
    }
}
