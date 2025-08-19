package com.bytedance.android.live.recharge.deal.aio;

import X.C07WH;
import X.C21182117o8;
import X.InterfaceC21165717lU;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AioDealSerialImpl extends SerializableObjectBase<InterfaceC21165717lU> implements InterfaceC21165717lU, C07WH {
    public long dealId;
    public String description;
    public int diamondCount;
    public int discountPrice;
    public int exchangePrice;
    public int givingCount;
    public Map<String, String> objToken;
    public int price;

    public long getDealId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return ((Long) dataNode.get(C21182117o8.LIZIZ, 0L)).longValue();
    }

    public String getDescription() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return (String) dataNode.get(C21182117o8.LJII, null);
    }

    public int getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return ((Integer) dataNode.get(C21182117o8.LIZLLL, 0)).intValue();
    }

    public int getDiscountPrice() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return ((Integer) dataNode.get(C21182117o8.LJ, 0)).intValue();
    }

    public int getExchangePrice() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return ((Integer) dataNode.get(C21182117o8.LJFF, 0)).intValue();
    }

    public int getGivingCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return ((Integer) dataNode.get(C21182117o8.LJI, 0)).intValue();
    }

    @Override // X.InterfaceC647250PKe
    public Map<String, String> getObjToken() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return (Map) dataNode.get(C21182117o8.LJIIIIZZ, linkedHashMap);
    }

    public int getPrice() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        return ((Integer) dataNode.get(C21182117o8.LIZJ, 0)).intValue();
    }

    @Override // X.InterfaceC21165717lU
    public void setDescription(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LJII, str);
    }

    @Override // X.InterfaceC647250PKe
    public void setObjToken(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LJIIIIZZ, map);
    }

    @Override // X.InterfaceC21165717lU
    public void setDealId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LIZIZ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21165717lU
    public void setDiamondCount(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LIZLLL, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21165717lU
    public void setDiscountPrice(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LJ, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21165717lU
    public void setExchangePrice(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LJFF, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21165717lU
    public void setGivingCount(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LJI, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21165717lU
    public void setPrice(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        dataNode.set(C21182117o8.LIZJ, Integer.valueOf(i));
    }
}
