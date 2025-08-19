package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21217517tq;
import X.InterfaceC21215417tV;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftDownloadManagerOptSerialImpl extends SerializableObjectBase<InterfaceC21215417tV> implements InterfaceC21215417tV, C07WH {
    public final boolean allAssets;
    public final boolean cancelNotGift;
    public final boolean enable;
    public final boolean retryOpt;

    @Override // X.InterfaceC21215417tV
    public boolean getAllAssets() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21215417tV.LLJJJJLIIL.getClass();
        return ((Boolean) dataNode.get(C21217517tq.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21215417tV
    public boolean getCancelNotGift() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21215417tV.LLJJJJLIIL.getClass();
        return ((Boolean) dataNode.get(C21217517tq.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC21215417tV
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21215417tV.LLJJJJLIIL.getClass();
        return ((Boolean) dataNode.get(C21217517tq.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21215417tV
    public boolean getRetryOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21215417tV.LLJJJJLIIL.getClass();
        return ((Boolean) dataNode.get(C21217517tq.LJ, bool)).booleanValue();
    }
}
