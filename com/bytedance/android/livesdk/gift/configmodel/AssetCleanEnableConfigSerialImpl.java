package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C1651320sxr;
import X.InterfaceC1651240sxj;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class AssetCleanEnableConfigSerialImpl extends SerializableObjectBase<InterfaceC1651240sxj> implements InterfaceC1651240sxj, C07WH {
    public final boolean enableClean;
    public final boolean enableDeleteFromNet;
    public final int peakPeriodEndTime;
    public final int peakPeriodStartTime;

    @Override // X.InterfaceC1651240sxj
    public boolean getEnableClean() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651240sxj.LLJJIII.getClass();
        return ((Boolean) dataNode.get(C1651320sxr.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651240sxj
    public boolean getEnableDeleteFromNet() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651240sxj.LLJJIII.getClass();
        return ((Boolean) dataNode.get(C1651320sxr.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651240sxj
    public int getPeakPeriodEndTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651240sxj.LLJJIII.getClass();
        return ((Integer) dataNode.get(C1651320sxr.LJ, 23)).intValue();
    }

    @Override // X.InterfaceC1651240sxj
    public int getPeakPeriodStartTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651240sxj.LLJJIII.getClass();
        return ((Integer) dataNode.get(C1651320sxr.LIZLLL, 20)).intValue();
    }
}
