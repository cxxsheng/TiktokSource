package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262110iq6 {
    public static void LIZ(char[] chars, int i, byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int i2 = 0;
        if (i > chars.length) {
            int length = i - chars.length;
            int length2 = chars.length - 1;
            if (length2 < 0) {
                return;
            }
            while (true) {
                int i3 = i2 + 1;
                chars[i2] = (char) (bytes[i2 + length] & 255);
                if (i3 <= length2) {
                    i2 = i3;
                } else {
                    return;
                }
            }
        } else {
            if (i <= 0) {
                return;
            }
            while (true) {
                int i4 = i2 + 1;
                chars[i2] = (char) (bytes[i2] & 255);
                if (i4 < i) {
                    i2 = i4;
                } else {
                    return;
                }
            }
        }
    }
}
