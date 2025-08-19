package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.C07WH;
import X.C21218317ty;
import X.InterfaceC21218217tx;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPanelInitStateOptConfigSerialImpl extends SerializableObjectBase<InterfaceC21218217tx> implements InterfaceC21218217tx, C07WH {
    public final boolean changeReceiverModeOpt;
    public final boolean disableDialogResume;
    public final boolean disableQueryUserHonor;
    public final boolean selectTypeChangeOpt;
    public final boolean stateTransitionOpt;

    @Override // X.InterfaceC21218217tx
    public boolean getChangeReceiverModeOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218217tx.LLLF.getClass();
        return ((Boolean) dataNode.get(C21218317ty.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218217tx
    public boolean getDisableDialogResume() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218217tx.LLLF.getClass();
        return ((Boolean) dataNode.get(C21218317ty.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218217tx
    public boolean getDisableQueryUserHonor() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218217tx.LLLF.getClass();
        return ((Boolean) dataNode.get(C21218317ty.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218217tx
    public boolean getSelectTypeChangeOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218217tx.LLLF.getClass();
        return ((Boolean) dataNode.get(C21218317ty.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC21218217tx
    public boolean getStateTransitionOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218217tx.LLLF.getClass();
        return ((Boolean) dataNode.get(C21218317ty.LIZJ, bool)).booleanValue();
    }
}
