package X;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.digests.SHA3Digest;

/* renamed from: X.19xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21751419xl {
    public static final String LIZLLL(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZIZ(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return LIZLLL(bArrDigest);
    }

    public static final String LIZJ(int i, String str) {
        SHA3Digest sHA3Digest = new SHA3Digest(i);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sHA3Digest.update(bytes, 0, bytes.length);
        byte[] bArr = new byte[sHA3Digest.getDigestSize()];
        sHA3Digest.doFinal(bArr, 0);
        return LIZLLL(bArr);
    }

    public static final String LIZ(InterfaceC21751619xn interfaceC21751619xn, String data) {
        Intrinsics.checkNotNullParameter(interfaceC21751619xn, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        String strEncode = interfaceC21751619xn.encode(data);
        if (strEncode != null) {
            if (strEncode.length() < 32) {
                StringBuilder sb = new StringBuilder(strEncode);
                while (sb.length() < 32) {
                    sb.append(C21752319xu.LIZIZ.encode(String.valueOf(System.currentTimeMillis())));
                }
                strEncode = sb.toString();
                if (strEncode == null) {
                    return null;
                }
            }
            String strSubstring = strEncode.substring(0, 32);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }
}
