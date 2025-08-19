package com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager;

import X.C07WH;
import X.C17CQ;
import X.C17TC;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMultiBgMonitorConfigSerialImpl extends SerializableObjectBase<C17CQ> implements C17CQ, C07WH {
    public final int countThreshold;
    public final boolean log;
    public final long timeThreshold;

    @Override // X.C17CQ
    public int getCountThreshold() {
        FlexDataNode dataNode = getDataNode();
        C17CQ.LLIIIILZ.getClass();
        return ((Integer) dataNode.get(C17TC.LIZJ, 5)).intValue();
    }

    @Override // X.C17CQ
    public boolean getLog() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        C17CQ.LLIIIILZ.getClass();
        return ((Boolean) dataNode.get(C17TC.LIZLLL, bool)).booleanValue();
    }

    @Override // X.C17CQ
    public long getTimeThreshold() {
        Long lValueOf = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        FlexDataNode dataNode = getDataNode();
        C17CQ.LLIIIILZ.getClass();
        return ((Long) dataNode.get(C17TC.LIZIZ, lValueOf)).longValue();
    }
}
