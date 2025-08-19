package X;

import com.bytedance.common.push.BaseJson;
import com.bytedance.user.engagement.common.ability.MonitorAbility;
import com.bytedance.user.engagement.hw.search.donate.model.DonationType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463420Hzd extends BaseJson {
    public static final C463420Hzd a = new C463420Hzd();

    public final void LJJ(String result, DonationType donationType, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(donationType, "donationType");
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "result", result);
        add(jSONObject, "donation_type", donationType.name());
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "time_cost", j);
        MonitorAbility.a.monitorEvent("user_engagement_hw_search_api_invoke_result", jSONObject, jSONObject2, null);
    }

    public final void LJJI(int i, long j, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i);
        add(jSONObject, "msg", msg);
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "time_cost", j);
        MonitorAbility.a.monitorEvent("user_engagement_hw_search_service_connect_result", jSONObject, jSONObject2, null);
    }

    public final void LJJIII(String msg, int i, long j, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("result", i);
        add(jSONObject2, "msg", msg);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        add(jSONObject, "time_cost", j);
        MonitorAbility.a.monitorEvent("user_engagement_hw_search_insert_db_result", jSONObject2, jSONObject, null);
    }

    public final void LJJII(int i, long j, long j2, String msg, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("result", i);
        add(jSONObject2, "msg", msg);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        add(jSONObject, "time_cost", j);
        add(jSONObject, "db_search_item_cnt", j2);
        MonitorAbility.a.monitorEvent("user_engagement_hw_search_expired_data_delete_result", jSONObject2, jSONObject, null);
    }
}
