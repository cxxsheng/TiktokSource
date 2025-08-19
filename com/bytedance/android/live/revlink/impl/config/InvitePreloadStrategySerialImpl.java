package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C21078317Tu;
import X.InterfaceC210084172x;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class InvitePreloadStrategySerialImpl extends SerializableObjectBase<InterfaceC210084172x> implements InterfaceC210084172x, C07WH {
    public final boolean aggressivePreload;
    public final boolean checkActiveUser;
    public final boolean checkMuteState;
    public final boolean checkNeverOpenInvite;
    public final boolean checkPkTime;

    @Override // X.InterfaceC210084172x
    public boolean getAggressivePreload() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210084172x.LJLLJ.getClass();
        return ((Boolean) dataNode.get(C21078317Tu.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC210084172x
    public boolean getCheckActiveUser() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210084172x.LJLLJ.getClass();
        return ((Boolean) dataNode.get(C21078317Tu.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC210084172x
    public boolean getCheckMuteState() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210084172x.LJLLJ.getClass();
        return ((Boolean) dataNode.get(C21078317Tu.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC210084172x
    public boolean getCheckNeverOpenInvite() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210084172x.LJLLJ.getClass();
        return ((Boolean) dataNode.get(C21078317Tu.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC210084172x
    public boolean getCheckPkTime() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC210084172x.LJLLJ.getClass();
        return ((Boolean) dataNode.get(C21078317Tu.LIZJ, bool)).booleanValue();
    }
}
