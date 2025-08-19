package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02VY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02VY {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String LIZ(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                StringBuilder sb = new StringBuilder(bArr.length * 2);
                for (byte b : bArr) {
                    char[] cArr = LIZ;
                    sb.append(cArr[(b >>> 4) & 15]);
                    sb.append(cArr[b & 15]);
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return "";
        }
        return "";
    }
}
