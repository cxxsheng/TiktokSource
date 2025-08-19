package X;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421560mzH extends BaseStatelessMethod<C1421550mzG, Object> {
    public final HybridDialog a;

    public C1421560mzH(HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.a = dialogFragment;
    }

    public C1421560mzH(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        HybridDialog hybridDialog = (HybridDialog) providerFactory.provideInstance(HybridDialog.class);
        if (hybridDialog != null) {
            this.a = hybridDialog;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1421550mzG c1421550mzG, CallContext context) {
        boolean z;
        boolean z2;
        C1421550mzG params = c1421550mzG;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        HybridDialog hybridDialog = this.a;
        boolean z3 = false;
        if (hybridDialog != null) {
            if (params.LIZIZ() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            hybridDialog.setEnableToHalf(z2);
        }
        HybridDialog hybridDialog2 = this.a;
        if (hybridDialog2 != null) {
            if (params.LIZ() == 1) {
                z = true;
            } else {
                z = false;
            }
            hybridDialog2.setEnableToFull(z);
        }
        HybridDialog hybridDialog3 = this.a;
        if (hybridDialog3 != null) {
            if (params.LIZJ() == 1) {
                z3 = true;
            }
            hybridDialog3.setShowTopClose(z3);
            return null;
        }
        return null;
    }
}
