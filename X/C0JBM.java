package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.scene.Scene;
import org.json.JSONObject;

/* renamed from: X.0JBM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JBM {
    public static void LIZIZ(BdpAppContext bdpAppContext, boolean z) {
        String str;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_collect_guide_click_result", bdpAppContext, null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        c473260IaPLIZ.LIZ.kv("result_type", str);
        c473260IaPLIZ.LIZ();
    }

    public static void LIZ(boolean z, String str, String str2, JSONObject jSONObject) {
        String str3;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_collect_guide_popup_close", null, null, null);
        if (z) {
            str3 = "never_mind";
        } else {
            str3 = "iknow";
        }
        c473260IaPLIZ.LIZ.kv("result_type", str3);
        c473260IaPLIZ.LIZ.kv("source", str);
        c473260IaPLIZ.LIZ.kv("mp_id", str2);
        c473260IaPLIZ.LIZ.kv("entrance_form", jSONObject.opt("entrance_form"));
        c473260IaPLIZ.LIZ.kv("enter_from_merge", jSONObject.opt("enter_from_merge"));
        c473260IaPLIZ.LIZ.kv("enter_position", jSONObject.opt("enter_position"));
        c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, jSONObject.opt(Scene.SCENE_SERVICE));
        c473260IaPLIZ.LIZ.kv("launch_from", jSONObject.opt("launch_from"));
        c473260IaPLIZ.LIZ.kv("location", jSONObject.opt("location"));
        c473260IaPLIZ.LIZ();
    }
}
