package com.bytedance.android.live.profit.redpacket.model;

import X.C07WH;
import X.C17SJ;
import X.C21077217Tj;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetTempStateDurationResponseSerialImpl extends SerializableObjectBase<C17SJ> implements C17SJ, C07WH {
    public long duration;

    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        C17SJ.LJJJJZI.getClass();
        return ((Long) dataNode.get(C21077217Tj.LIZIZ, 0L)).longValue();
    }

    @Override // X.C17SJ
    public void setDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        C17SJ.LJJJJZI.getClass();
        dataNode.set(C21077217Tj.LIZIZ, Long.valueOf(j));
    }
}
