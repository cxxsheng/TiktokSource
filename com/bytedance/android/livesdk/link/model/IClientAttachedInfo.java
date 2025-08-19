package com.bytedance.android.livesdk.link.model;

import X.C0AXE;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IClientAttachedInfo extends FlexModel<IClientAttachedInfo> {
    public static final C0AXE Companion = C0AXE.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getImprId();

    String getInviteMode();

    String getInviterConnectCnt();

    String getInviterRoomStatus();

    String getListNum();

    String getPointTag();

    void setImprId(String str);

    void setInviteMode(String str);

    void setInviterConnectCnt(String str);

    void setInviterRoomStatus(String str);

    void setListNum(String str);

    void setPointTag(String str);
}
