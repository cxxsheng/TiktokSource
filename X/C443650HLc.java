package X;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.0HLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443650HLc {
    public static String LIZ;

    public static String LIZLLL() {
        if (TextUtils.isEmpty(LIZ)) {
            LIZ = LIZ("Ynl0ZWRhbmNl");
        }
        return LIZ;
    }

    public static String LIZ(String str) {
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.StringEncryptUtils", "base64DecodeToString", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZIZ(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            byte[] bArrDecode = Base64.decode(bArr, 0);
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            cipher.init(2, new SecretKeySpec(str.getBytes(), "AES"), new IvParameterSpec("NIfb&95GUY86Gfgh".getBytes()));
            return new String(cipher.doFinal(bArrDecode)).trim();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.StringEncryptUtils", "decryptAES", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static byte[] LIZJ(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            int blockSize = cipher.getBlockSize();
            byte[] bytes = str.getBytes();
            int length = bytes.length;
            if (length % blockSize != 0) {
                length += blockSize - (length % blockSize);
            }
            byte[] bArr = new byte[length];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            cipher.init(1, new SecretKeySpec(str2.getBytes(), "AES"), new IvParameterSpec("NIfb&95GUY86Gfgh".getBytes()));
            return Base64.encode(cipher.doFinal(bArr), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.StringEncryptUtils", "encryptAES", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
