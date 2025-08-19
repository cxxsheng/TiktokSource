package com.bytedance.android.live.revlink.impl.monitor;

import X.C07WH;
import X.C17TQ;
import X.InterfaceC20879416gP;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLinkSceneStallConfigSerialImpl extends SerializableObjectBase<InterfaceC20879416gP> implements InterfaceC20879416gP, C07WH {
    public final long detectInterval;
    public final boolean enable;
    public final long sampleInterval;

    @Override // X.InterfaceC20879416gP
    public long getDetectInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879416gP.LLIIII.getClass();
        return ((Long) dataNode.get(C17TQ.LIZJ, 2000L)).longValue();
    }

    @Override // X.InterfaceC20879416gP
    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879416gP.LLIIII.getClass();
        return ((Boolean) dataNode.get(C17TQ.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879416gP
    public long getSampleInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879416gP.LLIIII.getClass();
        return ((Long) dataNode.get(C17TQ.LIZLLL, -1L)).longValue();
    }
}
