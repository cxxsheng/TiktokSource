package X;

import android.text.TextUtils;

/* renamed from: X.0HYE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HYE {
    public static boolean LIZ(Integer num, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] == num.intValue()) {
                if (i == -1) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        for (int i = 0; i < strArr.length; i++) {
            if (TextUtils.equals(strArr[i], str)) {
                if (i == -1) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
