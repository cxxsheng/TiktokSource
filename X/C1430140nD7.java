package X;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nD7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430140nD7 {
    public static void LIZ(String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CustomInfo.Builder builder = new CustomInfo.Builder("bdx_anniex_card_props_error");
        builder.setBid("bullet_custom_bid");
        builder.setSample(0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "anniex_card");
        jSONObject.put("error_msg", errorMsg);
        builder.setCategory(jSONObject);
        HybridMultiMonitor.getInstance().customReport(builder.build());
    }
}
