package com.bytedance.android.livesdk.interactivity.service.model;

import X.C070Y;
import X.C07WH;
import X.C0AGW;
import X.C0AL9;
import X.C0AR6;
import X.C21248617yr;
import X.InterfaceC1703006ev;
import X.InterfaceC263790AFi;
import X.InterfaceC266610AQe;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IIndustryCertification;
import com.bytedance.android.live.base.model.user.ISubscribe;
import com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserDressInfo;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes50.dex */
public class ICommunityUserExtensionImpl extends ModelExtensionBase<IBaseUser, ICommunityUser> implements ICommunityUser, C07WH {
    public PublicAreaBadgeInfo publicAreaBadgeInfo;
    public NullableCachedModelProperty<PublicAreaBadgeInfo> publicAreaBadgeInfoDelegate;

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean canJumpToLiveRoom() {
        return getFlexInstance().canJumpToLiveRoom();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean childrenManagerForbidCreateLiveRoom() {
        return getFlexInstance().childrenManagerForbidCreateLiveRoom();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean childrenManagerForbidWalletFunctions() {
        return getFlexInstance().childrenManagerForbidWalletFunctions();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IBaseUser cloneFrom() {
        return getFlexInstance().cloneFrom();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getAdversaryUserStatus() {
        return getFlexInstance().getAdversaryUserStatus();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getAgeRange() {
        return getFlexInstance().getAgeRange();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final InterfaceC263790AFi getAnchorInfoExt() {
        return getFlexInstance().getAnchorInfoExt();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final InterfaceC266610AQe getAnchorLevel() {
        return getFlexInstance().getAnchorLevel();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IAuthenticationInfo getAuthenticationInfo() {
        return getFlexInstance().getAuthenticationInfo();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IImageModel getAvatarLarge() {
        return getFlexInstance().getAvatarLarge();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IImageModel getAvatarMedium() {
        return getFlexInstance().getAvatarMedium();
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser, com.bytedance.android.live.base.model.user.IBaseUser
    public final IImageModel getAvatarThumb() {
        return getFlexInstance().getAvatarThumb();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getAvatarUrl() {
        return getFlexInstance().getAvatarUrl();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getBackgroundImgUrl() {
        return getFlexInstance().getBackgroundImgUrl();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final List<? extends IImageModel> getBadgeImageList() {
        return getFlexInstance().getBadgeImageList();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final List<? extends IImageModel> getBadgeImageListV2() {
        return getFlexInstance().getBadgeImageListV2();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final List<IImageModel> getBadgeImageListV2Ext() {
        return getFlexInstance().getBadgeImageListV2Ext();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final InterfaceC1703006ev getBorder() {
        return getFlexInstance().getBorder();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getCity() {
        return getFlexInstance().getCity();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getCommerceUserLevel() {
        return getFlexInstance().getCommerceUserLevel();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IAnchorCommonVipInfo getCommonVipInfo() {
        return getFlexInstance().getCommonVipInfo();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getDisplayId() {
        return getFlexInstance().getDisplayId();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUserBase
    public final UserDressInfo getDressInfo() {
        return getFlexInstance().getDressInfo();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getEncryptedId() {
        return getFlexInstance().getEncryptedId();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getEnterprise() {
        return getFlexInstance().getEnterprise();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final long getFanTicketCount() {
        return getFlexInstance().getFanTicketCount();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final C0AR6 getFansClub() {
        return getFlexInstance().getFansClub();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IFollowInfo getFollowInfo() {
        return getFlexInstance().getFollowInfo();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IFollowInfo getFollowInfoExt() {
        return getFlexInstance().getFollowInfoExt();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getGender() {
        return getFlexInstance().getGender();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public final String getIdString() {
        return getFlexInstance().getIdString();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IIndustryCertification getIndustryCertification() {
        return getFlexInstance().getIndustryCertification();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getLevel() {
        return getFlexInstance().getLevel();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getLinkMicStats() {
        return getFlexInstance().getLinkMicStats();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final long getLiveRoomId() {
        return getFlexInstance().getLiveRoomId();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getLocationCity() {
        return getFlexInstance().getLocationCity();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getLogPb() {
        return getFlexInstance().getLogPb();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IImageModel getMedal() {
        return getFlexInstance().getMedal();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final List<? extends IImageModel> getMediaBadgeImageList() {
        return getFlexInstance().getMediaBadgeImageList();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getMysteryMan() {
        return getFlexInstance().getMysteryMan();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final List<? extends IImageModel> getNewUserBadges() {
        return getFlexInstance().getNewUserBadges();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getNickName() {
        return getFlexInstance().getNickName();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final C0AGW getOwnRoom() {
        return getFlexInstance().getOwnRoom();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final long getPayScores() {
        return getFlexInstance().getPayScores();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IImageModel getPersonalCard() {
        return getFlexInstance().getPersonalCard();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final C070Y getPoiInfo() {
        return getFlexInstance().getPoiInfo();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final C0AL9 getProfileStyleParams() {
        return getFlexInstance().getProfileStyleParams();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getProperNickName(boolean z) {
        return getFlexInstance().getProperNickName(z);
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser
    public PublicAreaBadgeInfo getPublicAreaBadgeInfo() {
        return this.publicAreaBadgeInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final long getPublicScreenOperateFreq() {
        return getFlexInstance().getPublicScreenOperateFreq();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getRealNickName() {
        return getFlexInstance().getRealNickName();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getRelationship() {
        return getFlexInstance().getRelationship();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getRemarkNameOrNickname() {
        return getFlexInstance().getRemarkNameOrNickname();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getRemarkNameOrRealNickName() {
        return getFlexInstance().getRemarkNameOrRealNickName();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getRequestId() {
        return getFlexInstance().getRequestId();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean getRoomAutoGiftThanks() {
        return getFlexInstance().getRoomAutoGiftThanks();
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser, com.bytedance.android.live.base.model.user.IBaseUser
    public final String getSafeNicName() {
        return getFlexInstance().getSafeNicName();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getSearchType() {
        return getFlexInstance().getSearchType();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public final String getSecUid() {
        return getFlexInstance().getSecUid();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getSecret() {
        return getFlexInstance().getSecret();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final long getShortId() {
        return getFlexInstance().getShortId();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getSignature() {
        return getFlexInstance().getSignature();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getSpecialId() {
        return getFlexInstance().getSpecialId();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final ISubscribe getSubscribe() {
        return getFlexInstance().getSubscribe();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getTelephone() {
        return getFlexInstance().getTelephone();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final List<? extends IBaseUser> getTopFans() {
        return getFlexInstance().getTopFans();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IUserAttr getUserAttr() {
        return getFlexInstance().getUserAttr();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IUserAttr getUserAttrExt() {
        return getFlexInstance().getUserAttrExt();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IUserAttr getUserAttrFlex() {
        return getFlexInstance().getUserAttrFlex();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final List<? extends IImageModel> getUserBadges() {
        return getFlexInstance().getUserBadges();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final IBaseUseHonor getUserHonor() {
        return getFlexInstance().getUserHonor();
    }

    @Override // com.bytedance.android.live.base.model.user.IUserIdProvider
    public final String getUserId() {
        return getFlexInstance().getUserId();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final UserIdCompat getUserIdCompat() {
        return getFlexInstance().getUserIdCompat();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final int getUserWatchMonth() {
        return getFlexInstance().getUserWatchMonth();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean getUserWatchMonthValid() {
        return getFlexInstance().getUserWatchMonthValid();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getVerifiedReason() {
        return getFlexInstance().getVerifiedReason();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final String getWebcastId() {
        return getFlexInstance().getWebcastId();
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser, com.bytedance.android.live.base.model.user.IBaseUser
    public final String getWebcastUid() {
        return getFlexInstance().getWebcastUid();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isAnonymous() {
        return getFlexInstance().isAnonymous();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isEnableCarManagement() {
        return getFlexInstance().isEnableCarManagement();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isEnableShowCommerceSale() {
        return getFlexInstance().isEnableShowCommerceSale();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isEnableShowFansClubReverse() {
        return getFlexInstance().isEnableShowFansClubReverse();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isEnterpriseVerify() {
        return getFlexInstance().isEnterpriseVerify();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isFollowing() {
        return getFlexInstance().isFollowing();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isMysteryMan() {
        return getFlexInstance().isMysteryMan();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isSubscriber() {
        return getFlexInstance().isSubscriber();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isVcdAdversaryContentAuthorized() {
        return getFlexInstance().isVcdAdversaryContentAuthorized();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isVcdAdversaryRelationAuthorized() {
        return getFlexInstance().isVcdAdversaryRelationAuthorized();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isVcdContentAuthorized() {
        return getFlexInstance().isVcdContentAuthorized();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isVcdRelationAuthorized() {
        return getFlexInstance().isVcdRelationAuthorized();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isVerified() {
        return getFlexInstance().isVerified();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final boolean isWithCommercePermission() {
        return getFlexInstance().isWithCommercePermission();
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setAnchorInfoExt(InterfaceC263790AFi interfaceC263790AFi) {
        getFlexInstance().setAnchorInfoExt(interfaceC263790AFi);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setAvatarLargeImplicit(IImageModel iImageModel) {
        getFlexInstance().setAvatarLargeImplicit(iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setAvatarMediumImplicit(IImageModel iImageModel) {
        getFlexInstance().setAvatarMediumImplicit(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser, com.bytedance.android.live.base.model.user.IBaseUser
    public final void setAvatarThumb(IImageModel iImageModel) {
        getFlexInstance().setAvatarThumb(iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setAvatarThumbImplicit(IImageModel iImageModel) {
        getFlexInstance().setAvatarThumbImplicit(iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setAvatarUrl(String str) {
        getFlexInstance().setAvatarUrl(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setBadgeImageListV2(List<? extends IImageModel> list) {
        getFlexInstance().setBadgeImageListV2(list);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setBorder(InterfaceC1703006ev interfaceC1703006ev) {
        getFlexInstance().setBorder(interfaceC1703006ev);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setCity(String str) {
        getFlexInstance().setCity(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setCommonVipInfo(IAnchorCommonVipInfo iAnchorCommonVipInfo) {
        getFlexInstance().setCommonVipInfo(iAnchorCommonVipInfo);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setFansClubExt(C0AR6 c0ar6) {
        getFlexInstance().setFansClubExt(c0ar6);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setFollowInfoExt(IFollowInfo iFollowInfo) {
        getFlexInstance().setFollowInfoExt(iFollowInfo);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setFollowStatus(int i) {
        getFlexInstance().setFollowStatus(i);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public final void setIdString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setIdString(value);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setLinkMicStats(int i) {
        getFlexInstance().setLinkMicStats(i);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setLogPb(String str) {
        getFlexInstance().setLogPb(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setNickName(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        getFlexInstance().setNickName(p0);
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser
    public void setPublicAreaBadgeInfo(PublicAreaBadgeInfo publicAreaBadgeInfo) {
        this.publicAreaBadgeInfoDelegate.setValue(publicAreaBadgeInfo);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setRequestId(String str) {
        getFlexInstance().setRequestId(str);
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser, com.bytedance.android.live.base.model.user.IBaseUser
    public final void setSafeNicName(String str) {
        getFlexInstance().setSafeNicName(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setSearchType(int i) {
        getFlexInstance().setSearchType(i);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    public final void setSecUid(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setSecUid(value);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setSecret(int i) {
        getFlexInstance().setSecret(i);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setShortId(long j) {
        getFlexInstance().setShortId(j);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setShouldUseRealName(boolean z) {
        getFlexInstance().setShouldUseRealName(z);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setTelephone(String str) {
        getFlexInstance().setTelephone(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setUserAttr(UserAttr userAttr) {
        getFlexInstance().setUserAttr(userAttr);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setUserAttrExt(IUserAttr iUserAttr) {
        getFlexInstance().setUserAttrExt(iUserAttr);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setUserHonor(IBaseUseHonor iBaseUseHonor) {
        getFlexInstance().setUserHonor(iBaseUseHonor);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setVcdAdversaryAuthorizeState(boolean z, boolean z2) {
        getFlexInstance().setVcdAdversaryAuthorizeState(z, z2);
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser, com.bytedance.android.live.base.model.user.IBaseUser
    public final void setWebcastUid(String str) {
        getFlexInstance().setWebcastUid(str);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    public final void setWithCommercePermission(boolean z) {
        getFlexInstance().setWithCommercePermission(z);
    }

    public ICommunityUserExtensionImpl() {
        this((IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ICommunityUserExtensionImpl(IBaseUser flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ICommunityUser.Companion.getClass();
        this.publicAreaBadgeInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ICommunityUser.Companion.LIZIZ, null);
    }
}
