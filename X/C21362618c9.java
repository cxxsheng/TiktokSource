package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18c9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21362618c9 {
    public static C21362318c6 LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String tipText = jSONObject.optString("tip_text");
        String subTipText = jSONObject.optString("sub_tip_text");
        String buttonText = jSONObject.optString("button_text");
        String subButtonText = jSONObject.optString("sub_button_text");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("background_image"));
        if (c21342218XhLIZ != null) {
            c21342218XhLIZ.LJII = "key_qcpx_v2_button_background_image";
        } else {
            c21342218XhLIZ = null;
        }
        C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_image"));
        if (c21342218XhLIZ2 != null) {
            c21342218XhLIZ2.LJII = "key_qcpx_v2_button_guide_image";
        } else {
            c21342218XhLIZ2 = null;
        }
        C21342218Xh c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObject.optJSONObject("red_envelope_image"));
        if (c21342218XhLIZ3 != null) {
            c21342218XhLIZ3.LJII = "key_qcpx_v2_button_envelop_image";
        } else {
            c21342218XhLIZ3 = null;
        }
        Intrinsics.checkNotNullExpressionValue(tipText, "tipText");
        Intrinsics.checkNotNullExpressionValue(subTipText, "subTipText");
        Intrinsics.checkNotNullExpressionValue(buttonText, "buttonText");
        Intrinsics.checkNotNullExpressionValue(subButtonText, "subButtonText");
        return new C21362318c6(tipText, subTipText, buttonText, subButtonText, c21342218XhLIZ, c21342218XhLIZ2, c21342218XhLIZ3);
    }
}
