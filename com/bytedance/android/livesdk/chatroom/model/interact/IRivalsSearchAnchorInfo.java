package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IRivalsSearchAnchorInfo extends FlexModel<IRivalsSearchAnchorInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAvatarThumb();

    String getBattleAttachedInfo();

    String getCustomVerify();

    String getDisplayId();

    long getFansNum();

    int getFollowType();

    int getGender();

    long getLinkStatus();

    String getLinkText();

    String getNickName();

    IRivalExtraInfo getRivalExtraInfo();

    IRoom getRoom();

    long getRoomId();

    String getSecUserId();

    long getShortId();

    String getSignExtra();

    String getStatusReason();

    List<IBattleRivalTag> getTags();

    String getUserId();
}
