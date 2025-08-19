package X;

/* renamed from: X.0Uum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791650Uum {
    public static final String LIZ(long j) {
        float f;
        if (j % 100 == 0) {
            return String.valueOf(j / 100);
        }
        Object[] objArr = new Object[1];
        if (j <= 0) {
            f = 0.0f;
        } else {
            f = j / 100.0f;
        }
        objArr[0] = Float.valueOf(f);
        return C698302hG.LIZ("%.1f", objArr);
    }

    public static final String LIZIZ(long j) {
        float f;
        if (j % 100 == 0) {
            return String.valueOf(j / 100);
        }
        Object[] objArr = new Object[1];
        if (j <= 0) {
            f = 0.0f;
        } else {
            f = j / 100.0f;
        }
        objArr[0] = Float.valueOf(f);
        return C698302hG.LIZ("%.2f", objArr);
    }
}
