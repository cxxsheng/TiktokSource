package X;

import com.GlobalProxyLancet;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.CookieStore;
import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0jJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280510jJm extends CookieManager {
    public final android.webkit.CookieManager LIZ;

    @Override // java.net.CookieManager
    public final CookieStore getCookieStore() {
        throw new UnsupportedOperationException();
    }

    public C1280510jJm(CookiePolicy cookiePolicy) {
        super(null, cookiePolicy);
        this.LIZ = android.webkit.CookieManager.getInstance();
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public final Map<String, List<String>> get(URI uri, Map<String, List<String>> map) {
        if (uri != null && map != null) {
            String string = uri.toString();
            HashMap map2 = new HashMap();
            String cookie = this.LIZ.getCookie(string);
            if (cookie != null) {
                map2.put("Cookie", Arrays.asList(cookie));
            }
            return map2;
        }
        return null;
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public final void put(URI uri, Map<String, List<String>> map) {
        if (uri != null && map != null) {
            String string = uri.toString();
            for (String str : map.keySet()) {
                if (str != null && (str.equalsIgnoreCase("Set-Cookie2") || str.equalsIgnoreCase("Set-Cookie"))) {
                    Iterator<String> it = map.get(str).iterator();
                    while (it.hasNext()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(this.LIZ, string, it.next());
                    }
                }
            }
        }
    }
}
