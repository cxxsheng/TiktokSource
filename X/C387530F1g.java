package X;

import java.util.List;

/* renamed from: X.0F1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387530F1g {
    public static C0EY0 LIZIZ(List list) {
        return new C0EY0(list, C0EX3.LIZ(0.0f, 0.0f), C0EX3.LIZ(0.0f, Float.POSITIVE_INFINITY), 0);
    }

    public static C0EY0 LIZ(List list, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Float.POSITIVE_INFINITY;
        }
        int i2 = i & 8;
        return new C0EY0(list, C0EX3.LIZ(f, 0.0f), C0EX3.LIZ(f2, 0.0f), 0);
    }
}
