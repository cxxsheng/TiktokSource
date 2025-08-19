package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.impl.SerializableHttpCookie;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.CookieManager;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0jJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280570jJs extends CookieManager {
    public final InterfaceC1280580jJt LIZ;
    public final InterfaceC1280590jJu LIZIZ;

    public C1280570jJs(C1280630jJy c1280630jJy) {
        C1280610jJw c1280610jJw = InterfaceC1280590jJu.LIZ;
        this.LIZ = c1280630jJy;
        this.LIZIZ = c1280610jJw;
    }

    public final void LIZ(URI uri, List<String> list) {
        if (uri != null && list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!StringUtils.isEmpty(str)) {
                    try {
                        arrayList.addAll(C1280640jJz.LIZJ(str));
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.CookieManagerWrap", "pu", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    }
                }
            }
            LIZIZ(uri, arrayList);
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public final void put(URI uri, Map<String, List<String>> map) {
        if (uri != null && map != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && (key.equalsIgnoreCase("Set-cookie") || key.equalsIgnoreCase("Set-cookie2"))) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        try {
                            Iterator it2 = ((ArrayList) C1280640jJz.LIZJ(it.next())).iterator();
                            while (it2.hasNext()) {
                                arrayList.add(it2.next());
                            }
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.CookieManagerWrap", "parseCookie", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            LIZIZ(uri, arrayList);
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void LIZIZ(URI uri, List<C1280640jJz> list) {
        String strSubstring;
        String lowerCase;
        if (Lists.isEmpty(list)) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1280640jJz c1280640jJz = (C1280640jJz) it.next();
            if (TextUtils.isEmpty(c1280640jJz.d)) {
                String host = uri.getHost();
                if (host == null) {
                    lowerCase = null;
                } else {
                    lowerCase = host.toLowerCase(Locale.US);
                }
                c1280640jJz.d = lowerCase;
            }
            if (TextUtils.isEmpty(c1280640jJz.g)) {
                String path = uri.getPath();
                if (TextUtils.isEmpty(path)) {
                    strSubstring = "/";
                } else {
                    strSubstring = path.substring(0, path.lastIndexOf(47) + 1);
                }
                c1280640jJz.g = strSubstring;
            }
            if ("".equals(c1280640jJz.h)) {
                c1280640jJz.h = Integer.toString(SerializableHttpCookie.getEffectivePort(uri.getScheme(), uri.getPort()));
            } else if (c1280640jJz.h == null || C1280640jJz.LJFF(c1280640jJz, uri)) {
            }
            if (this.LIZIZ.LIZ(c1280640jJz, uri)) {
                this.LIZ.LIZ(c1280640jJz, uri);
            }
        }
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public final Map<String, List<String>> get(URI uri, Map<String, List<String>> map) {
        int i;
        if (uri != null && map != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<C1280640jJz> it = this.LIZ.get(uri).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1280640jJz next = it.next();
                Set<String> set = C1280640jJz.f3116m;
                String path = uri.getPath();
                String strRelease = "/";
                if (path == null) {
                    path = "/";
                } else if (!path.endsWith("/")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(path);
                    sb.append("/");
                    path = StringBuilderCache.release(sb);
                }
                String str = next.g;
                if (str != null) {
                    if (str.endsWith("/")) {
                        strRelease = str;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("/");
                        strRelease = StringBuilderCache.release(sb2);
                    }
                }
                if (path.startsWith(strRelease) && (!next.i || "https".equalsIgnoreCase(uri.getScheme()))) {
                    if (C1280640jJz.LJFF(next, uri)) {
                        arrayList.add(next);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return Collections.emptyMap();
            }
            StringBuilder sb3 = new StringBuilder();
            Iterator it2 = arrayList.iterator();
            int iMin = 1;
            while (it2.hasNext()) {
                iMin = Math.min(iMin, ((C1280640jJz) it2.next()).l);
            }
            if (iMin == 1) {
                sb3.append("$Version=\"1\"; ");
            }
            sb3.append(((C1280640jJz) arrayList.get(0)).toString());
            for (i = 1; i < arrayList.size(); i++) {
                sb3.append("; ");
                sb3.append(((C1280640jJz) arrayList.get(i)).toString());
            }
            return Collections.singletonMap("Cookie", Collections.singletonList(sb3.toString()));
        }
        throw new IllegalArgumentException();
    }
}
