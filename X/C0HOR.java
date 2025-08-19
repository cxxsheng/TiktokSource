package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HOR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HOR {
    public static final int LIZJ(char c) {
        int iDigit = Character.digit(c, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid Hexadecimal Character: ");
        sb.append(c);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final SecretKey LIZ(String encodedKey) {
        Intrinsics.checkNotNullParameter(encodedKey, "encodedKey");
        if (encodedKey.length() % 2 != 1) {
            int length = encodedKey.length() / 2;
            byte[] bArr = new byte[length];
            int i = 0;
            while (i < encodedKey.length()) {
                int i2 = i / 2;
                int i3 = i + 2;
                String strSubstring = encodedKey.substring(i, i3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int iLIZJ = LIZJ(strSubstring.charAt(0));
                bArr[i2] = (byte) ((iLIZJ << 4) + LIZJ(strSubstring.charAt(1)));
                i = i3;
            }
            int i4 = length * 8;
            if (i4 != 128 && i4 != 192 && i4 != 256) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid key size for AES : ");
                sb.append(i4);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            if (Cipher.getMaxAllowedKeyLength("AES") >= i4) {
                return new SecretKeySpec(bArr, "AES");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Key size of ");
            sb2.append(i4);
            sb2.append(" not supported in this runtime");
            throw new InvalidParameterException(StringBuilderCache.release(sb2));
        }
        "Invalid hexadecimal String supplied.".toString();
        throw new IllegalArgumentException("Invalid hexadecimal String supplied.");
    }

    public static final Cipher LIZIZ(SecretKey key, boolean z) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int i;
        Intrinsics.checkNotNullParameter(key, "key");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[16]);
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        cipher.init(i, key, ivParameterSpec);
        Intrinsics.checkNotNull(cipher);
        return cipher;
    }
}
