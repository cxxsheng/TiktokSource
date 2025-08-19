package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21129017fZ;
import X.InterfaceC21128917fY;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AssetFindOptConfigSerialImpl extends SerializableObjectBase<InterfaceC21128917fY> implements InterfaceC21128917fY, C07WH {
    public final boolean allowDownload;
    public final boolean enable;
    public final boolean enableReCheck;
    public final boolean enableWatch;

    @Override // X.InterfaceC21128917fY
    public boolean getAllowDownload() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21128917fY.LLJJIJIIJIL.getClass();
        return ((Boolean) dataNode.get(C21129017fZ.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21128917fY
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21128917fY.LLJJIJIIJIL.getClass();
        return ((Boolean) dataNode.get(C21129017fZ.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21128917fY
    public boolean getEnableReCheck() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21128917fY.LLJJIJIIJIL.getClass();
        return ((Boolean) dataNode.get(C21129017fZ.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC21128917fY
    public boolean getEnableWatch() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21128917fY.LLJJIJIIJIL.getClass();
        return ((Boolean) dataNode.get(C21129017fZ.LIZJ, bool)).booleanValue();
    }
}
