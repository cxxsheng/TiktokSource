package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C173V;
import X.C21077517Tm;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LivePkInviteConfigSerialImpl extends SerializableObjectBase<C173V> implements C173V, C07WH {
    public final boolean controlEnable;
    public final int endTimeInterval;
    public final int endTimesLimit;
    public final int refuseInterval;
    public final int refuseIntevalDelay;
    public final int refuseTimeLimit;
    public final int startInterval;

    @Override // X.C173V
    public boolean getControlEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        C173V.LLF.getClass();
        return ((Boolean) dataNode.get(C21077517Tm.LIZIZ, bool)).booleanValue();
    }

    @Override // X.C173V
    public int getEndTimeInterval() {
        FlexDataNode dataNode = getDataNode();
        C173V.LLF.getClass();
        return ((Integer) dataNode.get(C21077517Tm.LJ, 60000)).intValue();
    }

    @Override // X.C173V
    public int getEndTimesLimit() {
        FlexDataNode dataNode = getDataNode();
        C173V.LLF.getClass();
        return ((Integer) dataNode.get(C21077517Tm.LIZLLL, 100)).intValue();
    }

    @Override // X.C173V
    public int getRefuseInterval() {
        FlexDataNode dataNode = getDataNode();
        C173V.LLF.getClass();
        return ((Integer) dataNode.get(C21077517Tm.LJFF, 300000)).intValue();
    }

    @Override // X.C173V
    public int getRefuseIntevalDelay() {
        FlexDataNode dataNode = getDataNode();
        C173V.LLF.getClass();
        return ((Integer) dataNode.get(C21077517Tm.LJII, 60000)).intValue();
    }

    @Override // X.C173V
    public int getRefuseTimeLimit() {
        FlexDataNode dataNode = getDataNode();
        C173V.LLF.getClass();
        return ((Integer) dataNode.get(C21077517Tm.LJI, 10)).intValue();
    }

    @Override // X.C173V
    public int getStartInterval() {
        FlexDataNode dataNode = getDataNode();
        C173V.LLF.getClass();
        return ((Integer) dataNode.get(C21077517Tm.LIZJ, 3000)).intValue();
    }
}
