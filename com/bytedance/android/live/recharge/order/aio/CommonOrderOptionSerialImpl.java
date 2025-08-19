package com.bytedance.android.live.recharge.order.aio;

import X.C07WH;
import X.C21174017mp;
import X.InterfaceC21173817mn;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CommonOrderOptionSerialImpl extends SerializableObjectBase<InterfaceC21173817mn> implements InterfaceC21173817mn, C07WH {
    public Map<String, String> bizExtra;
    public Map<String, String> diamondBuyExtra;
    public Map<String, String> diamondBuyQueries;
    public Map<String, String> eventProperties;

    @Override // X.InterfaceC21173817mn
    public Map<String, String> getBizExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        return (Map) dataNode.get(C21174017mp.LJ, linkedHashMap);
    }

    @Override // X.InterfaceC21173817mn
    public Map<String, String> getDiamondBuyExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        return (Map) dataNode.get(C21174017mp.LIZLLL, linkedHashMap);
    }

    @Override // X.InterfaceC21173817mn
    public Map<String, String> getDiamondBuyQueries() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        return (Map) dataNode.get(C21174017mp.LIZJ, linkedHashMap);
    }

    @Override // X.InterfaceC21173817mn
    public Map<String, String> getEventProperties() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        return (Map) dataNode.get(C21174017mp.LIZIZ, linkedHashMap);
    }

    public void setBizExtra(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        dataNode.set(C21174017mp.LJ, map);
    }

    public void setDiamondBuyExtra(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        dataNode.set(C21174017mp.LIZLLL, map);
    }

    public void setDiamondBuyQueries(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        dataNode.set(C21174017mp.LIZJ, map);
    }

    public void setEventProperties(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        dataNode.set(C21174017mp.LIZIZ, map);
    }
}
