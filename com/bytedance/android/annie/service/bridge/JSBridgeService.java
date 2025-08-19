package com.bytedance.android.annie.service.bridge;

import X.C1429170nBY;
import X.InterfaceC1421980mzx;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.xbridge.mix.StateMethodFinder;
import com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class JSBridgeService implements InterfaceC1421980mzx {
    public static final JSBridgeService INSTANCE = new JSBridgeService();
    public static final Collection<WeakReference<JSBridgeManager>> LIZ = new CopyOnWriteArraySet();
    public static final Collection<BaseJSBridgeMethodFactory> LIZIZ = new CopyOnWriteArraySet();

    public static void LLIIZ(JSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        ((CopyOnWriteArraySet) LIZ).add(new WeakReference(manager));
    }

    public static void LLIL(JSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Iterator it = ((CopyOnWriteArraySet) LIZ).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (Intrinsics.areEqual(reference.get(), manager)) {
                ((CopyOnWriteArraySet) LIZ).remove(reference);
                return;
            }
        }
    }

    @Override // X.InterfaceC1421980mzx
    public final void LJZI(BaseJSBridgeMethodFactory factory) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        Intrinsics.checkNotNullParameter(factory, "factory");
        Iterator it = ((CopyOnWriteArraySet) LIZ).iterator();
        while (it.hasNext()) {
            JSBridgeManager jSBridgeManager = (JSBridgeManager) ((Reference) it.next()).get();
            if (jSBridgeManager != null) {
                jSBridgeManager.unregisterFromFactory(factory);
            }
        }
        ((CopyOnWriteArraySet) LIZIZ).remove(factory);
        XBridgeMixRevealManager.INSTANCE.getClass();
        XBridgeMixRevealManager.LIZIZ.remove(factory);
        XBridgeMixRevealManager.LIZLLL.remove(factory);
        if (IConditionCallKt.enableLiveMethodFactoryRegisterMonitor() && (num = (concurrentHashMap = XBridgeMixRevealManager.LJ).get(factory.getBusinessType())) != null) {
            concurrentHashMap.put(factory.getBusinessType(), Integer.valueOf(num.intValue() - 1));
        }
        Integer numLIZ = AnnieConfigSettingKeys.ANNIE_JSB_LEAK_OPT.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 2) {
            Iterator it2 = ((CopyOnWriteArraySet) XBridgeMixRevealManager.LIZJ).iterator();
            while (it2.hasNext()) {
                StateMethodFinder stateMethodFinder = (StateMethodFinder) ((Reference) it2.next()).get();
                if (stateMethodFinder != null) {
                    JSBridgeManager jSBridgeManager2 = new JSBridgeManager(null);
                    System.currentTimeMillis();
                    for (Object name : SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set) factory.provideStatefulMethods(jSBridgeManager2).keySet(), (Iterable) factory.provideStatelessMethods(jSBridgeManager2).keySet()), (Iterable) factory.provideLegacyMethods(jSBridgeManager2).keySet())) {
                        if (!Intrinsics.areEqual(name, "getStorage")) {
                            Intrinsics.areEqual(name, "setStorage");
                        }
                        C1429170nBY c1429170nBY = (C1429170nBY) stateMethodFinder.LJFF.getValue();
                        c1429170nBY.getClass();
                        Intrinsics.checkNotNullParameter(name, "name");
                        c1429170nBY.LIZJ.remove(name);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1421980mzx
    public void registerExternalMethodFactory(BaseJSBridgeMethodFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (((CopyOnWriteArraySet) LIZIZ).add(factory)) {
            Iterator<WeakReference<JSBridgeManager>> it = LIZ.iterator();
            while (it.hasNext()) {
                JSBridgeManager jSBridgeManager = it.next().get();
                if (jSBridgeManager != null) {
                    jSBridgeManager.registerMethodFromFactory(factory);
                }
            }
        }
        XBridgeMixRevealManager.INSTANCE.getClass();
        XBridgeMixRevealManager.LIZIZ.add(factory);
        if (IConditionCallKt.enableLiveMethodFactoryRegisterMonitor()) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = XBridgeMixRevealManager.LJ;
            String businessType = factory.getBusinessType();
            Integer num = concurrentHashMap.get(factory.getBusinessType());
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            concurrentHashMap.put(businessType, Integer.valueOf(iIntValue));
            Integer num2 = concurrentHashMap.get(factory.getBusinessType());
            if (num2 != null && num2.intValue() > 10) {
                HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
                CustomInfo.Builder builder = new CustomInfo.Builder("anniex_live_jsb_factory_register_warning");
                builder.setBid("webcast_cn_container");
                builder.setSample(0);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("businessType", factory.getBusinessType());
                builder.setCategory(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("count", num2.intValue());
                builder.setMetric(jSONObject2);
                hybridMultiMonitor.customReport(builder.build());
            }
        }
    }

    @Override // X.InterfaceC1421980mzx
    public final <T> void sendEventToAllJsBridges(String event, T t2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<WeakReference<JSBridgeManager>> it = LIZ.iterator();
        while (it.hasNext()) {
            JSBridgeManager jSBridgeManager = it.next().get();
            if (jSBridgeManager != null) {
                jSBridgeManager.sendJSEvent(event, t2);
            }
        }
    }
}
