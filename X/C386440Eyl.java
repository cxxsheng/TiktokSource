package X;

import androidx.compose.animation.core.VectorConvertersKt;

/* renamed from: X.0Eyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386440Eyl {
    public static C386420Eyj LIZ(float f, float f2, int i) {
        long j;
        long j2;
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            j = Long.MIN_VALUE;
        } else {
            j = 0;
        }
        if ((i & 8) != 0) {
            j2 = Long.MIN_VALUE;
        } else {
            j2 = 0;
        }
        return new C386420Eyj(VectorConvertersKt.LIZ, Float.valueOf(f), new C373210EdQ(f2), j, j2, false);
    }

    public static C386420Eyj LIZIZ(C386420Eyj c386420Eyj, float f, float f2, int i) {
        long j;
        boolean z;
        if ((i & 1) != 0) {
            f = ((Number) c386420Eyj.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f2 = ((C373210EdQ) c386420Eyj.c).LIZ;
        }
        long j2 = 0;
        if ((i & 4) != 0) {
            j = c386420Eyj.d;
        } else {
            j = 0;
        }
        if ((i & 8) != 0) {
            j2 = c386420Eyj.e;
        }
        if ((i & 16) != 0) {
            z = c386420Eyj.f;
        } else {
            z = false;
        }
        return new C386420Eyj(c386420Eyj.a, Float.valueOf(f), new C373210EdQ(f2), j, j2, z);
    }
}
