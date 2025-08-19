package com.bytedance.android.live.liveinteract.multiscene;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.data.LinkmicTeamfightInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicTeamFightInfo extends FlexModelBase<ILinkMicTeamFightInfo> implements ILinkMicTeamFightInfo {

    @SerializedName("current_time_ms")
    public long currentTime;

    @SerializedName("dress_id")
    public String dressId;

    @SerializedName("duration")
    public long duration;

    @SerializedName("status")
    public int fightStatus;

    @SerializedName("type")
    public int fightType;
    public transient int finishReason;

    @SerializedName("initiator_anchor_id")
    public long initiatorAnchorId;

    @SerializedName("initiator_anchor_open_id")
    public String initiatorAnchorOpenId;

    @SerializedName("initiator_user_id")
    public long initiatorUserId;

    @SerializedName("initiator_user_open_id")
    public String initiatorUserOpenId;

    @SerializedName("pk_bar_style")
    public int pkBarStyle;

    @SerializedName("punish_duration")
    public long punishDuration;

    @SerializedName("punish_start_time")
    public long punishStartTime;

    @SerializedName("room_battle_content")
    public TeamfightRoomBattleContent roomBattleContent;

    @SerializedName("score_type")
    public int scoreType;

    @SerializedName("show_duration")
    public long showDuration;

    @SerializedName("show_start_time")
    public long showStartTime;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("TeamBattleTeamType")
    public int teamBattleType;

    @SerializedName("teamfight_id")
    public long teamFightId;

    @SerializedName("teamfight_id_str")
    public String teamFightIdStr;
    public transient List<TeamFightPlayer> teamFightPlayers;

    @SerializedName("team_infos")
    public List<TeamFightTeamInfo> teamInfos;

    @SerializedName("win_team_id")
    public Long winTeamId;

    @SerializedName("win_team_id_str")
    public String winTeamIdStr;

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getCurrentTime() {
        return this.currentTime;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public String getDressId() {
        return this.dressId;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getDuration() {
        return this.duration;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public int getFightStatus() {
        return this.fightStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public int getFightType() {
        return this.fightType;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public int getFinishReason() {
        return this.finishReason;
    }

    public String getInitiatorAnchorOpenId() {
        return this.initiatorAnchorOpenId;
    }

    public String getInitiatorUserOpenId() {
        return this.initiatorUserOpenId;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public int getPkBarStyle() {
        return this.pkBarStyle;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getPunishDuration() {
        return this.punishDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getPunishStartTime() {
        return this.punishStartTime;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public TeamfightRoomBattleContent getRoomBattleContent() {
        return this.roomBattleContent;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public int getScoreType() {
        return this.scoreType;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getShowDuration() {
        return this.showDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getShowStartTime() {
        return this.showStartTime;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public int getTeamBattleType() {
        return this.teamBattleType;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public long getTeamFightId() {
        return this.teamFightId;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public String getTeamFightIdStr() {
        return this.teamFightIdStr;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public List<TeamFightTeamInfo> getTeamInfos() {
        return this.teamInfos;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public String getWinTeamIdStr() {
        return this.winTeamIdStr;
    }

    public LinkMicTeamFightInfo() {
        super(ILinkMicTeamFightInfo.class);
    }

    public boolean isTeamFightInfo() {
        if (this.fightType == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public String getInitiatorAnchorId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.initiatorAnchorId), this.initiatorAnchorOpenId);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public String getInitiatorUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.initiatorUserId), this.initiatorUserOpenId);
    }

    public boolean isLinkRoomFightInfo() {
        if (this.fightType == 2) {
            return true;
        }
        return false;
    }

    public boolean useRelativePkBar() {
        if (this.pkBarStyle == 2) {
            return true;
        }
        return false;
    }

    public boolean canStartFight() {
        List<TeamFightTeamInfo> list = this.teamInfos;
        if (list == null || list.size() <= 1 || !TeamFightTeamInfoKt.LIZ(this.teamInfos.get(0)) || !TeamFightTeamInfoKt.LIZ(this.teamInfos.get(1))) {
            return false;
        }
        return true;
    }

    public String toSimpleString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamFightInfo{fightId=");
        sb.append(this.teamFightId);
        sb.append(", status=");
        sb.append(this.fightStatus);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public List<TeamFightPlayer> fightPlayers() {
        ArrayList arrayList = new ArrayList();
        List<TeamFightTeamInfo> list = this.teamInfos;
        if (list != null && !list.isEmpty()) {
            for (TeamFightTeamInfo teamFightTeamInfo : this.teamInfos) {
                if (teamFightTeamInfo != null) {
                    Iterator<ITeamFightPlayer> it = teamFightTeamInfo.getPlayers().iterator();
                    while (it.hasNext()) {
                        it.next().setServerTeamId(teamFightTeamInfo.getTeamId());
                    }
                    arrayList.addAll(teamFightTeamInfo.getPlayers());
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public Long getWinTeamId() {
        List<TeamFightTeamInfo> list = this.teamInfos;
        long j = 0;
        if (list != null && !list.isEmpty()) {
            long score = 0;
            long teamId = 0;
            for (TeamFightTeamInfo teamFightTeamInfo : this.teamInfos) {
                if (teamFightTeamInfo != null) {
                    if (teamFightTeamInfo.getScore() > score) {
                        teamId = teamFightTeamInfo.getTeamId();
                        score = teamFightTeamInfo.getScore();
                    } else if (teamFightTeamInfo.getScore() == score) {
                        teamId = 0;
                    }
                }
            }
            if (score > 0) {
                j = teamId;
            }
            return Long.valueOf(j);
        }
        return 0L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamFightInfo{ id=");
        sb.append(this.teamFightId);
        sb.append(", type=");
        sb.append(this.fightType);
        sb.append(", status=");
        sb.append(this.fightStatus);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", punishStartTime=");
        sb.append(this.punishStartTime);
        sb.append(", punishDuration=");
        sb.append(this.punishDuration);
        sb.append(", teamInfos=");
        sb.append(this.teamInfos);
        sb.append(", winTeamId=");
        sb.append(this.winTeamId);
        sb.append(", pkBar=");
        sb.append(this.pkBarStyle);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append(", room_battle_content=");
        sb.append(this.roomBattleContent);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public void setFinishReason(int i) {
        this.finishReason = i;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public void setTeamBattleType(int i) {
        this.teamBattleType = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo
    public void setTeamInfos(List<? extends TeamFightTeamInfo> list) {
        this.teamInfos = list;
    }

    public int getUserTeamId(String str) {
        List<TeamFightTeamInfo> list = this.teamInfos;
        if (list != null && !list.isEmpty()) {
            for (TeamFightTeamInfo teamFightTeamInfo : this.teamInfos) {
                if (teamFightTeamInfo != null && TeamFightTeamInfoKt.getFightPlayerById(teamFightTeamInfo, String.valueOf(str)) != null) {
                    return (int) teamFightTeamInfo.getTeamId();
                }
            }
        }
        return 0;
    }
}
