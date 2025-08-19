package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ata, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281310Ata {
    public static final /* synthetic */ int LIZ = 0;

    public static C281320Atb LIZ(String url) {
        HashMap map;
        Intrinsics.checkNotNullParameter(url, "url");
        if (TextUtils.isEmpty(url)) {
            map = new HashMap();
        } else {
            Uri uri = Uri.parse(url);
            map = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(str);
                if (!TextUtils.isEmpty(queryParameter)) {
                    Intrinsics.checkNotNull(queryParameter);
                    map.put(str, queryParameter);
                }
            }
        }
        Uri.Builder builderClearQuery = Uri.parse(url).buildUpon().clearQuery();
        Intrinsics.checkNotNull(builderClearQuery);
        return new C281320Atb(builderClearQuery, map);
    }
}
