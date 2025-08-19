package X;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.SecureRandom;
import javax.crypto.KeyGenerator;

/* renamed from: X.0I8R, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8R {
    public static String LIZ;

    public static String LIZLLL() {
        if (TextUtils.isEmpty(LIZ)) {
            LIZ = LIZ("Ynl0ZWRhbmNl");
        }
        return LIZ;
    }

    public static String[] LIZJ() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            SecureRandom secureRandom = new SecureRandom();
            keyGenerator.init(128, secureRandom);
            byte[] bArr = new byte[8];
            secureRandom.nextBytes(bArr);
            String[] strArr = {LIZIZ(keyGenerator.generateKey().getEncoded()), LIZIZ(bArr)};
            if (LJ(strArr)) {
                return strArr;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.ca.in.EncryptUtils", "genRandomKeyAndIv", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZ(String str) {
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.ca.in.EncryptUtils", "base64DecodeToString", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZIZ(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null) {
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
        }
        return sb.toString();
    }

    public static boolean LJ(String[] strArr) {
        if (strArr == null || strArr.length != 2 || TextUtils.isEmpty(strArr[0]) || strArr[0].length() != 32 || TextUtils.isEmpty(strArr[1]) || strArr[1].length() != 16) {
            return false;
        }
        return true;
    }
}
