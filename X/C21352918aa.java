package X;

import com.ss.android.ad.splash.core.model.AlphaVideoInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21352918aa {
    public static C21353218ad LIZ(JSONObject jSONObject) {
        boolean z;
        C21353318ae c21353318ae = null;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("render_type");
        int iOptInt2 = jSONObject.optInt("interactive_type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("lynx_resource");
        if (jSONObjectOptJSONObject != null) {
            List listLIZ = C20315614Ul.LIZ(jSONObjectOptJSONObject.optJSONArray("creative_download_url"));
            String templateUrl = jSONObjectOptJSONObject.optString("template_url");
            String rawData = jSONObjectOptJSONObject.optString("creative_raw_data");
            Intrinsics.checkNotNullExpressionValue(templateUrl, "templateUrl");
            Intrinsics.checkNotNullExpressionValue(rawData, "rawData");
            c21353318ae = new C21353318ae(listLIZ, templateUrl, rawData);
        }
        AlphaVideoInfo alphaVideoInfoLIZ = AlphaVideoInfo.Companion.LIZ(jSONObject.optJSONObject("alpha_video"));
        int iOptInt3 = jSONObject.optInt("slide_strategy", 0);
        float fOptDouble = (float) jSONObject.optDouble("slide_distance", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("track_slide_distance", 0.0d);
        AlphaVideoInfo alphaVideoInfoLIZ2 = AlphaVideoInfo.Companion.LIZ(jSONObject.optJSONObject("egg_alpha_video"));
        long jOptLong = jSONObject.optLong("delay_time");
        if (jSONObject.optInt("send_click_immediately") == 1) {
            z = true;
        } else {
            z = false;
        }
        return new C21353218ad(iOptInt, iOptInt2, c21353318ae, alphaVideoInfoLIZ, iOptInt3, fOptDouble, fOptDouble2, alphaVideoInfoLIZ2, jOptLong, z);
    }
}
