package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17H4;
import X.C17TL;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkPerformanceSetting_SceneConfigSerialImpl extends SerializableObjectBase<C17H4> implements C17H4, C07WH {
    public final boolean enable;
    public final long interval;
    public final long intervalAudience;
    public final long monitorDelay;
    public final int sampleCount;
    public final int sampleCountAudience;

    @Override // X.C17H4
    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        C17H4.LJLLLLLL.getClass();
        return ((Boolean) dataNode.get(C17TL.LIZIZ, bool)).booleanValue();
    }

    @Override // X.C17H4
    public long getInterval() {
        FlexDataNode dataNode = getDataNode();
        C17H4.LJLLLLLL.getClass();
        return ((Long) dataNode.get(C17TL.LIZLLL, 0L)).longValue();
    }

    @Override // X.C17H4
    public long getIntervalAudience() {
        FlexDataNode dataNode = getDataNode();
        C17H4.LJLLLLLL.getClass();
        return ((Long) dataNode.get(C17TL.LJ, 0L)).longValue();
    }

    @Override // X.C17H4
    public long getMonitorDelay() {
        FlexDataNode dataNode = getDataNode();
        C17H4.LJLLLLLL.getClass();
        return ((Long) dataNode.get(C17TL.LIZJ, 15000L)).longValue();
    }

    @Override // X.C17H4
    public int getSampleCount() {
        FlexDataNode dataNode = getDataNode();
        C17H4.LJLLLLLL.getClass();
        return ((Integer) dataNode.get(C17TL.LJFF, 0)).intValue();
    }

    @Override // X.C17H4
    public int getSampleCountAudience() {
        FlexDataNode dataNode = getDataNode();
        C17H4.LJLLLLLL.getClass();
        return ((Integer) dataNode.get(C17TL.LJI, 0)).intValue();
    }
}
