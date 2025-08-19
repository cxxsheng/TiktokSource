package com.bytedance.android.live.profit.redpacket.model;

import X.C07WH;
import X.C17SK;
import X.C21077317Tk;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ObserveLuckyBoxShortTouchTempStateResponseSerialImpl extends SerializableObjectBase<C17SK> implements C17SK, C07WH {
    public int tempStatus;

    public int getTempStatus() {
        FlexDataNode dataNode = getDataNode();
        C17SK.LJJJLIIL.getClass();
        return ((Integer) dataNode.get(C21077317Tk.LIZIZ, 0)).intValue();
    }

    @Override // X.C17SK
    public void setTempStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        C17SK.LJJJLIIL.getClass();
        dataNode.set(C21077317Tk.LIZIZ, Integer.valueOf(i));
    }
}
