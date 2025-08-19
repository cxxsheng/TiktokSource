package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.C07WH;
import X.C21231717w8;
import X.InterfaceC21201517rG;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPanelFrequentCallOptSerialImpl extends SerializableObjectBase<InterfaceC21201517rG> implements InterfaceC21201517rG, C07WH {
    public final boolean aLogOpt;
    public final boolean banSendGiftToSelf;
    public final boolean bottomTextOpt;
    public final boolean businessStateOpt;
    public final boolean giftCardSpOpt;
    public final boolean isBuffShowOpt;
    public final boolean itemListDataCache;
    public final boolean logGiftShowOpt;
    public final boolean newListOpt;
    public final boolean resourceOpt;
    public final boolean settingOpt;
    public final boolean wrapDialogIconModelOpt;

    @Override // X.InterfaceC21201517rG
    public boolean getALogOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJIIL, bool)).booleanValue();
    }

    public boolean getBanSendGiftToSelf() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21201517rG
    public boolean getBottomTextOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJIIJ, bool)).booleanValue();
    }

    public boolean getBusinessStateOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC21201517rG
    public boolean getGiftCardSpOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJI, bool)).booleanValue();
    }

    public boolean getItemListDataCache() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC21201517rG
    public boolean getLogGiftShowOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJIIJJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC21201517rG
    public boolean getNewListOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJIIIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21201517rG
    public boolean getResourceOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJIIIIZZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21201517rG
    public boolean getSettingOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJII, bool)).booleanValue();
    }

    @Override // X.InterfaceC21201517rG
    public boolean getWrapDialogIconModelOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LJ, bool)).booleanValue();
    }

    public boolean isBuffShowOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21201517rG.LLL.getClass();
        return ((Boolean) dataNode.get(C21231717w8.LIZJ, bool)).booleanValue();
    }
}
