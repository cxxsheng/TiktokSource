package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18RP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RP {
    public static final Map<String, C18RO> LIZ = new LinkedHashMap();

    public static C18RO LIZ(String str) {
        if (str != null) {
            C18RO c18ro = (C18RO) ((LinkedHashMap) LIZ).get(str);
            if (c18ro == null) {
                return C18RN.LIZ;
            }
            return c18ro;
        }
        return C18RN.LIZ;
    }

    public static void LIZIZ(String str, String str2, String searchType) throws JSONException {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            C18RO c18ro = C18RN.LIZ;
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_type", searchType);
        jSONObject.put("pull_type", "0");
        jSONObject.put("search_keyword", str2);
        jSONObject.put("search_source_gs", 0);
        jSONObject.put("filter_search", 0);
        jSONObject.put("flow_net", 0);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_trigger", jSONObject, "com.ss.android.ugc.aweme.challenge.recommend.SearchCoreEventTracker", "com.ss.android.ugc.aweme.challenge.recommend.SearchCoreEventTracker", "start", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ss/android/ugc/aweme/challenge/recommend/SearchNetworkRespEvent;", "0");
        C18RO c18ro2 = new C18RO(str, searchType);
        c18ro2.LIZJ = jCurrentTimeMillis;
        c18ro2.LIZLLL = 0L;
        c18ro2.LJIIIZ = str2;
        LIZ.put(str, c18ro2);
    }
}
