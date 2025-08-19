package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.C07WH;
import X.C21235517wk;
import X.InterfaceC1651700syT;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPanelMutateOptSerialImpl extends SerializableObjectBase<InterfaceC1651700syT> implements InterfaceC1651700syT, C07WH {
    public final boolean aboveComponentSizeOpt;
    public final boolean carnivalMsgOpt;
    public final boolean expansionWidthOpt;
    public final boolean giftShowChangeOpt;
    public final boolean markingInfoOpt;
    public final boolean mergeGiftExtraMutate;
    public final boolean newBatchReduceOpt;
    public final boolean observeSelectBuffOpt;
    public final boolean observeTopViewModeOpt;
    public final boolean refreshSelectExtraOpt;
    public final boolean selectGiftExtraOpt;
    public final boolean seriesInfoOpt;

    @Override // X.InterfaceC1651700syT
    public boolean getAboveComponentSizeOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJIIIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getCarnivalMsgOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getExpansionWidthOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getGiftShowChangeOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getMarkingInfoOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getMergeGiftExtraMutate() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJIIJJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getNewBatchReduceOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJIIL, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getObserveSelectBuffOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJII, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getObserveTopViewModeOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJIIJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getRefreshSelectExtraOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getSelectGiftExtraOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LJIIIIZZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1651700syT
    public boolean getSeriesInfoOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1651700syT.LLLFF.getClass();
        return ((Boolean) dataNode.get(C21235517wk.LIZLLL, bool)).booleanValue();
    }
}
