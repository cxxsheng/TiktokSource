package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pDk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507410pDk {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            if (Intrinsics.areEqual("microgame", uri.getHost())) {
                String queryParameter = uri.getQueryParameter("query");
                LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                if (loaderUtil.isNotNullOrEmpty(queryParameter)) {
                    String strOptString = new JSONObject(queryParameter).optString("interactive_url");
                    if (loaderUtil.isNotNullOrEmpty(strOptString)) {
                        Uri uri2 = Uri.parse(strOptString);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(realUrl)");
                        return uri2;
                    }
                }
                String queryParameter2 = uri.getQueryParameter("bdp_log");
                if (loaderUtil.isNotNullOrEmpty(queryParameter2)) {
                    String strOptString2 = new JSONObject(queryParameter2).optString("interactive_url");
                    if (loaderUtil.isNotNullOrEmpty(strOptString2)) {
                        Uri uri3 = Uri.parse(strOptString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(realUrl)");
                        return uri3;
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.int1.gam.sc.int127", "gint9rea1sc", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getInteractiveRealSchema error:");
            sb.append(e.getMessage());
            C1501000p3P.LJFF("interactive_router", StringBuilderCache.release(sb), null);
        }
        return uri;
    }
}
