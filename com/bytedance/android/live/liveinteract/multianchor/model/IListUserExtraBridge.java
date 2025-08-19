package com.bytedance.android.live.liveinteract.multianchor.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IListUserExtraBridge extends FlexModel<IListUserExtraBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAppId();

    long getClientVersion();

    long getCurrentTime();

    String getDevicePlatform();

    long getExpectLeaveTime();

    long getFanTicket();

    String getFanTicketFuzzyStr();

    String getFanTicketRealStr();

    long getJoinChannelTime();

    int getListUserRole();

    boolean isHost();
}
