package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

/* renamed from: X.02Gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C603502Gw {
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
            CatcherTrace.reportThrowable(e, "c.s.a.ht.leg.cli.ut.url5", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    public static String LIZIZ(List<? extends InterfaceC603602Gx> list, String str) {
        String strLIZ;
        StringBuilder sb = new StringBuilder();
        for (InterfaceC603602Gx interfaceC603602Gx : list) {
            String strLIZ2 = LIZ(interfaceC603602Gx.getName(), str);
            String value = interfaceC603602Gx.getValue();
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
