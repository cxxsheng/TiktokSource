package com.bytedance.android.live.recharge.order.aio;

import X.C07WH;
import X.C21174117mq;
import X.InterfaceC21181517o2;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class NoPasswordOrderOptionSerialImpl extends SerializableObjectBase<InterfaceC21181517o2> implements InterfaceC21181517o2, C07WH {
    public int orderType;

    @Override // X.InterfaceC21181517o2
    public int getOrderType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21181517o2.LJJLIIIJILLIZJL.getClass();
        return ((Integer) dataNode.get(C21174117mq.LIZIZ, 0)).intValue();
    }

    public void setOrderType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21181517o2.LJJLIIIJILLIZJL.getClass();
        dataNode.set(C21174117mq.LIZIZ, Integer.valueOf(i));
    }
}
