package X;

import com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.sdk.xbridge.cn.network.XRequestMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534850KrY extends BaseBulletService implements IAnnieXPiaMethodProvider {
    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider
    public final Map<String, IDLXBridgeMethod> providerPreHandleMethod(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("x.getAppInfo", new C19CV());
        linkedHashMap.put("x.getAPIParams", new C529090KiG());
        linkedHashMap.put("x.getUserInfo", new C529140KiL());
        return linkedHashMap;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider
    public final Map<String, IDLXBridgeMethod> providerMethod(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("x.getAppInfo", new C19CV());
        linkedHashMap.put("x.getAPIParams", new C529090KiG());
        linkedHashMap.put("x.getUserInfo", new C529140KiL());
        linkedHashMap.put("x.getSettings", new C02Y2());
        linkedHashMap.put("x.setStorageItem", new C525650Kci());
        linkedHashMap.put("x.getStorageItem", new C525630Kcg());
        linkedHashMap.put("x.getStorageInfo", new C0KBI());
        linkedHashMap.put("x.removeStorageItem", new C525730Kcq());
        linkedHashMap.put("x.reportAppLog", new C534060KqH());
        linkedHashMap.put("x.reportMonitorLog", new C531230Kli());
        linkedHashMap.put("x.reportALog", new C1503100p6n());
        linkedHashMap.put("x.request", new XRequestMethod());
        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
        linkedHashMap.put("x.subscribeEvent", iDLBridgeTransformer.xbridge2ToXBridge3(new C531290Klo()));
        linkedHashMap.put("x.unsubscribeEvent", iDLBridgeTransformer.xbridge2ToXBridge3(new C531360Klv()));
        linkedHashMap.put("x.publishEvent", iDLBridgeTransformer.xbridge2ToXBridge3(new C534560Kr5()));
        return linkedHashMap;
    }
}
