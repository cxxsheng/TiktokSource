package X;

import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0puC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533730puC {
    public static final C1533730puC LIZ = new C1533730puC();

    public static void LIZIZ(long j, String scene, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, scene);
            if (str != null) {
                jSONObject.put("name", str);
            }
            if (str2 != null) {
                jSONObject.put("source_type", str2);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            iECMonitorService.monitorEvent("livesdk_vmsdk_init_time", jSONObject, jSONObject2, null);
        }
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("init_script_error", str);
        }
        if (str2 != null) {
            jSONObject.put("script_error", str2);
        }
        if (str3 != null) {
            jSONObject.put("script_exce_error", str3);
        }
        if (str4 != null) {
            jSONObject.put(Scene.SCENE_SERVICE, str4);
        }
        if (str5 != null) {
            jSONObject.put("error_info", str5);
        }
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            if (jSONObject.length() <= 0) {
                jSONObject = null;
            }
            iECMonitorService.monitorEvent("livesdk_vmsdk_init_error", null, null, jSONObject);
        }
    }
}
