package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C21078217Tt;
import X.InterfaceC20880116gW;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AnchorLinkEnterRoomOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20880116gW> implements InterfaceC20880116gW, C07WH {
    public final boolean delayLoadLinkWidget;
    public final boolean preloadLinkmicList;
    public final boolean syncLoadControlWidget;

    @Override // X.InterfaceC20880116gW
    public boolean getDelayLoadLinkWidget() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20880116gW.LJLL.getClass();
        return ((Boolean) dataNode.get(C21078217Tt.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20880116gW
    public boolean getPreloadLinkmicList() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20880116gW.LJLL.getClass();
        return ((Boolean) dataNode.get(C21078217Tt.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20880116gW
    public boolean getSyncLoadControlWidget() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20880116gW.LJLL.getClass();
        return ((Boolean) dataNode.get(C21078217Tt.LIZIZ, bool)).booleanValue();
    }
}
