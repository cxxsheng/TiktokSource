package X;

/* renamed from: X.0F25, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F25 {
    public static final int LIZ(int i, C392820FLp c392820FLp) {
        int i2 = c392820FLp.c - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = c392820FLp.a;
            int i5 = ((C387690F1w) objArr[i4]).LIZ;
            if (i5 == i) {
                return i4;
            }
            if (i5 < i) {
                i3 = i4 + 1;
                if (i < ((C387690F1w) objArr[i3]).LIZ) {
                    return i4;
                }
            } else {
                i2 = i4 - 1;
            }
        }
        return i3;
    }
}
