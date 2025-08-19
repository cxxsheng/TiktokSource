package X;

import com.google.zxing.datamatrix.decoder.DecodedBitStreamParser;

/* renamed from: X.0wJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1780120wJb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DecodedBitStreamParser.Mode.values().length];
        LIZ = iArr;
        try {
            iArr[DecodedBitStreamParser.Mode.C40_ENCODE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.TEXT_ENCODE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.ANSIX12_ENCODE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.EDIFACT_ENCODE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.BASE256_ENCODE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
