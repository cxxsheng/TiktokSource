package com.bytedance.android.live.base.model.user;

import X.C070Y;
import X.C0AGW;
import X.C0AL9;
import X.C0AR6;
import X.InterfaceC1703006ev;
import X.InterfaceC21248217yn;
import X.InterfaceC263790AFi;
import X.InterfaceC266610AQe;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes50.dex */
public interface IBaseUser extends FlexModel<IBaseUser>, IUserIdProvider, IBaseUserBase {

    /* renamed from: com.bytedance.android.live.base.model.user.IBaseUser$-CC, reason: invalid class name */
    /* loaded from: classes51.dex */
    public final /* synthetic */ class CC {
        public static IUserAttr $default$getUserAttrFlex(IBaseUser iBaseUser) {
            return null;
        }
    }

    /* loaded from: classes27.dex */
    public enum Status {
        Login,
        Logout,
        Update
    }

    boolean canJumpToLiveRoom();

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean childrenManagerForbidCreateLiveRoom();

    boolean childrenManagerForbidWalletFunctions();

    IBaseUser cloneFrom();

    int getAdversaryUserStatus();

    int getAgeRange();

    InterfaceC263790AFi getAnchorInfoExt();

    InterfaceC266610AQe getAnchorLevel();

    IAuthenticationInfo getAuthenticationInfo();

    IImageModel getAvatarLarge();

    IImageModel getAvatarMedium();

    /* synthetic */ IImageModel getAvatarThumb();

    String getAvatarUrl();

    String getBackgroundImgUrl();

    List<? extends IImageModel> getBadgeImageList();

    List<? extends IImageModel> getBadgeImageListV2();

    List<IImageModel> getBadgeImageListV2Ext();

    InterfaceC1703006ev getBorder();

    String getCity();

    int getCommerceUserLevel();

    IAnchorCommonVipInfo getCommonVipInfo();

    String getDisplayId();

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    UserDressInfo getDressInfo();

    String getEncryptedId();

    int getEnterprise();

    long getFanTicketCount();

    C0AR6 getFansClub();

    IFollowInfo getFollowInfo();

    IFollowInfo getFollowInfoExt();

    int getGender();

    IIndustryCertification getIndustryCertification();

    int getLevel();

    int getLinkMicStats();

    long getLiveRoomId();

    String getLocationCity();

    String getLogPb();

    IImageModel getMedal();

    List<? extends IImageModel> getMediaBadgeImageList();

    int getMysteryMan();

    List<? extends IImageModel> getNewUserBadges();

    String getNickName();

    C0AGW getOwnRoom();

    long getPayScores();

    IImageModel getPersonalCard();

    C070Y getPoiInfo();

    C0AL9 getProfileStyleParams();

    String getProperNickName(boolean z);

    long getPublicScreenOperateFreq();

    String getRealNickName();

    String getRelationship();

    String getRemarkNameOrNickname();

    String getRemarkNameOrRealNickName();

    String getRequestId();

    boolean getRoomAutoGiftThanks();

    /* synthetic */ String getSafeNicName();

    int getSearchType();

    int getSecret();

    long getShortId();

    String getSignature();

    String getSpecialId();

    ISubscribe getSubscribe();

    String getTelephone();

    List<? extends IBaseUser> getTopFans();

    IUserAttr getUserAttr();

    IUserAttr getUserAttrExt();

    IUserAttr getUserAttrFlex();

    List<? extends IImageModel> getUserBadges();

    IBaseUseHonor getUserHonor();

    UserIdCompat getUserIdCompat();

    int getUserWatchMonth();

    boolean getUserWatchMonthValid();

    String getVerifiedReason();

    String getWebcastId();

    /* synthetic */ String getWebcastUid();

    boolean isAnonymous();

    boolean isEnableCarManagement();

    boolean isEnableShowCommerceSale();

    boolean isEnableShowFansClubReverse();

    boolean isEnterpriseVerify();

    boolean isFollowing();

    boolean isMysteryMan();

    boolean isSubscriber();

    boolean isVcdAdversaryContentAuthorized();

    boolean isVcdAdversaryRelationAuthorized();

    boolean isVcdContentAuthorized();

    boolean isVcdRelationAuthorized();

    boolean isVerified();

    boolean isWithCommercePermission();

    void setAnchorInfoExt(InterfaceC263790AFi interfaceC263790AFi);

    void setAvatarLargeImplicit(IImageModel iImageModel);

    void setAvatarMediumImplicit(IImageModel iImageModel);

    /* synthetic */ void setAvatarThumb(IImageModel iImageModel);

    void setAvatarThumbImplicit(IImageModel iImageModel);

    void setAvatarUrl(String str);

    void setBadgeImageListV2(List<? extends IImageModel> list);

    void setBorder(InterfaceC1703006ev interfaceC1703006ev);

    void setCity(String str);

    void setCommonVipInfo(IAnchorCommonVipInfo iAnchorCommonVipInfo);

    void setFansClubExt(C0AR6 c0ar6);

    void setFollowInfoExt(IFollowInfo iFollowInfo);

    void setFollowStatus(int i);

    void setLinkMicStats(int i);

    void setLogPb(String str);

    void setNickName(String str);

    void setRequestId(String str);

    /* synthetic */ void setSafeNicName(String str);

    void setSearchType(int i);

    void setSecret(int i);

    void setShortId(long j);

    void setShouldUseRealName(boolean z);

    void setTelephone(String str);

    void setUserAttr(UserAttr userAttr);

    void setUserAttrExt(IUserAttr iUserAttr);

    void setUserHonor(IBaseUseHonor iBaseUseHonor);

    void setVcdAdversaryAuthorizeState(boolean z, boolean z2);

    /* synthetic */ void setWebcastUid(String str);

    void setWithCommercePermission(boolean z);
}
