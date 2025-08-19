package X;

import bytekn.foundation.encryption.Padding;

/* renamed from: X.1Fj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2318941Fj7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Padding.values().length];
        iArr[Padding.NoPadding.ordinal()] = 1;
        iArr[Padding.PKCS7Padding.ordinal()] = 2;
        iArr[Padding.ANSIX923Padding.ordinal()] = 3;
        iArr[Padding.ISO10126Padding.ordinal()] = 4;
        iArr[Padding.ZeroPadding.ordinal()] = 5;
        LIZ = iArr;
    }
}
