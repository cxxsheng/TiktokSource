package X;

import com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507610pE4 {
    public String LIZ;
    public Map<String, ? extends Object> LIZIZ;
    public final Set<? extends PiaMethod<JSONObject, Object>> LIZJ;

    public C1507610pE4(Map globalProps, final String bid) {
        Map<String, IDLXBridgeMethod> mapProviderMethod;
        final IDLXBridgeMethod iDLXBridgeMethod;
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = "";
        this.LIZIZ = globalProps;
        HashSet hashSet = new HashSet();
        IAnnieXPiaMethodProvider iAnnieXPiaMethodProvider = (IAnnieXPiaMethodProvider) ServiceCenter.Companion.instance().get(bid, IAnnieXPiaMethodProvider.class);
        if (iAnnieXPiaMethodProvider != null) {
            mapProviderMethod = iAnnieXPiaMethodProvider.providerMethod(bid);
        } else {
            mapProviderMethod = null;
        }
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("x.getAppInfo", "x.getAPIParams", "x.getUserInfo", "x.getSettings", "x.setStorageItem", "x.getStorageItem", "x.getStorageInfo", "x.removeStorageItem", "x.reportAppLog", "x.reportMonitorLog", "x.reportALog", "x.request", "x.subscribeEvent", "x.unsubscribeEvent", "x.publishEvent");
        if (Intrinsics.areEqual(bid, "webcast")) {
            listMutableListOf.add("fetch");
        }
        for (final String str : listMutableListOf) {
            if (mapProviderMethod != null && (iDLXBridgeMethod = mapProviderMethod.get(str)) != null) {
                hashSet.add(new PiaMethod(str, new C1G1G() { // from class: X.0pE5
                    @Override // X.C1G1G
                    public final Object create() {
                        return new C1508380pFJ(bid, str, iDLXBridgeMethod);
                    }

                    @Override // X.C1G1G
                    public final Object create(Object obj) {
                        return create();
                    }
                }));
            }
        }
        this.LIZJ = hashSet;
    }
}
