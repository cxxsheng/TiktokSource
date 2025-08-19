package com.bytedance.android.livesdk.chatroom.interact.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IRoomBattleSettingContent extends FlexModel<IRoomBattleSettingContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAcceptInvite();

    boolean getAcceptInviteLessThanThreeUser();

    long getBattleDuration();

    String getIntroContent();

    boolean getOnlyAcceptFollowingInvite();

    IRoomBattleThemeParam getRoomBattleThemeParam();

    void setAcceptInvite(boolean z);

    void setAcceptInviteLessThanThreeUser(boolean z);

    void setBattleDuration(long j);

    void setIntroContent(String str);

    void setOnlyAcceptFollowingInvite(boolean z);
}
