package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029G {
    @JvmStatic
    public static final C029F LIZ(String uriString) {
        HashMap map;
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        if (TextUtils.isEmpty(uriString)) {
            map = new HashMap();
        } else {
            Uri uri = Uri.parse(uriString);
            map = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(str);
                if (!TextUtils.isEmpty(queryParameter)) {
                    Intrinsics.checkNotNull(queryParameter);
                    map.put(str, queryParameter);
                }
            }
        }
        Uri.Builder builderClearQuery = Uri.parse(uriString).buildUpon().clearQuery();
        Intrinsics.checkNotNull(builderClearQuery);
        return new C029F(builderClearQuery, map);
    }
}
