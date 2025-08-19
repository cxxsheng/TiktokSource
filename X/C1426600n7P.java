package X;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n7P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426600n7P extends BaseStatelessMethod<C1426610n7Q, Object> {
    public final HybridDialog a;

    public C1426600n7P(HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.a = dialogFragment;
    }

    public C1426600n7P(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        HybridDialog hybridDialog = (HybridDialog) providerFactory.provideInstance(HybridDialog.class);
        if (hybridDialog != null) {
            this.a = hybridDialog;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1426610n7Q c1426610n7Q, CallContext context) {
        C1426610n7Q params = c1426610n7Q;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        HybridDialog hybridDialog = this.a;
        if (hybridDialog != null) {
            boolean z = true;
            if (params.LIZ() != 1) {
                z = false;
            }
            hybridDialog.setPullDownClose(z);
            return null;
        }
        return null;
    }
}
