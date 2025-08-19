package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* renamed from: X.02GG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GG {
    public static String LIZ(String str, String str2) {
        try {
            if (str2 == null) {
                return URLEncoder.encode(str, "ISO-8859-1");
            }
            if (str2.equals("null_encoding")) {
                return str;
            }
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.url4.url5", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }
}
