package X;

/* renamed from: X.0Hsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459130Hsi {
    public static <T> boolean LIZ(T[] tArr, T[] tArr2) {
        if (tArr2 == null) {
            return true;
        }
        for (Object obj : tArr2) {
            if (tArr != null) {
                for (int i = 0; i < tArr.length; i++) {
                    T t2 = tArr[i];
                    if (t2 == obj || (t2 != null && t2.equals(obj))) {
                        if (i != -1) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
