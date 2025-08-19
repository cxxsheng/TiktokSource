package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025210cg0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        HashMap map = new HashMap();
        map.put("enter_from", str);
        map.put("event_type", "reach_nothing");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_reach_end", map, "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics", "mobLoadMoreEmpty", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(Boolean bool, boolean z) throws JSONException {
        String str = null;
        if (bool != null) {
            bool.booleanValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_empty", bool.booleanValue());
            ApmAgent.monitorEvent("familiar_empty_recommend_card", jSONObject, null, null);
        }
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        String str2 = ProfileManager.VERSION;
        if (zAreEqual) {
            str = "0";
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            str = ProfileManager.VERSION;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
        if (!z) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str2);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("has_content", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("page_follow_card_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics", "mobRecommendFriendsView", "(ZLjava/lang/Boolean;)V", "0");
    }
}
