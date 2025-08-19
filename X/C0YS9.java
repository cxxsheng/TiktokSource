package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YS9, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YS9 {
    @JvmStatic
    public static final C0YS8 LIZ(String uriString) {
        HashMap map;
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        if (TextUtils.isEmpty(uriString)) {
            map = new HashMap();
        } else {
            Uri uri = Uri.parse(uriString);
            map = new HashMap();
            HashMap map2 = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter != null && queryParameter.length() != 0) {
                    map2.put(str, queryParameter);
                    if (C0YSA.LIZ.contains(str)) {
                        HashMap map3 = new HashMap();
                        Uri uri2 = Uri.parse(queryParameter);
                        for (String str2 : uri2.getQueryParameterNames()) {
                            String queryParameter2 = uri2.getQueryParameter(str2);
                            if (queryParameter2 != null && queryParameter2.length() != 0) {
                                map3.put(str2, queryParameter2);
                            }
                        }
                        map.put(str, map3);
                    }
                }
            }
            map.put("root", map2);
        }
        Uri.Builder builderClearQuery = Uri.parse(uriString).buildUpon().clearQuery();
        Intrinsics.checkNotNull(builderClearQuery);
        return new C0YS8(builderClearQuery, map);
    }
}
