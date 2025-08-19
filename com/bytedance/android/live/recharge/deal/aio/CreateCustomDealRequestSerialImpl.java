package com.bytedance.android.live.recharge.deal.aio;

import X.C07WH;
import X.C21172017mV;
import X.InterfaceC21177117nK;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CreateCustomDealRequestSerialImpl extends SerializableObjectBase<InterfaceC21177117nK> implements InterfaceC21177117nK, C07WH {
    public long customPrice;
    public Boolean isDisablePriceLimit;
    public Boolean isUserCustomized;

    @Override // X.InterfaceC21177117nK
    public long getCustomPrice() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177117nK.LJJJZ.getClass();
        return ((Long) dataNode.get(C21172017mV.LIZIZ, 0L)).longValue();
    }

    @Override // X.InterfaceC21177117nK
    public Boolean isDisablePriceLimit() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177117nK.LJJJZ.getClass();
        return (Boolean) dataNode.get(C21172017mV.LIZLLL, null);
    }

    @Override // X.InterfaceC21177117nK
    public Boolean isUserCustomized() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177117nK.LJJJZ.getClass();
        return (Boolean) dataNode.get(C21172017mV.LIZJ, null);
    }

    public void setDisablePriceLimit(Boolean bool) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177117nK.LJJJZ.getClass();
        dataNode.set(C21172017mV.LIZLLL, bool);
    }

    public void setUserCustomized(Boolean bool) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177117nK.LJJJZ.getClass();
        dataNode.set(C21172017mV.LIZJ, bool);
    }

    public void setCustomPrice(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21177117nK.LJJJZ.getClass();
        dataNode.set(C21172017mV.LIZIZ, Long.valueOf(j));
    }
}
