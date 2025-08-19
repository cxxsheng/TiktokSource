package com.bytedance.android.livesdk.chatroom.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILeaveChannelResponse extends FlexModel<ILeaveChannelResponse> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getControlType();

    long getLink_duration();

    long getPaid_count();

    long getTotalApplyNum();

    long getTotalLinkedNum();

    IUserInfoDuringLinkmic getUserInfoDuringLinkmic();

    void setControlType(int i);

    void setLink_duration(long j);

    void setPaid_count(long j);

    void setTotalApplyNum(long j);

    void setTotalLinkedNum(long j);

    void setUserInfoDuringLinkmic(IUserInfoDuringLinkmic iUserInfoDuringLinkmic);
}
