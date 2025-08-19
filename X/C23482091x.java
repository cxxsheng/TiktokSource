package X;

import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import org.json.JSONObject;

/* renamed from: X.091x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23482091x {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, JSONObject jSONObject) {
        jSONObject.put("position_name", "mid_fullscreen");
        CastSourceUIManager.INSTANCE.sendCastSDKLog(str, jSONObject);
    }
}
