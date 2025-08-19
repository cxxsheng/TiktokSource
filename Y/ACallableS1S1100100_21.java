package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ACallableS1S1100100_21 implements Callable {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS1S1100100_21 aCallableS1S1100100_21) {
        FollowStatisticsServiceImpl.LJJI().LJIL(((p) aCallableS1S1100100_21.l1).LIZ, aCallableS1S1100100_21.j2, aCallableS1S1100100_21.s0);
        return null;
    }

    public static final Object call$0(ACallableS1S1100100_21 aCallableS1S1100100_21) throws JSONException {
        String asString;
        Object obj;
        Long lValueOf;
        String asString2;
        JsonObject jsonObject;
        JsonElement jsonElement;
        String asString3;
        JsonObject jsonObject2;
        JsonElement jsonElement2;
        Map<String, Object> map;
        JsonObject jsonObject3;
        JsonElement jsonElement3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("no_cover_duration", aCallableS1S1100100_21.j2);
            SearchResultShowEvent searchResultShowEvent = (SearchResultShowEvent) aCallableS1S1100100_21.l1;
            String str = "";
            if (searchResultShowEvent == null || (jsonObject3 = searchResultShowEvent.LJJLIIIJ) == null || (jsonElement3 = jsonObject3.get("fspmc")) == null || (asString = jsonElement3.getAsString()) == null) {
                asString = "";
            }
            jSONObject.put("fspmc", asString);
            SearchResultShowEvent searchResultShowEvent2 = (SearchResultShowEvent) aCallableS1S1100100_21.l1;
            if (searchResultShowEvent2 == null || (map = searchResultShowEvent2.LJLLLLLL) == null || (obj = ((LinkedHashMap) map).get("no_cover_delta_height")) == null) {
                obj = "";
            }
            jSONObject.put("no_cover_delta_height", obj);
            SearchResultShowEvent searchResultShowEvent3 = (SearchResultShowEvent) aCallableS1S1100100_21.l1;
            Long lValueOf2 = null;
            if (searchResultShowEvent3 != null) {
                lValueOf = Long.valueOf(searchResultShowEvent3.LJJIZ);
            } else {
                lValueOf = null;
            }
            jSONObject.put("chunk_forecast_draw_end", lValueOf);
            SearchResultShowEvent searchResultShowEvent4 = (SearchResultShowEvent) aCallableS1S1100100_21.l1;
            if (searchResultShowEvent4 != null) {
                lValueOf2 = Long.valueOf(searchResultShowEvent4.LJJJ);
            }
            jSONObject.put("chunk_patch_render_end", lValueOf2);
            SearchResultShowEvent searchResultShowEvent5 = (SearchResultShowEvent) aCallableS1S1100100_21.l1;
            if (searchResultShowEvent5 == null || (jsonObject2 = searchResultShowEvent5.LJJLIIIJ) == null || (jsonElement2 = jsonObject2.get("ack_type")) == null || (asString2 = jsonElement2.getAsString()) == null) {
                asString2 = "";
            }
            jSONObject.put("ack_type", asString2);
            jSONObject.put("log_id", aCallableS1S1100100_21.s0);
            SearchResultShowEvent searchResultShowEvent6 = (SearchResultShowEvent) aCallableS1S1100100_21.l1;
            if (searchResultShowEvent6 != null && (jsonObject = searchResultShowEvent6.LJJLIIIJ) != null && (jsonElement = jsonObject.get("first_screen_card_type_ids_info")) != null && (asString3 = jsonElement.getAsString()) != null) {
                str = asString3;
            }
            jSONObject.put("first_screen_card_type_ids_info", str);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("no_cover_duration", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.ExactlyHeightMobHelper", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.ExactlyHeightMobHelper$mobNoCoverDuration$1", "call", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.mob.ExactlyHeightMobHelper$mobNoCoverDuration$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public ACallableS1S1100100_21(long j, Object obj, String str, int i) {
        this.$t = i;
        this.j2 = j;
        this.l1 = obj;
        this.s0 = str;
    }
}
