package com.bytedance.android.live.base.utils;

import X.C0AGV;
import X.C0AL9;
import X.C0AR6;
import X.C0AXZ;
import X.C263780AFh;
import X.InterfaceC1703006ev;
import X.InterfaceC21248217yn;
import X.InterfaceC263790AFi;
import X.InterfaceC266610AQe;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IIndustryCertification;
import com.bytedance.android.live.base.model.user.IPublicAreaBadgeInfo;
import com.bytedance.android.live.base.model.user.ISubscribe;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.PoiInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserDressInfo;
import com.bytedance.android.live.base.model.user.UserHonor;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.base.model.vip.UserVipInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AbstractUser implements IUser {
    public static final AbstractUser mockInst = new AbstractUser();

    @IgnoreProtoFieldCheck
    @SerializedName("link_mic_stats")
    public int linkMicStats;
    public String secUid;

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean canJumpToLiveRoom() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBaseUser>> R castTo(Class<R> cls) {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBaseUser>> R castToOrNull(Class<R> cls) {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean childrenManagerForbidCreateLiveRoom() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean childrenManagerForbidWalletFunctions() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IBaseUser cloneFrom() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getAdversaryUserStatus() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getAgeRange() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public C263780AFh getAnchorInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public InterfaceC263790AFi getAnchorInfoExt() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public InterfaceC266610AQe getAnchorLevel() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IAuthenticationInfo getAuthenticationInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarLarge() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarMedium() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarThumb() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getAvatarUrl() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getBackgroundImgUrl() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getBadgeImageList() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public List<? extends IImageModel> getBadgeImageListV2() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public List<IImageModel> getBadgeImageListV2Ext() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public long getBirthday() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C0AXZ getBorder() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getCity() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getCommerceUserLevel() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IAnchorCommonVipInfo getCommonVipInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public long getCreateTime() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getDisplayId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUserBase
    public UserDressInfo getDressInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getEncryptedId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getEnterprise() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getExperience() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getFanTicketCount() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public C0AR6 getFansClub() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public FollowInfo getFollowInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IFollowInfo getFollowInfoExt() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getGender() {
        return 0;
    }

    public HostInfo getHostInfo() {
        return null;
    }

    public long getId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public String getIdString() {
        return "";
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getIncomeSharePercent() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IIndustryCertification getIndustryCertification() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getLevel() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getLiveRoomId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getLocationCity() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getLogPb() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getMedal() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public List<? extends IImageModel> getMediaBadgeImageList() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public long getModifyTime() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getMysteryMan() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getNewUserBadges() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getNickName() {
        return "";
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getPayScores() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IImageModel getPersonalCard() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public PoiInfo getPoiInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getPrivilegeLevel() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public C0AL9 getProfileStyleParams() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getProperNickName(boolean z) {
        return null;
    }

    public IPublicAreaBadgeInfo getPublicAreaBadgeInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public long getPublicScreenOperateFreq() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRealNickName() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRelationship() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRemarkNameOrNickname() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getRemarkNameOrRealNickName() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRequestId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean getRoomAutoGiftThanks() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSafeNicName() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getSearchType() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getSecret() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public String getShareQrcodeUri() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getShortId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSignature() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSpecialId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getStatus() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public ISubscribe getSubscribe() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getTelephone() {
        return "";
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<User> getTopFans() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getTopVipNo() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public String getUnionId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public UserAttr getUserAttr() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IUserAttr getUserAttrExt() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getUserBadges() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public UserHonor getUserHonor() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUserIdProvider
    public String getUserId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public int getUserRole() {
        return 0;
    }

    public UserVipInfo getUserVipInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public int getUserWatchMonth() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean getUserWatchMonthValid() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getVerifiedReason() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public String getWebcastId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getWebcastUid() {
        return "";
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isAnonymous() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnableCarManagement() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnableShowCommerceSale() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnableShowFansClubReverse() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnterpriseVerify() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isFollowing() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public boolean isFollowingByRoomAuth(RoomAuthStatus roomAuthStatus) {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isMysteryMan() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isSubscriber() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdAdversaryContentAuthorized() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdAdversaryRelationAuthorized() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdContentAuthorized() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVcdRelationAuthorized() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVerified() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setAnchorInfo(C263780AFh c263780AFh) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAnchorInfoExt(InterfaceC263790AFi interfaceC263790AFi) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarLargeImplicit(IImageModel iImageModel) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarMediumImplicit(IImageModel iImageModel) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarThumb(IImageModel iImageModel) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarThumbImplicit(IImageModel iImageModel) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setAvatarUrl(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setBadgeImageList(List<ImageModel> list) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setBadgeImageListV2(List<? extends IImageModel> list) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setBorder(InterfaceC1703006ev interfaceC1703006ev) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setCity(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setCommonVipInfo(IAnchorCommonVipInfo iAnchorCommonVipInfo) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setExperience(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setFansClubExt(C0AR6 c0ar6) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setFollowInfo(FollowInfo followInfo) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setFollowInfoExt(IFollowInfo iFollowInfo) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setFollowStatus(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public void setIdString(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setIncomeSharePercent(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setLogPb(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setModifyTime(long j) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setNickName(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setRequestId(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setSafeNicName(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setSearchType(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setSecret(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setShareQrcodeUri(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setShortId(long j) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setShouldUseRealName(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setStatus(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setTelephone(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setUnionId(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setUserAttr(UserAttr userAttr) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setUserAttrExt(IUserAttr iUserAttr) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setUserHonor(IBaseUseHonor iBaseUseHonor) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setUserRole(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser
    public void setUserWatchMonthValid(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setVcdAdversaryAuthorizeState(boolean z, boolean z2) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setWebcastUid(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setWithCommercePermission(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getLinkMicStats() {
        return this.linkMicStats;
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUserBase
    public String getSecUid() {
        String str = this.secUid;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public IUserAttr getUserAttrFlex() {
        return IBaseUser.CC.$default$getUserAttrFlex(this);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public UserIdCompat getUserIdCompat() {
        return UserIdCompat.CC.getEmpty();
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isWithCommercePermission() {
        return isEnableShowCommerceSale();
    }

    @Override // com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C0AGV getOwnRoom() {
        return new C0AGV();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public void setLinkMicStats(int i) {
        this.linkMicStats = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public void setSecUid(String str) {
        this.secUid = str;
    }
}
