package X;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;

/* renamed from: X.0I6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465330I6m {
    public static PublicKey LIZJ(String str) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replace("-----BEGIN RSA PUBLIC KEY-----", "").replace("-----END RSA PUBLIC KEY-----", "").replace("\n", ""), 0)));
    }

    public static String LIZ(String str, String str2) {
        String strEncodeToString = "";
        try {
            try {
                strEncodeToString = Base64.encodeToString(LIZIZ((RSAPublicKey) LIZJ(str), str2.getBytes()), 2);
                return strEncodeToString;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("encryptByPublicKey:2 Exception = ");
                sb.append(e);
                FLog.d("EncryptUtil", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return strEncodeToString;
            }
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encryptByPublicKey:getPublicKey exception = ");
            sb2.append(e2);
            FLog.d("EncryptUtil", StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return "";
        }
    }

    public static byte[] LIZIZ(RSAPublicKey rSAPublicKey, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, ShortBufferException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(1, rSAPublicKey);
        int outputSize = cipher.getOutputSize(bArr.length);
        byte[] bArr2 = new byte[outputSize];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encryptByPublicKey: data.len = ");
        sb.append(bArr.length);
        sb.append(" outLen = ");
        sb.append(outputSize);
        FLog.e("EncryptUtil", StringBuilderCache.release(sb));
        int length = bArr.length / 1000;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int iUpdate = cipher.update(bArr, i, 1000, bArr2, i2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encryptByPublicKey: outLen = ");
            sb2.append(iUpdate);
            sb2.append(" inLen = ");
            sb2.append(1000);
            FLog.e("EncryptUtil", StringBuilderCache.release(sb2));
            i += 1000;
            i2 += iUpdate;
        }
        if (i <= bArr.length) {
            cipher.update(bArr, i, bArr.length - i, bArr2, i2);
        }
        return cipher.doFinal();
    }
}
