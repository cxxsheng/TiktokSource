package X;

import java.io.IOException;

/* renamed from: X.19sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21719319sa {
    public static void LIZ(C21718819sV c21718819sV) throws IOException {
        int i;
        c21718819sV.LIZ(0);
        int i2 = c21718819sV.readInt();
        int i3 = c21718819sV.readInt();
        int i4 = c21718819sV.readInt();
        c21718819sV.skipBytes(4);
        int i5 = c21718819sV.readInt();
        int i6 = c21718819sV.readInt();
        c21718819sV.skipBytes(i3 * 4);
        if (i4 != 0) {
            c21718819sV.skipBytes(i4 * 4);
        }
        if (i6 == 0) {
            i = i2;
        } else {
            i = i6;
        }
        c21718819sV.skipBytes(i - i5);
        if (i6 != 0) {
            int i7 = i2 - i6;
            c21718819sV.skipBytes(i7);
            int i8 = i7 % 4;
            if (i8 < 1) {
                return;
            }
            while (true) {
                int i9 = i8 - 1;
                if (i8 > 0) {
                    c21718819sV.readByte();
                    i8 = i9;
                } else {
                    return;
                }
            }
        }
    }
}
