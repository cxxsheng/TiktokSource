package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508770pFw extends AbstractC1508790pFy {
    public static final /* synthetic */ int e = 0;
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> d;

    public C1508770pFw() {
        ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMapLIZJ;
        ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
        if (iLifeDataBoardServiceLJIIJ != null) {
            concurrentHashMapLIZJ = iLifeDataBoardServiceLJIIJ.LIZJ();
        } else {
            concurrentHashMapLIZJ = null;
        }
        this.d = concurrentHashMapLIZJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        boolean zBooleanValue;
        ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>> concurrentHashMap;
        ConcurrentHashMap<String, C1508730pFs> concurrentHashMap2;
        C1508730pFs c1508730pFs;
        WeakReference<InterfaceC1509010pGK> weakReference;
        InterfaceC1509010pGK interfaceC1509010pGK;
        InterfaceC1508800pFz params = (InterfaceC1508800pFz) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C1491220ond.LIZ()) {
            new C1508780pFx().handle(bridgeContext, params, callback);
            return;
        }
        String key = params.getKey();
        String domain = params.getDomain();
        if (domain == null) {
            domain = "";
        }
        String containerID = bridgeContext.getContainerID();
        Boolean onlyDiff = params.getOnlyDiff();
        if (onlyDiff != null) {
            zBooleanValue = onlyDiff.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C1508720pFr.LIZ(this.d, key, domain, containerID, new WeakReference(bridgeContext));
        ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMap3 = this.d;
        if (concurrentHashMap3 != null && (concurrentHashMap = concurrentHashMap3.get(domain)) != null && (concurrentHashMap2 = concurrentHashMap.get(key)) != null && (c1508730pFs = concurrentHashMap2.get(containerID)) != null && (weakReference = c1508730pFs.LIZIZ) != null && (interfaceC1509010pGK = weakReference.get()) != null) {
            ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
            if (iLifeDataBoardServiceLJIIJ != null) {
                iLifeDataBoardServiceLJIIJ.LJ(key, interfaceC1509010pGK, domain, false, zBooleanValue);
            }
            InterfaceC1508810pG0 interfaceC1508810pG0 = (InterfaceC1508810pG0) XBridgeKTXKt.createXModel(InterfaceC1508810pG0.class);
            interfaceC1508810pG0.setEventName("life_storage_value_update");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1508810pG0, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "no xBridge inner storage callback", null, 4, null);
    }
}
