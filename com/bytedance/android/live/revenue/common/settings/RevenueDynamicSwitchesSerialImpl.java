package com.bytedance.android.live.revenue.common.settings;

import X.C07WH;
import X.C09W5;
import X.C09W6;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RevenueDynamicSwitchesSerialImpl extends SerializableObjectBase<C09W6> implements C09W6, C07WH {
    public final long delayTimeMillis;
    public final int luckyBoxType;
    public final boolean serviceCenter;

    @Override // X.C09W6
    public long getDelayTimeMillis() {
        FlexDataNode dataNode = getDataNode();
        C09W6.LJJLIIIJLLLLLLLZ.getClass();
        return ((Long) dataNode.get(C09W5.LIZLLL, 0L)).longValue();
    }

    @Override // X.C09W6
    public int getLuckyBoxType() {
        FlexDataNode dataNode = getDataNode();
        C09W6.LJJLIIIJLLLLLLLZ.getClass();
        return ((Integer) dataNode.get(C09W5.LIZJ, 0)).intValue();
    }

    @Override // X.C09W6
    public boolean getServiceCenter() {
        FlexDataNode dataNode = getDataNode();
        C09W6.LJJLIIIJLLLLLLLZ.getClass();
        return ((Boolean) dataNode.get(C09W5.LIZIZ, Boolean.FALSE)).booleanValue();
    }
}
