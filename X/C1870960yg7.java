package X;

import com.bytedance.locallife.tempo2.engine.TempoEngine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870960yg7 {
    public static int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) LIZLLL(number);
    }

    public static double LIZJ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return number.doubleValue() * TempoEngine.LJIJ;
    }

    public static float LIZLLL(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return number.floatValue() * TempoEngine.LJIJ;
    }

    public static float LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        float fFloatValue = number.floatValue();
        float f = TempoEngine.LJIJ;
        if (f == 0.0f) {
            f = 1.0f;
        }
        return fFloatValue / f;
    }
}
