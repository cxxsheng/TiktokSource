package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Set;

/* renamed from: X.02So, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C633902So {
    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://luckycat2021/fake_url?");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && Uri.parse(str) != null) {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            List<String> pathSegments = uri.getPathSegments();
            if ("polaris".equals(host) && pathSegments != null && !pathSegments.isEmpty()) {
                return "proxy".equalsIgnoreCase(pathSegments.get(0));
            }
        }
        return false;
    }

    public static String LIZJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin url : ");
        sb.append(str);
        C1160410gC4.LIZ("ProxySchemaUtil", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("targe url ");
        sb2.append(str2);
        C1160410gC4.LIZ("ProxySchemaUtil", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Uri uri = Uri.parse(str);
            Uri uri2 = Uri.parse(str2);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.scheme(uri2.getScheme());
            builderBuildUpon.authority(uri2.getAuthority());
            builderBuildUpon.path(uri2.getPath());
            Set<String> queryParameterNames = uri2.getQueryParameterNames();
            if (queryParameterNames != null && queryParameterNames.size() > 0) {
                for (String str3 : queryParameterNames) {
                    if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                        String queryParameter = uri2.getQueryParameter(str3);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("add query param : name : ");
                        sb3.append(str3);
                        sb3.append("  value : ");
                        sb3.append(queryParameter);
                        C1160410gC4.LIZ("ProxySchemaUtil", StringBuilderCache.release(sb3));
                        if (!TextUtils.isEmpty(queryParameter)) {
                            builderBuildUpon.appendQueryParameter(str3, queryParameter);
                        }
                    }
                }
                String string = builderBuildUpon.build().toString();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("final url : ");
                sb4.append(string);
                C1160410gC4.LIZ("ProxySchemaUtil", StringBuilderCache.release(sb4));
                return builderBuildUpon.build().toString();
            }
            return builderBuildUpon.build().toString();
        }
        return str2;
    }
}
