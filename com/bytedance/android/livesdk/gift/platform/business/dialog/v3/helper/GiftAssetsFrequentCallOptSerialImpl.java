package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.C07WH;
import X.C1643450slA;
import X.InterfaceC1643440sl9;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class GiftAssetsFrequentCallOptSerialImpl extends SerializableObjectBase<InterfaceC1643440sl9> implements InterfaceC1643440sl9, C07WH {
    public final boolean delayDownLoadOpt;
    public final boolean disableDownloadMonitor;
    public final boolean effectFilterOpt;

    @Override // X.InterfaceC1643440sl9
    public boolean getDelayDownLoadOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643440sl9.LLJZ.getClass();
        return ((Boolean) dataNode.get(C1643450slA.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1643440sl9
    public boolean getDisableDownloadMonitor() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643440sl9.LLJZ.getClass();
        return ((Boolean) dataNode.get(C1643450slA.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1643440sl9
    public boolean getEffectFilterOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643440sl9.LLJZ.getClass();
        return ((Boolean) dataNode.get(C1643450slA.LIZLLL, bool)).booleanValue();
    }
}
