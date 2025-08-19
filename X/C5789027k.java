package X;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5789027k {
    public static Map LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (uri.isHierarchical()) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
            for (String key : queryParameterNames) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                if (key.length() > 0) {
                    String queryParameter = uri.getQueryParameter(key);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    linkedHashMap.put(key, queryParameter);
                }
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final Uri LIZIZ(Uri uri, String value) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(value, "value");
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter("url", value).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "{\n                uri.bu…ue).build()\n            }");
            return uriBuild;
        }
        if (Intrinsics.areEqual(queryParameter, value)) {
            return uri;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "queryParameterNames");
        for (String str : queryParameterNames) {
            if (Intrinsics.areEqual(str, "url")) {
                builderClearQuery.appendQueryParameter(str, value);
            } else {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        Uri uriBuild2 = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "{\n                val qu…Uri.build()\n            }");
        return uriBuild2;
    }
}
