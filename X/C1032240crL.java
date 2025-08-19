package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.ad.bridge.api.annotation.AdBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@AdBridge(desc = "设置摇一摇合规状态", group = {65795}, name = "setShakeComplianceParameters", owner = "niuanqi")
/* renamed from: X.0crL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032240crL extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "setShakeComplianceParameters";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1032240crL(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Keva repo = Keva.getRepo("shake_widget");
        boolean z = JSONObjectProtectorUtils.getBoolean(params, "closeShakeIfNeed");
        if (repo != null) {
            repo.storeBoolean("closeShakeIfNeed", z);
            repo.storeLong("splash_shake_switch_time", System.currentTimeMillis());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", 1);
        iReturn.onSuccess(jSONObject);
    }
}
