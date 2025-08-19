package X;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HW2, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HW2 {
    public static final int LIZ(boolean z, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr.length > 4) {
            throw new IllegalArgumentException("byteArray must less 4 byte");
        }
        int i = 0;
        if (z) {
            for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
                i = (i << 8) | (bArr[lastIndex] & 255);
            }
            return i;
        }
        int length = bArr.length;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            i++;
            i2 = (i2 << 8) | (b & 255);
        }
        return i2;
    }

    public static final byte[] LIZIZ(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 2) {
            return new byte[]{bArr[1], bArr[0]};
        }
        throw new IllegalArgumentException("byteArray must be 2 size");
    }

    public static final short LIZJ(boolean z, byte[] bArr) {
        byte b;
        byte b2;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr.length > 2) {
            throw new IllegalArgumentException("byteArray must less 2 byte");
        }
        if (z) {
            b = bArr[0];
            b2 = bArr[1];
        } else {
            b = bArr[1];
            b2 = bArr[0];
        }
        return (short) ((b << 8) | b2);
    }
}
