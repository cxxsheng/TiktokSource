package com.bytedance.android.live.base.model.user;

import X.C0AGV;
import X.C0AL9;
import X.C0AR6;
import X.C0AXX;
import X.C0AXZ;
import X.C1526605rZ;
import X.C2384411IFo;
import X.C2498709jy;
import X.C263780AFh;
import X.C263940AFx;
import X.C266590AQc;
import X.InterfaceC1460480o03;
import X.InterfaceC1703006ev;
import X.InterfaceC263790AFi;
import X.InterfaceC266610AQe;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.base.model.vip.UserVipInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.data.User")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class User extends FlexModelBase<IBaseUser> implements IUser, IBaseUser, IUserIdProvider {

    @SerializedName("adversary_authorization_info")
    public int adversaryAuthorizationInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("adversary_user_status")
    public int adversaryUserStatus;

    @IgnoreProtoFieldCheck
    @SerializedName("age_range")
    public int ageRange;

    @SerializedName("member_entrance_info")
    public AnchorCommonVip anchorCommonVip;

    @IgnoreProtoFieldCheck
    @SerializedName("anchor_info")
    public C263780AFh anchorInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("webcast_anchor_level")
    public C2384411IFo anchorLevel;

    @IgnoreProtoFieldCheck
    @SerializedName("author_stats")
    public C266590AQc authorInfo;

    @SerializedName("authorization_info")
    public int authorizationInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("avatar_border")
    public ImageModel avatarBorder;

    @SerializedName("avatar_large")
    public ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName("avatar_url")
    @IgnoreProtoDecode
    public String avatarUrl;

    @IgnoreProtoFieldCheck
    @SerializedName("bg_img_url")
    public String backgroundImgUrl;

    @SerializedName("badge_image_list")
    public List<ImageModel> badgeImageList;

    @SerializedName("badge_image_list_v2")
    public List<ImageModel> badgeImageListV2;

    @IgnoreProtoFieldCheck
    @SerializedName("birthday")
    public long birthday;

    @SerializedName("biz_relation")
    public C2498709jy bizRelation;

    @IgnoreProtoFieldCheck
    @SerializedName("border")
    public C0AXZ border;

    @SerializedName("city")
    public String city;

    @IgnoreProtoFieldCheck
    @SerializedName("commerce_webcast_config_ids")
    public List<Long> commerceConfigIds;
    public int commerceUserLevel;

    @SerializedName("consume_diamond_level")
    public int consumeDiamondLevel;

    @IgnoreProtoFieldCheck
    @SerializedName("create_time")
    public long createTime;

    @IgnoreProtoFieldCheck
    @SerializedName("display_id")
    public String displayId;

    @SerializedName("user_dress_info")
    public UserDressInfo dressInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("with_car_management_permission")
    public boolean enableCarManagementPermission;

    @IgnoreProtoFieldCheck
    @SerializedName("with_commerce_permission")
    public boolean enableShowCommerceSale;

    @SerializedName("encrypted_id")
    @IgnoreProtoDecode
    public String encryptedId;
    public int enterprise;

    @IgnoreProtoFieldCheck
    @SerializedName("experience")
    public int experience;

    @SerializedName("extra_info")
    public C263940AFx extraInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("ticket_count")
    public long fanTicketCount;

    @SerializedName("fans_club")
    public FansClubMember fansClub;

    @IgnoreProtoFieldCheck
    @SerializedName("fans_group_info")
    public FansGroupInfo fansGroupInfo;

    @SerializedName("follow_info")
    public FollowInfo followInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("brotherhood_info")
    public FraternityInfo fraternityInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("gender")
    public int gender;
    public boolean hideHostInfoForProfile;

    @SerializedName("host_info")
    public HostInfo hostInfo;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @IgnoreProtoFieldCheck
    @SerializedName("income_share_percent")
    public int incomeSharePercent;

    @SerializedName("industry_certification")
    public IndustryCertification industryCertification;

    @IgnoreProtoFieldCheck
    @SerializedName("is_anonymous")
    public boolean isAnonymous;

    @IgnoreProtoFieldCheck
    @SerializedName("verified")
    public boolean isVerified;

    @IgnoreProtoFieldCheck
    @SerializedName("level")
    public int level;

    @IgnoreProtoFieldCheck
    @SerializedName("link_mic_stats")
    public int linkMicStats;

    @SerializedName("location_city")
    public String locationCity;
    public String logPb;

    @IgnoreProtoFieldCheck
    @SerializedName("authentication_info")
    public AuthenticationInfo mAuthenticationInfo;
    public String mAvatarLargeStr;
    public String mAvatarMediumStr;
    public String mAvatarThumbStr;

    @IgnoreProtoFieldCheck
    @SerializedName("medal")
    public ImageModel medal;

    @IgnoreProtoFieldCheck
    @SerializedName("media_badge_image_list")
    public List<ImageModel> mediaBadgeImageList;

    @IgnoreProtoFieldCheck
    @SerializedName("modify_time")
    public long modifyTime;

    @SerializedName("mystery_man")
    public int mysteryMan;
    public transient boolean neverRecharge;

    @IgnoreProtoFieldCheck
    @SerializedName("new_real_time_icons")
    public List<ImageModel> newUserBadges;

    @SerializedName("nickname")
    public String nickName;

    @IgnoreProtoFieldCheck
    @SerializedName("noble_info")
    public NobleLevelInfo nobleLevelInfo;

    @SerializedName("own_room")
    public C0AGV ownRoom;

    @IgnoreProtoFieldCheck
    @SerializedName("total_recharge_diamond_count")
    public long payScores;

    @IgnoreProtoFieldCheck
    @SerializedName("personal_card")
    public ImageModel personalCard;

    @SerializedName("poi_info")
    public PoiInfo poiInfo;

    @SerializedName("profile_style_params")
    public C0AL9 profileStyleParams;

    @SerializedName("public_area_badge_info")
    public PublicAreaBadgeInfo publicAreaBadgeInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("public_area_oper_freq")
    public long publicScreenOperateFreq;
    public String requestId;

    @IgnoreProtoFieldCheck
    @SerializedName("activity_reward")
    public C0AXX rewardInfo;

    @SerializedName("room_auto_gift_thanks")
    @IgnoreProtoDecode
    public boolean roomAutoGiftThanks;

    @SerializedName("desensitized_nickname")
    public String safeNicName;
    public int searchType;

    @SerializedName("sec_uid")
    public String secUid;

    @IgnoreProtoFieldCheck
    @SerializedName("secret")
    public int secret;

    @IgnoreProtoFieldCheck
    @SerializedName("share_qrcode_uri")
    public String shareQrcodeUri;

    @IgnoreProtoFieldCheck
    @SerializedName("short_id")
    public long shortId;
    public boolean shouldUseRealName;

    @SerializedName("signature")
    public String signature;

    @IgnoreProtoFieldCheck
    @SerializedName("special_id")
    public String specialId;

    @IgnoreProtoFieldCheck
    @SerializedName("status")
    public int status;

    @SerializedName("subscribe")
    public ISubscribe subscribe;

    @IgnoreProtoFieldCheck
    @SerializedName("telephone")
    public String telephone;

    @IgnoreProtoFieldCheck
    @SerializedName("top_fans")
    public List<User> topFans;

    @IgnoreProtoFieldCheck
    @SerializedName("top_vip_no")
    public int topVipNo;
    public String unionId;

    @IgnoreProtoFieldCheck
    @SerializedName("user_attr")
    public UserAttr userAttr;

    @IgnoreProtoFieldCheck
    @SerializedName("real_time_icons")
    public List<ImageModel> userBadges;

    @IgnoreProtoFieldCheck
    @SerializedName("pay_grade")
    public UserHonor userHonor;

    @SerializedName("user_open_id")
    public String userOpenId;

    @IgnoreProtoFieldCheck
    @SerializedName("user_role")
    public int userRole;
    public UserVipInfo userVipInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("watch_duration_month")
    public int userWatchMonth;
    public boolean userWatchMonthValid;

    @IgnoreProtoFieldCheck
    @SerializedName("verified_content")
    public String verifiedContent;

    @IgnoreProtoFieldCheck
    @SerializedName("verified_reason")
    public String verifiedReason;

    @SerializedName("webcast_uid")
    public String webcastId;

    @SerializedName("xigua_info")
    public XiguaParams xiguaInfo;

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean childrenManagerForbidCreateLiveRoom() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean childrenManagerForbidWalletFunctions() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setBadgeImageList(List<ImageModel> list) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getAdversaryUserStatus() {
        return this.adversaryUserStatus;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getAgeRange() {
        return this.ageRange;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public C263780AFh getAnchorInfo() {
        return this.anchorInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public InterfaceC263790AFi getAnchorInfoExt() {
        return this.anchorInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C2384411IFo getAnchorLevel() {
        return this.anchorLevel;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IAuthenticationInfo getAuthenticationInfo() {
        return this.mAuthenticationInfo;
    }

    public C266590AQc getAuthorInfo() {
        return this.authorInfo;
    }

    public ImageModel getAvatarBorder() {
        return this.avatarBorder;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getBackgroundImgUrl() {
        return this.backgroundImgUrl;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getBadgeImageListV2() {
        return this.badgeImageListV2;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public long getBirthday() {
        return this.birthday;
    }

    public C2498709jy getBizRelation() {
        return this.bizRelation;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C0AXZ getBorder() {
        return this.border;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getCity() {
        return this.city;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getCommerceUserLevel() {
        return this.commerceUserLevel;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IAnchorCommonVipInfo getCommonVipInfo() {
        return this.anchorCommonVip;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public long getCreateTime() {
        return this.createTime;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getDisplayId() {
        return this.displayId;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUserBase
    public UserDressInfo getDressInfo() {
        return this.dressInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getEncryptedId() {
        return this.encryptedId;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getEnterprise() {
        return this.enterprise;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getExperience() {
        return this.experience;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getFanTicketCount() {
        return this.fanTicketCount;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public FansClubMember getFansClub() {
        return this.fansClub;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public FollowInfo getFollowInfo() {
        return this.followInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IFollowInfo getFollowInfoExt() {
        return this.followInfo;
    }

    public FraternityInfo getFraternityInfo() {
        return this.fraternityInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getGender() {
        return this.gender;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getIncomeSharePercent() {
        return this.incomeSharePercent;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IndustryCertification getIndustryCertification() {
        return this.industryCertification;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getLevel() {
        return this.level;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getLinkMicStats() {
        return this.linkMicStats;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getLogPb() {
        return this.logPb;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getMedal() {
        return this.medal;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getMediaBadgeImageList() {
        return this.mediaBadgeImageList;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public long getModifyTime() {
        return this.modifyTime;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getMysteryMan() {
        return this.mysteryMan;
    }

    public NobleLevelInfo getNobleLevelInfo() {
        return this.nobleLevelInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C0AGV getOwnRoom() {
        return this.ownRoom;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getPayScores() {
        return this.payScores;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getPersonalCard() {
        return this.personalCard;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public PoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public C0AL9 getProfileStyleParams() {
        return this.profileStyleParams;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public long getPublicScreenOperateFreq() {
        return this.publicScreenOperateFreq;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRealNickName() {
        return this.nickName;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRequestId() {
        return this.requestId;
    }

    public C0AXX getRewardInfo() {
        return this.rewardInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean getRoomAutoGiftThanks() {
        return this.roomAutoGiftThanks;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSafeNicName() {
        return this.safeNicName;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getSearchType() {
        return this.searchType;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getSecret() {
        return this.secret;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public String getShareQrcodeUri() {
        return this.shareQrcodeUri;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getShortId() {
        return this.shortId;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSignature() {
        return this.signature;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSpecialId() {
        return this.specialId;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getStatus() {
        return this.status;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public ISubscribe getSubscribe() {
        return this.subscribe;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getTelephone() {
        return this.telephone;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<User> getTopFans() {
        return this.topFans;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getTopVipNo() {
        return this.topVipNo;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public String getUnionId() {
        return this.unionId;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public UserAttr getUserAttr() {
        return this.userAttr;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IUserAttr getUserAttrExt() {
        return this.userAttr;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IUserAttr getUserAttrFlex() {
        return this.userAttr;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getUserBadges() {
        return this.userBadges;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public UserHonor getUserHonor() {
        return this.userHonor;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getUserRole() {
        return this.userRole;
    }

    public UserVipInfo getUserVipInfo() {
        return this.userVipInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getUserWatchMonth() {
        return this.userWatchMonth;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean getUserWatchMonthValid() {
        return this.userWatchMonthValid;
    }

    public String getVerifiedContent() {
        return this.verifiedContent;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getVerifiedReason() {
        return this.verifiedReason;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getWebcastId() {
        return this.webcastId;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getWebcastUid() {
        return this.webcastId;
    }

    public XiguaParams getXiguaInfo() {
        return this.xiguaInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isAnonymous() {
        return this.isAnonymous;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnableCarManagement() {
        return this.enableCarManagementPermission;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnableShowCommerceSale() {
        return this.enableShowCommerceSale;
    }

    public boolean isHideHostInfoForProfile() {
        return this.hideHostInfoForProfile;
    }

    public boolean isNeverRecharge() {
        return this.neverRecharge;
    }

    public boolean isShouldUseRealName() {
        return this.shouldUseRealName;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVerified() {
        return this.isVerified;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IBaseUser cloneFrom() {
        return from(this);
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getBadgeImageList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.live.base.model.user.IUserIdProvider
    public String getUserId() {
        return getIdString();
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isWithCommercePermission() {
        return isEnableShowCommerceSale();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public List<IImageModel> getBadgeImageListV2Ext() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.badgeImageListV2);
        return arrayList;
    }

    public HostInfo getHostInfo() {
        HostInfo hostInfo = this.hostInfo;
        if (hostInfo != null) {
            hostInfo.userId = this.userOpenId;
        }
        return hostInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getLocationCity() {
        String str = this.locationCity;
        if (str != null && !str.isEmpty()) {
            return this.locationCity;
        }
        return this.city;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getNewUserBadges() {
        List<ImageModel> list = this.newUserBadges;
        if (list != null && !list.isEmpty()) {
            return this.newUserBadges;
        }
        return this.userBadges;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getPrivilegeLevel() {
        UserHonor userHonor = this.userHonor;
        if (userHonor != null) {
            return userHonor.level;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUserBase
    public String getSecUid() {
        return UserIdCompat.CC.userId(this.secUid, this.userOpenId);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public UserIdCompat getUserIdCompat() {
        return UserIdCompat.CC.userIdCompat(getIdStr(), getIdStr());
    }

    public boolean isCustomVerify() {
        AuthenticationInfo authenticationInfo = this.mAuthenticationInfo;
        if (authenticationInfo != null && !TextUtils.isEmpty(authenticationInfo.customVerify)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnableShowFansClubReverse() {
        C2498709jy c2498709jy = this.bizRelation;
        if (c2498709jy == null) {
            return false;
        }
        return c2498709jy.b;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnterpriseVerify() {
        AuthenticationInfo authenticationInfo = this.mAuthenticationInfo;
        if (authenticationInfo != null && !TextUtils.isEmpty(authenticationInfo.enterpriseVerifyReason)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isMysteryMan() {
        if (this.mysteryMan == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdAdversaryContentAuthorized() {
        if ((this.adversaryAuthorizationInfo & 1) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdAdversaryRelationAuthorized() {
        if ((this.adversaryAuthorizationInfo & 2) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdContentAuthorized() {
        if ((this.authorizationInfo & 1) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdRelationAuthorized() {
        if ((this.authorizationInfo & 2) > 0) {
            return true;
        }
        return false;
    }

    public boolean isVerifyUser() {
        AuthenticationInfo authenticationInfo = this.mAuthenticationInfo;
        if (authenticationInfo != null && !TextUtils.isEmpty(authenticationInfo.verifyContent)) {
            return true;
        }
        return false;
    }

    public User() {
        super(IBaseUser.class);
        this.userOpenId = "";
        this.secUid = "";
        this.encryptedId = "";
        this.payScores = -1L;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean canJumpToLiveRoom() {
        C0AGV c0agv = this.ownRoom;
        if (c0agv == null || Lists.isEmpty(c0agv.LIZJ) || c0agv.LIZJ.get(0).intValue() != 0) {
            return true;
        }
        return false;
    }

    public String getIdStr() {
        String strValueOf;
        if (!UserIdCompat.CC.isValidUid(this.idStr)) {
            strValueOf = String.valueOf(this.id);
        } else {
            strValueOf = this.idStr;
        }
        return UserIdCompat.CC.userId(strValueOf, this.userOpenId);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public String getIdString() {
        String strValueOf;
        if (!UserIdCompat.CC.isValidUid(this.idStr)) {
            strValueOf = String.valueOf(this.id);
        } else {
            strValueOf = this.idStr;
        }
        return UserIdCompat.CC.userId(strValueOf, this.userOpenId);
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getLiveRoomId() {
        C0AGV c0agv = this.ownRoom;
        if (c0agv == null || Lists.isEmpty(c0agv.LIZ)) {
            return 0L;
        }
        return c0agv.LIZ.get(0).longValue();
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getNickName() {
        if (this.shouldUseRealName) {
            return this.nickName;
        }
        InterfaceC1460480o03 interfaceC1460480o03 = C1526605rZ.LIZ;
        if (interfaceC1460480o03 != null && interfaceC1460480o03.LIZ()) {
            return interfaceC1460480o03.LIZIZ(this);
        }
        return this.nickName;
    }

    public String getRemarkName() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo != null && !TextUtils.isEmpty(followInfo.remarkName)) {
            return this.followInfo.remarkName;
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRemarkNameOrNickname() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo != null && !TextUtils.isEmpty(followInfo.remarkName)) {
            return this.followInfo.remarkName;
        }
        return getNickName();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getRemarkNameOrRealNickName() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo != null && !TextUtils.isEmpty(followInfo.remarkName)) {
            return this.followInfo.remarkName;
        }
        return getRealNickName();
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isFollowing() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null) {
            return false;
        }
        if (followInfo.getFollowStatus() != 2 && this.followInfo.getFollowStatus() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isSubscriber() {
        Iterator<ImageModel> it = this.badgeImageListV2.iterator();
        while (it.hasNext()) {
            if (it.next().getImageType() == 50) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarLarge() {
        try {
            if (this.avatarLarge == null && !TextUtils.isEmpty(this.mAvatarLargeStr)) {
                this.avatarLarge = (ImageModel) GsonHelper.get().fromJson(this.mAvatarLargeStr, ImageModel.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ba.mo.us.User", "getAvatarLarge", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return this.avatarLarge;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarMedium() {
        try {
            if (this.avatarMedium == null && !TextUtils.isEmpty(this.mAvatarMediumStr)) {
                this.avatarMedium = (ImageModel) GsonHelper.get().fromJson(this.mAvatarMediumStr, ImageModel.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ba.mo.us.User", "getAvatarMedium", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return this.avatarMedium;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarThumb() {
        try {
            if (this.avatarThumb == null && !TextUtils.isEmpty(this.mAvatarThumbStr)) {
                this.avatarThumb = (ImageModel) GsonHelper.get().fromJson(this.mAvatarThumbStr, ImageModel.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ba.mo.us.User", "gavthu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return this.avatarThumb;
    }

    public String getFollowRelationship() {
        if (getFollowInfo() != null) {
            long followStatus = getFollowInfo().getFollowStatus();
            if (followStatus == 2) {
                return "friends";
            }
            if (followStatus == 1) {
                return "my_follow";
            }
            if (followStatus == 3) {
                return "fans";
            }
            return "no_releation";
        }
        return "follow_info_null";
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRelationship() {
        long followStatus;
        if (getFollowInfo() != null) {
            followStatus = getFollowInfo().getFollowStatus();
            if (followStatus == 2) {
                return "friends";
            }
        } else {
            followStatus = 0;
        }
        if (this.fansGroupInfo != null) {
            return "fans_group";
        }
        if (followStatus == 1) {
            return "my_follow";
        }
        if (followStatus == 3) {
            return "fans";
        }
        return "null";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("User@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append("{\"nickName\":\"");
        sb.append(this.nickName);
        sb.append("\", \"id\":\"");
        sb.append(getIdStr());
        sb.append("\"}safe name :");
        sb.append(getSafeNicName());
        return StringBuilderCache.release(sb);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        String str = this.nickName;
        int iHashCode22 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.gender) * 31;
        String str2 = this.signature;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (((i + iHashCode2) * 31) + this.level) * 31;
        long j = this.createTime;
        int i3 = (i2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.city;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        long j2 = this.birthday;
        int i4 = (((i3 + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        ImageModel imageModel = this.avatarThumb;
        if (imageModel != null) {
            iHashCode4 = imageModel.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        ImageModel imageModel2 = this.avatarMedium;
        if (imageModel2 != null) {
            iHashCode5 = imageModel2.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (i5 + iHashCode5) * 31;
        ImageModel imageModel3 = this.avatarLarge;
        if (imageModel3 != null) {
            iHashCode6 = imageModel3.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (i6 + iHashCode6) * 31;
        String str4 = this.avatarUrl;
        if (str4 != null) {
            iHashCode7 = str4.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i8 = (i7 + iHashCode7) * 31;
        List<User> list = this.topFans;
        if (list != null) {
            iHashCode8 = list.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int iHashCode23 = (((i8 + iHashCode8) * 31) + getIdStr().hashCode()) * 31;
        long j3 = this.shortId;
        int i9 = (iHashCode23 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.fanTicketCount;
        int i10 = (((i9 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.isVerified ? 1 : 0)) * 31;
        String str5 = this.verifiedReason;
        if (str5 != null) {
            iHashCode9 = str5.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i11 = (((i10 + iHashCode9) * 31) + this.topVipNo) * 31;
        UserHonor userHonor = this.userHonor;
        if (userHonor != null) {
            iHashCode10 = userHonor.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i12 = (i11 + iHashCode10) * 31;
        C2384411IFo c2384411IFo = this.anchorLevel;
        if (c2384411IFo != null) {
            iHashCode11 = c2384411IFo.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i13 = (i12 + iHashCode11) * 31;
        List<ImageModel> list2 = this.userBadges;
        if (list2 != null) {
            iHashCode12 = list2.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i14 = (i13 + iHashCode12) * 31;
        List<ImageModel> list3 = this.newUserBadges;
        if (list3 != null) {
            iHashCode13 = list3.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i15 = (((i14 + iHashCode13) * 31) + this.linkMicStats) * 31;
        String str6 = this.mAvatarThumbStr;
        if (str6 != null) {
            iHashCode14 = str6.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i16 = (i15 + iHashCode14) * 31;
        String str7 = this.mAvatarMediumStr;
        if (str7 != null) {
            iHashCode15 = str7.hashCode();
        } else {
            iHashCode15 = 0;
        }
        int i17 = (i16 + iHashCode15) * 31;
        String str8 = this.mAvatarLargeStr;
        if (str8 != null) {
            iHashCode16 = str8.hashCode();
        } else {
            iHashCode16 = 0;
        }
        int i18 = (((i17 + iHashCode16) * 31) + (this.enableShowCommerceSale ? 1 : 0)) * 31;
        String str9 = this.backgroundImgUrl;
        if (str9 != null) {
            iHashCode17 = str9.hashCode();
        } else {
            iHashCode17 = 0;
        }
        int i19 = (i18 + iHashCode17) * 31;
        String str10 = this.telephone;
        if (str10 != null) {
            iHashCode18 = str10.hashCode();
        } else {
            iHashCode18 = 0;
        }
        int i20 = (((((i19 + iHashCode18) * 31) + this.experience) * 31) + this.status) * 31;
        long j5 = this.modifyTime;
        int i21 = (((i20 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.secret) * 31;
        String str11 = this.shareQrcodeUri;
        if (str11 != null) {
            iHashCode19 = str11.hashCode();
        } else {
            iHashCode19 = 0;
        }
        int i22 = (((i21 + iHashCode19) * 31) + this.incomeSharePercent) * 31;
        FollowInfo followInfo = this.followInfo;
        if (followInfo != null) {
            iHashCode20 = followInfo.hashCode();
        } else {
            iHashCode20 = 0;
        }
        int i23 = (i22 + iHashCode20) * 31;
        UserAttr userAttr = this.userAttr;
        if (userAttr != null) {
            iHashCode21 = userAttr.hashCode();
        } else {
            iHashCode21 = 0;
        }
        int i24 = (i23 + iHashCode21) * 31;
        C263780AFh c263780AFh = this.anchorInfo;
        if (c263780AFh != null) {
            iHashCode22 = c263780AFh.hashCode();
        }
        return i24 + iHashCode22;
    }

    public void setAVatarMediumStr(String str) {
        this.mAvatarMediumStr = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setAnchorInfo(C263780AFh c263780AFh) {
        this.anchorInfo = c263780AFh;
    }

    public void setAnchorLevel(C2384411IFo c2384411IFo) {
        this.anchorLevel = c2384411IFo;
    }

    public void setAuthorInfo(C266590AQc c266590AQc) {
        this.authorInfo = c266590AQc;
    }

    public void setAvatarBorder(ImageModel imageModel) {
        this.avatarBorder = imageModel;
    }

    public void setAvatarLarge(ImageModel imageModel) {
        this.avatarLarge = imageModel;
    }

    public void setAvatarLargeStr(String str) {
        this.mAvatarLargeStr = str;
    }

    public void setAvatarMedium(ImageModel imageModel) {
        this.avatarMedium = imageModel;
    }

    public void setAvatarThumb(ImageModel imageModel) {
        this.avatarThumb = imageModel;
    }

    public void setAvatarThumbStr(String str) {
        this.mAvatarThumbStr = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setBackgroundImgUrl(String str) {
        this.backgroundImgUrl = str;
    }

    public void setBirthday(long j) {
        this.birthday = j;
    }

    public void setBizRelation(C2498709jy c2498709jy) {
        this.bizRelation = c2498709jy;
    }

    public void setBorder(C0AXZ c0axz) {
        this.border = c0axz;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setCity(String str) {
        this.city = str;
    }

    public void setCommerceUserLevel(int i) {
        this.commerceUserLevel = i;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDisplayId(String str) {
        this.displayId = str;
    }

    public void setDressInfo(UserDressInfo userDressInfo) {
        this.dressInfo = userDressInfo;
    }

    public void setEnableShowCommerceSale(boolean z) {
        this.enableShowCommerceSale = z;
    }

    public void setEncryptedId(String str) {
        this.encryptedId = str;
    }

    public void setEnterprise(int i) {
        this.enterprise = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setExperience(int i) {
        this.experience = i;
    }

    public void setFanTicketCount(long j) {
        this.fanTicketCount = j;
    }

    public void setFansClub(FansClubMember fansClubMember) {
        this.fansClub = fansClubMember;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setFollowInfo(FollowInfo followInfo) {
        this.followInfo = followInfo;
    }

    public void setFraternityInfo(FraternityInfo fraternityInfo) {
        this.fraternityInfo = fraternityInfo;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public void setHideHostInfoForProfile(boolean z) {
        this.hideHostInfoForProfile = z;
    }

    public void setHostInfo(HostInfo hostInfo) {
        this.hostInfo = hostInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public void setIdString(String str) {
        setIdStr(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setIncomeSharePercent(int i) {
        this.incomeSharePercent = i;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    @SerializedName("link_mic_stats")
    public void setLinkMicStats(int i) {
        this.linkMicStats = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setLogPb(String str) {
        this.logPb = str;
    }

    public void setMedal(ImageModel imageModel) {
        this.medal = imageModel;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setModifyTime(long j) {
        this.modifyTime = j;
    }

    public void setMysteryMan(int i) {
        this.mysteryMan = i;
    }

    public void setNeverRecharge(boolean z) {
        this.neverRecharge = z;
    }

    public void setNewUserBadges(List<ImageModel> list) {
        this.newUserBadges = list;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setNobleLevelInfo(NobleLevelInfo nobleLevelInfo) {
        this.nobleLevelInfo = nobleLevelInfo;
    }

    public void setPersonalCard(ImageModel imageModel) {
        this.personalCard = imageModel;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setRoomAutoGiftThanks(boolean z) {
        this.roomAutoGiftThanks = z;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setSafeNicName(String str) {
        this.safeNicName = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setSearchType(int i) {
        this.searchType = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setSecret(int i) {
        this.secret = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setShareQrcodeUri(String str) {
        this.shareQrcodeUri = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setShortId(long j) {
        this.shortId = j;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setShouldUseRealName(boolean z) {
        this.shouldUseRealName = z;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setSpecialId(String str) {
        this.specialId = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setStatus(int i) {
        this.status = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setTelephone(String str) {
        this.telephone = str;
    }

    public void setTopFans(List<User> list) {
        this.topFans = list;
    }

    public void setTopVipNo(int i) {
        this.topVipNo = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setUnionId(String str) {
        this.unionId = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setUserAttr(UserAttr userAttr) {
        this.userAttr = userAttr;
    }

    public void setUserBadges(List<ImageModel> list) {
        this.userBadges = list;
    }

    public void setUserId(String str) {
        setIdStr(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setUserRole(int i) {
        this.userRole = i;
    }

    public void setUserVipInfo(UserVipInfo userVipInfo) {
        this.userVipInfo = userVipInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setUserWatchMonthValid(boolean z) {
        this.userWatchMonthValid = z;
    }

    public void setVerified(boolean z) {
        this.isVerified = z;
    }

    public void setVerifiedContent(String str) {
        this.verifiedContent = str;
    }

    public void setVerifiedReason(String str) {
        this.verifiedReason = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setWebcastUid(String str) {
        this.webcastId = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setWithCommercePermission(boolean z) {
        setEnableShowCommerceSale(z);
    }

    public void setXiguaInfo(XiguaParams xiguaParams) {
        this.xiguaInfo = xiguaParams;
    }

    public void assignUserId(UserIdCompat userIdCompat) {
        setUserId(userIdCompat.getUserId());
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAnchorInfoExt(InterfaceC263790AFi interfaceC263790AFi) {
        this.anchorInfo = (C263780AFh) interfaceC263790AFi;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarThumb(IImageModel iImageModel) {
        setAvatarThumbImplicit(iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setCommonVipInfo(IAnchorCommonVipInfo iAnchorCommonVipInfo) {
        if (iAnchorCommonVipInfo != null) {
            this.anchorCommonVip = (AnchorCommonVip) iAnchorCommonVipInfo;
        }
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setFansClubExt(C0AR6 c0ar6) {
        this.fansClub = (FansClubMember) c0ar6;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setFollowInfoExt(IFollowInfo iFollowInfo) {
        this.followInfo = (FollowInfo) iFollowInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setUserAttrExt(IUserAttr iUserAttr) {
        this.userAttr = (UserAttr) iUserAttr;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setUserHonor(IBaseUseHonor iBaseUseHonor) {
        this.userHonor = (UserHonor) iBaseUseHonor;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarLargeImplicit(IImageModel iImageModel) {
        this.avatarLarge = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarMediumImplicit(IImageModel iImageModel) {
        this.avatarMedium = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarThumbImplicit(IImageModel iImageModel) {
        this.avatarThumb = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setBorder(InterfaceC1703006ev interfaceC1703006ev) {
        if (interfaceC1703006ev instanceof C0AXZ) {
            this.border = (C0AXZ) interfaceC1703006ev;
        }
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setFollowStatus(int i) {
        FollowInfo followInfo = this.followInfo;
        if (followInfo != null) {
            followInfo.setFollowStatus(i);
        }
    }

    public void setIdStr(String str) {
        this.id = UserIdCompat.CC.toAwemeUserId(str);
        this.idStr = str;
    }

    public void setPayScores(long j) {
        this.payScores = j;
        if (j > 0) {
            this.neverRecharge = false;
        }
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public void setSecUid(String str) {
        this.secUid = str;
        if (str != null && !str.isEmpty()) {
            this.userOpenId = str;
        }
    }

    public ImageModel getAvatarLargeByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getAvatarLarge();
        }
        return this.avatarLarge;
    }

    public ImageModel getAvatarThumbByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getAvatarThumb();
        }
        return getAvatarThumb();
    }

    public FollowInfo getFollowInfoByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getFollowInfo();
        }
        return getFollowInfo();
    }

    public int getGenderByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getGender();
        }
        return this.gender;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getProperNickName(boolean z) {
        if (z && !TextUtils.isEmpty(getSafeNicName())) {
            return getSafeNicName();
        }
        return getNickName();
    }

    public String getRealNickNameByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getRealNickName();
        }
        return getRealNickName();
    }

    public String getSignatureByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getSignature();
        }
        return getSignature();
    }

    public static User from(IBaseUser iBaseUser) {
        if (iBaseUser == null) {
            return null;
        }
        if (iBaseUser instanceof User) {
            Gson gson = GsonHelper.get();
            return (User) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, iBaseUser), User.class);
        }
        User user = new User();
        user.initWith(iBaseUser);
        return user;
    }

    public String getNickNameByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getNickName(this.shouldUseRealName, this);
        }
        return getRemarkNameOrNickname();
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public boolean isFollowingByRoomAuth(RoomAuthStatus roomAuthStatus) {
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null) {
            return false;
        }
        boolean zIsFollowing = followInfo.isFollowing();
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            if (!getHostInfo().isFollowing() || !zIsFollowing) {
                return false;
            }
            return true;
        }
        return zIsFollowing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setBadgeImageListV2(List<? extends IImageModel> list) {
        if (list != null) {
            this.badgeImageListV2 = new ArrayList();
            for (IImageModel iImageModel : list) {
                if (iImageModel instanceof ImageModel) {
                    this.badgeImageListV2.add(iImageModel);
                }
            }
        }
    }

    public void initWith(IBaseUser iBaseUser) {
        ArrayList arrayList;
        C2384411IFo c2384411IFo;
        ArrayList arrayList2;
        ArrayList arrayList3;
        IUser iUser = (IUser) iBaseUser;
        this.enableShowCommerceSale = iUser.isEnableShowCommerceSale();
        this.fanTicketCount = iUser.getFanTicketCount();
        this.shortId = iUser.getShortId();
        this.displayId = iUser.getDisplayId();
        this.avatarUrl = iUser.getAvatarUrl();
        this.avatarThumb = iUser.getAvatarThumb();
        this.avatarMedium = iUser.getAvatarMedium();
        this.avatarLarge = iUser.getAvatarLarge();
        this.city = iUser.getCity();
        this.birthday = iUser.getBirthday();
        this.nickName = iUser.getNickName();
        this.poiInfo = iUser.getPoiInfo();
        this.gender = iUser.getGender();
        this.signature = iUser.getSignature();
        this.level = iUser.getLevel();
        setIdStr(iUser.getIdString());
        C263780AFh c263780AFh = null;
        if (iUser.getTopFans() != null) {
            arrayList = new ArrayList(iUser.getTopFans());
        } else {
            arrayList = null;
        }
        this.topFans = arrayList;
        this.isVerified = iUser.isVerified();
        this.verifiedReason = iUser.getVerifiedReason();
        this.topVipNo = iUser.getTopVipNo();
        this.userHonor = UserHonor.from(iUser.getUserHonor());
        InterfaceC266610AQe anchorLevel = iUser.getAnchorLevel();
        if (anchorLevel == null) {
            c2384411IFo = null;
        } else if (anchorLevel instanceof C2384411IFo) {
            c2384411IFo = (C2384411IFo) anchorLevel;
        } else {
            C2384411IFo c2384411IFo2 = new C2384411IFo();
            C2384411IFo c2384411IFo3 = (C2384411IFo) anchorLevel;
            c2384411IFo2.LIZ = c2384411IFo3.LIZ;
            c2384411IFo2.LIZIZ = c2384411IFo3.LIZIZ;
            c2384411IFo2.LIZJ = c2384411IFo3.LIZJ;
            c2384411IFo2.LIZLLL = c2384411IFo3.LIZLLL;
            c2384411IFo2.LJ = c2384411IFo3.LJ;
            c2384411IFo2.LJFF = c2384411IFo3.LJFF;
            c2384411IFo2.LJI = c2384411IFo3.LJI;
            c2384411IFo2.LJII = c2384411IFo3.LJII;
            c2384411IFo2.LJIIIIZZ = c2384411IFo3.LJIIIIZZ;
            c2384411IFo2.LJIIIZ = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, c2384411IFo3.LJIIIZ);
            c2384411IFo2.LJIIJ = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, c2384411IFo3.LJIIJ);
            c2384411IFo2.LJIIJJI = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, c2384411IFo3.LJIIJJI);
            c2384411IFo2.LJIIL = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, c2384411IFo3.LJIIL);
            c2384411IFo = c2384411IFo2;
        }
        this.anchorLevel = c2384411IFo;
        this.createTime = iUser.getCreateTime();
        this.ownRoom = iUser.getOwnRoom();
        this.linkMicStats = iUser.getLinkMicStats();
        if (iUser.getUserBadges() != null) {
            arrayList2 = new ArrayList(iUser.getUserBadges());
        } else {
            arrayList2 = null;
        }
        this.userBadges = arrayList2;
        if (iUser.getNewUserBadges() != null) {
            arrayList3 = new ArrayList(iUser.getNewUserBadges());
        } else {
            arrayList3 = null;
        }
        this.newUserBadges = arrayList3;
        this.backgroundImgUrl = iUser.getBackgroundImgUrl();
        this.telephone = iUser.getTelephone();
        this.experience = iUser.getExperience();
        this.status = iUser.getStatus();
        this.modifyTime = iUser.getModifyTime();
        this.secret = iUser.getSecret();
        this.shareQrcodeUri = iUser.getShareQrcodeUri();
        this.incomeSharePercent = iUser.getIncomeSharePercent();
        this.followInfo = (FollowInfo) ModelUtilsKt.LIZ(FollowInfo.class, iUser.getFollowInfo());
        this.userAttr = (UserAttr) ModelUtilsKt.LIZ(UserAttr.class, iUser.getUserAttr());
        C263780AFh anchorInfo = iUser.getAnchorInfo();
        if (anchorInfo instanceof C263780AFh) {
            c263780AFh = anchorInfo;
        }
        this.anchorInfo = c263780AFh;
        this.secUid = iUser.getSecUid();
        this.enterprise = iUser.getEnterprise();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        User user = (User) obj;
        if (this.gender != user.gender || this.level != user.level || UserIdCompat.CC.compareEqual(getIdStr(), user.getIdStr()) || this.createTime != user.createTime || this.birthday != user.birthday || this.shortId != user.shortId || this.fanTicketCount != user.fanTicketCount || this.isVerified != user.isVerified || this.topVipNo != user.topVipNo || getLiveRoomId() != user.getLiveRoomId() || this.linkMicStats != user.linkMicStats || this.enableShowCommerceSale != user.enableShowCommerceSale) {
            return false;
        }
        String str = this.nickName;
        if (str != null) {
            if (!str.equals(user.nickName)) {
                return false;
            }
        } else if (user.nickName != null) {
            return false;
        }
        String str2 = this.signature;
        if (str2 != null) {
            if (!str2.equals(user.signature)) {
                return false;
            }
        } else if (user.signature != null) {
            return false;
        }
        String str3 = this.city;
        if (str3 != null) {
            if (!str3.equals(user.city)) {
                return false;
            }
        } else if (user.city != null) {
            return false;
        }
        ImageModel imageModel = this.avatarThumb;
        if (imageModel != null) {
            if (!imageModel.equals(user.avatarThumb)) {
                return false;
            }
        } else if (user.avatarThumb != null) {
            return false;
        }
        ImageModel imageModel2 = this.avatarMedium;
        if (imageModel2 != null) {
            if (!imageModel2.equals(user.avatarMedium)) {
                return false;
            }
        } else if (user.avatarMedium != null) {
            return false;
        }
        ImageModel imageModel3 = this.avatarLarge;
        if (imageModel3 != null) {
            if (!imageModel3.equals(user.avatarLarge)) {
                return false;
            }
        } else if (user.avatarLarge != null) {
            return false;
        }
        String str4 = this.avatarUrl;
        if (str4 != null) {
            if (!str4.equals(user.avatarUrl)) {
                return false;
            }
        } else if (user.avatarUrl != null) {
            return false;
        }
        List<User> list = this.topFans;
        if (list != null) {
            if (!list.equals(user.topFans)) {
                return false;
            }
        } else if (user.topFans != null) {
            return false;
        }
        String str5 = this.idStr;
        if (str5 != null) {
            if (!str5.equals(user.idStr)) {
                return false;
            }
        } else if (user.idStr != null) {
            return false;
        }
        String str6 = this.verifiedReason;
        if (str6 != null) {
            if (!str6.equals(user.verifiedReason)) {
                return false;
            }
        } else if (user.verifiedReason != null) {
            return false;
        }
        UserHonor userHonor = this.userHonor;
        if (userHonor != null) {
            if (!userHonor.equals(user.userHonor)) {
                return false;
            }
        } else if (user.userHonor != null) {
            return false;
        }
        C2384411IFo c2384411IFo = this.anchorLevel;
        if (c2384411IFo != null) {
            if (!c2384411IFo.equals(user.anchorLevel)) {
                return false;
            }
        } else if (user.anchorLevel != null) {
            return false;
        }
        List<ImageModel> list2 = this.userBadges;
        if (list2 != null) {
            if (!list2.equals(user.userBadges)) {
                return false;
            }
        } else if (user.userBadges != null) {
            return false;
        }
        List<ImageModel> list3 = this.newUserBadges;
        if (list3 != null) {
            if (!list3.equals(user.newUserBadges)) {
                return false;
            }
        } else if (user.newUserBadges != null) {
            return false;
        }
        String str7 = this.mAvatarThumbStr;
        if (str7 != null) {
            if (!str7.equals(user.mAvatarThumbStr)) {
                return false;
            }
        } else if (user.mAvatarThumbStr != null) {
            return false;
        }
        String str8 = this.mAvatarMediumStr;
        if (str8 != null) {
            if (!str8.equals(user.mAvatarMediumStr)) {
                return false;
            }
        } else if (user.mAvatarMediumStr != null) {
            return false;
        }
        String str9 = this.mAvatarLargeStr;
        if (str9 != null) {
            if (!str9.equals(user.mAvatarLargeStr)) {
                return false;
            }
        } else if (user.mAvatarLargeStr != null) {
            return false;
        }
        String str10 = this.backgroundImgUrl;
        if (str10 != null) {
            if (!str10.equals(user.backgroundImgUrl)) {
                return false;
            }
        } else if (user.backgroundImgUrl != null) {
            return false;
        }
        String str11 = this.telephone;
        if (str11 != null) {
            if (!str11.equals(user.telephone)) {
                return false;
            }
        } else if (user.telephone != null) {
            return false;
        }
        if (this.experience != user.experience || this.status != user.status || this.modifyTime != user.modifyTime || this.secret != user.secret) {
            return false;
        }
        String str12 = this.shareQrcodeUri;
        if (str12 != null) {
            if (!str12.equals(user.shareQrcodeUri)) {
                return false;
            }
        } else if (user.shareQrcodeUri != null) {
            return false;
        }
        if (this.incomeSharePercent != user.incomeSharePercent) {
            return false;
        }
        FollowInfo followInfo = this.followInfo;
        if (followInfo != null) {
            if (!followInfo.equals(user.followInfo)) {
                return false;
            }
        } else if (user.followInfo != null) {
            return false;
        }
        UserAttr userAttr = this.userAttr;
        if (userAttr != null) {
            if (!userAttr.equals(user.userAttr)) {
                return false;
            }
        } else if (user.userAttr != null) {
            return false;
        }
        C263780AFh c263780AFh = this.anchorInfo;
        C263780AFh c263780AFh2 = user.anchorInfo;
        if (c263780AFh != null) {
            return c263780AFh.equals(c263780AFh2);
        }
        if (c263780AFh2 == null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setVcdAdversaryAuthorizeState(boolean z, boolean z2) {
        this.adversaryAuthorizationInfo = 0;
        if (z) {
            this.adversaryAuthorizationInfo = 1;
        }
        if (z2) {
            this.adversaryAuthorizationInfo |= 2;
        }
    }
}
