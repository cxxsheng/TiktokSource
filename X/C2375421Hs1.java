package X;

import bytedance.jvm.time.temporal.IsoFields;

/* renamed from: X.1Hs1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2375421Hs1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IsoFields.Unit.values().length];
        LIZ = iArr;
        try {
            iArr[IsoFields.Unit.WEEK_BASED_YEARS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[IsoFields.Unit.QUARTER_YEARS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
