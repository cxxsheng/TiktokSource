package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11O6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11O6 {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        Integer numValueOf;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        try {
            JSONObject jSONObject2 = new JSONObject();
            String str = "";
            if (jSONObject == null || (strOptString = jSONObject.optString("game_id")) == null) {
                strOptString = "";
            }
            jSONObject2.putOpt("game_id", strOptString);
            if (jSONObject == null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_model")) == null || (strOptString2 = jSONObjectOptJSONObject2.optString("name")) == null) {
                strOptString2 = "";
            }
            jSONObject2.putOpt("game_name", strOptString2);
            if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("download_model")) == null || (strOptString3 = jSONObjectOptJSONObject.optString("pkg_name")) == null) {
                strOptString3 = "";
            }
            jSONObject2.putOpt(Constants.PACKAGE_NAME, strOptString3);
            if (jSONObject == null || (strOptString4 = jSONObject.optString("anchor_id")) == null) {
                strOptString4 = "";
            }
            jSONObject2.putOpt("anchor_id", strOptString4);
            if (jSONObject == null || (strOptString5 = jSONObject.optString("room_id")) == null) {
                strOptString5 = "";
            }
            jSONObject2.putOpt("room_id", strOptString5);
            Integer numValueOf2 = null;
            if (jSONObject == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(jSONObject.optInt(Scene.SCENE_SERVICE));
            }
            jSONObject2.putOpt(Scene.SCENE_SERVICE, numValueOf);
            if (jSONObject == null || (strOptString6 = jSONObject.optString("video_id")) == null) {
                strOptString6 = "";
            }
            jSONObject2.putOpt("video_id", strOptString6);
            if (jSONObject != null) {
                numValueOf2 = Integer.valueOf(jSONObject.optInt("biz_type"));
            }
            jSONObject2.putOpt("biz_type", numValueOf2);
            jSONObject2.putOpt("enter_from", "auto_download");
            if (jSONObject == null || (strOptString7 = jSONObject.optString("reserve_id")) == null) {
                strOptString7 = "";
            }
            jSONObject2.putOpt("reserve_id", strOptString7);
            if (jSONObject != null && (strOptString8 = jSONObject.optString("promote_instance_id")) != null) {
                str = strOptString8;
            }
            jSONObject2.putOpt("promote_instance_id", str);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ws.ut.GameOrderDownloadStatusReportHelper", "grdowstap", "java/lang/Exception", ProfileManager.VERSION);
            C11MV.LIZIZ("e = " + e);
            return new JSONObject();
        }
    }
}
