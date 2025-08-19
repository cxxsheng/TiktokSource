package X;

import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.base.runtime.model.XShowLoadingParams;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0owD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1496540owD extends AbstractC1496150ova {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Boolean boolShowLoading;
        InterfaceC811930VmO params = (InterfaceC811930VmO) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new XShowLoadingParams();
        params.getText();
        IContainer iContainerLJ = C1534960pwB.LJ(bridgeContext);
        if (iContainerLJ != null) {
            iContainerLJ.showLoading();
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC812610VnU.class), null, 2, null);
            return;
        }
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
        if (contextProviderFactory != null) {
            IContainer iContainer = (IContainer) contextProviderFactory.provideInstance(IContainer.class);
            if ((iContainer instanceof AnnieXContainer) && iContainer != null) {
                iContainer.showLoading();
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC812610VnU.class), null, 2, null);
                return;
            }
        }
        IHostStyleUIDepend iHostStyleUIDependLJII = C0KVJ.LJII(bridgeContext);
        if (iHostStyleUIDependLJII != null && (boolShowLoading = iHostStyleUIDependLJII.showLoading(bridgeContext)) != null) {
            boolShowLoading.booleanValue();
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC812610VnU.class), null, 2, null);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
    }
}
