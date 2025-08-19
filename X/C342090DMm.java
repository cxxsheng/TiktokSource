package X;

import android.view.View;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342090DMm {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(View view, String str) throws JSONException {
        JSONObject jSONObjectAppendEntranceInfo;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("promotion_id", str);
        if (view != null && (jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo(PageFinder.via(view), jSONObject)) != null) {
            return jSONObjectAppendEntranceInfo;
        }
        return jSONObject;
    }
}
