package X;

import android.text.TextUtils;

/* renamed from: X.0b8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966030b8Y {
    public static boolean LIZ(String str, String str2) {
        if (TextUtils.equals(str, str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) {
            if (TextUtils.isEmpty(str2) || TextUtils.equals(str2, "0")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
