package X;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* renamed from: X.02GM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GM {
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
            throw new IllegalArgumentException(e);
        }
    }
}
