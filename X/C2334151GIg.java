package X;

import com.tiktok.ttm.TTMOutput;

/* renamed from: X.1GIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2334151GIg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TTMOutput.ReturnType.values().length];
        LIZ = iArr;
        try {
            iArr[TTMOutput.ReturnType.LONG_ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[TTMOutput.ReturnType.DOUBLE_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[TTMOutput.ReturnType.STRING_ARRAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[TTMOutput.ReturnType.OBJECT_ARRAY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
