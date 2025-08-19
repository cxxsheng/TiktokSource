package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HGF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGF {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String LIZIZ(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= bArr.length) {
                int i = length * 2;
                char[] cArr = new char[i];
                int i2 = 0;
                for (byte b : bArr) {
                    int i3 = b & 255;
                    int i4 = i2 + 1;
                    char[] cArr2 = LIZ;
                    cArr[i2] = cArr2[i3 >> 4];
                    i2 = i4 + 1;
                    cArr[i4] = cArr2[i3 & 15];
                }
                return new String(cArr, 0, i);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }

    public static String LIZ(String str) throws NoSuchAlgorithmException {
        boolean z;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
                    byte[] bytes = str.getBytes(charsetForName);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                    messageDigest.update(bytes);
                    return LIZIZ(messageDigest.digest());
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.ut.dig", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
