package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02GH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GH {
    public final List<Pair<String, String>> LIZ = new ArrayList();
    public final String LIZJ = "UTF-8";
    public final String LIZIZ = "https://aweme.snssdk.com/aweme/v1/music/search/";

    public final String toString() {
        String strLIZJ;
        if (((ArrayList) this.LIZ).isEmpty()) {
            return this.LIZIZ;
        }
        List<Pair<String, String>> list = this.LIZ;
        String str = this.LIZJ;
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String strLIZJ2 = LIZJ((String) pair.first, str);
            String str2 = (String) pair.second;
            if (str2 != null) {
                strLIZJ = LIZJ(str2, str);
            } else {
                strLIZJ = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(strLIZJ2);
            sb.append("=");
            sb.append(strLIZJ);
        }
        String string = sb.toString();
        String str3 = this.LIZIZ;
        if (str3 == null || str3.length() == 0) {
            return string;
        }
        if (this.LIZIZ.indexOf(63) >= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZIZ);
            sb2.append("&");
            sb2.append(string);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZIZ);
        sb3.append("?");
        sb3.append(string);
        return StringBuilderCache.release(sb3);
    }

    public final void LIZIZ(String str, String str2) {
        ((ArrayList) this.LIZ).add(new Pair(str, str2));
    }

    public final void LIZ(String str, int i) {
        ((ArrayList) this.LIZ).add(new Pair(str, String.valueOf(i)));
    }

    public static String LIZJ(String str, String str2) {
        try {
            if (str2 == null) {
                return URLEncoder.encode(str, "ISO-8859-1");
            }
            if (str2.equals("null_encoding")) {
                return str;
            }
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.n.mo.url3", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }
}
