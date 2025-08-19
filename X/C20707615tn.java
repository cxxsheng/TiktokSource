package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20707615tn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_long_image_render_result", jSONObject, "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "onLongImageRenderResult", "(ILjava/lang/String;)V", "0");
    }
}
