package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.api.back.SearchEventData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0lR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361910lR4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, SearchEventData searchEventData) {
        if (searchEventData == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action_type", str2);
            jSONObject.put("traffic_source", searchEventData.getTrafficSource());
            jSONObject.put("original_source", searchEventData.getOriginalSource());
            jSONObject.put("in_tfs", searchEventData.getInTfs());
            jSONObject.put("in_ogs", searchEventData.getInOgs());
            jSONObject.put("search_id", searchEventData.getSearchId());
            jSONObject.put("raw_query", searchEventData.getRawQuery());
            jSONObject.put("query_id", searchEventData.getQueryId());
            jSONObject.put("search_entrance", searchEventData.getSearchEntrance());
            jSONObject.put("enter_from", searchEventData.getEnterFrom());
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.search.back.SearchBackEventHelper", "com.ss.android.ugc.aweme.search.back.SearchBackEventHelper", "returnEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/api/back/SearchEventData;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.bac4.sea246", "ret1e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
