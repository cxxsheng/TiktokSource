package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastInfo;
import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.GetPlayModeInfoResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PlayModeInfoResponse extends FlexModelBase<IPlayModeInfoResponse> implements IPlayModeInfoResponse {

    @SerializedName("guest_battle_info")
    public GuestBattleInfo battleInfo;

    @SerializedName("chorus_info")
    public ChorusInfo chorusInfo;

    @SerializedName("linkmic_game_info")
    public LinkMicGameInfo linkMicGameInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("star_wish_info")
    public LinkMicStarWishInfo linkMicStarWishInfo;

    @SerializedName("linkmic_play_mode_info")
    public LinkmicPlayModeInfo linkmicPlayModeInfo;

    @SerializedName("normal_paid_linkmic_info")
    public NormalPaidLinkmicInfo normalPaidLinkmicInfo;

    @SerializedName("screen_cast_info")
    public LinkScreenCastInfo screenCastInfo;

    @SerializedName("self_discipline_info")
    public SelfDisciplineInfo selfDisciplineInfo;

    @SerializedName("teamfight_info")
    public LinkMicTeamFightInfo teamFightInfo;

    @SerializedName("themed_competition_info")
    public ThemedCompetitionInfo themedCompetitionInfo;

    @SerializedName("toast")
    public String toast;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public IGuestBattleInfo getBattleInfo() {
        return this.battleInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public IChorusInfo getChorusInfo() {
        return this.chorusInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public ILinkMicGameInfo getLinkMicGameInfo() {
        return this.linkMicGameInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public ILinkMicStarWishInfo getLinkMicStarWishInfo() {
        return this.linkMicStarWishInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public LinkmicPlayModeInfo getLinkmicPlayModeInfo() {
        return this.linkmicPlayModeInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public INormalPaidLinkmicInfo getNormalPaidLinkmicInfo() {
        return this.normalPaidLinkmicInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public ILinkScreenCastInfo getScreenCastInfo() {
        return this.screenCastInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public ISelfDisciplineInfo getSelfDisciplineInfo() {
        return this.selfDisciplineInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public LinkMicTeamFightInfo getTeamFightInfo() {
        return this.teamFightInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public IThemedCompetitionInfo getThemedCompetitionInfo() {
        return this.themedCompetitionInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse
    public String getToast() {
        return this.toast;
    }

    public PlayModeInfoResponse() {
        super(IPlayModeInfoResponse.class);
        this.toast = "";
    }
}
