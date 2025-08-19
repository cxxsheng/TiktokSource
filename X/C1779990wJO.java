package X;

import com.google.zxing.pdf417.encoder.Compaction;

/* renamed from: X.0wJO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1779990wJO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Compaction.values().length];
        LIZ = iArr;
        try {
            iArr[Compaction.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[Compaction.BYTE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[Compaction.NUMERIC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
