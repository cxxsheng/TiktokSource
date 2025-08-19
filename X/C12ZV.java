package X;

import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12ZV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZV {
    public static void LIZ(String event, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", 1);
        jSONObject2.put("tag", "dolphin_sdk");
        jSONObject2.put("category", "umeng");
        jSONObject2.put("ad_extra_data", jSONObject);
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        IAdEventDepend iAdEventDepend = (IAdEventDepend) companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            iAdEventDepend.onEventV3(event, jSONObject);
        }
        IAdEventDepend iAdEventDepend2 = (IAdEventDepend) companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend2 != null) {
            iAdEventDepend2.onEventV3(event, jSONObject2);
        }
    }
}
