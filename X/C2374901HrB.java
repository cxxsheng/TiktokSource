package X;

import com.google.zxing.pdf417.decoder.DecodedBitStreamParser;

/* renamed from: X.1HrB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2374901HrB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DecodedBitStreamParser.Mode.values().length];
        LIZ = iArr;
        try {
            iArr[DecodedBitStreamParser.Mode.ALPHA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.MIXED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.PUNCT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.ALPHA_SHIFT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[DecodedBitStreamParser.Mode.PUNCT_SHIFT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
