package com.amap.api.location;

/* loaded from: classes.dex */
public class CoordUtil {
    public static boolean a;

    public static native int convertToGcj(double[] dArr, double[] dArr2);

    public static boolean isLoadedSo() {
        return a;
    }

    public static void setLoadedSo(boolean z) {
        a = z;
    }
}
