package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface IAudienceSetting extends FlexModel<IAudienceSetting> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getIsTurnOn();

    List<ILinkmicSetting> getSettings();

    boolean isAcceptNeedVerified();

    boolean isAudioChatAcceptNeedVerified();

    boolean isAudioChatOnlyAcceptFollowerApply();

    boolean isIntimateChatAcceptNeedVerified();

    boolean isIntimateChatOnlyJoinThroughInvitation();

    boolean isIntimateOnlyAcceptFollowerApply();

    boolean isVideoTalkOnlyAcceptFollower();

    void setAcceptNeedVerified(boolean z);

    void setAudioChatAcceptNeedVerified(boolean z);

    void setAudioChatOnlyAcceptFollowerApply(boolean z);

    void setIntimateChatAcceptNeedVerified(boolean z);

    void setIntimateChatOnlyJoinThroughInvitation(boolean z);

    void setIntimateOnlyAcceptFollowerApply(boolean z);

    void setIsTurnOn(int i);

    void setSettingsExt(List<ILinkmicSetting> list);

    void setVideoTalkOnlyAcceptFollower(boolean z);
}
