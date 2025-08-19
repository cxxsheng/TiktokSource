package X;

import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813590Vp4 {
    public static String LIZ(String inputString) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(inputString.getBytes());
        if (bArrDigest == null) {
            return null;
        }
        char[] charArray = "0123456789abcdef".toCharArray();
        char[] cArr = new char[bArrDigest.length * 2];
        for (int i = 0; i < bArrDigest.length; i++) {
            int i2 = bArrDigest[i] & 255;
            int i3 = i * 2;
            cArr[i3] = charArray[i2 >>> 4];
            cArr[i3 + 1] = charArray[i2 & 15];
        }
        return new String(cArr);
    }
}
