package com.bytedance.android.live.recharge.order.aio;

import X.C07WH;
import X.C21172417mZ;
import X.InterfaceC21178917nc;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class OneStepPayOptionSerialImpl extends SerializableObjectBase<InterfaceC21178917nc> implements InterfaceC21178917nc, C07WH {
    public String scene;
    public String tradeName;

    @Override // X.InterfaceC21178917nc
    public String getScene() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21178917nc.LJJLIIIJJI.getClass();
        return (String) dataNode.get(C21172417mZ.LIZIZ, null);
    }

    @Override // X.InterfaceC21178917nc
    public String getTradeName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21178917nc.LJJLIIIJJI.getClass();
        return (String) dataNode.get(C21172417mZ.LIZJ, null);
    }

    public void setScene(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21178917nc.LJJLIIIJJI.getClass();
        dataNode.set(C21172417mZ.LIZIZ, str);
    }

    public void setTradeName(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21178917nc.LJJLIIIJJI.getClass();
        dataNode.set(C21172417mZ.LIZJ, str);
    }
}
