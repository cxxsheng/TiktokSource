package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17H5;
import X.C17TS;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkPerformanceSetting_ResidentConfigSerialImpl extends SerializableObjectBase<C17H5> implements C17H5, C07WH {
    public final long dur;
    public final long fpsSampleInterval;
    public final long interval;
    public final long recoverDur;
    public final int sampleCount;

    @Override // X.C17H5
    public long getDur() {
        FlexDataNode dataNode = getDataNode();
        C17H5.LJLLLL.getClass();
        return ((Long) dataNode.get(C17TS.LJ, 0L)).longValue();
    }

    @Override // X.C17H5
    public long getFpsSampleInterval() {
        FlexDataNode dataNode = getDataNode();
        C17H5.LJLLLL.getClass();
        return ((Long) dataNode.get(C17TS.LIZJ, 0L)).longValue();
    }

    @Override // X.C17H5
    public long getInterval() {
        FlexDataNode dataNode = getDataNode();
        C17H5.LJLLLL.getClass();
        return ((Long) dataNode.get(C17TS.LIZIZ, 0L)).longValue();
    }

    @Override // X.C17H5
    public long getRecoverDur() {
        FlexDataNode dataNode = getDataNode();
        C17H5.LJLLLL.getClass();
        return ((Long) dataNode.get(C17TS.LJFF, 0L)).longValue();
    }

    @Override // X.C17H5
    public int getSampleCount() {
        FlexDataNode dataNode = getDataNode();
        C17H5.LJLLLL.getClass();
        return ((Integer) dataNode.get(C17TS.LIZLLL, 0)).intValue();
    }
}
