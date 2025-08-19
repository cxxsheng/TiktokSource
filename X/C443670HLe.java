package X;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.0HLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443670HLe {
    public static final byte[] LIZ = "0000000000000000".getBytes();
    public static final char[] LIZIZ = "0123456789ABCDEF".toCharArray();

    public static String LIZ(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = LIZIZ;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    public static String LIZIZ(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(LIZ);
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        if (str == null) {
            bArr = null;
        } else {
            char[] charArray = str.toCharArray();
            int length = charArray.length / 2;
            bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                int iDigit = Character.digit(charArray[i2 + 1], 16) | (Character.digit(charArray[i2], 16) << 4);
                if (iDigit > 127) {
                    iDigit -= 256;
                }
                bArr[i] = (byte) iDigit;
            }
        }
        return new String(cipher.doFinal(bArr));
    }
}
