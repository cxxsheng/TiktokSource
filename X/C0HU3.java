package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HU3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HU3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action_type", actionType);
        C12QO.LIZ("hamlet_world_screenshot_floating_flow", jSONObject);
    }
}
