package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18dN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21370218dN {
    public static C21368618d7 LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_image"));
        String guideTitle = jSONObject.optString("guide_title");
        String guideDesc = jSONObject.optString("guide_desc");
        Intrinsics.checkNotNullExpressionValue(guideTitle, "guideTitle");
        Intrinsics.checkNotNullExpressionValue(guideDesc, "guideDesc");
        return new C21368618d7(c21342218XhLIZ, guideTitle, guideDesc);
    }
}
