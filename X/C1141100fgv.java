package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141100fgv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String pageName, String cacheKey, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_name", pageName);
        jSONObject.put("cache_key", cacheKey);
        jSONObject.put("is_hit_cache", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ce_lynxview_container_access_monitor", jSONObject, "com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadMonitor", "com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadMonitor", "mobLynxViewAccessMonitor", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LIZIZ(int i, long j, boolean z, String pageName, String cacheKey, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_name", pageName);
        jSONObject.put("cache_key", cacheKey);
        jSONObject.put("status", z ? 1 : 0);
        jSONObject.put("duration", j);
        jSONObject.put("error_code", i);
        jSONObject.put("error_msg", errorMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ce_lynxview_container_load_status", jSONObject, "com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadMonitor", "com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadMonitor", "mobLynxViewPreloadStatus", "(Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;)V", "0");
    }
}
