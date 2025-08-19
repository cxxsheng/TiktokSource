package X;

import android.app.Activity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ToastBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500760p31 extends AbstractC1500700p2v {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        int iIntValue;
        Boolean boolShowToast;
        InterfaceC1500750p30 params = (InterfaceC1500750p30) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            callback.onFailure(0, "context not provided in host", (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1500710p2w.class));
            return;
        }
        if (params.getType() == null && params.getIcon() == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "either type or icon should have value", null, 4, null);
            return;
        }
        if (params.getMessage().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "message can not be empty", null, 4, null);
            return;
        }
        Number duration = params.getDuration();
        if (duration != null) {
            iIntValue = duration.intValue();
        } else {
            iIntValue = 3000;
        }
        ToastBuilder toastBuilder = new ToastBuilder(ownerActivity, params.getMessage(), params.getType(), Integer.valueOf(iIntValue), params.getIcon(), params.getCustomIcon());
        IHostStyleUIDepend iHostStyleUIDependLJII = C0KVJ.LJII(bridgeContext);
        if (iHostStyleUIDependLJII != null) {
            boolShowToast = iHostStyleUIDependLJII.showToast(toastBuilder);
        } else {
            boolShowToast = null;
        }
        if (!Intrinsics.areEqual(boolShowToast, Boolean.TRUE)) {
            new C1501490p4C().showToast(toastBuilder);
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1500710p2w.class), null, 2, null);
    }
}
