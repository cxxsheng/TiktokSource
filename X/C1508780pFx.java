package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508780pFx extends AbstractC1508790pFy {
    public static final /* synthetic */ int e = 0;
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> d = C1508910pGA.LIZLLL();

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void handle(IBDXBridgeContext bridgeContext, InterfaceC1508800pFz params, CompletionBlock<InterfaceC1508810pG0> callback) {
        boolean zBooleanValue;
        ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>> concurrentHashMap;
        ConcurrentHashMap<String, C1508740pFt> concurrentHashMap2;
        C1508740pFt c1508740pFt;
        WeakReference<InterfaceC1508950pGE> weakReferenceLIZ;
        InterfaceC1508950pGE interfaceC1508950pGE;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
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
        C1508710pFq.LIZ(this.d, key, domain, containerID, new WeakReference(bridgeContext));
        ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> concurrentHashMap3 = this.d;
        if (concurrentHashMap3 != null && (concurrentHashMap = concurrentHashMap3.get(domain)) != null && (concurrentHashMap2 = concurrentHashMap.get(key)) != null && (c1508740pFt = concurrentHashMap2.get(containerID)) != null && (weakReferenceLIZ = c1508740pFt.LIZ()) != null && (interfaceC1508950pGE = weakReferenceLIZ.get()) != null) {
            C1508910pGA.LJI(key, interfaceC1508950pGE, domain, false, zBooleanValue);
            InterfaceC1508810pG0 interfaceC1508810pG0 = (InterfaceC1508810pG0) XBridgeKTXKt.createXModel(InterfaceC1508810pG0.class);
            interfaceC1508810pG0.setEventName("life_storage_value_update");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1508810pG0, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "no xBridge inner storage callback", null, 4, null);
    }
}
