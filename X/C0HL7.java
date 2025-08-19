package X;

import android.text.TextUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.0HL7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL7 {
    public static String LIZ(String str, byte[] bArr) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(str.getBytes(), "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArr);
        byte[] bArr2 = new byte[bArrDoFinal.length * 2];
        for (int i = 0; i < bArrDoFinal.length; i++) {
            byte[] bytes = String.format("%02x", Integer.valueOf(bArrDoFinal[i] & 255)).getBytes();
            int i2 = i * 2;
            bArr2[i2] = bytes[0];
            bArr2[i2 + 1] = bytes[1];
        }
        return new String(bArr2);
    }

    public static String LIZIZ(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            String str4 = String.format("auth-v1/%s/%d/%d", str3, Long.valueOf(System.currentTimeMillis() / 1000), 1800);
            return String.format("%s/%s", str4, LIZ(LIZ(str2, str4.getBytes()), str.getBytes()));
        }
        return null;
    }
}
