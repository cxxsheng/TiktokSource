package X;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import org.json.JSONObject;

/* renamed from: X.0I6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465320I6l {
    public static Cipher LIZ;

    public static String LIZ(JSONObject jSONObject) throws UnsupportedEncodingException {
        try {
            byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
            if (bytes.length == 0) {
                return "";
            }
            return Sword.clientPackedBase64(bytes, bytes.length);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ut.Utils", "encryptByBDSword", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZIZ(String str, byte[] bArr) throws InvalidKeySpecException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = new String(Base64.decode(str, 0)).replaceAll("\\n", "");
        if (strReplaceAll.startsWith("-----BEGIN PUBLIC KEY-----") && strReplaceAll.endsWith("-----END PUBLIC KEY-----")) {
            publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(strReplaceAll.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
        } else if (strReplaceAll.startsWith("-----BEGIN RSA PUBLIC KEY-----") && strReplaceAll.endsWith("-----END RSA PUBLIC KEY-----")) {
            byte[] bArrDecode = Base64.decode(strReplaceAll.replace("-----BEGIN RSA PUBLIC KEY-----", "").replace("-----END RSA PUBLIC KEY-----", ""), 0);
            int length = bArrDecode.length + 1;
            int i = length + 19;
            int[] iArr = {48, 130, (i >> 8) & 255, i & 255, 48, 13, 6, 9, 42, 134, 72, 134, 247, 13, 1, 1, 1, 5, 0, 3, 130, (length >> 8) & 255, length & 255, 0};
            byte[] bArr2 = new byte[24];
            int i2 = 0;
            do {
                bArr2[i2] = (byte) iArr[i2];
                i2++;
            } while (i2 < 24);
            byte[] bArr3 = new byte[bArrDecode.length + 24];
            System.arraycopy(bArr2, 0, bArr3, 0, 24);
            System.arraycopy(bArrDecode, 0, bArr3, 24, bArrDecode.length);
            publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr3));
        } else {
            throw new InvalidKeyException();
        }
        if (LIZ == null) {
            LIZ = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        }
        LIZ.init(1, publicKeyGeneratePublic);
        return Base64.encodeToString(LIZ.doFinal(bArr), 2);
    }
}
