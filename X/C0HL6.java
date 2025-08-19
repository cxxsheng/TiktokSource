package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.0HL6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL6 {
    public static String LIZ(String str, String str2) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str2.getBytes(), "HmacSHA256"));
            byte[] bArrDoFinal = mac.doFinal(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; bArrDoFinal != null && i < bArrDoFinal.length; i++) {
                String hexString = Integer.toHexString(bArrDoFinal[i] & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString().toLowerCase();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.NetworkSignUtils", "sha256HMAC", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
