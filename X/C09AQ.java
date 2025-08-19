package X;

import android.net.Uri;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AQ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AQ {
    public static HashMap LIZ(Uri uri) {
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null && queryParameter.length() != 0) {
                map.put(str, queryParameter);
            }
        }
        return map;
    }

    public static C09AP LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNull(uri);
        HashMap mapLIZ = LIZ(uri);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNull(builderClearQuery);
        return new C09AP(builderClearQuery, mapLIZ);
    }
}
