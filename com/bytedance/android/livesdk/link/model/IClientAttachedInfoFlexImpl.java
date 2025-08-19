package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AXE;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IClientAttachedInfoFlexImpl extends FlexModelBase<IClientAttachedInfo> implements IClientAttachedInfo, C07WH {
    public String imprId;
    public String inviteMode;
    public String inviterConnectCnt;
    public String inviterRoomStatus;
    public String listNum;
    public String pointTag;

    public IClientAttachedInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IClientAttachedInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public String getImprId() {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C0AXE.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public String getInviteMode() {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C0AXE.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public String getInviterConnectCnt() {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C0AXE.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public String getInviterRoomStatus() {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C0AXE.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public String getListNum() {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C0AXE.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public String getPointTag() {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C0AXE.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public void setImprId(String str) {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        dataNode.set(C0AXE.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public void setInviteMode(String str) {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        dataNode.set(C0AXE.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public void setInviterConnectCnt(String str) {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        dataNode.set(C0AXE.LJI, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public void setInviterRoomStatus(String str) {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        dataNode.set(C0AXE.LJFF, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public void setListNum(String str) {
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        dataNode.set(C0AXE.LJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IClientAttachedInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        dataNode.initWith(reader, C0AXE.LJII);
    }

    @Override // com.bytedance.android.livesdk.link.model.IClientAttachedInfo
    public void setPointTag(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IClientAttachedInfo.Companion.getClass();
        dataNode.set(C0AXE.LIZIZ, value);
    }
}
