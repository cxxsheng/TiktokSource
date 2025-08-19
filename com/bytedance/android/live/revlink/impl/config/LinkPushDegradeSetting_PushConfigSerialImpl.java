package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C21077417Tl;
import X.InterfaceC20998116zY;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkPushDegradeSetting_PushConfigSerialImpl extends SerializableObjectBase<InterfaceC20998116zY> implements InterfaceC20998116zY, C07WH {
    public final int bitrateKbps;
    public final int h;
    public final int w;

    @Override // X.InterfaceC20998116zY
    public int getBitrateKbps() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998116zY.LJZI.getClass();
        return ((Integer) dataNode.get(C21077417Tl.LIZLLL, 0)).intValue();
    }

    @Override // X.InterfaceC20998116zY
    public int getH() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998116zY.LJZI.getClass();
        return ((Integer) dataNode.get(C21077417Tl.LIZJ, 0)).intValue();
    }

    @Override // X.InterfaceC20998116zY
    public int getW() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998116zY.LJZI.getClass();
        return ((Integer) dataNode.get(C21077417Tl.LIZIZ, 0)).intValue();
    }
}
