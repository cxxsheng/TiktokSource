package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028M {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "rn_schema", "fallback_url"});

    public static String LIZ(String str, Map map) {
        List<String> secLevelParamsTarget = LIZ;
        Intrinsics.checkNotNullParameter(secLevelParamsTarget, "secLevelParamsTarget");
        if (str == null) {
            return null;
        }
        if (map == null) {
            return str;
        }
        try {
            Uri uri = Uri.parse(LIZJ(str, map));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(\n                i…          }\n            )");
            str = uri.toString();
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.com.ut.sch25", "aporsep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }

    public static String LIZJ(String str, Map map) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Uri uri = Uri.parse(str);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String key : queryParameterNames) {
                if (map.containsKey(key)) {
                    String str2 = (String) map.get(key);
                    if (C028N.LIZ(str2)) {
                        builderClearQuery.appendQueryParameter(key, str2);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        linkedHashSet.add(key);
                    }
                } else {
                    builderClearQuery.appendQueryParameter(key, uri.getQueryParameter(key));
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!linkedHashSet.contains(entry.getKey()) && C028N.LIZ((String) entry.getValue())) {
                builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String string = builderClearQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "schemaBuilder.build().toString()");
        return string;
    }

    public static String LIZIZ(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean z = false;
        if (str2.length() != 0 && str3 != null && str3.length() != 0) {
            int length = str.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (str.charAt(i) == '?') {
                    if (i > 0) {
                        z = true;
                    }
                } else {
                    i++;
                }
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('&');
                sb.append(str2);
                sb.append('=');
                sb.append(str3);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('?');
            sb2.append(str2);
            sb2.append('=');
            sb2.append(str3);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }
}
