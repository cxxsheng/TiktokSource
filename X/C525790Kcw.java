package X;

import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.storage.utils.NativeProviderFactory;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525790Kcw extends AbstractC525780Kcv {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC525800Kcx params = (InterfaceC525800Kcx) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        String key = params.getKey();
        String biz = params.getBiz();
        if (key != null && key.length() != 0) {
            if (C525640Kch.LIZIZ(NativeProviderFactory.providerNativeStorage(context), biz, key)) {
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC525810Kcy.class), null, 2, null);
                return;
            } else {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 2, "Key is not found in certain storage", null, 4, null);
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "", null, 4, null);
    }
}
