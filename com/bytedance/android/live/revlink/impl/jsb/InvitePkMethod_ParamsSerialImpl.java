package com.bytedance.android.live.revlink.impl.jsb;

import X.C07WH;
import X.C17TB;
import X.InterfaceC210068172h;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class InvitePkMethod_ParamsSerialImpl extends SerializableObjectBase<InterfaceC210068172h> implements InterfaceC210068172h, C07WH {
    public final String battleConfigSetting;
    public final int duration;
    public final String secToUid;
    public final String signExtra;
    public final long toRoomId;
    public final String toUserId;

    @Override // X.InterfaceC210068172h
    public String getBattleConfigSetting() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210068172h.LLII.getClass();
        return (String) dataNode.get(C17TB.LJFF, "");
    }

    @Override // X.InterfaceC210068172h
    public int getDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210068172h.LLII.getClass();
        return ((Integer) dataNode.get(C17TB.LJI, 0)).intValue();
    }

    @Override // X.InterfaceC210068172h
    public String getSecToUid() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210068172h.LLII.getClass();
        return (String) dataNode.get(C17TB.LIZLLL, "");
    }

    @Override // X.InterfaceC210068172h
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210068172h.LLII.getClass();
        return (String) dataNode.get(C17TB.LJ, "");
    }

    @Override // X.InterfaceC210068172h
    public long getToRoomId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210068172h.LLII.getClass();
        return ((Long) dataNode.get(C17TB.LIZJ, 0L)).longValue();
    }

    @Override // X.InterfaceC210068172h
    public String getToUserId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC210068172h.LLII.getClass();
        return (String) dataNode.get(C17TB.LIZIZ, "");
    }
}
