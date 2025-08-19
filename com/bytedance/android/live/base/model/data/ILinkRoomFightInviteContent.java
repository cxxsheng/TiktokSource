package com.bytedance.android.live.base.model.data;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multiscene.IRoomBattleMode;
import com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkRoomFightInviteContent extends FlexModel<ILinkRoomFightInviteContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getCrossRoomKind();

    String getIntroContent();

    String getInviteTips();

    IBaseUser getInviter();

    ILinkInviteRoomInfo getInviterRoomInfo();

    Integer getInviterRoomJoinStatus();

    IRoomBattleMode getRoomBattleMode();
}
