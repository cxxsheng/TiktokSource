package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ek7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104640ek7 {
    public static final String LIZ;

    static {
        Intrinsics.checkNotNullExpressionValue("0123456789ABCDEF".toUpperCase(), "this as java.lang.String).toUpperCase()");
        String lowerCase = "0123456789ABCDEF".toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        LIZ = lowerCase;
    }

    public static String LIZ(String str, byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            sb.append(str.charAt((i >>> 4) & 15));
            sb.append(str.charAt((i >>> 0) & 15));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
