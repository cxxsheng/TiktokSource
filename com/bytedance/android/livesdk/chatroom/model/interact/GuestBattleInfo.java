package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C918490Zts;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.data.GuestBattleInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GuestBattleInfo extends FlexModelBase<IGuestBattleInfo> implements IGuestBattleInfo {

    @SerializedName("start_operator_user_open_id")
    public String StartOperatorUserOpenId;

    @SerializedName("battle_id")
    public long battleId;

    @SerializedName("battle_id_str")
    public String battleIdStr;

    @SerializedName("battle_stage")
    public int battleStage;

    @SerializedName("status")
    public int battleStatus;

    @SerializedName("battle_type")
    public int battleType;

    @SerializedName("current_time")
    public long currentTime;

    @SerializedName("dress_id")
    public String dressId;
    public transient int finishReason;

    @SerializedName("finish_time")
    public long finishTime;
    public transient String finishToast;

    @SerializedName("ui_info")
    public GuestBattleUIInfo guestBattleUIInfo;

    @SerializedName("loser_num")
    public long loserNum;

    @SerializedName("results")
    public List<BattleResult> rawResults;
    public transient List<BattleResult> results;

    @SerializedName("score_type")
    public int scoreType;

    @SerializedName("show_duration")
    public long showDuration;
    public transient String sourceFrom;

    @SerializedName("sprint_duration")
    public long sprintDuration;

    @SerializedName("threshold")
    public long threshold;

    @SerializedName("ui_type")
    public long uiType;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public boolean getChestOn() {
        return false;
    }

    @ProtoMessage("webcast.data.BattleBonusInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class BattleBonusInfo extends FlexModelBase<IGuestBattleInfo.IBattleBonusInfo> implements IGuestBattleInfo.IBattleBonusInfo {

        @SerializedName("gift_from_user_id")
        public Long _giftFromUserId;

        @SerializedName("gift_from_user_open_id")
        public String _giftFromUserOpenId;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleBonusInfo
        public String getGiftFromUserOpenId() {
            return this._giftFromUserOpenId;
        }

        public BattleBonusInfo() {
            super(IGuestBattleInfo.IBattleBonusInfo.class);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleBonusInfo
        public long getGiftFromUserId() {
            return this._giftFromUserId.longValue();
        }
    }

    @ProtoMessage("webcast.data.BattleResult")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class BattleResult extends FlexModelBase<IGuestBattleInfo.IBattleResult> implements Comparable<BattleResult>, IGuestBattleInfo.IBattleResult {

        @SerializedName("bonus_info")
        public BattleBonusInfo bonusInfo;

        @SerializedName("contributors")
        public GuestBattleContributors contributors;
        public transient boolean crown;

        @SerializedName("crown_info")
        public GuestBattleUserGradeInfo crownInfo;
        public transient boolean firstCrown;
        public transient boolean firstPoop;

        @SerializedName("force_play")
        public boolean forcePlay;

        @SerializedName("guest_id")
        public long guestId;

        @SerializedName("guest_id_str")
        public String guestIdStr;

        @SerializedName("guest_open_id")
        public String guestOpenId;

        @SerializedName("guest_open_id_str")
        public String guestOpenIdStr;
        public transient int level;

        @SerializedName("nickname")
        public String nickName;
        public transient boolean poop;

        @SerializedName("quick_interact")
        public LinkMicQuickInteract quickInteract;

        @SerializedName("rank")
        public int rank;
        public transient boolean rankFirst;
        public transient boolean rankLast;

        @SerializedName("role")
        public int role;

        @SerializedName("score")
        public String score;

        @SerializedName("score_fuzzy")
        public String scoreFuzzy;

        @SerializedName("score_num")
        public long scoreNum;
        public transient boolean showFirstEffect;

        @SerializedName("title_sponsor")
        public User titleSponsor;

        @SerializedName("user")
        public User user;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public IGuestBattleInfo.IGuestBattleContributors getContributors() {
            return null;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public IGuestBattleInfo.IGuestBattleContributors getContributorsFlex() {
            return this.contributors;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean getCrown() {
            return this.crown;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public IGuestBattleUserGradeInfo getCrownInfo() {
            return this.crownInfo;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean getFirstCrown() {
            return this.firstCrown;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean getFirstPoop() {
            return this.firstPoop;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public long getGuestIdFlex() {
            return this.guestId;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public int getLevel() {
            return this.level;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public String getNickName() {
            return this.nickName;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean getPoop() {
            return this.poop;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public ILinkMicQuickInteract getQuickInteract() {
            return this.quickInteract;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public int getRank() {
            return this.rank;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean getRankFirst() {
            return this.rankFirst;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean getRankLast() {
            return this.rankLast;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public int getRole() {
            return this.role;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public String getScore() {
            return this.score;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public String getScoreFlex() {
            return this.score;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public String getScoreFuzzy() {
            return this.scoreFuzzy;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public String getScoreFuzzyFlex() {
            return this.scoreFuzzy;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public long getScoreNum() {
            return this.scoreNum;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean getShowFirstEffect() {
            return this.showFirstEffect;
        }

        public boolean isCrown() {
            return this.crown;
        }

        public boolean isFirstCrown() {
            return this.firstCrown;
        }

        public boolean isFirstPoop() {
            return this.firstPoop;
        }

        public boolean isPoop() {
            return this.poop;
        }

        public boolean isRankFirst() {
            return this.rankFirst;
        }

        public boolean isRankLast() {
            return this.rankLast;
        }

        public BattleResult() {
            super(IGuestBattleInfo.IBattleResult.class);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public String getGuestIdFlexStr() {
            return UserIdCompat.CC.userId(this.guestIdStr, this.guestOpenId);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public String getGuestIdStr() {
            return UserIdCompat.CC.userId(this.guestIdStr, this.guestOpenIdStr);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public boolean isRankNormal() {
            if (!this.crown && !this.poop) {
                return true;
            }
            return false;
        }

        public BattleResult copyOrigin() {
            BattleResult battleResult = new BattleResult();
            battleResult.guestId = this.guestId;
            battleResult.guestOpenId = this.guestOpenId;
            battleResult.score = this.score;
            battleResult.scoreFuzzy = this.scoreFuzzy;
            battleResult.contributors = this.contributors;
            battleResult.rank = this.rank;
            battleResult.quickInteract = this.quickInteract;
            battleResult.crownInfo = this.crownInfo;
            battleResult.nickName = this.nickName;
            battleResult.scoreNum = this.scoreNum;
            battleResult.role = this.role;
            return battleResult;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public BattleResult copy() {
            BattleResult battleResult = new BattleResult();
            battleResult.guestId = this.guestId;
            battleResult.guestOpenId = this.guestOpenId;
            battleResult.score = this.score;
            battleResult.scoreFuzzy = this.scoreFuzzy;
            battleResult.contributors = this.contributors;
            battleResult.rank = this.rank;
            battleResult.rankFirst = this.rankFirst;
            battleResult.rankLast = this.rankLast;
            battleResult.crown = this.crown;
            battleResult.level = this.level;
            battleResult.firstCrown = this.firstCrown;
            battleResult.poop = this.poop;
            battleResult.quickInteract = this.quickInteract;
            battleResult.crownInfo = this.crownInfo;
            battleResult.nickName = this.nickName;
            battleResult.scoreNum = this.scoreNum;
            battleResult.role = this.role;
            return battleResult;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BattleResult{guestId=");
            sb.append(getGuestIdStr());
            sb.append(", score='");
            sb.append(this.score);
            sb.append('\'');
            sb.append(", role=");
            sb.append(this.role);
            sb.append(", scoreFuzzy='");
            sb.append(this.scoreFuzzy);
            sb.append('\'');
            sb.append(", contributors=");
            sb.append(this.contributors);
            sb.append(", rank=");
            sb.append(this.rank);
            sb.append(", quickInteract=");
            sb.append(this.quickInteract);
            sb.append(", crownInfo=");
            sb.append(this.crownInfo);
            sb.append(", nickName='");
            sb.append(this.nickName);
            sb.append('\'');
            sb.append(", rankFirst=");
            sb.append(this.rankFirst);
            sb.append(", rankLast=");
            sb.append(this.rankLast);
            sb.append(", crown=");
            sb.append(this.crown);
            sb.append(", crownLevel=");
            sb.append(this.level);
            sb.append(", showUpgradeEffect=");
            sb.append(this.firstCrown);
            sb.append(", heartBroken=");
            sb.append(this.poop);
            sb.append(", showFirstEffect=");
            sb.append(this.showFirstEffect);
            sb.append(", scoreNum=");
            sb.append(this.scoreNum);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setCrown(boolean z) {
            this.crown = z;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setFirstCrown(boolean z) {
            this.firstCrown = z;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setFirstPoop(boolean z) {
            this.firstPoop = z;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setLevel(int i) {
            this.level = i;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setNickName(String str) {
            this.nickName = str;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setPoop(boolean z) {
            this.poop = z;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setRank(int i) {
            this.rank = i;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setRankFirst(boolean z) {
            this.rankFirst = z;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setRankLast(boolean z) {
            this.rankLast = z;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setRole(int i) {
            this.role = i;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setScore(String str) {
            this.score = str;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setScoreFuzzy(String str) {
            this.scoreFuzzy = str;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setScoreNum(long j) {
            this.scoreNum = j;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setShowFirstEffect(boolean z) {
            this.showFirstEffect = z;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setContributors(IGuestBattleInfo.IGuestBattleContributors iGuestBattleContributors) {
            this.contributors = (GuestBattleContributors) iGuestBattleContributors;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setCrownInfo(IGuestBattleUserGradeInfo iGuestBattleUserGradeInfo) {
            this.crownInfo = (GuestBattleUserGradeInfo) iGuestBattleUserGradeInfo;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setQuickInteract(ILinkMicQuickInteract iLinkMicQuickInteract) {
            this.quickInteract = (LinkMicQuickInteract) iLinkMicQuickInteract;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IBattleResult
        public void setGuestIdStr(String str) {
            this.guestIdStr = str;
            this.guestOpenIdStr = str;
            this.guestId = C918490Zts.LJFF(str);
            this.guestOpenId = str;
        }

        @Override // java.lang.Comparable
        public int compareTo(BattleResult battleResult) {
            int i = this.rank;
            int i2 = battleResult.rank;
            if (i == i2) {
                return 0;
            }
            if (i == 0) {
                return 1;
            }
            if (i2 == 0) {
                return -1;
            }
            return i - i2;
        }
    }

    @ProtoMessage("webcast.data.GuestBattleContributors")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GuestBattleContributors extends FlexModelBase<IGuestBattleInfo.IGuestBattleContributors> implements IGuestBattleInfo.IGuestBattleContributors {

        @SerializedName("open_ids")
        public List<String> _openIds;

        @SerializedName("user_ids")
        public List<Long> _userIds;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IGuestBattleContributors
        public List<Long> getUserIdsFlex() {
            return this._userIds;
        }

        public GuestBattleContributors() {
            super(IGuestBattleInfo.IGuestBattleContributors.class);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo.IGuestBattleContributors
        public List<String> getUserIds() {
            return UserIdCompat.CC.userIds(this._userIds, this._openIds);
        }
    }

    @ProtoMessage("webcast.data.GuestBattleGradeItem")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GuestBattleGradeItem extends FlexModelBase<IGuestBattleGradeItem> implements IGuestBattleGradeItem {

        @SerializedName("is_full_level")
        public boolean isFullLevel;

        @SerializedName("level")
        public long level;

        @SerializedName("level_str")
        public String levelStr;

        @SerializedName("score")
        public long score;

        @SerializedName("score_str")
        public String scoreStr;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleGradeItem
        public long getLevel() {
            return this.level;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleGradeItem
        public String getLevelStr() {
            return this.levelStr;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleGradeItem
        public long getScore() {
            return this.score;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleGradeItem
        public String getScoreStr() {
            return this.scoreStr;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleGradeItem
        public boolean isIsFullLevel() {
            return this.isFullLevel;
        }

        public GuestBattleGradeItem() {
            super(IGuestBattleGradeItem.class);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuestBattleGradeItem{level=");
            sb.append(this.level);
            sb.append(", levelStr='");
            sb.append(this.levelStr);
            sb.append('\'');
            sb.append(", score=");
            sb.append(this.score);
            sb.append(", scoreStr='");
            sb.append(this.scoreStr);
            sb.append('\'');
            sb.append(", isFullLevel=");
            sb.append(this.isFullLevel);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    @ProtoMessage("webcast.data.GuestBattleUIInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GuestBattleUIInfo extends FlexModelBase<IGuestBattleUIInfo> implements IGuestBattleUIInfo {

        @SerializedName("hot_battle_open_animation")
        public IImageModel hotBattleAnimation;

        @SerializedName("open_animation")
        public ImageModel openAnimation;

        @SerializedName("score_icon")
        public ImageModel scoreIcon;

        @SerializedName("sprint_open_animation")
        public IImageModel sprintAnimation;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUIInfo
        public IImageModel getHotBattleAnimation() {
            return this.hotBattleAnimation;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUIInfo
        public IImageModel getOpenAnimation() {
            return this.openAnimation;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUIInfo
        public IImageModel getScoreIcon() {
            return this.scoreIcon;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUIInfo
        public IImageModel getSprintAnimation() {
            return this.sprintAnimation;
        }

        public GuestBattleUIInfo() {
            super(IGuestBattleUIInfo.class);
        }
    }

    @ProtoMessage("webcast.data.GuestBattleUserGradeInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GuestBattleUserGradeInfo extends FlexModelBase<IGuestBattleUserGradeInfo> implements IGuestBattleUserGradeInfo {

        @SerializedName("cur_grade")
        public GuestBattleGradeItem curGrade;

        @SerializedName("next_grade")
        public GuestBattleGradeItem nextGrade;

        @SerializedName("upgrade_score")
        public long upgradeScore;

        @SerializedName("upgrade_score_str")
        public String upgradeScoreStr;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUserGradeInfo
        public IGuestBattleGradeItem getCurGrade() {
            return this.curGrade;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUserGradeInfo
        public IGuestBattleGradeItem getNextGrade() {
            return this.nextGrade;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUserGradeInfo
        public long getUpgradeScore() {
            return this.upgradeScore;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUserGradeInfo
        public String getUpgradeScoreStr() {
            return this.upgradeScoreStr;
        }

        public GuestBattleUserGradeInfo() {
            super(IGuestBattleUserGradeInfo.class);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuestBattleUserGradeInfo{curGrade=");
            sb.append(this.curGrade);
            sb.append(", nextGrade=");
            sb.append(this.nextGrade);
            sb.append(", upgradeScore=");
            sb.append(this.upgradeScore);
            sb.append(", upgradeScoreStr='");
            sb.append(this.upgradeScoreStr);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public long getBattleId() {
        return this.battleId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public int getBattleStage() {
        return this.battleStage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public int getBattleStatus() {
        return this.battleStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public long getCurrentTime() {
        return this.currentTime;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public String getDressId() {
        return this.dressId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public int getFinishReason() {
        return this.finishReason;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public long getFinishTime() {
        return this.finishTime;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public String getFinishToast() {
        return this.finishToast;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public IGuestBattleUIInfo getGuestBattleUIInfo() {
        return this.guestBattleUIInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public long getLoserNum() {
        return this.loserNum;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public List<IGuestBattleInfo.IBattleResult> getRawResults() {
        return this.rawResults;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public int getScoreType() {
        return this.scoreType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public long getShowDuration() {
        return this.showDuration;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public String getSourceFrom() {
        return this.sourceFrom;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public long getUiType() {
        return this.uiType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public List<IGuestBattleInfo.IBattleResult> getResults() {
        return KotlinTypeUtilsKt.LIZ(this.results);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public List<IGuestBattleInfo.IBattleResult> getResultsFlex() {
        return KotlinTypeUtilsKt.LIZ(this.results);
    }

    public GuestBattleInfo() {
        super(IGuestBattleInfo.class);
        this.loserNum = 1L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattleInfo{battleId=");
        sb.append(this.battleId);
        sb.append(", battleType=");
        sb.append(this.battleType);
        sb.append(", status=");
        sb.append(this.battleStatus);
        sb.append(", results{");
        sb.append(battleResultsToString(this.results));
        sb.append("}, currentTime=");
        sb.append(this.currentTime);
        sb.append(", finishTime=");
        sb.append(this.finishTime);
        sb.append(", showDuration=");
        sb.append(this.showDuration);
        sb.append(", sourceFrom=");
        sb.append(this.sourceFrom);
        sb.append(", loserNum=");
        sb.append(this.loserNum);
        sb.append(", dressId=");
        sb.append(this.dressId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setBattleStage(int i) {
        this.battleStage = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setDressId(String str) {
        this.dressId = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setFinishReason(int i) {
        this.finishReason = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setFinishTime(long j) {
        this.finishTime = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setFinishToast(String str) {
        this.finishToast = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setLoserNum(long j) {
        this.loserNum = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setShowDuration(long j) {
        this.showDuration = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setSourceFrom(String str) {
        this.sourceFrom = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setUiType(long j) {
        this.uiType = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setRawResults(List<? extends IGuestBattleInfo.IBattleResult> list) {
        this.rawResults = KotlinTypeUtilsKt.LIZ(list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo
    public void setResults(List<? extends IGuestBattleInfo.IBattleResult> list) {
        this.results = KotlinTypeUtilsKt.LIZ(list);
    }

    public BattleResult findBattleResult(LinkPlayerInfo linkPlayerInfo) {
        if (linkPlayerInfo != null && linkPlayerInfo.getUser() != null) {
            return findBattleResult(C918490Zts.LJFF(linkPlayerInfo.getUser().getIdString()));
        }
        return null;
    }

    public BattleResult findBattleResult(long j) {
        List<BattleResult> list = this.results;
        if (list != null && !list.isEmpty()) {
            for (BattleResult battleResult : this.results) {
                if (battleResult.guestId == j) {
                    return battleResult;
                }
            }
        }
        return null;
    }

    public String battleResultsToString(List<BattleResult> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder("size:");
            sb.append(list.size());
            sb.append("[");
            Iterator<BattleResult> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
                sb.append(';');
            }
            sb.append("]");
            return sb.toString();
        }
        return "[]";
    }
}
