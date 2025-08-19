package X;

import com.google.zxing.aztec.decoder.Decoder;

/* renamed from: X.0wJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1780040wJT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Decoder.Table.values().length];
        LIZ = iArr;
        try {
            iArr[Decoder.Table.UPPER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[Decoder.Table.LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[Decoder.Table.MIXED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[Decoder.Table.PUNCT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[Decoder.Table.DIGIT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
