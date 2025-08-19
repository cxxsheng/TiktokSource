package X;

import android.os.Build;
import com.bytedance.common.push.BaseJson;
import com.bytedance.user.engagement.common.ability.MonitorAbility;
import com.bytedance.user.engagement.service.WidgetService;
import com.bytedance.user.engagement.widget.service.interfaze.IWidgetMonitorService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462880Hyl extends BaseJson implements IWidgetMonitorService {
    public static final C462880Hyl a = new C462880Hyl();

    @Override // com.bytedance.user.engagement.widget.service.interfaze.IWidgetMonitorService
    public void onIconWidgetStatusEvent(IWidgetMonitorService.IconWidgetStatusSource source, WidgetService.IconWidgetAbilityStatus status, Map<String, String> deviceInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", source.name());
        jSONObject.put("device_brand", Build.BRAND);
        add(jSONObject, "status", status.name());
        for (Map.Entry<String, String> entry : deviceInfo.entrySet()) {
            add(jSONObject, entry.getKey(), entry.getValue());
        }
        MonitorAbility.a.monitorEvent("user_engagement_icon_widget_status", jSONObject, null, null);
    }

    public final void LJJ(int i, long j, long j2, String resultMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i);
        for (Map.Entry entry : ((LinkedHashMap) C443000HIp.LIZ()).entrySet()) {
            add(jSONObject, (String) entry.getKey(), (String) entry.getValue());
        }
        add(jSONObject, "msg", resultMsg);
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > 0) {
            add(jSONObject2, "time_cost", jCurrentTimeMillis - j);
        } else {
            add(jSONObject2, "time_cost", -1L);
        }
        if (j2 > 0) {
            add(jSONObject2, "widget_add_time_cost", jCurrentTimeMillis - j2);
        } else {
            add(jSONObject2, "widget_add_time_cost", -1L);
        }
        MonitorAbility.a.monitorEvent("user_engagement_request_add_widget_result", jSONObject, jSONObject2, null);
    }
}
