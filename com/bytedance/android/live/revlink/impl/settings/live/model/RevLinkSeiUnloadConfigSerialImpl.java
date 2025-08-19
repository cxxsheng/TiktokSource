package com.bytedance.android.live.revlink.impl.settings.live.model;

import X.C07WH;
import X.C17TN;
import X.InterfaceC20879216gN;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.Constants;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLinkSeiUnloadConfigSerialImpl extends SerializableObjectBase<InterfaceC20879216gN> implements InterfaceC20879216gN, C07WH {
    public final boolean pkSeiVersionSupportOpt;
    public final int unloadBySeiSourceCount;
    public final int unloadBySourceTimeLimit;
    public final int unloadByVerFrequencyTime;
    public final int unloadByVerTimeLimit;

    public boolean getPkSeiVersionSupportOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879216gN.LLIILZL.getClass();
        return ((Boolean) dataNode.get(C17TN.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879216gN
    public int getUnloadBySeiSourceCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879216gN.LLIILZL.getClass();
        return ((Integer) dataNode.get(C17TN.LJ, 3)).intValue();
    }

    @Override // X.InterfaceC20879216gN
    public int getUnloadBySourceTimeLimit() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879216gN.LLIILZL.getClass();
        return ((Integer) dataNode.get(C17TN.LJFF, 8000)).intValue();
    }

    @Override // X.InterfaceC20879216gN
    public int getUnloadByVerFrequencyTime() {
        Integer numValueOf = Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879216gN.LLIILZL.getClass();
        return ((Integer) dataNode.get(C17TN.LIZLLL, numValueOf)).intValue();
    }

    @Override // X.InterfaceC20879216gN
    public int getUnloadByVerTimeLimit() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879216gN.LLIILZL.getClass();
        return ((Integer) dataNode.get(C17TN.LIZJ, 8000)).intValue();
    }
}
