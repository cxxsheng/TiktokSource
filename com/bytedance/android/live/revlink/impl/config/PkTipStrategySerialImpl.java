package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17T8;
import X.InterfaceC210085172y;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PkTipStrategySerialImpl extends SerializableObjectBase<InterfaceC210085172y> implements InterfaceC210085172y, C07WH {
    public final boolean enable;
    public final long followShowInterval;
    public final String followUpdateTip;
    public final int interval;
    public final String restoreTip;

    @Override // X.InterfaceC210085172y
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210085172y.LLI.getClass();
        return ((Boolean) dataNode.get(C17T8.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC210085172y
    public long getFollowShowInterval() {
        Long lValueOf = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210085172y.LLI.getClass();
        return ((Long) dataNode.get(C17T8.LIZIZ, lValueOf)).longValue();
    }

    @Override // X.InterfaceC210085172y
    public String getFollowUpdateTip() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210085172y.LLI.getClass();
        return (String) dataNode.get(C17T8.LJ, "");
    }

    @Override // X.InterfaceC210085172y
    public int getInterval() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210085172y.LLI.getClass();
        return ((Integer) dataNode.get(C17T8.LIZJ, 86400000)).intValue();
    }

    @Override // X.InterfaceC210085172y
    public String getRestoreTip() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210085172y.LLI.getClass();
        return (String) dataNode.get(C17T8.LJFF, "");
    }
}
