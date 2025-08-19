package com.bytedance.android.live.recharge.panel.dynamic;

import X.C07WH;
import X.C21199017qr;
import X.InterfaceC21153817jZ;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftRechargeParamsSerialImpl extends SerializableObjectBase<InterfaceC21153817jZ> implements InterfaceC21153817jZ, C07WH {
    public Map<String, String> extraParams;
    public long giftId;
    public String giftName;
    public long giftPayMoney;
    public long giftPrice;
    public String giftRequestId;
    public String giftSendType;

    public Map<String, String> getExtraParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        return (Map) dataNode.get(C21199017qr.LJII, linkedHashMap);
    }

    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        return ((Long) dataNode.get(C21199017qr.LIZIZ, 0L)).longValue();
    }

    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        return (String) dataNode.get(C21199017qr.LIZJ, "");
    }

    public long getGiftPayMoney() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        return ((Long) dataNode.get(C21199017qr.LJ, 0L)).longValue();
    }

    public long getGiftPrice() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        return ((Long) dataNode.get(C21199017qr.LIZLLL, 0L)).longValue();
    }

    public String getGiftRequestId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        return (String) dataNode.get(C21199017qr.LJI, "");
    }

    public String getGiftSendType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        return (String) dataNode.get(C21199017qr.LJFF, "");
    }

    @Override // X.InterfaceC21153817jZ
    public void setExtraParams(Map<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        dataNode.set(C21199017qr.LJII, value);
    }

    @Override // X.InterfaceC21153817jZ
    public void setGiftId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        dataNode.set(C21199017qr.LIZIZ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21153817jZ
    public void setGiftName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        dataNode.set(C21199017qr.LIZJ, value);
    }

    @Override // X.InterfaceC21153817jZ
    public void setGiftPayMoney(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        dataNode.set(C21199017qr.LJ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21153817jZ
    public void setGiftPrice(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        dataNode.set(C21199017qr.LIZLLL, Long.valueOf(j));
    }

    @Override // X.InterfaceC21153817jZ
    public void setGiftRequestId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        dataNode.set(C21199017qr.LJI, value);
    }

    @Override // X.InterfaceC21153817jZ
    public void setGiftSendType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        dataNode.set(C21199017qr.LJFF, value);
    }
}
