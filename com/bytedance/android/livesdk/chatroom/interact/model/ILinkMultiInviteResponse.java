package com.bytedance.android.livesdk.chatroom.interact.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMultiInviteResponse extends FlexModel<ILinkMultiInviteResponse> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<Long> getInvitedUserList();

    List<INoticeInfo> getNoticeInfoList();

    String getRemoteLinkerSessionId();

    void setRemoteLinkerSessionId(String str);
}
