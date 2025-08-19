package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ad.bridge.api.annotation.AdBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@AdBridge(desc = "获取摇一摇合规状态", group = {65795}, name = "getShakeComplianceParameters", owner = "niuanqi")
/* renamed from: X.0crN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032260crN extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getShakeComplianceParameters";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1032260crN(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("shake_widget", 0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("closeShakeIfNeed", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("closeShakeIfNeed", false));
        jSONObject.put("isComplianceShakeEnabled", false);
        jSONObject.put("stringWithShake", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("stringWithShake", ""));
        iReturn.onSuccess(jSONObject);
    }
}
