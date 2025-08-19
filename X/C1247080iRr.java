package X;

import com.bytedance.helios.api.consumer.EventHandler;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0iRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247080iRr implements EventHandler {
    public static final C1247080iRr LIZIZ = new C1247080iRr();
    public static final Set<InterfaceC2034907rM> LIZ = new LinkedHashSet();

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final int stage() {
        return 1;
    }

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final void LIZ(PrivacyEventLegacy privacyEventLegacy) throws IOException {
        Object obj;
        Object[] parameters;
        if (LIZ.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = privacyEventLegacy.K;
        Object obj2 = null;
        if (i != 102003 && i != 102004) {
            if (i == 102900 && (parameters = privacyEventLegacy.u1.getParameters()) != null && parameters.length >= 1) {
                if (parameters == null) {
                    Intrinsics.throwNpe();
                }
                Object objJoinToString$default = parameters[0];
                if (!(objJoinToString$default instanceof String)) {
                    if (objJoinToString$default instanceof Object[]) {
                        objJoinToString$default = ArraysKt___ArraysKt.joinToString$default((Object[]) objJoinToString$default, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    } else {
                        objJoinToString$default = "";
                    }
                }
                linkedHashMap.put("cmd", objJoinToString$default);
            }
        } else {
            Object[] parameters2 = privacyEventLegacy.u1.getParameters();
            if (parameters2 != null && parameters2.length >= 2) {
                if (parameters2 != null) {
                    obj = parameters2[1];
                } else {
                    obj = null;
                }
                linkedHashMap.put("settingsKey", String.valueOf(obj));
            }
        }
        linkedHashMap.put("apiId", Integer.valueOf(privacyEventLegacy.K));
        linkedHashMap.put("resourceId", privacyEventLegacy.f7554J);
        linkedHashMap.put("className", privacyEventLegacy.g2);
        linkedHashMap.put("memberName", privacyEventLegacy.p2);
        linkedHashMap.put("isBackgroundInvoke", Boolean.valueOf(privacyEventLegacy.Q));
        linkedHashMap.put("pageName", privacyEventLegacy.S);
        linkedHashMap.put("pageHashcode", Integer.valueOf(privacyEventLegacy.T));
        linkedHashMap.put("pageStack", privacyEventLegacy.P);
        linkedHashMap.put("invokeTime", Long.valueOf(privacyEventLegacy.U));
        linkedHashMap.put("isReflection", Boolean.valueOf(privacyEventLegacy.Z));
        linkedHashMap.put("userRegion", privacyEventLegacy.V0);
        linkedHashMap.put("threadName", privacyEventLegacy.H0);
        linkedHashMap.put("throwable", privacyEventLegacy.N);
        linkedHashMap.put("isIntercept", privacyEventLegacy.u1.getInterceptResult().first);
        Object obj3 = privacyEventLegacy.V.get("strategyNames");
        if (!TypeIntrinsics.isMutableSet(obj3)) {
            obj3 = null;
        }
        Set linkedHashSet = (Set) obj3;
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
        }
        linkedHashMap.put("strategyNames", C376801Rr.LIZ(linkedHashSet));
        linkedHashMap.put("rulerKeys", C376801Rr.LIZ(privacyEventLegacy.P0));
        linkedHashMap.put("matrixFactors", privacyEventLegacy.u2);
        Object obj4 = privacyEventLegacy.V.get("deny_params");
        if (obj4 instanceof Map) {
            obj2 = obj4;
        }
        Map map = (Map) obj2;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        C1247770iSy.LIZIZ("Helios-Log-Monitor-Ability-Api-Call", "onApiStatistics map=" + linkedHashMap);
        Iterator<InterfaceC2034907rM> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(linkedHashMap);
        }
    }
}
