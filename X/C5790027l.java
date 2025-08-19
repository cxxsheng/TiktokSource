package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.027l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5790027l {
    @JvmStatic
    public static final Map<String, String> LIZ(Uri uri) {
        String encodedQuery;
        String str;
        HashMap map = new HashMap();
        if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                StringBuilder sb = new StringBuilder();
                if (listSplit$default.size() > 1) {
                    str = (String) listSplit$default.get(0);
                    sb.append((String) listSplit$default.get(1));
                    if (listSplit$default.size() > 2) {
                        int size = listSplit$default.size();
                        for (int i = 2; i < size; i++) {
                            sb.append("=");
                            sb.append((String) listSplit$default.get(i));
                        }
                    }
                } else {
                    str = "";
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, Uri.decode(sb.toString()));
                }
            }
        }
        return map;
    }

    @JvmStatic
    public static final Uri LIZIZ(Uri uri, String key, String value) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter == null) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter(key, value).build();
            Intrinsics.checkNotNull(uriBuild);
            return uriBuild;
        }
        if (Intrinsics.areEqual(queryParameter, value)) {
            return uri;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str : queryParameterNames) {
            if (Intrinsics.areEqual(str, key)) {
                builderClearQuery.appendQueryParameter(str, value);
            } else {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        Uri uriBuild2 = builderClearQuery.build();
        Intrinsics.checkNotNull(uriBuild2);
        return uriBuild2;
    }
}
