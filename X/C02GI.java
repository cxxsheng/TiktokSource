package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.02GI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GI {
    public final Map<String, String> LIZ = new LinkedHashMap();
    public final String LIZIZ;

    public final String toString() {
        return LIZIZ();
    }

    public final String LIZIZ() {
        String strEncode;
        if (this.LIZ.isEmpty()) {
            return this.LIZIZ;
        }
        Map<String, String> map = this.LIZ;
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            try {
                String strEncode2 = URLEncoder.encode((String) entry.getKey(), "UTF-8");
                String str = (String) entry.getValue();
                if (str != null) {
                    try {
                        strEncode = URLEncoder.encode(str, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.ut.url3", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        throw new IllegalArgumentException(e);
                    }
                } else {
                    strEncode = "";
                }
                if (!TextUtils.isEmpty(strEncode)) {
                    strEncode = strEncode.replace("+", "%20");
                }
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(strEncode2);
                sb.append("=");
                sb.append(strEncode);
            } catch (UnsupportedEncodingException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sd.ac.ut.url3", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new IllegalArgumentException(e2);
            }
        }
        String string = sb.toString();
        String str2 = this.LIZIZ;
        if (str2 != null && str2.length() != 0) {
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
        return string;
    }

    public C02GI(String str) {
        this.LIZIZ = str;
    }

    public final void LIZ(String str, String str2) {
        this.LIZ.put(str, str2);
    }
}
