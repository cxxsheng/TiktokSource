package com.bytedance.android.livesdk.link.model;

import X.C268140AWb;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IRivalsSearchAnchorInfo extends FlexModel<IRivalsSearchAnchorInfo> {
    public static final C268140AWb Companion = C268140AWb.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBattleActivityUser getActivityUser();

    IImageModel getAvatarThumb();

    String getBattleAttachedInfo();

    String getCustomVerify();

    String getDisplayId();

    long getFansNum();

    int getFollowType();

    long getGender();

    long getLinkStatus();

    String getLinkText();

    String getNickName();

    IRivalExtraInfo getRivalExtraInfo();

    IRoom getRoom();

    long getRoomId();

    String getRoomStatusDesc();

    String getSecUid();

    long getShortId();

    String getSignExtra();

    String getStatusReason();

    List<IBattleRivalTag> getTags();

    String getUserId();
}
