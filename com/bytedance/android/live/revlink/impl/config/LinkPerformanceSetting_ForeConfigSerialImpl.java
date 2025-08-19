package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17H6;
import X.C17TK;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkPerformanceSetting_ForeConfigSerialImpl extends SerializableObjectBase<C17H6> implements C17H6, C07WH {
    public final long dur;
    public final long interval;
    public final int sampleCount;

    @Override // X.C17H6
    public long getDur() {
        FlexDataNode dataNode = getDataNode();
        C17H6.LJLLL.getClass();
        return ((Long) dataNode.get(C17TK.LIZLLL, 0L)).longValue();
    }

    @Override // X.C17H6
    public long getInterval() {
        FlexDataNode dataNode = getDataNode();
        C17H6.LJLLL.getClass();
        return ((Long) dataNode.get(C17TK.LIZIZ, 0L)).longValue();
    }

    @Override // X.C17H6
    public int getSampleCount() {
        FlexDataNode dataNode = getDataNode();
        C17H6.LJLLL.getClass();
        return ((Integer) dataNode.get(C17TK.LIZJ, 0)).intValue();
    }
}
