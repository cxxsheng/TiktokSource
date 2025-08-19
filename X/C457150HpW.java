package X;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.internal.Util;

/* renamed from: X.0HpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457150HpW {
    public static byte[] LIZ(byte[] bArr, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(Util.UTF_8), "AES");
        Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
        int blockSize = cipher.getBlockSize() + 16;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(Arrays.copyOfRange(bArr, 16, blockSize));
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, blockSize, bArr.length);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArrCopyOfRange);
    }
}
