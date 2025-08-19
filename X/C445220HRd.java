package X;

import com.monitor.cloudmessage.utils.NetworkUtils;

/* renamed from: X.0HRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C445220HRd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NetworkUtils.NetworkType.values().length];
        LIZ = iArr;
        try {
            iArr[NetworkUtils.NetworkType.WIFI.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[NetworkUtils.NetworkType.MOBILE_2G.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[NetworkUtils.NetworkType.MOBILE_3G.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[NetworkUtils.NetworkType.MOBILE_4G.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[NetworkUtils.NetworkType.MOBILE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
