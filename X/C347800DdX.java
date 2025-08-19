package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347800DdX extends ECBaseBridgeMethod {
    public final String a = "getCjInfo";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPc
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("biometric_params", ProfileManager.VERSION);
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        jSONObject2.put("is_jailbreak", companion.getInstance().getJailBreak());
        jSONObject2.put("cj_sdk", companion.getInstance().getSDKVersion());
        jSONObject2.put("finance_risk", companion.getInstance().getFinanceRisk());
        jSONObject2.put("bio_type", companion.getInstance().getBioType());
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            jSONObject2.put("installed_union_pay_app", companion.getInstance().isCloudUnionPayInstalled(applicationContext));
        }
        jSONObject.put("code", 1);
        jSONObject.put("data", jSONObject2);
        iReturn.onRawSuccess(jSONObject);
    }
}
