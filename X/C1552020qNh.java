package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552020qNh extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1552020qNh(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getCjInfo";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("biometric_params", ProfileManager.VERSION);
        jSONObject2.put("is_jailbreak", "2");
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        jSONObject2.put("cj_sdk", companion.getInstance().getSDKVersion());
        jSONObject2.put("finance_risk", companion.getInstance().getFinanceRisk());
        jSONObject2.put("bio_type", ProfileManager.VERSION);
        jSONObject.put("code", 1);
        jSONObject.put("data", jSONObject2);
        iReturn.onRawSuccess(jSONObject);
    }
}
