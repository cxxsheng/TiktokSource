package X;

import bytedance.jvm.time.temporal.ChronoField;

/* renamed from: X.1Hre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2375191Hre {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChronoField.values().length];
        LIZ = iArr;
        try {
            iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
