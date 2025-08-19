package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0jJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280250jJM {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AliPayAuthResult{resultStatus='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", result='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", memo='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", resultCode='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", authCode='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", alipayOpenId='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("\"")) {
                str = str.replaceFirst("\"", "");
            }
            if (str.endsWith("\"")) {
                return str.substring(0, str.length() - 1);
            }
            return str;
        }
        return str;
    }

    public C1280250jJM(Map map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            if (TextUtils.equals(str, "resultStatus")) {
                this.LIZ = (String) map.get(str);
            } else if (TextUtils.equals(str, "result")) {
                this.LIZIZ = (String) map.get(str);
            } else if (TextUtils.equals(str, "memo")) {
                this.LIZJ = (String) map.get(str);
            }
        }
        for (String str2 : this.LIZIZ.split("&")) {
            if (str2.startsWith("alipay_open_id")) {
                this.LJFF = LIZ(str2.substring(15));
            } else if (str2.startsWith("auth_code")) {
                this.LJ = LIZ(str2.substring(10));
            } else if (str2.startsWith("result_code")) {
                this.LIZLLL = LIZ(str2.substring(12));
            }
        }
    }
}
