package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19863112gs extends C19862812gp<C19863112gs> {
    @Override // X.C19862812gp
    public final void LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, LJ(Scene.SCENE_SERVICE));
        jSONObject.put("is_success", LJ("is_success"));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("total_cost", LJ("total_cost"));
        jSONObject2.put("ui_duration", LJ("ui_duration"));
        jSONObject2.put("net_duration", LJ("net_duration"));
        jSONObject2.put("net_entity_duration", LJ("net_entity_duration"));
        jSONObject2.put("net_feed_duration", LJ("net_feed_duration"));
        jSONObject2.put("net_entity_hit_preload", LJ("net_entity_hit_preload"));
        jSONObject2.put("net_feed_hit_preload", LJ("net_feed_hit_preload"));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("from_page", LJ("from_page"));
        jSONObject3.put("channel_id", LJ("channel_id"));
        jSONObject3.put("page_id", LJ("page_id"));
        ApmAgent.monitorEvent("lvideo_page_monitor", jSONObject, jSONObject2, jSONObject3);
        super.LIZIZ();
    }

    public C19863112gs(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }
}
