package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* renamed from: X.0NDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594620NDt {
    public String LIZ = "";

    public final void LIZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("router_params", this.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_mall_null_from", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.event.EnterFromMonitorEvent", "com.ss.android.ugc.aweme.commerce.sdk.mall.event.EnterFromMonitorEvent", "report", "()V", "0");
    }
}
