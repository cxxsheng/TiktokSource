package com.bytedance.android.livesdk.chatroom.event;

import X.C076L;
import X.C1955507eY;
import X.C918490Zts;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public class UserProfileEvent {
    public String enterMethod;
    public HashMap<String, String> extraFollowParams;
    public Map<String, String> extraProfileClickUserLog;
    public Map<String, String> extraProfileShowLog;
    public boolean fallbackFromLynx;
    public boolean forceNoRotate;
    public boolean forceShowRoomEntrance;
    public boolean forceShowToast;
    public int fromRoomChannelType;
    public String interactLogLabel;
    public boolean intercomHideUserCard;
    public boolean isAnonymous;
    public boolean isForceSecret;
    public boolean isFromInteractEmojiPanel;
    public boolean isFromOtherIntercomRoom;
    public boolean isFromRecommendDialog;
    public int isFromUserNickname;
    public boolean isShortVideoAuthor;
    public boolean isSkipExistPanelCheck;
    public boolean isSkipPrivacyCheck;
    public String ksongToUserType;
    public String ksongUserType;
    public String ktvChallengePlayerType;
    public C1955507eY mChannelLinkReportModel;
    public IMessage mClickFromMessage;
    public String mClickUserPosition;
    public C076L mCommentReportModel;
    public String mEventModule;
    public String mReportSource;
    public String mReportTypeForLog;
    public String mSource;
    public String mUserStatus;
    public int mysteryMan;
    public int order;
    public String reportObject;
    public String reportType;
    public String requestPage;
    public String secUserId;
    public boolean showSendGift;
    public String toCommentCategory;
    public String toDiscussionBoardCommentId;
    public String unionId;
    public IBaseUser user;
    public long userId;
    public String userIdStr;
    public String userSecId;
    public String vsFollowPosition;
    public String wearId;

    public String getClickUserPosition() {
        return this.mClickUserPosition;
    }

    public HashMap<String, String> getExtraFollowParams() {
        return this.extraFollowParams;
    }

    public Map<String, String> getExtraProfileClickUserLog() {
        return this.extraProfileClickUserLog;
    }

    public Map<String, String> getExtraProfileShowLog() {
        return this.extraProfileShowLog;
    }

    public String getKsongToUserType() {
        return this.ksongToUserType;
    }

    public String getKsongUserType() {
        return this.ksongUserType;
    }

    public int getOrder() {
        return this.order;
    }

    public String getReportObject() {
        return this.reportObject;
    }

    public boolean getShowSendGift() {
        return this.showSendGift;
    }

    public String getVsFollowPosition() {
        return this.vsFollowPosition;
    }

    public boolean isFallbackFromLynx() {
        return this.fallbackFromLynx;
    }

    public boolean isForceSecret() {
        return this.isForceSecret;
    }

    public boolean isFromOtherIntercomRoom() {
        return this.isFromOtherIntercomRoom;
    }

    public boolean isIntercomHideUserCard() {
        return this.intercomHideUserCard;
    }

    public boolean isShortVideoAuthor() {
        return this.isShortVideoAuthor;
    }

    public boolean isSkipExistPanelCheck() {
        return this.isSkipExistPanelCheck;
    }

    public boolean isSkipPrivacyCheck() {
        return this.isSkipPrivacyCheck;
    }

    public Long getCommentMsgId() {
        C076L c076l = this.mCommentReportModel;
        if (c076l == null) {
            return null;
        }
        return Long.valueOf(c076l.LIZ());
    }

    public String getTargetUid() {
        IBaseUser iBaseUser = this.user;
        if (iBaseUser != null) {
            return iBaseUser.getIdString();
        }
        return getUserIdStr();
    }

    public String getUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.userIdStr);
    }

    public boolean showProfileInfoCard() {
        if (!TextUtils.equals("pk_linked_audience", getClickUserPosition()) && !TextUtils.equals("linked_anchor", getClickUserPosition()) && !TextUtils.equals("pk_linked_anchor", getClickUserPosition()) && !TextUtils.equals("linked_audience_multiaudience", getClickUserPosition())) {
            return false;
        }
        return true;
    }

    public UserProfileEvent setClickUserPosition(String str) {
        this.mClickUserPosition = str;
        return this;
    }

    public void setEventModule(String str) {
        this.mEventModule = str;
    }

    public void setExtraFollowParams(HashMap<String, String> map) {
        this.extraFollowParams = map;
    }

    public void setFallbackFromLynx(boolean z) {
        this.fallbackFromLynx = z;
    }

    public void setForceSecret(boolean z) {
        this.isForceSecret = z;
    }

    public UserProfileEvent setFromInteractEmojiPanel(boolean z) {
        this.isFromInteractEmojiPanel = z;
        return this;
    }

    public void setFromOtherIntercomRoom(boolean z) {
        this.isFromOtherIntercomRoom = z;
    }

    public void setIntercomHideUserCard(boolean z) {
        this.intercomHideUserCard = z;
    }

    public void setKsongToUserType(String str) {
        this.ksongToUserType = str;
    }

    public void setKsongUserType(String str) {
        this.ksongUserType = str;
    }

    public UserProfileEvent setKtvChallengePlayerType(String str) {
        this.ktvChallengePlayerType = str;
        return this;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public void setReportObject(String str) {
        this.reportObject = str;
    }

    public UserProfileEvent setReportSource(String str) {
        this.mReportSource = str;
        return this;
    }

    public UserProfileEvent setReportType(String str) {
        this.mReportTypeForLog = str;
        return this;
    }

    public void setShortVideoAuthor(boolean z) {
        this.isShortVideoAuthor = z;
    }

    public UserProfileEvent setShowSendGift(boolean z) {
        this.showSendGift = z;
        return this;
    }

    public void setSkipExistPanelCheck(boolean z) {
        this.isSkipExistPanelCheck = z;
    }

    public void setSkipPrivacyCheck(boolean z) {
        this.isSkipPrivacyCheck = z;
    }

    public void setVsFollowPosition(String str) {
        this.vsFollowPosition = str;
    }

    public UserProfileEvent(IBaseUser iBaseUser) {
        this.userSecId = "";
        this.order = -1;
        this.vsFollowPosition = "";
        this.wearId = "";
        this.toCommentCategory = "";
        this.toDiscussionBoardCommentId = "";
        this.requestPage = "";
        this.reportType = "";
        this.enterMethod = "personal_card";
        if (iBaseUser != null) {
            this.user = iBaseUser;
            this.secUserId = iBaseUser.getSecUid();
            return;
        }
        throw new RuntimeException("mUser cannot be null!");
    }

    public UserProfileEvent(String str) {
        this.userSecId = "";
        this.order = -1;
        this.vsFollowPosition = "";
        this.wearId = "";
        this.toCommentCategory = "";
        this.toDiscussionBoardCommentId = "";
        this.requestPage = "";
        this.reportType = "";
        this.enterMethod = "personal_card";
        this.userIdStr = str;
        this.userId = C918490Zts.LJFF(str);
    }

    public UserProfileEvent(IBaseUser iBaseUser, String str) {
        this(iBaseUser);
        this.interactLogLabel = str;
    }

    public void addProfileClickUserExtraLog(String str, String str2) {
        if (str != null && str2 != null) {
            if (this.extraProfileClickUserLog == null) {
                this.extraProfileClickUserLog = new HashMap();
            }
            this.extraProfileClickUserLog.put(str, str2);
        }
    }

    public void addProfileShowExtraLog(String str, String str2) {
        if (str != null && str2 != null) {
            if (this.extraProfileShowLog == null) {
                this.extraProfileShowLog = new HashMap();
            }
            this.extraProfileShowLog.put(str, str2);
        }
    }
}
