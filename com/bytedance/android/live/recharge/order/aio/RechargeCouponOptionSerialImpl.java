package com.bytedance.android.live.recharge.order.aio;

import X.C07WH;
import X.C21172117mW;
import X.InterfaceC21177217nL;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RechargeCouponOptionSerialImpl extends SerializableObjectBase<InterfaceC21177217nL> implements InterfaceC21177217nL, C07WH {
    public String givingDiamondBadge;
    public String givingDiamondBar;
    public String preCalcInfo;

    @Override // X.InterfaceC21177217nL
    public String getGivingDiamondBadge() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177217nL.LJJLIIIJJIZ.getClass();
        return (String) dataNode.get(C21172117mW.LIZLLL, null);
    }

    @Override // X.InterfaceC21177217nL
    public String getGivingDiamondBar() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177217nL.LJJLIIIJJIZ.getClass();
        return (String) dataNode.get(C21172117mW.LIZJ, null);
    }

    @Override // X.InterfaceC21177217nL
    public String getPreCalcInfo() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177217nL.LJJLIIIJJIZ.getClass();
        return (String) dataNode.get(C21172117mW.LIZIZ, null);
    }

    public void setGivingDiamondBadge(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177217nL.LJJLIIIJJIZ.getClass();
        dataNode.set(C21172117mW.LIZLLL, str);
    }

    public void setGivingDiamondBar(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177217nL.LJJLIIIJJIZ.getClass();
        dataNode.set(C21172117mW.LIZJ, str);
    }

    public void setPreCalcInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177217nL.LJJLIIIJJIZ.getClass();
        dataNode.set(C21172117mW.LIZIZ, str);
    }
}
