package X;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.container.dialog.BaseDialogFragment;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482220oZ7 extends BaseStatelessMethod<C1482240oZ9, Object> {
    public final HybridDialog a;

    public C1482220oZ7(HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.a = dialogFragment;
    }

    public C1482220oZ7(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        HybridDialog hybridDialog = (HybridDialog) providerFactory.provideInstance(HybridDialog.class);
        if (hybridDialog != null) {
            this.a = hybridDialog;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1482240oZ9 c1482240oZ9, CallContext context) throws JsBridgeException {
        BaseDialogFragment baseDialogFragment;
        BaseDialogFragment baseDialogFragment2;
        C1482240oZ9 params = c1482240oZ9;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        if (Intrinsics.areEqual(strLIZIZ, "webview_popup")) {
            C1482230oZ8 c1482230oZ8LIZ = params.LIZ();
            if (c1482230oZ8LIZ != null) {
                HybridDialog hybridDialog = this.a;
                if ((hybridDialog instanceof BaseDialogFragment) && (baseDialogFragment2 = (BaseDialogFragment) hybridDialog) != null) {
                    baseDialogFragment2.setPropNew(c1482230oZ8LIZ.LIZLLL(), c1482230oZ8LIZ.LJ(), c1482230oZ8LIZ.LIZIZ(), c1482230oZ8LIZ.LIZJ(), c1482230oZ8LIZ.LIZ(), BaseHybridParamVoNew.HybridType.H5);
                }
            }
        } else if (Intrinsics.areEqual(strLIZIZ, "lynxview_popup")) {
            C1482230oZ8 c1482230oZ8LIZ2 = params.LIZ();
            if (c1482230oZ8LIZ2 != null) {
                HybridDialog hybridDialog2 = this.a;
                if ((hybridDialog2 instanceof BaseDialogFragment) && (baseDialogFragment = (BaseDialogFragment) hybridDialog2) != null) {
                    baseDialogFragment.setPropNew(c1482230oZ8LIZ2.LIZLLL(), c1482230oZ8LIZ2.LJ(), c1482230oZ8LIZ2.LIZIZ(), c1482230oZ8LIZ2.LIZJ(), c1482230oZ8LIZ2.LIZ(), BaseHybridParamVoNew.HybridType.LYNX);
                    return null;
                }
            }
        } else {
            terminate();
            return null;
        }
        return null;
    }
}
