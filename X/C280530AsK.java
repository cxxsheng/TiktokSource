package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280530AsK {
    public static final boolean LIZ(long j) {
        return j > 9;
    }

    public static final boolean LIZIZ(String str) {
        if (str == null || str.length() <= 2) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Intrinsics.compare((int) cCharAt, 48) < 0 || Intrinsics.compare((int) cCharAt, 57) > 0) {
                return false;
            }
        }
        return true;
    }
}
