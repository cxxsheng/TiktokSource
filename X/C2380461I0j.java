package X;

import com.toutiao.proxyserver.speed.ConnectionQuality;

/* renamed from: X.1I0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2380461I0j {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConnectionQuality.values().length];
        LIZ = iArr;
        try {
            iArr[ConnectionQuality.POOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[ConnectionQuality.MODERATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[ConnectionQuality.GOOD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[ConnectionQuality.EXCELLENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
