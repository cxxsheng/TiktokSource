package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.scene.Scene;
import org.json.JSONObject;

/* renamed from: X.0jPH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283920jPH {
    public static void LIZ(JSONObject jSONObject) {
        jSONObject.put("timestamp", System.currentTimeMillis());
        jSONObject.put("crash_time", System.currentTimeMillis());
        jSONObject.put("is_main_process", ApmContext.isMainProcess());
        jSONObject.put("process_name", ApmContext.getCurrentProcessName());
        jSONObject.put("event_type", "battery_trace");
        jSONObject.put(Scene.SCENE_SERVICE, ActivityLifeObserver.getInstance().getTopActivityClassName());
    }
}
