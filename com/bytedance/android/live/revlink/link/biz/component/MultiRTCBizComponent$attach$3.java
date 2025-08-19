package com.bytedance.android.live.revlink.link.biz.component;

import X.C1639270seQ;
import X.C267190ASk;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiRTCBizComponent$attach$3 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public MultiRTCBizComponent$attach$3(Object obj) {
        super(2, obj, MultiRTCBizComponent.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> list, int i) {
        IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ;
        boolean zBooleanValue;
        MultiRTCBizComponent multiRTCBizComponent = (MultiRTCBizComponent) this.receiver;
        multiRTCBizComponent.getClass();
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (IPkLinkUserInfo iPkLinkUserInfo : list) {
                String strLIZ = C1639270seQ.LIZ(iPkLinkUserInfo.getUser());
                if (strLIZ == null) {
                    strLIZ = "";
                }
                Boolean bool = (Boolean) ((LinkedHashMap) multiRTCBizComponent.f6137m).get(strLIZ);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                linkedHashMap.put(strLIZ, TuplesKt.to(Boolean.valueOf(zBooleanValue), iPkLinkUserInfo));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (!((Boolean) ((Pair) entry.getValue()).getFirst()).booleanValue()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                entry2.getKey();
                IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) ((Pair) entry2.getValue()).getSecond();
                if (iAnchorLinkUser != null && (iAnchorLinkMicIdInfoBridgeLIZIZ = C267190ASk.LIZIZ(iAnchorLinkUser)) != null) {
                    multiRTCBizComponent.LJIL(iAnchorLinkUser, iAnchorLinkMicIdInfoBridgeLIZIZ.getUseBackupStream(), "linkUserUpdate");
                }
            }
            ((LinkedHashMap) multiRTCBizComponent.f6137m).clear();
            Map<String, Boolean> map = multiRTCBizComponent.f6137m;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                linkedHashMap3.put(entry3.getKey(), Boolean.valueOf(((Boolean) ((Pair) entry3.getValue()).getFirst()).booleanValue()));
            }
            map.putAll(linkedHashMap3);
        }
    }
}
