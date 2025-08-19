package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.0W7Y, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W7Y {
    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str.length() == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ('a' > cCharAt ? !(cCharAt == '_' || ('A' <= cCharAt && 'Z' >= cCharAt)) : 'z' < cCharAt) {
            return false;
        }
        int length = str.length();
        for (int i = 1; i < length; i++) {
            char cCharAt2 = str.charAt(i);
            if ('a' <= cCharAt2) {
                if ('z' < cCharAt2) {
                    return false;
                }
            } else {
                if (cCharAt2 == '_') {
                    continue;
                } else if ('A' > cCharAt2) {
                    if ('0' > cCharAt2 || '9' < cCharAt2) {
                        return false;
                    }
                } else if ('Z' < cCharAt2) {
                    return false;
                }
            }
        }
        return true;
    }
}
