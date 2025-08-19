package X;

import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0myi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421210myi extends BaseStatelessMethod<JSONObject, Object> {
    public final HybridFragment a;

    public C1421210myi(HybridFragment hybridFragment) {
        Intrinsics.checkNotNullParameter(hybridFragment, "hybridFragment");
        this.a = hybridFragment;
    }

    public C1421210myi(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        HybridFragment hybridFragment = (HybridFragment) providerFactory.provideInstance(HybridFragment.class);
        if (hybridFragment != null) {
            this.a = hybridFragment;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext context) {
        HybridFragment hybridFragment;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("forbid_right_back", "");
        if (Intrinsics.areEqual(strOptString, "0")) {
            HybridFragment hybridFragment2 = this.a;
            if (hybridFragment2 != null) {
                hybridFragment2.setCloseByGesture(true);
            }
        } else if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION) && (hybridFragment = this.a) != null) {
            hybridFragment.setCloseByGesture(false);
        }
        return Unit.INSTANCE;
    }
}
