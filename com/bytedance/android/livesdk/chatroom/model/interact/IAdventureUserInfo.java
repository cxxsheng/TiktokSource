package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IAdventureUserInfo extends FlexModel<IAdventureUserInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAvatarThumb();

    long getAwemeUserId();

    int getCallStatus();

    List<String> getInviteUsersString();

    long getInvitedCount();

    IImageModel getNewImIconWithLevel();

    String getNick_name();

    String getOpenUserId();

    long getRank();

    long getScore();

    String getUserIdString();

    int getUserStatus();

    boolean isIsMvp();
}
