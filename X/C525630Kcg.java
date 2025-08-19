package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0Kcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525630Kcg extends AbstractC525590Kcc {
    public final String d = "x.getStorageItem";
    public LoggerContext e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Context application;
        boolean z;
        Object storageItem;
        int i;
        InterfaceC525620Kcf params = (InterfaceC525620Kcf) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String key = params.getKey();
        String biz = params.getBiz();
        View engineView = bridgeContext.getEngineView();
        if (engineView == null || (application = engineView.getContext()) == null) {
            application = BulletEnv.Companion.getInstance().getApplication();
        }
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", bridgeContext.getContainerID());
        loggerContext.pushStage("callId", bridgeContext.getCallId());
        this.e = loggerContext;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("BridgeParam", "x.getStorageItem param", MapsKt__MapsKt.mapOf(TuplesKt.to("key", key), TuplesKt.to("biz", biz), TuplesKt.to("context", application)), this.e);
        if (application == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        if (key.length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "", null, 4, null);
            return;
        }
        if (biz != null && biz.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNull(biz);
            String containerID = bridgeContext.getContainerID();
            INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(application);
            String str = this.d;
            Intrinsics.checkNotNullParameter(iNativeStorageProviderNativeStorage, "<this>");
            if (biz != null && biz.length() != 0 && (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn)) {
                Intrinsics.checkNotNull(biz);
                storageItem = ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZ(biz, key, str, containerID);
            } else {
                storageItem = iNativeStorageProviderNativeStorage.getStorageItem(key, str, containerID);
            }
            hybridLogger.i("BridgeProcessing", "x.getStorageItem biz StorageValue", MapsKt__MapsKt.mapOf(TuplesKt.to("key", key), TuplesKt.to("biz", biz), TuplesKt.to("result", storageItem)), this.e);
            i = 2;
        } else {
            storageItem = NativeProviderFactory.providerNativeStorage(application).getStorageItem(key, this.d, bridgeContext.getContainerID());
            hybridLogger.i("BridgeProcessing", "x.getStorageItem StorageValue", MapsKt__MapsKt.mapOf(TuplesKt.to("key", key), TuplesKt.to("result", storageItem)), this.e);
            if (storageItem == null) {
                IHostExternalStorageDepend iHostExternalStorageDependLIZIZ = C0KVJ.LIZIZ();
                if (iHostExternalStorageDependLIZIZ != null) {
                    storageItem = iHostExternalStorageDependLIZIZ.readStorageValue(key);
                    i = 2;
                } else {
                    i = 2;
                    storageItem = null;
                }
                Pair[] pairArr = new Pair[i];
                pairArr[0] = TuplesKt.to("key", key);
                pairArr[1] = TuplesKt.to("result", storageItem);
                hybridLogger.i("BridgeProcessing", "x.getStorageItem hostDepend StorageValue", MapsKt__MapsKt.mapOf(pairArr), this.e);
            } else {
                i = 2;
            }
        }
        Pair[] pairArr2 = new Pair[i];
        pairArr2[0] = TuplesKt.to("key", key);
        pairArr2[1] = TuplesKt.to("storageValue", storageItem);
        hybridLogger.i("BridgeResult", "x.getStorageItem storageValue", MapsKt__MapsKt.mapOf(pairArr2), this.e);
        if (storageItem == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Key not found in certain storage", null, 4, null);
            return;
        }
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC525600Kcd.class));
        ((InterfaceC525600Kcd) xBaseModelCreateXModel).setData(XBridgeKTXKt.assignX(storageItem));
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }
}
