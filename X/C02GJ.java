package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

/* renamed from: X.02GJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GJ {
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.url5", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    public static String LIZIZ(List<? extends C02GK> list, String str) {
        String strLIZ;
        StringBuilder sb = new StringBuilder();
        for (C02GK c02gk : list) {
            String strLIZ2 = LIZ(c02gk.getName(), str);
            String value = c02gk.getValue();
            if (value != null) {
                strLIZ = LIZ(value, str);
            } else {
                strLIZ = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(strLIZ2);
            sb.append("=");
            sb.append(strLIZ);
        }
        return sb.toString();
    }
}
