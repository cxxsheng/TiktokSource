package com.bytedance.android.live.recharge.config;

import X.C07WH;
import X.C21152817jP;
import X.InterfaceC21152717jO;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CustomRechargeOneStepConfigSerialImpl extends SerializableObjectBase<InterfaceC21152717jO> implements InterfaceC21152717jO, C07WH {
    public boolean enableInputMode;
    public boolean enableLastUseRec;
    public boolean isLimitMinPrice;
    public long lastRechargeLimit;

    @Override // X.InterfaceC21152717jO
    public boolean getEnableInputMode() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        return ((Boolean) dataNode.get(C21152817jP.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21152717jO
    public boolean getEnableLastUseRec() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        return ((Boolean) dataNode.get(C21152817jP.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21152717jO
    public long getLastRechargeLimit() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        return ((Long) dataNode.get(C21152817jP.LIZLLL, 0L)).longValue();
    }

    @Override // X.InterfaceC21152717jO
    public boolean isLimitMinPrice() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        return ((Boolean) dataNode.get(C21152817jP.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21152717jO
    public void setEnableInputMode(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        dataNode.set(C21152817jP.LIZJ, Boolean.valueOf(z));
    }

    @Override // X.InterfaceC21152717jO
    public void setEnableLastUseRec(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        dataNode.set(C21152817jP.LIZIZ, Boolean.valueOf(z));
    }

    @Override // X.InterfaceC21152717jO
    public void setLastRechargeLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        dataNode.set(C21152817jP.LIZLLL, Long.valueOf(j));
    }

    @Override // X.InterfaceC21152717jO
    public void setLimitMinPrice(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21152717jO.LJJJLL.getClass();
        dataNode.set(C21152817jP.LJ, Boolean.valueOf(z));
    }
}
