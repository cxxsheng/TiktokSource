package X;

import android.webkit.WebResourceRequest;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529620pnZ {
    public static C1529630pna LIZ(Forest forest, RequestParams requestParams, String str) {
        String strLJIIIIZZ;
        String accessKey;
        ForestConfig config;
        GeckoConfig geckoConfig;
        Map<String, String> requestHeaders;
        String str2 = "";
        if (!requestParams.LJIL) {
            strLJIIIIZZ = "";
        } else {
            WebResourceRequest webResourceRequest = requestParams.LJIILL;
            strLJIIIIZZ = requestParams.LJIIIIZZ();
            if (webResourceRequest instanceof WebResourceRequest) {
                if (webResourceRequest != null && (requestHeaders = webResourceRequest.getRequestHeaders()) != null) {
                    strLJIIIIZZ = requestHeaders.get("user-agent");
                } else {
                    strLJIIIIZZ = null;
                }
            }
        }
        if (!StringsKt__StringsKt.isBlank(str)) {
            accessKey = "";
        } else {
            accessKey = requestParams.getAccessKey();
            if (accessKey.length() == 0 && (forest == null || (config = forest.getConfig()) == null || (geckoConfig = config.getGeckoConfig()) == null || (accessKey = geckoConfig.getAccessKey()) == null)) {
                accessKey = "";
            }
            if (accessKey.length() == 0) {
                return null;
            }
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://gecko.offline.resource/");
            sb.append(accessKey);
            sb.append('/');
            sb.append(requestParams.getChannel());
            sb.append('/');
            sb.append(requestParams.getBundle());
            str = StringBuilderCache.release(sb);
        }
        Set<String> set = requestParams.LJIJJLI;
        if (strLJIIIIZZ != null) {
            str2 = strLJIIIIZZ;
        }
        return LIZIZ(str, str2, set);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1529630pna LIZIZ(java.lang.String r15, java.lang.String r16, java.util.Set r17) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1529620pnZ.LIZIZ(java.lang.String, java.lang.String, java.util.Set):X.0pna");
    }
}
