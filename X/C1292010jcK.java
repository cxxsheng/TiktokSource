package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.HttpUrl;

/* renamed from: X.0jcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292010jcK {
    public static String LIZ(HttpUrl httpUrl) {
        int iIndexOf = httpUrl.LJIIIIZZ.indexOf(47, httpUrl.LIZ.length() + 3);
        String str = httpUrl.LJIIIIZZ;
        String strSubstring = httpUrl.LJIIIIZZ.substring(iIndexOf, HttpUrl.LJ(str, iIndexOf, str.length(), "?#"));
        String strLJII = httpUrl.LJII();
        if (strLJII != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append('?');
            sb.append(strLJII);
            return StringBuilderCache.release(sb);
        }
        return strSubstring;
    }
}
