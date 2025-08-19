package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0orp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1493820orp extends AbstractC1493850ors {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostStyleUIDepend iHostStyleUIDepend;
        Boolean boolShowLoading;
        InterfaceC1493830orq params = (InterfaceC1493830orq) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        params.getText();
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (((xBaseRuntime != null && (iHostStyleUIDepend = xBaseRuntime.LJFF) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostStyleUIDepend = instance.LJFF) != null)) && (boolShowLoading = iHostStyleUIDepend.showLoading(getContextProviderFactory())) != null) {
            boolShowLoading.booleanValue();
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1493840orr.class), null, 2, null);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
    }
}
