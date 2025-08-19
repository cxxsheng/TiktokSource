package X;

import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ys9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891940Ys9 {
    public static final C0ZHL LIZ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = ((LinkedHashMap) map).get("extra_module_context_card");
        if (!(obj instanceof C0ZHL)) {
            obj = null;
        }
        return (C0ZHL) obj;
    }

    public static final JSONObject LIZIZ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = ((LinkedHashMap) map).get("logData");
        if (!(obj instanceof JSONObject)) {
            obj = null;
        }
        return (JSONObject) obj;
    }

    public static final Integer LIZJ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = ((LinkedHashMap) map).get("position");
        if (!(obj instanceof Integer)) {
            obj = null;
        }
        return (Integer) obj;
    }

    public static final SearchCommonMobParam LIZLLL(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = ((LinkedHashMap) map).get("common_item_mob_param");
        if (!(obj instanceof SearchCommonMobParam)) {
            obj = null;
        }
        return (SearchCommonMobParam) obj;
    }

    public static final SearchResultParam LJ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = ((LinkedHashMap) map).get("search_result_params");
        if (!(obj instanceof SearchResultParam)) {
            obj = null;
        }
        return (SearchResultParam) obj;
    }

    public static final void LJFF(Map<String, Object> map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (jSONObject != null) {
            map.put("logData", jSONObject);
        }
    }

    public static final void LJI(Integer num, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (num != null) {
            map.put("position", num);
        }
    }
}
