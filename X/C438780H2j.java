package X;

/* renamed from: X.0H2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438780H2j {
    public static String LIZ(Object[] objArr, int i) {
        if (objArr == null) {
            return null;
        }
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i * 16);
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(',');
            }
            Object obj = objArr[i2];
            if (obj != null) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }
}
