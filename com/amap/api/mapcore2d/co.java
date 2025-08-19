package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class co {
    public static byte[] a = dq.a;
    public static byte[] b = dq.b;
    public static int c = 6;

    public static byte[] a(byte[] bArr) {
        try {
            return cv.b(a, bArr, b);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public static byte[] b(byte[] bArr) {
        try {
            return cv.a(a, bArr, b);
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
