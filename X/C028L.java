package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028L {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "rn_schema", "fallback_url"});

    public static String LIZIZ(String str, Map map) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Uri uri = Uri.parse(str);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String key : queryParameterNames) {
                if (map.containsKey(key)) {
                    String str2 = (String) map.get(key);
                    if (StringUtilKt.isNotNullOrEmpty(str2)) {
                        builderClearQuery.appendQueryParameter(key, str2);
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        linkedHashSet.add(key);
                    }
                } else {
                    builderClearQuery.appendQueryParameter(key, uri.getQueryParameter(key));
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!linkedHashSet.contains(entry.getKey()) && StringUtilKt.isNotNullOrEmpty((String) entry.getValue())) {
                builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String string = builderClearQuery.build().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "schemaBuilder.build().toString()");
        return string;
    }

    public static String LIZ(String str, Map map, Map map2, int i) {
        List<String> list;
        String strLIZIZ;
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            map2 = null;
        }
        if ((i & 8) != 0) {
            list = LIZ;
        } else {
            list = null;
        }
        if (str == null) {
            return null;
        }
        if (map == null && map2 == null) {
            return str;
        }
        if (map == null) {
            strLIZIZ = str;
        } else {
            try {
                strLIZIZ = LIZIZ(str, map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com2.ba.uti.sch25", "aporsep", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str;
            }
        }
        Uri uri = Uri.parse(strLIZIZ);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(\n             …          }\n            )");
        if (map2 == null) {
            return uri.toString();
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String str2 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str2);
                if (list.contains(str2)) {
                    if (queryParameter != null) {
                        builderClearQuery.appendQueryParameter(str2, LIZIZ(queryParameter, map2));
                    }
                } else {
                    builderClearQuery.appendQueryParameter(str2, queryParameter);
                }
            }
        }
        return builderClearQuery.build().toString();
    }
}
