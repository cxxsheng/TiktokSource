package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21217917tu;
import X.InterfaceC21214317tK;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AssetServiceOptSerialImpl extends SerializableObjectBase<InterfaceC21214317tK> implements InterfaceC21214317tK, C07WH {
    public final boolean asyncRequestAssets;
    public final boolean asyncUpdateAssetsModel;
    public final boolean cancelWriteSp;
    public final boolean changeInitOrder;
    public final boolean handleTaskAsync;
    public final boolean prepareUrl;

    @Override // X.InterfaceC21214317tK
    public boolean getAsyncRequestAssets() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21214317tK.LLJJJ.getClass();
        return ((Boolean) dataNode.get(C21217917tu.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC21214317tK
    public boolean getAsyncUpdateAssetsModel() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21214317tK.LLJJJ.getClass();
        return ((Boolean) dataNode.get(C21217917tu.LJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC21214317tK
    public boolean getCancelWriteSp() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21214317tK.LLJJJ.getClass();
        return ((Boolean) dataNode.get(C21217917tu.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21214317tK
    public boolean getChangeInitOrder() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21214317tK.LLJJJ.getClass();
        return ((Boolean) dataNode.get(C21217917tu.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC21214317tK
    public boolean getHandleTaskAsync() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21214317tK.LLJJJ.getClass();
        return ((Boolean) dataNode.get(C21217917tu.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21214317tK
    public boolean getPrepareUrl() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21214317tK.LLJJJ.getClass();
        return ((Boolean) dataNode.get(C21217917tu.LIZJ, bool)).booleanValue();
    }
}
