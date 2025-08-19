package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17TM;
import X.InterfaceC20955816sj;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLinkPanelPreloadAiConfigSerialImpl extends SerializableObjectBase<InterfaceC20955816sj> implements InterfaceC20955816sj, C07WH {
    public final boolean consumeResult;
    public final boolean enable;
    public final long predictInterval;

    @Override // X.InterfaceC20955816sj
    public boolean getConsumeResult() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20955816sj.LLIFFJFJJ.getClass();
        return ((Boolean) dataNode.get(C17TM.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20955816sj
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20955816sj.LLIFFJFJJ.getClass();
        return ((Boolean) dataNode.get(C17TM.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20955816sj
    public long getPredictInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20955816sj.LLIFFJFJJ.getClass();
        return ((Long) dataNode.get(C17TM.LIZJ, 120L)).longValue();
    }
}
