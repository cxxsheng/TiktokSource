package X;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0VxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818660VxF {
    public static final Map<String, String> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put("qzone_sns", "qq");
        map.put("weixin", "weixin");
        map.put("sina_weibo", "weibo");
        map.put("mobile", "phone");
        map.put("toutiao", "toutiao");
    }

    public static String LIZ() {
        String cookie;
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager == null) {
            cookie = "";
        } else {
            cookie = CookiesManagerEntry.getCookie(cookieManager, "aweme.snssdk.com", TokenCert.with("bpea-sso_get_sessionid_getCookie"));
        }
        if (TextUtils.isEmpty(cookie)) {
            return "";
        }
        for (String str : cookie.split(";")) {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && strArrSplit[0].trim().equals("sessionid")) {
                    return strArrSplit[1];
                }
            }
        }
        return "";
    }
}
