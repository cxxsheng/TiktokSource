package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

/* renamed from: X.12bK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19828712bK {
    public static WebResourceResponse LIZJ(C19828312bG c19828312bG) {
        if (c19828312bG != null && c19828312bG.LIZIZ != null) {
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(c19828312bG.LIZIZ));
        }
        return null;
    }

    public static String LIZIZ(String str) {
        String strRelease;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        String path = uri.getPath();
        String query = uri.getQuery();
        if (TextUtils.isEmpty(host) && !TextUtils.isEmpty(path)) {
            int i = 0;
            while (i < path.length() && path.charAt(i) == '/') {
                i++;
            }
            if (i < path.length()) {
                path = path.substring(i);
            }
        }
        if (TextUtils.isEmpty(path)) {
            path = "/";
        } else if (path.charAt(path.length() - 1) != '/') {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(path);
            sb.append("/");
            path = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(uri.getScheme());
        sb2.append("://");
        sb2.append(uri.getHost());
        sb2.append(path);
        if (TextUtils.isEmpty(query)) {
            strRelease = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("?");
            sb3.append(query);
            strRelease = StringBuilderCache.release(sb3);
        }
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public static String LIZ(C19828312bG c19828312bG, String str, String str2) {
        Map<String, List<String>> map;
        if (c19828312bG != null && (map = c19828312bG.LIZLLL) != null && !map.isEmpty()) {
            List<String> list = c19828312bG.LIZLLL.get(str);
            if (((list != null && !list.isEmpty()) || (list = c19828312bG.LIZLLL.get(str2)) != null) && !list.isEmpty()) {
                return list.get(0);
            }
            return null;
        }
        return null;
    }
}
