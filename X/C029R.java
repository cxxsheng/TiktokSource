package X;

import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029R {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enable_js_tabkit_redirect", "enable_native_tabkit_redirect", "tabkit_anchor_url", "tabkit_url_query", "tabkit_schema_query", "tabkit_fallback_url", "tabkit_fallback_url_type", "tabkit_fallback_url_query", "tabkit_fallback_schema_query"});

    public static Map LIZ(Uri uri) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                linkedHashMap.put(str, queryParameter);
            }
        }
        Iterator<String> it = LIZ.iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(it.next());
        }
        return linkedHashMap;
    }
}
