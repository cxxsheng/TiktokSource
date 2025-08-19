package X;

import com.benchmark.port.BTCFeature;

/* renamed from: X.0jdz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1293040jdz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BTCFeature.BTCFeatureKind.values().length];
        LIZ = iArr;
        try {
            iArr[BTCFeature.BTCFeatureKind.FLOAT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[BTCFeature.BTCFeatureKind.STRING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[BTCFeature.BTCFeatureKind.BOOLEAN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
