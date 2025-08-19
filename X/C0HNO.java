package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0HNO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNO {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String LIZ(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                StringBuilder sb = new StringBuilder(bArr.length * 2);
                for (byte b : bArr) {
                    char[] cArr = LIZ;
                    sb.append(cArr[(b >>> 4) & 15]);
                    sb.append(cArr[b & 15]);
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return "";
        }
        return "";
    }

    public static String LIZIZ(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        boolean z;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                try {
                    Mac mac = Mac.getInstance("HmacSHA256");
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes = str.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
                    byte[] bytes2 = str2.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    return LIZ(mac.doFinal(bytes2));
                } catch (InvalidKeyException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.man3.ans.imr2", "gesig2whmac1", "java/security/InvalidKeyException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                } catch (NoSuchAlgorithmException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.man3.ans.imr2", "gesig2whmac1", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return null;
                }
            }
            return null;
        }
        return null;
    }
}
