package com.bytedance.android.ec.hybrid.card.bridge;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBridgeMethodFinder extends MethodFinder {
    public static final Companion Companion = new Companion();
    public static final Lazy<HashMap<String, HashMap<String, IDLXBridgeMethod>>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(35));
    public String LIZ;
    public Map<String, IDLXBridgeMethod> LIZIZ;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "xbridge3";
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final void release() {
        StatefulMethod statefulMethod;
        super.release();
        if (ECHybridSettings.LIZ()) {
            Map<String, IDLXBridgeMethod> map = this.LIZIZ;
            if (map != null) {
                Iterator<Map.Entry<String, IDLXBridgeMethod>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    IDLXBridgeMethod value = it.next().getValue();
                    if ((value instanceof StatefulMethod) && (statefulMethod = (StatefulMethod) value) != null) {
                        statefulMethod.release();
                    }
                }
            }
            this.LIZIZ = null;
        }
    }

    public static final class Companion {
        public static void LIZ(String sceneID) {
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            HashMap<String, IDLXBridgeMethod> mapRemove = ECBridgeMethodFinder.LIZJ.getValue().remove(sceneID);
            if (mapRemove != null) {
                mapRemove.clear();
            }
        }

        public final void unregisterLynxBridge(String sceneID, String name) {
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            Intrinsics.checkNotNullParameter(name, "name");
            HashMap<String, IDLXBridgeMethod> map = ECBridgeMethodFinder.LIZJ.getValue().get(sceneID);
            if (map != null) {
                map.remove(name);
            }
        }

        public final void registerLynxBridge(String sceneID, String name, IDLXBridgeMethod lynxBridge) {
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(lynxBridge, "lynxBridge");
            Lazy<HashMap<String, HashMap<String, IDLXBridgeMethod>>> lazy = ECBridgeMethodFinder.LIZJ;
            HashMap<String, IDLXBridgeMethod> map = lazy.getValue().get(sceneID);
            if (map == null) {
                map = new HashMap<>();
                ECBridgeMethodFinder.Companion.getClass();
                lazy.getValue().put(sceneID, map);
            }
            map.put(name, lynxBridge);
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            Map<String, IDLXBridgeMethod> map = this.LIZIZ;
            if (map != null && map.containsKey(methodName)) {
                Map<String, IDLXBridgeMethod> map2 = this.LIZIZ;
                if (map2 == null) {
                    return null;
                }
                return map2.get(methodName);
            }
            Companion.getClass();
            HashMap<String, IDLXBridgeMethod> map3 = LIZJ.getValue().get(this.LIZ);
            if (map3 != null && map3.containsKey(methodName)) {
                return map3.get(methodName);
            }
            Class<?> clsFindCreatorClass = findCreatorClass(methodName);
            if (clsFindCreatorClass == null) {
                return null;
            }
            Method declaredMethod = clsFindCreatorClass.getDeclaredMethod("create", new Class[0]);
            declaredMethod.setAccessible(true);
            return (IDLXBridgeMethod) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.br.ecb7", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public ECBridgeMethodFinder(String sceneID, Map<String, IDLXBridgeMethod> map) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        this.LIZ = sceneID;
        this.LIZIZ = map;
    }
}
