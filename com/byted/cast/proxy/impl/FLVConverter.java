package com.byted.cast.proxy.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class FLVConverter {
    public static byte[] intTo3Bytes(int i) {
        return new byte[]{(byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static byte[] intTo4Bytes(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static byte[] longTo3Bytes(long j) {
        return new byte[]{(byte) ((j >> 16) & 255), (byte) ((j >> 8) & 255), (byte) (j & 255)};
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0025, code lost:
    
        if (r1 == 1) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isSpsOrPps(byte[] r4) {
        /*
            r3 = 0
            if (r4 == 0) goto L2e
            int r1 = r4.length
            r0 = 5
            if (r1 < r0) goto L2e
            r0 = r4[r3]
            r2 = 1
            if (r0 != 0) goto L2d
            r0 = r4[r2]
            if (r0 != 0) goto L2d
            r0 = 2
            r1 = r4[r0]
            r0 = 3
            if (r1 != 0) goto L25
            r0 = r4[r0]
            if (r0 != r2) goto L2d
            r0 = 4
        L1b:
            r0 = r4[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = r0 & 31
            r0 = 7
            if (r1 != r0) goto L28
            return r2
        L25:
            if (r1 != r2) goto L2d
            goto L1b
        L28:
            r0 = 8
            if (r1 != r0) goto L2e
            return r2
        L2d:
            return r3
        L2e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.proxy.impl.FLVConverter.isSpsOrPps(byte[]):boolean");
    }

    public static byte[] removeVideoTags(byte[] bArr) {
        if (bArr != null) {
            int i = 13;
            if (bArr.length > 13) {
                if (bArr[0] == 70 && bArr[1] == 76 && bArr[2] == 86) {
                    ArrayList arrayList = new ArrayList();
                    int i2 = 0;
                    do {
                        arrayList.add(Byte.valueOf(bArr[i2]));
                        i2++;
                    } while (i2 < 13);
                    while (i < bArr.length && i + 11 <= bArr.length) {
                        int i3 = bArr[i] & 255;
                        int i4 = (((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255)) + 11 + 4;
                        int i5 = i + i4;
                        if (i5 > bArr.length) {
                            return bArr;
                        }
                        if (i3 != 9) {
                            for (int i6 = 0; i6 < i4; i6++) {
                                arrayList.add(Byte.valueOf(bArr[i + i6]));
                            }
                        }
                        i = i5;
                    }
                    bArr = new byte[arrayList.size()];
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        bArr[i7] = ((Byte) arrayList.get(i7)).byteValue();
                    }
                }
            }
        }
        return bArr;
    }

    public static byte[] h264ToFLV(byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = bArr.length + 5;
        byteArrayOutputStream.write(9);
        byteArrayOutputStream.write(intTo3Bytes(length));
        byteArrayOutputStream.write(longTo3Bytes(j2));
        byteArrayOutputStream.write(new byte[]{(byte) ((j2 >> 24) & 255)});
        byteArrayOutputStream.write(new byte[]{0, 0, 0});
        byte[] bArr2 = new byte[5];
        if (z2) {
            bArr2[0] = 23;
        } else {
            bArr2[0] = 39;
        }
        if (z) {
            bArr2[1] = 0;
        } else {
            bArr2[1] = 1;
        }
        if (j - j2 == 0) {
            bArr2[2] = 0;
            bArr2[3] = 0;
            bArr2[4] = 0;
        } else {
            bArr2[2] = (byte) ((r13 >> 16) & 255);
            bArr2[3] = (byte) ((r13 >> 8) & 255);
            bArr2[4] = (byte) (r13 & 255);
        }
        byteArrayOutputStream.write(bArr2);
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(intTo4Bytes(length + 11));
        return byteArrayOutputStream.toByteArray();
    }
}
