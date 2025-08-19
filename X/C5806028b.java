package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5806028b {
    @JvmStatic
    public static final C5805028a LIZ(String uriString) {
        HashMap map;
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        if (TextUtils.isEmpty(uriString)) {
            map = new HashMap();
        } else {
            Uri uri = Uri.parse(uriString);
            map = new HashMap();
            for (String queryName : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(queryName);
                if (!TextUtils.isEmpty(queryParameter)) {
                    Intrinsics.checkNotNullExpressionValue(queryName, "queryName");
                    Intrinsics.checkNotNull(queryParameter);
                    map.put(queryName, queryParameter);
                }
            }
        }
        Uri.Builder uriBuilder = Uri.parse(uriString).buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(uriBuilder, "uriBuilder");
        return new C5805028a(uriBuilder, map);
    }
}
