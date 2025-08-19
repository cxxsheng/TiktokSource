package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17WH;
import X.InterfaceC20903016kD;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AnchorLinkOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20903016kD> implements InterfaceC20903016kD, C07WH {
    public final boolean autoMatchReplyFix;
    public final boolean battleStatsRetryEnable;
    public final boolean channelIdOpt;
    public final boolean checkListVersion;
    public final boolean coupleBeInvitedOpt;
    public final boolean invitePanelShowOpt;
    public final boolean joinFailedOpt;
    public final boolean linkReplyFailedOpt;
    public final boolean linkResetOpt;
    public final boolean listInvalidRetryEnable;
    public final boolean listRetryEnable;
    public final boolean multiMatchOpt;
    public final boolean pkInviteFailedOpt;
    public final boolean pkResetOpt;

    public boolean getAutoMatchReplyFix() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getBattleStatsRetryEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJIILIIL, bool)).booleanValue();
    }

    public boolean getChannelIdOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getCheckListVersion() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getCoupleBeInvitedOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJIIJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getInvitePanelShowOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJIILJJIL, bool)).booleanValue();
    }

    public boolean getJoinFailedOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LIZLLL, bool)).booleanValue();
    }

    public boolean getLinkReplyFailedOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getLinkResetOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJIIIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getListInvalidRetryEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJIIL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getListRetryEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJIIJJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getMultiMatchOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJII, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getPkInviteFailedOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20903016kD
    public boolean getPkResetOpt() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20903016kD.LJLLI.getClass();
        return ((Boolean) dataNode.get(C17WH.LJIIIIZZ, bool)).booleanValue();
    }
}
