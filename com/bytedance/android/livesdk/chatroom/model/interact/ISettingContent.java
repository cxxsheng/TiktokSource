package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2597109zq;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent;
import com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent;
import com.bytedance.android.livesdk.chatroom.interact.model.ITeamFightConfigContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ISettingContent extends FlexModel<ISettingContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IApplicationReasonContent getApplicationReasonContent();

    IAudioSubtitleContent getAudioSubtitleContent();

    IDuoBattleConfigContent getDuoBattleConfigContent();

    IGuestBattleConfigContent getGuestBattleConfigContent();

    C2597109zq getGuestLinkContent();

    IKTVComponentContent getKtvComponentContent();

    ILinkmicInitInfoContent getLinkmicInitInfoContent();

    INormalPaidLinkmicAddPriceContent getNormalPaidLinkmicAddPriceContent();

    INormalPaidLinkmicDescContent getNormalPaidLinkmicDescContent();

    INormalPaidLinkmicSettingContent getNormalPaidLinkmicSettingContent();

    IRoomBattleSettingContent getRoomBattleSettingContent();

    ISelfDisciplineInfo getSelfDisciplineInfo();

    ITeamFightConfigContent getTeamFightConfigContent();
}
