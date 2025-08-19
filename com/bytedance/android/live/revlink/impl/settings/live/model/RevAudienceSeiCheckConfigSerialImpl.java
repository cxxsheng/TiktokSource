package com.bytedance.android.live.revlink.impl.settings.live.model;

import X.C07WH;
import X.C17U5;
import X.InterfaceC20886716ha;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevAudienceSeiCheckConfigSerialImpl extends SerializableObjectBase<InterfaceC20886716ha> implements InterfaceC20886716ha, C07WH {
    public final boolean illegalReportControl;
    public final int maxStack;
    public final boolean pkIllegalReportControl;
    public final boolean pkReportControl;
    public final long pkUnloadReportThreshold;
    public final long pkWaitThreshold;
    public final boolean reportControl;
    public final long unloadReportThreshold;
    public final long waitThreshold;

    @Override // X.InterfaceC20886716ha
    public boolean getIllegalReportControl() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Boolean) dataNode.get(C17U5.LJII, bool)).booleanValue();
    }

    @Override // X.InterfaceC20886716ha
    public int getMaxStack() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Integer) dataNode.get(C17U5.LJIIIZ, 3)).intValue();
    }

    @Override // X.InterfaceC20886716ha
    public boolean getPkIllegalReportControl() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Boolean) dataNode.get(C17U5.LJIIIIZZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20886716ha
    public boolean getPkReportControl() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Boolean) dataNode.get(C17U5.LJI, bool)).booleanValue();
    }

    public long getPkUnloadReportThreshold() {
        Long lValueOf = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Long) dataNode.get(C17U5.LJFF, lValueOf)).longValue();
    }

    @Override // X.InterfaceC20886716ha
    public long getPkWaitThreshold() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Long) dataNode.get(C17U5.LJ, 15000L)).longValue();
    }

    @Override // X.InterfaceC20886716ha
    public boolean getReportControl() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Boolean) dataNode.get(C17U5.LIZLLL, bool)).booleanValue();
    }

    public long getUnloadReportThreshold() {
        Long lValueOf = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Long) dataNode.get(C17U5.LIZJ, lValueOf)).longValue();
    }

    @Override // X.InterfaceC20886716ha
    public long getWaitThreshold() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20886716ha.LLIIJLIL.getClass();
        return ((Long) dataNode.get(C17U5.LIZIZ, 15000L)).longValue();
    }
}
