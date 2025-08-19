package X;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.container.dialog.BaseDialogFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426740n7d extends BaseStatelessMethod<JSONObject, Object> {
    public final HybridDialog a;

    public C1426740n7d(HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.a = dialogFragment;
    }

    public C1426740n7d(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        HybridDialog hybridDialog = (HybridDialog) providerFactory.provideInstance(HybridDialog.class);
        if (hybridDialog != null) {
            this.a = hybridDialog;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("args");
        int iOptInt = 0;
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("pull_down_height", 0);
        }
        HybridDialog hybridDialog = this.a;
        if ((hybridDialog instanceof BaseDialogFragment) && hybridDialog != null) {
            hybridDialog.setPullDownHeight(iOptInt);
        }
        return null;
    }
}
