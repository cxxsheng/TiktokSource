package com.bytedance.android.live.liveinteract.multianchor.model;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AnchorLinkUser extends FlexModelBase<IAnchorLinkUserBridge> implements ILinkUserInfo, IAnchorLinkUserBridge {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_background")
    public int isBackground;

    @SerializedName("k_song_uid")
    public long kSongUid;
    public transient int mApplyType;
    public transient CityEffect mCityEffect;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public ListUserContent mContent;
    public transient boolean mIsJoinUser;

    @SerializedName("link_type")
    public int mLinkType;

    @SerializedName("linker_id")
    public long mLinkerId;

    @SerializedName("linkmic_id")
    public long mLinkmicId;

    @SerializedName("linkmic_id_str")
    public String mLinkmicIdStr;

    @SerializedName("linkmic_unique_id")
    public String mLinkmicUniqueIdStr;

    @IgnoreProtoFieldCheck
    public transient ListUserExtra mListUserExtra;
    public transient MatchEffect mMatchEffect;

    @SerializedName("modify_time")
    public long mModifyTime;

    @SerializedName("role_type")
    public int mRoleType;
    public transient boolean mShowCityEffect;

    @SerializedName("silence_status")
    public int mSilenceStatus;

    @SerializedName("link_status")
    public int mStatus;

    @SerializedName("user")
    public User mUser;

    @SerializedName("user_position")
    public int mUserPosition;

    @SerializedName("mc_status")
    public long mcStatus;

    @SerializedName("mic_pos_tag_info")
    public MicPosTagInfo micPosTagInfo;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public long isBackground() {
        return this.isBackground;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getApplyType() {
        return this.mApplyType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public IBaseUser getBaseUser() {
        return this.mUser;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public ICityEffect getCityEffect() {
        return this.mCityEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public ListUserContent getContent() {
        return this.mContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public String getExtra() {
        return this.extra;
    }

    public int getIsBackground() {
        return this.isBackground;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public long getLinkMicId() {
        return this.mLinkmicId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public String getLinkMicIdStr() {
        return this.mLinkmicIdStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public String getLinkMicUniqueIdStr() {
        return this.mLinkmicUniqueIdStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getLinkType() {
        return this.mLinkType;
    }

    public String getLinkmicIdStr() {
        return this.mLinkmicIdStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public IListUserExtraBridge getListUserExtra() {
        return this.mListUserExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public IMatchEffect getMatchEffect() {
        return this.mMatchEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public long getMcStatus() {
        return this.mcStatus;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public MicPosTagInfo getMicPosTagInfo() {
        return this.micPosTagInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public long getModifyTime() {
        return this.mModifyTime;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getRoleType() {
        return this.mRoleType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public boolean getShowCityEffect() {
        return this.mShowCityEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getSilenceStatus() {
        return this.mSilenceStatus;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getStatus() {
        return this.mStatus;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public User getUser() {
        return this.mUser;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getUserPosition() {
        return this.mUserPosition;
    }

    public int getmLinkType() {
        return this.mLinkType;
    }

    public long getmLinkmicId() {
        return this.mLinkmicId;
    }

    public String getmLinkmicIdStr() {
        return this.mLinkmicIdStr;
    }

    public int getmRoleType() {
        return this.mRoleType;
    }

    public int getmStatus() {
        return this.mStatus;
    }

    public int getmUserPosition() {
        return this.mUserPosition;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public boolean isJoinUser() {
        return this.mIsJoinUser;
    }

    public AnchorLinkUser() {
        super(IAnchorLinkUserBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public Long getKSongUid() {
        return Long.valueOf(this.kSongUid);
    }

    public AnchorLinkMicIdInfo getAnchorLinkMicIdInfo() {
        ListUserLinkmicContent listUserLinkmicContent;
        ListUserContent listUserContent = this.mContent;
        if (listUserContent != null && (listUserLinkmicContent = listUserContent.linkmicContent) != null) {
            return listUserLinkmicContent.mAnchorLinkMicIdInfo;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getPkRole() {
        ListUserLinkmicContent listUserLinkmicContent;
        ListUserContent listUserContent = this.mContent;
        if (listUserContent != null && (listUserLinkmicContent = listUserContent.linkmicContent) != null) {
            return listUserLinkmicContent.role;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public int getAnchorAuthRole() {
        ListUserLinkmicContent listUserLinkmicContent;
        ListUserContent listUserContent = this.mContent;
        if (listUserContent != null && (listUserLinkmicContent = listUserContent.linkmicContent) != null) {
            return listUserLinkmicContent.anchorAuthRole;
        }
        return ListUserLinkmicContent.AnchorAuthRole.AnchorAuthRoleGeneral.ordinal();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public String getInteractId() {
        if (TextUtils.isEmpty(this.mLinkmicIdStr)) {
            return String.valueOf(this.mLinkmicId);
        }
        return this.mLinkmicIdStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public String toSimpleString() {
        String idString;
        long liveRoomId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkUser{uid=");
        User user = this.mUser;
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = "0";
        }
        sb.append(idString);
        sb.append(",room=");
        User user2 = this.mUser;
        if (user2 != null) {
            liveRoomId = user2.getLiveRoomId();
        } else {
            liveRoomId = -1;
        }
        sb.append(liveRoomId);
        sb.append(",link_id='");
        sb.append(this.mLinkmicIdStr);
        sb.append('\'');
        sb.append(",status=");
        sb.append(this.mStatus);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorLinkUser{mLinkmicId=");
        sb.append(this.mLinkmicId);
        sb.append(", nickName=");
        sb.append(this.mUser.getNickName());
        sb.append(", mLinkType=");
        sb.append(this.mLinkType);
        sb.append(", mSilenceStatus=");
        sb.append(this.mSilenceStatus);
        sb.append(", mLinkmicIdStr='");
        sb.append(this.mLinkmicIdStr);
        sb.append('\'');
        sb.append(", mRoleType=");
        sb.append(this.mRoleType);
        sb.append(", isBackground=");
        sb.append(this.isBackground);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setApplyType(int i) {
        this.mApplyType = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setBackground(long j) {
        this.isBackground = (int) j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setExtra(String str) {
        this.extra = str;
    }

    public void setInteractId(String str) {
        this.mLinkmicIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setJoinUser(boolean z) {
        this.mIsJoinUser = z;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setLinkMicIdStr(String str) {
        this.mLinkmicIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setLinkMicUniqueIdStr(String str) {
        this.mLinkmicUniqueIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setLinkType(int i) {
        this.mLinkType = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setModifyTime(long j) {
        this.mModifyTime = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setRoleType(int i) {
        this.mRoleType = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setShowCityEffect(boolean z) {
        this.mShowCityEffect = z;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setSilenceStatus(int i) {
        this.mSilenceStatus = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setStatus(int i) {
        this.mStatus = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setUserPosition(int i) {
        this.mUserPosition = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setCityEffect(ICityEffect iCityEffect) {
        this.mCityEffect = (CityEffect) iCityEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setContent(IListUserContentBridge iListUserContentBridge) {
        this.mContent = (ListUserContent) iListUserContentBridge;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setKSongUid(Long l) {
        this.kSongUid = l.longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setMatchEffect(IMatchEffect iMatchEffect) {
        this.mMatchEffect = (MatchEffect) iMatchEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setMcStatus(long j) {
        this.mcStatus = (int) j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setMicPosTagInfo(IMicPosTagInfo iMicPosTagInfo) {
        this.micPosTagInfo = (MicPosTagInfo) iMicPosTagInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setUser(IBaseUser iBaseUser) {
        this.mUser = (User) iBaseUser;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public void setListUserExtra(IListUserExtraBridge iListUserExtraBridge) {
        this.mListUserExtra = (ListUserExtra) ModelXCastToKt.getFlexOriginInstance(iListUserExtraBridge);
    }
}
