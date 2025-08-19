package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.C07WH;
import X.C21218517u0;
import X.InterfaceC21218417tz;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPanelAsyncTaskConfigSerialImpl extends SerializableObjectBase<InterfaceC21218417tz> implements InterfaceC21218417tz, C07WH {
    public final boolean giftItemShowLog;
    public final boolean giftPreviewLog;
    public final boolean giftShowLog;
    public final boolean giftTabShowLog;
    public final boolean profitCheck;

    @Override // X.InterfaceC21218417tz
    public boolean getGiftItemShowLog() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218417tz.LLJZIJLIL.getClass();
        return ((Boolean) dataNode.get(C21218517u0.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218417tz
    public boolean getGiftPreviewLog() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218417tz.LLJZIJLIL.getClass();
        return ((Boolean) dataNode.get(C21218517u0.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218417tz
    public boolean getGiftShowLog() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218417tz.LLJZIJLIL.getClass();
        return ((Boolean) dataNode.get(C21218517u0.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218417tz
    public boolean getGiftTabShowLog() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218417tz.LLJZIJLIL.getClass();
        return ((Boolean) dataNode.get(C21218517u0.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218417tz
    public boolean getProfitCheck() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218417tz.LLJZIJLIL.getClass();
        return ((Boolean) dataNode.get(C21218517u0.LIZLLL, bool)).booleanValue();
    }
}
