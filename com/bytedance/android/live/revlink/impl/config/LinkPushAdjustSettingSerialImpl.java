package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C21078117Ts;
import X.InterfaceC20998216zZ;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkPushAdjustSettingSerialImpl extends SerializableObjectBase<InterfaceC20998216zZ> implements InterfaceC20998216zZ, C07WH {
    public final boolean enable;
    public final boolean enableBitrate;
    public final boolean enableFps;

    @Override // X.InterfaceC20998216zZ
    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998216zZ.LJZ.getClass();
        return ((Boolean) dataNode.get(C21078117Ts.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20998216zZ
    public boolean getEnableBitrate() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998216zZ.LJZ.getClass();
        return ((Boolean) dataNode.get(C21078117Ts.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20998216zZ
    public boolean getEnableFps() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998216zZ.LJZ.getClass();
        return ((Boolean) dataNode.get(C21078117Ts.LIZLLL, bool)).booleanValue();
    }
}
