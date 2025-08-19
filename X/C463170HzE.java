package X;

import com.bytedance.common.push.BaseJson;
import com.bytedance.user.engagement.common.ability.MonitorAbility;
import com.bytedance.user.engagement.service.SysSuggestionService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463170HzE extends BaseJson {
    public static final C463170HzE a = new C463170HzE();

    public final void LJJ(String str, boolean z, int i, String errorMsg, SysSuggestionService.SuggestionType suggestionType) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z);
        jSONObject.put("code", i);
        if (suggestionType != null) {
            jSONObject.put("suggestion_type", suggestionType.getValue());
        }
        add(jSONObject, "msg", errorMsg);
        if (str == null) {
            str = "default";
        }
        add(jSONObject, "update_event", str);
        MonitorAbility.a.monitorEvent("update_suggestion_device_token_result", jSONObject, null, null);
    }
}
