package com.bytedance.android.live.revenue.platform.time.api;

import X.C07WH;
import X.C17PY;
import X.C21078017Tr;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetServerTimestampResponseSerialImpl extends SerializableObjectBase<C17PY> implements C17PY, C07WH {
    public long sendTimestamp;
    public long serverTimestamp;

    public long getSendTimestamp() {
        FlexDataNode dataNode = getDataNode();
        C17PY.LJLJL.getClass();
        return ((Long) dataNode.get(C21078017Tr.LIZJ, 0L)).longValue();
    }

    public long getServerTimestamp() {
        FlexDataNode dataNode = getDataNode();
        C17PY.LJLJL.getClass();
        return ((Long) dataNode.get(C21078017Tr.LIZIZ, 0L)).longValue();
    }

    @Override // X.C17PY
    public void setSendTimestamp(long j) {
        FlexDataNode dataNode = getDataNode();
        C17PY.LJLJL.getClass();
        dataNode.set(C21078017Tr.LIZJ, Long.valueOf(j));
    }

    @Override // X.C17PY
    public void setServerTimestamp(long j) {
        FlexDataNode dataNode = getDataNode();
        C17PY.LJLJL.getClass();
        dataNode.set(C21078017Tr.LIZIZ, Long.valueOf(j));
    }
}
