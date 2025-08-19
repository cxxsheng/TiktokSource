package com.bytedance.android.live.revlink.impl.config;

import X.AnonymousClass1778;
import X.C07WH;
import X.C17U3;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PkPanelFollowUpdateStrategySerialImpl extends SerializableObjectBase<AnonymousClass1778> implements AnonymousClass1778, C07WH {
    public final int count;
    public final long delay;
    public final long interval;
    public final int panelCount;
    public final long panelInterval;
    public final long validInterval;

    @Override // X.AnonymousClass1778
    public int getCount() {
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1778.LLFFF.getClass();
        return ((Integer) dataNode.get(C17U3.LIZLLL, 5)).intValue();
    }

    @Override // X.AnonymousClass1778
    public long getDelay() {
        Long lValueOf = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1778.LLFFF.getClass();
        return ((Long) dataNode.get(C17U3.LIZJ, lValueOf)).longValue();
    }

    @Override // X.AnonymousClass1778
    public long getInterval() {
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1778.LLFFF.getClass();
        return ((Long) dataNode.get(C17U3.LIZIZ, 15000L)).longValue();
    }

    @Override // X.AnonymousClass1778
    public int getPanelCount() {
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1778.LLFFF.getClass();
        return ((Integer) dataNode.get(C17U3.LJFF, 5)).intValue();
    }

    @Override // X.AnonymousClass1778
    public long getPanelInterval() {
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1778.LLFFF.getClass();
        return ((Long) dataNode.get(C17U3.LJ, 8000L)).longValue();
    }

    @Override // X.AnonymousClass1778
    public long getValidInterval() {
        FlexDataNode dataNode = getDataNode();
        AnonymousClass1778.LLFFF.getClass();
        return ((Long) dataNode.get(C17U3.LJI, 12000L)).longValue();
    }
}
