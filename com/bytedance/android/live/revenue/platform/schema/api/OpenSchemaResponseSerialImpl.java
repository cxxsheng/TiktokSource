package com.bytedance.android.live.revenue.platform.schema.api;

import X.C07WH;
import X.C21121617eN;
import X.InterfaceC21121717eO;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class OpenSchemaResponseSerialImpl extends SerializableObjectBase<InterfaceC21121717eO> implements InterfaceC21121717eO, C07WH {
    public boolean success;

    @Override // X.InterfaceC21121717eO
    public boolean getSuccess() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21121717eO.LJLIL.getClass();
        return ((Boolean) dataNode.get(C21121617eN.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21121717eO
    public void setSuccess(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21121717eO.LJLIL.getClass();
        dataNode.set(C21121617eN.LIZIZ, Boolean.valueOf(z));
    }
}
