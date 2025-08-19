package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.search.model.SearchConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167910gOA {
    public static final boolean LIZ(SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(searchEnterParam, "<this>");
        if (searchEnterParam.getEnterSearchFrom() == null) {
            return false;
        }
        if (!Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "search_order_center_feed") && !Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "search_order_center")) {
            return false;
        }
        return true;
    }

    public static final JSONObject LIZJ(SearchEnterParam searchEnterParam) {
        JSONObject jSONObjectOrNull;
        String strOptString;
        JSONObject jSONObjectOrNull2;
        String clientServerExtra = searchEnterParam.getClientServerExtra();
        if (clientServerExtra != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(clientServerExtra)) != null && (strOptString = jSONObjectOrNull.optString("ugc_extra_info")) != null && (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString)) != null) {
            return jSONObjectOrNull2.optJSONObject("track_params");
        }
        return null;
    }

    public static final Map<String, String> LIZIZ(SearchEnterParam searchEnterParam) {
        String mobParamsExtra;
        Intrinsics.checkNotNullParameter(searchEnterParam, "<this>");
        if (searchEnterParam.getMobParamsExtra() != null && (mobParamsExtra = searchEnterParam.getMobParamsExtra()) != null) {
            try {
                Map map = (Map) GsonUtil.getGson().fromJson(mobParamsExtra, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Tt
                }.getType());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (C176300fG.LIZ) {
                            if (entry.getValue() instanceof LinkedTreeMap) {
                                Object key = entry.getKey();
                                String json = GsonUtil.getGson().toJson(entry.getValue());
                                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            }
                        } else {
                            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                            if (TextUtils.equals("locallife_log_params", (CharSequence) entry.getKey()) && (entry.getValue() instanceof LinkedTreeMap)) {
                                Object key2 = entry.getKey();
                                String json2 = GsonUtil.getGson().toJson(entry.getValue());
                                Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                                linkedHashMap.put(key2, json2);
                            }
                        }
                    }
                }
                return linkedHashMap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea215", "gmpexma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final void LIZLLL(Bundle bundle, SearchEnterParam searchEnterParam) {
        SearchConfig searchConfig;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        if (searchEnterParam != null && (searchConfig = searchEnterParam.getSearchConfig()) != null) {
            bundle.putString("search_config", GsonUtil.toJson(searchConfig));
        }
    }
}
