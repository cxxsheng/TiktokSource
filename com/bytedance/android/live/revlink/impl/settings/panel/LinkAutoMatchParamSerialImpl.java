package com.bytedance.android.live.revlink.impl.settings.panel;

import X.C07WH;
import X.C17TY;
import X.InterfaceC210072172l;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkAutoMatchParamSerialImpl extends SerializableObjectBase<InterfaceC210072172l> implements InterfaceC210072172l, C07WH {
    public final int accelerateLimit;
    public final int defaultWaitLimit;
    public final boolean enable;
    public final int inviteLimitSec;
    public final int pkAutoMatchIndex;
    public final long waitSec;

    @Override // X.InterfaceC210072172l
    public int getAccelerateLimit() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210072172l.LLILL.getClass();
        return ((Integer) dataNode.get(C17TY.LIZLLL, 15)).intValue();
    }

    @Override // X.InterfaceC210072172l
    public int getDefaultWaitLimit() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210072172l.LLILL.getClass();
        return ((Integer) dataNode.get(C17TY.LJ, 60)).intValue();
    }

    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210072172l.LLILL.getClass();
        return ((Boolean) dataNode.get(C17TY.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC210072172l
    public int getInviteLimitSec() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210072172l.LLILL.getClass();
        return ((Integer) dataNode.get(C17TY.LJFF, 10)).intValue();
    }

    @Override // X.InterfaceC210072172l
    public int getPkAutoMatchIndex() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210072172l.LLILL.getClass();
        return ((Integer) dataNode.get(C17TY.LJI, 1)).intValue();
    }

    @Override // X.InterfaceC210072172l
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210072172l.LLILL.getClass();
        return ((Long) dataNode.get(C17TY.LIZJ, 15L)).longValue();
    }
}
