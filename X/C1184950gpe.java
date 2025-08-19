package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184950gpe {
    public static final Map<String, C1184960gpf> LIZ = new LinkedHashMap();
    public static long LIZIZ;

    public static C1184960gpf LIZIZ(SearchResultParam searchResultParam) {
        if (searchResultParam != null) {
            C1184960gpf c1184960gpf = (C1184960gpf) ((LinkedHashMap) LIZ).get(C1185000gpj.LIZ(searchResultParam));
            if (c1184960gpf == null) {
                return C1185000gpj.LIZ;
            }
            return c1184960gpf;
        }
        return C1185000gpj.LIZ;
    }

    public static void LIZ(int i, SearchResultParam searchResultParam, String str, boolean z, boolean z2) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        C0Y5X.LIZ.getClass();
        jSONObject.put("search_type", C0YEU.LIZ(i));
        if (z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        jSONObject.put("pull_type", str2);
        jSONObject.put("search_keyword", str);
        Intrinsics.checkNotNull(searchResultParam);
        jSONObject.put("search_source_gs", C1020003s3.LIZ(searchResultParam.getEnterMethod(), "guide_search") ? 1 : 0);
        int i2 = 1;
        if (C1179720ghD.LIZIZ(searchResultParam.getFilterOption()) != 1) {
            i2 = 0;
        }
        jSONObject.put("filter_search", i2);
        jSONObject.put("flow_net", z2 ? 1 : 0);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_trigger", jSONObject, "com.ss.android.ugc.aweme.search.monitor.SearchCoreSearchEventTracker", "com.ss.android.ugc.aweme.search.monitor.SearchCoreSearchEventTracker", "sendLogSearchNetworkTrigger", "(IZLjava/lang/String;Lcom/ss/android/ugc/aweme/search/model/SearchResultParam;Z)V", "0");
    }

    public static C1184960gpf LIZJ(final int i, final SearchResultParam searchResultParam, final String keyword, final boolean z, final boolean z2) throws JSONException {
        String strRelease;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - LIZIZ;
        LIZIZ = jCurrentTimeMillis;
        if (j < 500) {
            return null;
        }
        if (searchResultParam == null) {
            return C1185000gpj.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" call search_network_trigger ");
        sb.append(keyword);
        sb.append(" ,   ");
        if (z) {
            strRelease = "0";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("1  ,flow_net");
            sb2.append(z2 ? 1 : 0);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        StringBuilderCache.release(sb);
        if (C0Z27.LIZIZ) {
            LIZ(i, searchResultParam, keyword, z, z2);
        } else {
            Task.callInBackground(new Callable() { // from class: X.0gpk
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    int i2 = i;
                    boolean z3 = z;
                    C1184950gpe.LIZ(i2, searchResultParam, keyword, z3, z2);
                    return Unit.INSTANCE;
                }
            });
        }
        SearchResultParam searchResultParamCopy = searchResultParam.copy();
        Intrinsics.checkNotNullExpressionValue(searchResultParamCopy, "copy(...)");
        C1184960gpf c1184960gpf = new C1184960gpf(searchResultParam);
        c1184960gpf.LIZIZ = jCurrentTimeMillis;
        c1184960gpf.LIZJ = 0L;
        Intrinsics.checkNotNull(searchResultParam);
        c1184960gpf.LJIIIZ = C1020003s3.LIZ(searchResultParam.getEnterMethod(), "guide_search");
        boolean z3 = true;
        if (C1179720ghD.LIZIZ(searchResultParam.getFilterOption()) != 1) {
            z3 = false;
        }
        c1184960gpf.LJIIJ = z3;
        c1184960gpf.LJFF = z;
        c1184960gpf.LJ = keyword;
        c1184960gpf.LJI = z2;
        C0Y5X.LIZ.getClass();
        c1184960gpf.LJIIJJI = C0YEU.LIZ(i);
        LIZ.put(C1185000gpj.LIZ(searchResultParamCopy), c1184960gpf);
        return c1184960gpf;
    }
}
