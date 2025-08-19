package X;

import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.storage.utils.NativeProviderFactory;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525520KcV extends AbstractC525490KcS {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        boolean z;
        XBaseRuntime xBaseRuntime;
        XBaseRuntime instance;
        IHostExternalStorageDepend iHostExternalStorageDepend;
        InterfaceC525530KcW params = (InterfaceC525530KcW) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        String key = params.getKey();
        Object data = params.getData();
        String biz = params.getBiz();
        if (key.length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The key should not be empty.", null, 4, null);
            return;
        }
        Object xValue = getXValue(data);
        boolean zLIZJ = C525640Kch.LIZJ(NativeProviderFactory.providerNativeStorage(context), biz, key, xValue);
        if (biz != null && biz.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z || !(xValue instanceof String) ? zLIZJ : !(((((xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class)) == null || (iHostExternalStorageDepend = xBaseRuntime.LJIIL) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (iHostExternalStorageDepend = instance.LJIIL) == null)) || !iHostExternalStorageDepend.setStorageValue(key, xValue)) && !zLIZJ)) {
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC525500KcT.class), null, 2, null);
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "Illegal value type", null, 4, null);
        }
    }
}
