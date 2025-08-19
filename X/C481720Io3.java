package X;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpplatform.helper.BdpLogHelper;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Io3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481720Io3 {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final void LIZ() {
        if (!TextUtils.isEmpty(this.LIZ)) {
            ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).sendEventV3(this.LIZ, this.LIZIZ);
        }
    }

    public final void LIZIZ(Object obj, String str) {
        if (obj != null) {
            try {
                this.LIZIZ.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.ev.bdp39", "kv", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public C481720Io3(String str, SchemaInfo schemaInfo) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        this.LIZIZ = jSONObject;
        this.LIZ = str;
        if (schemaInfo != null) {
            try {
                jSONObject.put("mp_id", schemaInfo.getAppId());
                jSONObject.put("tech_type", schemaInfo.getTechType());
                jSONObject.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
                jSONObject.put("launch_from", schemaInfo.getLaunchFrom());
                if ("microgame".equals(schemaInfo.getHost().getValue())) {
                    str2 = "micro_game";
                } else {
                    str2 = "micro_app";
                }
                jSONObject.put("_param_for_special", str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.ev.bdp39", "acomp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogHelper.LIZ("BdpPlatformEvent", e.getMessage());
            }
        }
    }
}
