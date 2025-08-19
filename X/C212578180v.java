package X;

import java.util.Comparator;

/* renamed from: X.180v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212578180v {
    public static void LIZIZ(Comparator comparator, int i, Object[] objArr) {
        int i2;
        if (i % 2 == 0) {
            i2 = (i / 2) - 1;
        } else {
            i2 = i / 2;
        }
        if (i2 >= 0 && comparator.compare(objArr[i2], objArr[i]) > 0) {
            Object obj = objArr[i];
            objArr[i] = objArr[i2];
            objArr[i2] = obj;
            LIZIZ(comparator, i2, objArr);
        }
    }

    public static void LIZ(Object[] objArr, Comparator comparator, int i, int i2) {
        int i3 = (i * 2) + 1;
        if (i3 >= i2) {
            return;
        }
        int i4 = i3 + 1;
        if (i4 < i2 && comparator.compare(objArr[i3], objArr[i4]) >= 0) {
            i3 = i4;
        }
        if (comparator.compare(objArr[i3], objArr[i]) < 0) {
            Object obj = objArr[i];
            objArr[i] = objArr[i3];
            objArr[i3] = obj;
            LIZ(objArr, comparator, i3, i2);
        }
    }
}
