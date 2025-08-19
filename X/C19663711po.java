package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.11po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19663711po {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String str3) {
        C19552811Vb.LJI("dygame_tech_type_detail_widget_error", new String[0], MapsKt__MapsKt.hashMapOf(TuplesKt.to("widget", str), TuplesKt.to("step", str2), TuplesKt.to("error_msg", String.valueOf(str3))));
        IHostMonitorService hostMonitorService = HostProxy.getHostService().getHostMonitorService();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("widget", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("step", str2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("error_msg", String.valueOf(str3));
        hostMonitorService.monitorEvent("dygame_tech_type_detail_widget_error", jSONObject, jSONObject2, jSONObject3);
    }
}
