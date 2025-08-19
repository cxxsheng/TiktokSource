package com.bytedance.android.live.base.model.user;

import android.text.TextUtils;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes16.dex */
public class NewProfileUser extends FlexModelBase<INewProfileUser> implements INewProfileUser {

    @SerializedName("account_stats")
    public AccountStats accountStats;

    @SerializedName("action_config")
    public List<ActionConfig> actionConfig;

    @SerializedName("action_configs")
    public ActionConfigs actionConfigs;

    @SerializedName("activity_badges")
    public ActivityBadges activityBadges;

    @SerializedName("admin_info")
    public AdminInfo adminInfo;

    @SerializedName("adversary_authorization_info")
    public int adversaryAuthorizationInfo;

    @SerializedName("AnchorAudienceRelationInfo")
    public String anchorAudienceRelationInfo;

    @SerializedName("broadcast_config")
    public IBroadcastConfig anchorLiveConfig;

    @SerializedName("appointment")
    public Appointment appointment;

    @SerializedName("authorization_info")
    public int authorizationInfo;

    @SerializedName("base_info")
    public BaseProfileInfo baseProfileInfo;

    @SerializedName("basic_area")
    public ProfileBasicArea basicArea;

    @SerializedName("consumer_centre_info")
    public ConsumerCentreInfo consumerCentreInfo;

    @SerializedName("contributor")
    public Contributor contributor;

    @SerializedName("dress_suit_info")
    public DressSuitInfo dressSuitInfo;

    @SerializedName("dress_visitor_info")
    public DressVisitorInfo dressVisitorInfo;

    @SerializedName("ecom_card_dsl")
    public DslTemplate ecomBottomCardDsl;

    @SerializedName("ecom_info")
    public EcomInfo ecomInfo;

    @SerializedName("fans_club")
    public ProfileFansClub fansClub;

    @SerializedName("fans_group_info")
    public IFansGroupInfo fansGroupInfo;

    @SerializedName("follow_info")
    public ProfileFollowInfo followInfo;
    public boolean fromOtherIntercomRoom;

    @SerializedName("gift_exhibition_banner")
    public ProfileGiftExhibitionBanner giftExhibitionBanner;

    @IgnoreProtoFieldCheck
    @SerializedName("gift_exhibition_home_stats")
    public GiftExhibitionHomeStats giftExhibitionInfo;

    @SerializedName("grade")
    public IImageModel grade;

    @SerializedName("group_info")
    public GroupInfo groupInfo;

    @SerializedName("high_score_song_info")
    public ProfileHighScoreSong highScoreSong;

    @SerializedName("honor_wall_ui")
    public HonorWallUi honorWallUi;

    @SerializedName("honor_wall_v2")
    public HonorWallV2 honorWallV2;

    @SerializedName("industry_certification")
    public IIndustryCertification industryCertification;

    @IgnoreProtoFieldCheck
    @SerializedName("industry_certification_profile")
    public IIndustryCertificationProfile industryCertificationProfile;

    @SerializedName("is_muted")
    public boolean isMuted;

    @SerializedName("live_anchor_rank_honor")
    public LiveAnchorRankHonor liveAnchorRankHonor;

    @SerializedName("authentication_info")
    public IAuthenticationInfo mAuthenticationInfo;

    @SerializedName("profile_skin")
    public ProfileSkin mProfileSkin;

    @SerializedName("auth_info")
    public NewAuthenticationInfo newAuthInfo;

    @SerializedName("open_area")
    public ProfileOpenArea openArea;

    @SerializedName("own_room")
    public ProfileOwnRoom ownRoom;

    @SerializedName("potential_customer_info")
    public ProfilePotentialCustomerInfo potentialCustomerInfo;

    @SerializedName("profile_setting")
    public ProfileSetting profileSetting;

    @SerializedName("profile_style_params")
    public ProfileStyleParams profileStyleParams;

    @SerializedName("profile_tag_content")
    public List<ProfileTagContent> profileTagContents;

    @SerializedName("profile_tag_switch")
    public long profileTagSwitch;

    @SerializedName("shop_entrance")
    public ShopEntrance shopEntrance;

    @SerializedName("shop_fans_club")
    public ProfileFansClub shopFansClub;

    @SerializedName("subscribe_info")
    public SubscribeInfo subscribeInfo;

    @SerializedName("upper_area")
    public ProfileUpperArea upperArea;

    @SerializedName("white_category_cert")
    public WhiteCategoryCert whiteCategoryCert;

    public Appointment getAppointment() {
        return this.appointment;
    }

    @Override // com.bytedance.android.live.base.model.user.INewProfileUser
    public IBaseProfileInfo getBaseProfileInfo() {
        return this.baseProfileInfo;
    }

    public ConsumerCentreInfo getConsumerCentreInfo() {
        return this.consumerCentreInfo;
    }

    public DressSuitInfo getDressSuitInfo() {
        return this.dressSuitInfo;
    }

    public EcomInfo getEcomInfo() {
        return this.ecomInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.INewProfileUser
    public IFollowInfo getFollowInfo() {
        return this.followInfo;
    }

    public IIndustryCertification getIndustryCertification() {
        return this.industryCertification;
    }

    public ProfileSetting getProfileSetting() {
        return this.profileSetting;
    }

    public ProfileStyleParams getProfileStyleParams() {
        return this.profileStyleParams;
    }

    public boolean isFromOtherIntercomRoom() {
        return this.fromOtherIntercomRoom;
    }

    @Override // com.bytedance.android.live.base.model.user.INewProfileUser
    public boolean isMuted() {
        return this.isMuted;
    }

    public NewProfileUser() {
        super(INewProfileUser.class);
        this.baseProfileInfo = new BaseProfileInfo();
    }

    public boolean canJumpToLiveRoom() {
        ProfileOwnRoom profileOwnRoom = this.ownRoom;
        if (profileOwnRoom != null && !profileOwnRoom.canJumpToLiveRoom()) {
            return false;
        }
        return true;
    }

    public long getBusinessAreaVersion() {
        ProfileOpenArea profileOpenArea = this.openArea;
        if (profileOpenArea != null) {
            return profileOpenArea.businessAreaVersion;
        }
        return 2L;
    }

    public long getLiveRoomId() {
        ProfileOwnRoom profileOwnRoom = this.ownRoom;
        if (profileOwnRoom == null) {
            return 0L;
        }
        return profileOwnRoom.getId();
    }

    public boolean isVcdContentAuthorized() {
        if ((this.authorizationInfo & 1) > 0) {
            return true;
        }
        return false;
    }

    public boolean useStandardHonorWallV3() {
        if (getBusinessAreaVersion() == 3) {
            return true;
        }
        return false;
    }

    public boolean useStandardTag() {
        if (this.profileTagSwitch == 1) {
            return true;
        }
        return false;
    }

    public ProfileGiftExhibitionBanner getGiftExhibitionBannerData() {
        ProfileBusinessArea profileBusinessArea;
        if (useStandardHonorWallV3()) {
            ProfileOpenArea profileOpenArea = this.openArea;
            if (profileOpenArea != null && (profileBusinessArea = profileOpenArea.businessAreaV3) != null) {
                return profileBusinessArea.exhibitionBanner;
            }
            return this.giftExhibitionBanner;
        }
        return this.giftExhibitionBanner;
    }

    public List<HonorWallElement> getHonourWallData() {
        ProfileBusinessArea profileBusinessArea;
        if (useStandardHonorWallV3()) {
            ProfileOpenArea profileOpenArea = this.openArea;
            if (profileOpenArea != null && (profileBusinessArea = profileOpenArea.businessAreaV3) != null) {
                return profileBusinessArea.bottomElementList;
            }
            return null;
        }
        HonorWallV2 honorWallV2 = this.honorWallV2;
        if (honorWallV2 != null) {
            return honorWallV2.honorWallElement;
        }
        return null;
    }

    public boolean isEnterpriseVerify() {
        IAuthenticationInfo iAuthenticationInfo = this.mAuthenticationInfo;
        if (iAuthenticationInfo != null && !TextUtils.isEmpty(iAuthenticationInfo.getEnterpriseVerifyReason())) {
            return true;
        }
        return false;
    }

    public boolean isFollowed() {
        ProfileFollowInfo profileFollowInfo = this.followInfo;
        if (profileFollowInfo == null) {
            return false;
        }
        if (profileFollowInfo.getFollowStatus() != 2 && this.followInfo.getFollowStatus() != 3) {
            return false;
        }
        return true;
    }

    public boolean isFollowing() {
        ProfileFollowInfo profileFollowInfo = this.followInfo;
        if (profileFollowInfo == null) {
            return false;
        }
        if (profileFollowInfo.getFollowStatus() != 2 && this.followInfo.getFollowStatus() != 1) {
            return false;
        }
        return true;
    }

    public boolean isPersonVerify() {
        IAuthenticationInfo iAuthenticationInfo = this.mAuthenticationInfo;
        if (iAuthenticationInfo != null && !TextUtils.isEmpty(iAuthenticationInfo.getCustomVerify())) {
            return true;
        }
        return false;
    }

    public String getDisplayName() {
        ProfileFollowInfo profileFollowInfo = this.followInfo;
        if (profileFollowInfo != null && !TextUtils.isEmpty(profileFollowInfo.getRemarkName())) {
            return this.followInfo.getRemarkName();
        }
        BaseProfileInfo baseProfileInfo = this.baseProfileInfo;
        if (baseProfileInfo != null) {
            if (!TextUtils.isEmpty(baseProfileInfo.remarkName)) {
                return this.baseProfileInfo.remarkName;
            }
            return this.baseProfileInfo.nickName;
        }
        return null;
    }

    public void setFromOtherIntercomRoom(boolean z) {
        this.fromOtherIntercomRoom = z;
    }

    public void setIndustryCertification(IIndustryCertification iIndustryCertification) {
        this.industryCertification = iIndustryCertification;
    }

    @Override // com.bytedance.android.live.base.model.user.INewProfileUser
    public void setMuted(boolean z) {
        this.isMuted = z;
    }

    public void setFollowStatus(int i) {
        ProfileFollowInfo profileFollowInfo = this.followInfo;
        if (profileFollowInfo != null) {
            profileFollowInfo.setFollowStatus(i);
        }
    }

    @Override // com.bytedance.android.live.base.model.user.INewProfileUser
    public void translateAwemeUserBaseProfileInfo(IBaseProfileInfo iBaseProfileInfo) {
        BaseProfileInfo baseProfileInfo = new BaseProfileInfo();
        baseProfileInfo.nickName = iBaseProfileInfo.getNickname();
        baseProfileInfo.idStr = iBaseProfileInfo.getIdStr();
        baseProfileInfo.secUid = iBaseProfileInfo.getSecUid();
        this.baseProfileInfo = baseProfileInfo;
    }
}
