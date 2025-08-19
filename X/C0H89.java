package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0H89, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H89 {
    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            try {
                return C0H88.LIZ(MessageDigest.getInstance("MD5").digest(str.getBytes("utf8")));
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        } catch (NoSuchAlgorithmException unused) {
            return str;
        }
    }
}
