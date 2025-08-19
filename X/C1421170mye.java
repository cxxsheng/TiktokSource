package X;

import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421170mye extends BaseStatefulMethod<JSONObject, Object> {
    public final HybridFragment a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1421170mye(HybridFragment hybridFragment) {
        Intrinsics.checkNotNullParameter(hybridFragment, "hybridFragment");
        this.a = hybridFragment;
    }

    public C1421170mye(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        HybridFragment hybridFragment = (HybridFragment) providerFactory.provideInstance(HybridFragment.class);
        if (hybridFragment != null) {
            this.a = hybridFragment;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String title = params.optString(MiPushMessage.KEY_TITLE);
        HybridFragment hybridFragment = this.a;
        if (hybridFragment != null) {
            Intrinsics.checkNotNullExpressionValue(title, "title");
            hybridFragment.setHybridTitle(title);
        }
        finishWithResult(null);
    }
}
