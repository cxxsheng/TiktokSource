package X;

import com.google.zxing.qrcode.encoder.ByteMatrix;

/* renamed from: X.0wJ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779840wJ9 {
    public static int LIZ(ByteMatrix byteMatrix, boolean z) {
        int width;
        int height;
        byte b;
        if (z) {
            width = byteMatrix.getHeight();
            height = byteMatrix.getWidth();
        } else {
            width = byteMatrix.getWidth();
            height = byteMatrix.getHeight();
        }
        byte[][] bArr = byteMatrix.LIZ;
        int i = 0;
        for (int i2 = 0; i2 < width; i2++) {
            byte b2 = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < height; i4++) {
                if (z) {
                    b = bArr[i2][i4];
                } else {
                    b = bArr[i4][i2];
                }
                if (b == b2) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += (i3 - 5) + 3;
                    }
                    i3 = 1;
                    b2 = b;
                }
            }
            if (i3 >= 5) {
                i += (i3 - 5) + 3;
            }
        }
        return i;
    }
}
