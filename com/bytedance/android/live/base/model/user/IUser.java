package com.bytedance.android.live.base.model.user;

import X.C070Y;
import X.C0AGV;
import X.C0AGW;
import X.C0AXZ;
import X.C263780AFh;
import X.InterfaceC1703006ev;
import X.InterfaceC21248217yn;
import X.InterfaceC266610AQe;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.api.IUserHonor;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public interface IUser extends IBaseUser {
    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean canJumpToLiveRoom();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean childrenManagerForbidCreateLiveRoom();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean childrenManagerForbidWalletFunctions();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    int getAgeRange();

    C263780AFh getAnchorInfo();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    InterfaceC266610AQe getAnchorLevel();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ IImageModel getAvatarLarge();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    ImageModel getAvatarLarge();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ IImageModel getAvatarMedium();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    ImageModel getAvatarMedium();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ IImageModel getAvatarThumb();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    ImageModel getAvatarThumb();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getAvatarUrl();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getBackgroundImgUrl();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    List<ImageModel> getBadgeImageList();

    long getBirthday();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ InterfaceC1703006ev getBorder();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    C0AXZ getBorder();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getCity();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    int getCommerceUserLevel();

    long getCreateTime();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getDisplayId();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUserBase
    UserDressInfo getDressInfo();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    int getEnterprise();

    int getExperience();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    long getFanTicketCount();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ IFollowInfo getFollowInfo();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    FollowInfo getFollowInfo();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    int getGender();

    int getIncomeSharePercent();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    int getLevel();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    int getLinkMicStats();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    long getLiveRoomId();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getLocationCity();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getLogPb();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ IImageModel getMedal();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    ImageModel getMedal();

    long getModifyTime();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    List<ImageModel> getNewUserBadges();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getNickName();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    C0AGV getOwnRoom();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ C0AGW getOwnRoom();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    long getPayScores();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ C070Y getPoiInfo();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    PoiInfo getPoiInfo();

    int getPrivilegeLevel();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getProperNickName(boolean z);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getRealNickName();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getRelationship();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getRemarkNameOrNickname();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getRequestId();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getSafeNicName();

    @Override // com.bytedance.android.live.base.model.user.IBaseUserBase
    String getSecUid();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    int getSecret();

    String getShareQrcodeUri();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    long getShortId();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getSignature();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getSpecialId();

    int getStatus();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    List<User> getTopFans();

    int getTopVipNo();

    String getUnionId();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ IUserAttr getUserAttr();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    UserAttr getUserAttr();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    List<ImageModel> getUserBadges();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* bridge */ /* synthetic */ IBaseUseHonor getUserHonor();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    IUserHonor getUserHonor();

    int getUserRole();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    String getVerifiedReason();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ String getWebcastUid();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isEnableCarManagement();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isEnableShowCommerceSale();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isEnableShowFansClubReverse();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isFollowing();

    boolean isFollowingByRoomAuth(RoomAuthStatus roomAuthStatus);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isVcdAdversaryContentAuthorized();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isVcdAdversaryRelationAuthorized();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isVcdContentAuthorized();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isVcdRelationAuthorized();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isVerified();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    boolean isWithCommercePermission();

    void setAnchorInfo(C263780AFh c263780AFh);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setAvatarThumb(IImageModel iImageModel);

    void setBadgeImageList(List<ImageModel> list);

    void setExperience(int i);

    void setFollowInfo(FollowInfo followInfo);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    void setFollowStatus(int i);

    void setIncomeSharePercent(int i);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    void setLogPb(String str);

    void setModifyTime(long j);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    void setRequestId(String str);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setSafeNicName(String str);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    void setSecret(int i);

    void setShareQrcodeUri(String str);

    void setStatus(int i);

    void setUnionId(String str);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    void setUserAttr(UserAttr userAttr);

    void setUserRole(int i);

    void setUserWatchMonthValid(boolean z);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    void setVcdAdversaryAuthorizeState(boolean z, boolean z2);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setWebcastUid(String str);
}
