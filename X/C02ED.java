package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.02ED, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ED {
    public static Uri LIZ(Uri uri) {
        String queryParameter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHotOrColdUri() called with: originUri = [");
        sb.append(uri);
        sb.append("]");
        Log.d("deeplink test", StringBuilderCache.release(sb));
        if (uri != null && TextUtils.equals(uri.getHost(), "push_universe")) {
            if (AppMonitor.INSTANCE.isAppHot()) {
                queryParameter = uri.getQueryParameter("hot_schema");
            } else {
                queryParameter = uri.getQueryParameter("cold_schema");
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
            for (String str : uri.getQueryParameterNames()) {
                if (!TextUtils.equals(str, "hot_schema") && !TextUtils.equals(str, "cold_schema")) {
                    builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
                }
            }
            return builderBuildUpon.build();
        }
        return uri;
    }
}
