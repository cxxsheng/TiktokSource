package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.02Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602202Gj {
    public static String LIZJ(List list) throws UnsupportedEncodingException {
        String strEncode;
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                String strEncode2 = URLEncoder.encode((String) pair.first, "UTF-8");
                String str = (String) pair.second;
                if (str != null) {
                    try {
                        strEncode = URLEncoder.encode(str, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        throw new IllegalArgumentException(e);
                    }
                } else {
                    strEncode = "";
                }
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(strEncode2);
                sb.append("=");
                sb.append(strEncode);
            } catch (UnsupportedEncodingException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.ut.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new IllegalArgumentException(e2);
            }
        }
        return sb.toString();
    }

    public static String LJFF(String str) {
        if (!LuckyCatConfigManager.getInstance().isBoe()) {
            return str;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Uri uri = Uri.parse(str.trim());
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("http");
            builder.encodedPath(uri.getPath());
            builder.encodedAuthority("boe.i.snssdk.com");
            builder.encodedQuery(uri.getEncodedQuery());
            return builder.build().toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.url6", "replaceBoeHost", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    public static String LJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("aid")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("(");
            sb.append("aid");
            sb.append("=[^&]*)");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aid");
            sb2.append("=");
            sb2.append(str2);
            return str.replaceAll(strRelease, StringBuilderCache.release(sb2));
        }
        return str;
    }

    public static String LIZ(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && map != null && map.size() > 0) {
            StringBuilder sb = new StringBuilder(str);
            if (str.indexOf(63) < 0) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                }
            }
            sb.append(LIZJ(arrayList));
            return sb.toString();
        }
        return str;
    }

    public static String LIZLLL(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && !CollectionUtils.isEmpty(list)) {
            Uri uri = Uri.parse(str);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str2 : uri.getQueryParameterNames()) {
                if (str2 != null && !((ArrayList) list).contains(str2)) {
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            return builderClearQuery.toString();
        }
        return str;
    }

    public static String LIZIZ(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && map != null && map.size() != 0) {
            try {
                Uri uri = Uri.parse(str);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        builderClearQuery.appendQueryParameter(str2, queryParameter);
                    }
                }
                for (String str3 : map.keySet()) {
                    String str4 = map.get(str3);
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                        builderClearQuery.appendQueryParameter(str3, str4);
                    }
                }
                str = builderClearQuery.toString();
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.url6", "apqp", "java/lang/Exception", ProfileManager.VERSION);
                C1160410gC4.LIZJ("UrlUtils", e.getMessage());
            }
        }
        return str;
    }
}
