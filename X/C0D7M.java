package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.ECAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D7M, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D7M extends ECBaseBridgeMethod {
    public final String a = "ecGetAdInfo";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ECAdInfo latestRecommendFeedAdInfo = C2399541Ipp.LIZIZ.getLatestRecommendFeedAdInfo(params.optString("author_id"));
        if (latestRecommendFeedAdInfo == null || (jSONObject = latestRecommendFeedAdInfo.asJSONDescription()) == null) {
            jSONObject = new JSONObject();
        }
        Long lValueOf = Long.valueOf(jSONObject.optLong("cid"));
        if (lValueOf.longValue() > 0) {
            jSONObject.put("creative_id", lValueOf.longValue());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put("data", jSONObject);
        iReturn.onRawSuccess(jSONObject2);
    }
}
