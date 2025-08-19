package X;

import android.app.Activity;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525730Kcq extends AbstractC525750Kcs {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        boolean z;
        Boolean boolValueOf;
        InterfaceC525740Kcr params = (InterfaceC525740Kcr) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", bridgeContext.getContainerID());
        loggerContext.pushStage("callId", bridgeContext.getCallId());
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        String key = params.getKey();
        String biz = params.getBiz();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("BridgeParam", "x.removeStorageItem param", MapsKt__MapsKt.mapOf(TuplesKt.to("key", key), TuplesKt.to("biz", biz)), loggerContext);
        if (key != null && key.length() != 0) {
            if (biz != null && biz.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                IHostExternalStorageDepend iHostExternalStorageDependLIZIZ = C0KVJ.LIZIZ();
                if (iHostExternalStorageDependLIZIZ != null) {
                    boolValueOf = Boolean.valueOf(iHostExternalStorageDependLIZIZ.removeStorageValue(key));
                } else {
                    boolValueOf = null;
                }
                hybridLogger.i("BridgeResult", "x.removeStorageItem removeHostDepend data", MapsKt__MapsKt.mapOf(TuplesKt.to("key", key), TuplesKt.to("result", boolValueOf)), loggerContext);
            }
            boolean zLIZ = C525710Kco.LIZ(NativeProviderFactory.providerNativeStorage(ownerActivity), biz, key);
            hybridLogger.i("BridgeResult", "x.removeStorageItem data", MapsKt__MapsKt.mapOf(TuplesKt.to("key", key), TuplesKt.to("result", Boolean.valueOf(zLIZ))), loggerContext);
            if (zLIZ) {
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC525760Kct.class), null, 2, null);
                return;
            } else {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 2, "Key is not found in certain storage", null, 4, null);
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "", null, 4, null);
    }
}
