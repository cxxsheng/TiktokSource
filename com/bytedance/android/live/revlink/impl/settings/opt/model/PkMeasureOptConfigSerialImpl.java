package com.bytedance.android.live.revlink.impl.settings.opt.model;

import X.C07WH;
import X.C21077617Tn;
import X.InterfaceC20885216hL;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PkMeasureOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20885216hL> implements InterfaceC20885216hL, C07WH {
    public final boolean enterRoomPkProgressNoAnim;
    public final boolean pkLynxOpt;
    public final boolean pkProgressBarOpt;
    public final int pkTitleHeight;
    public final boolean pkTitleOpt;
    public final boolean voteBarOpt;

    @Override // X.InterfaceC20885216hL
    public boolean getEnterRoomPkProgressNoAnim() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885216hL.LLIL.getClass();
        return ((Boolean) dataNode.get(C21077617Tn.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885216hL
    public boolean getPkLynxOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885216hL.LLIL.getClass();
        return ((Boolean) dataNode.get(C21077617Tn.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885216hL
    public boolean getPkProgressBarOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885216hL.LLIL.getClass();
        return ((Boolean) dataNode.get(C21077617Tn.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885216hL
    public int getPkTitleHeight() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885216hL.LLIL.getClass();
        return ((Integer) dataNode.get(C21077617Tn.LJI, 30)).intValue();
    }

    @Override // X.InterfaceC20885216hL
    public boolean getPkTitleOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885216hL.LLIL.getClass();
        return ((Boolean) dataNode.get(C21077617Tn.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885216hL
    public boolean getVoteBarOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885216hL.LLIL.getClass();
        return ((Boolean) dataNode.get(C21077617Tn.LIZLLL, bool)).booleanValue();
    }
}
