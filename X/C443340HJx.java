package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.net.URISyntaxException;

/* renamed from: X.0HJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443340HJx {
    public static URI LIZ(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        try {
            int iIndexOf = str.indexOf("?");
            if (iIndexOf > 0) {
                str = str.substring(0, iIndexOf);
            }
            return URI.create(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.URIUtils", "curiwouq", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static URI LIZIZ(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.URIUtils", "safcuri", "java/net/URISyntaxException", ProfileManager.VERSION);
            try {
                return URI.create(str.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.uti.URIUtils", "safcuri", "java/lang/Exception", ProfileManager.VERSION);
                return LIZ(str);
            }
        }
    }
}
