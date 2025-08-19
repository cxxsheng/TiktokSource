package X;

import kotlin.UByte;
import kotlin.UInt;

/* renamed from: X.1BqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221561BqR {
    public static final char[] LIZ = {'G', 'K', 'F', 'S'};

    public static final int LIZ(int i, byte[] bArr) {
        byte b = (byte) (bArr[i] & 255);
        UByte.m1884constructorimpl(b);
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i2 << 24;
        UInt.m1961constructorimpl(i3);
        byte b2 = (byte) (bArr[i + 1] & 255);
        UByte.m1884constructorimpl(b2);
        int i4 = b2 & 255;
        UInt.m1961constructorimpl(i4);
        int i5 = i4 << 16;
        UInt.m1961constructorimpl(i5);
        int i6 = i3 + i5;
        UInt.m1961constructorimpl(i6);
        byte b3 = (byte) (bArr[i + 2] & 255);
        UByte.m1884constructorimpl(b3);
        int i7 = b3 & 255;
        UInt.m1961constructorimpl(i7);
        int i8 = i7 << 8;
        UInt.m1961constructorimpl(i8);
        int i9 = i6 + i8;
        UInt.m1961constructorimpl(i9);
        byte b4 = (byte) (bArr[i + 3] & 255);
        UByte.m1884constructorimpl(b4);
        int i10 = b4 & 255;
        UInt.m1961constructorimpl(i10);
        int i11 = i9 + i10;
        UInt.m1961constructorimpl(i11);
        return i11;
    }
}
