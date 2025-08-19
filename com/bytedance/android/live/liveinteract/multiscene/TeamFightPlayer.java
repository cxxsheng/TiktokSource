package com.bytedance.android.live.liveinteract.multiscene;

import X.C918490Zts;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.LinkmicTeamfightPlayer")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TeamFightPlayer extends FlexModelBase<ITeamFightPlayer> implements ITeamFightPlayer {

    @SerializedName("contributors")
    public TeamFightContributors contributors;
    public boolean isDressUpdated;
    public boolean isGrownDowngrade;
    public boolean isGrownUpgrade;
    public LinkMicQuickInteract quickInteract;

    @SerializedName("role")
    public int role;

    @SerializedName("score")
    public long score;

    @SerializedName("score_fuzzy")
    public String scoreFuzzy;

    @SerializedName("score_str")
    public String scoreStr;
    public long serverTeamId;

    @SerializedName("title_sponsor")
    public User titleSponsor;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("open_id")
    public String userOpenId;

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public boolean isGrownUpgrade() {
        return false;
    }

    @ProtoMessage("webcast.data.LinkmicTeamfightContributors")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class TeamFightContributors extends FlexModelBase<ITeamFightPlayer.ITeamFightContributors> implements ITeamFightPlayer.ITeamFightContributors {

        @SerializedName("user_ids")
        public List<Long> userIds;

        @SerializedName("open_ids")
        public List<String> userOpenIds;

        @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer.ITeamFightContributors
        public List<Long> getUserIdsFlex() {
            return this.userIds;
        }

        public TeamFightContributors() {
            super(ITeamFightPlayer.ITeamFightContributors.class);
        }

        @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer.ITeamFightContributors
        public List<String> getUserIds() {
            return UserIdCompat.CC.userIds(this.userIds, this.userOpenIds);
        }

        @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer.ITeamFightContributors
        public boolean contains(String str) {
            List<String> userIds = getUserIds();
            if (userIds == null) {
                return false;
            }
            return userIds.contains(str);
        }

        public boolean contains(long j) {
            List<Long> list = this.userIds;
            if (list == null) {
                return false;
            }
            return list.contains(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public ITeamFightPlayer.ITeamFightContributors getContributorsFlex() {
        return this.contributors;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public ILinkMicQuickInteract getQuickInteract() {
        return this.quickInteract;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public int getRole() {
        return this.role;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public long getScoreFlex() {
        return this.score;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public String getScoreFuzzyFlex() {
        return this.scoreFuzzy;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public String getScoreStrFlex() {
        return this.scoreStr;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public long getServerTeamId() {
        return this.serverTeamId;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public boolean isDressUpdated() {
        return this.isDressUpdated;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public boolean isGrownDowngrade() {
        return this.isGrownDowngrade;
    }

    public TeamFightPlayer() {
        super(ITeamFightPlayer.class);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public String getUserIdString() {
        return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.userOpenId);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FightPlayer{uid=");
        sb.append(getUserIdString());
        sb.append(", score='");
        sb.append(this.scoreStr);
        sb.append('\'');
        sb.append(", role=");
        sb.append(this.role);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setDressUpdated(boolean z) {
        this.isDressUpdated = z;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setGrownDowngrade(boolean z) {
        this.isGrownDowngrade = z;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setGrownUpgrade(boolean z) {
        this.isGrownUpgrade = z;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setRole(int i) {
        this.role = i;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setScoreFlex(long j) {
        this.score = j;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setServerTeamId(long j) {
        this.serverTeamId = j;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setQuickInteract(ILinkMicQuickInteract iLinkMicQuickInteract) {
        this.quickInteract = (LinkMicQuickInteract) iLinkMicQuickInteract;
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer
    public void setUserIdString(String str) {
        this.userId = C918490Zts.LJFF(str);
        this.userOpenId = str;
    }
}
