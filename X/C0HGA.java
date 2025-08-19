package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0HGA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGA {
    public static final MessageDigest LIZ;
    public static final char[] LIZIZ;

    static {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.uti.md54", "getMd5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            messageDigest = null;
        }
        LIZ = messageDigest;
        LIZIZ = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public static String LIZ(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = LIZ;
        if (messageDigest == null || TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        synchronized (C0HGA.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        if (bArrDigest != null && bArrDigest.length != 0) {
            char[] cArr = new char[bArrDigest.length << 1];
            int i = 0;
            for (byte b : bArrDigest) {
                int i2 = i + 1;
                char[] cArr2 = LIZIZ;
                cArr[i] = cArr2[(b & 240) >> 4];
                i = i2 + 1;
                cArr[i2] = cArr2[b & 15];
            }
            return new String(cArr);
        }
        return null;
    }
}
