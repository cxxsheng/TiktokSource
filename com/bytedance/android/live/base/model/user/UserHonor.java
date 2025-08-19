package com.bytedance.android.live.base.model.user;

import X.C264160AGt;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.api.IUserHonor;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.data.User.PayGrade")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class UserHonor extends FlexModelBase<IBaseUseHonor> implements IBaseUseHonor, IUserHonor {

    @SerializedName("now_diamond")
    public long currentDiamond;

    @SerializedName("icon")
    public ImageModel currentHonorIcon;

    @SerializedName("name")
    public String currentHonorName;

    @SerializedName("diamond_icon")
    public ImageModel diamondIcon;

    @SerializedName("grade_banner")
    public String gradeBanner;

    @SerializedName("buff_info")
    public GradeBuffInfo gradeBuffInfo;

    @SerializedName("grade_describe")
    public String gradeDescribe;

    @SerializedName("grade_describe_shining")
    public boolean gradeDescribeShining;

    @SerializedName("grade_icon_list")
    public List<C264160AGt> gradeIconList;

    @SerializedName("im_icon")
    public ImageModel imIcon;

    @SerializedName("im_icon_with_level")
    public ImageModel imIconWithLevel;

    @SerializedName("level")
    public int level;

    @SerializedName("live_icon")
    public ImageModel liveIcon;

    @SerializedName("new_im_icon_with_level")
    public ImageModel newImIconWithLevel;

    @SerializedName("new_live_icon")
    public ImageModel newLiveIcon;

    @SerializedName("next_diamond")
    public long nextDiamond;

    @SerializedName("next_icon")
    public ImageModel nextHonorIcon;

    @SerializedName("next_name")
    public String nextHonorName;

    @SerializedName("next_privileges")
    public String nextPrivileges;

    @SerializedName("pay_diamond_bak")
    public long payDiamondBak;

    @SerializedName("background_back")
    public ImageModel profileDialogBackBg;

    @SerializedName("background")
    public ImageModel profileDialogBg;

    @SerializedName("score")
    public long score;

    @SerializedName("screen_chat_type")
    public long screenChatType;

    @SerializedName("this_grade_max_diamond")
    public long thisGradeMaxDiamond;

    @SerializedName("this_grade_min_diamond")
    public long thisGradeMinDiamond;

    @SerializedName("total_diamond_count")
    public long totalDiamond;

    @SerializedName("upgrade_need_consume")
    public long upgradeNeedConsume;

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public GradeBuffInfo getBuffInfo() {
        return this.gradeBuffInfo;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public long getCurrentDiamond() {
        return this.currentDiamond;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public ImageModel getCurrentHonorIcon() {
        return this.currentHonorIcon;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public String getCurrentHonorName() {
        return this.currentHonorName;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public ImageModel getDiamondIcon() {
        return this.diamondIcon;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public String getGradeBanner() {
        return this.gradeBanner;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public String getGradeDescribe() {
        return this.gradeDescribe;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor, com.bytedance.android.live.base.model.user.api.IUserHonor
    public boolean getGradeDescribeShining() {
        return this.gradeDescribeShining;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public List<C264160AGt> getGradeIconList() {
        return this.gradeIconList;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public ImageModel getImIcon() {
        return this.imIcon;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public ImageModel getImIconWithLevel() {
        return this.imIconWithLevel;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public int getLevel() {
        return this.level;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor, com.bytedance.android.live.base.model.user.api.IUserHonor
    public ImageModel getLiveIcon() {
        return this.liveIcon;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public long getNextDiamond() {
        return this.nextDiamond;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public ImageModel getNextHonorIcon() {
        return this.nextHonorIcon;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public String getNextHonorName() {
        return this.nextHonorName;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public String getNextPrivileges() {
        return this.nextPrivileges;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public long getPayDiamondBak() {
        return this.payDiamondBak;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public ImageModel getProfileDialogBackBg() {
        return this.profileDialogBackBg;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public ImageModel getProfileDialogBg() {
        return this.profileDialogBg;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public long getScore() {
        return this.score;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public long getScreenChatType() {
        return this.screenChatType;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public long getThisGradeMaxDiamond() {
        return this.thisGradeMaxDiamond;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public long getThisGradeMinDiamond() {
        return this.thisGradeMinDiamond;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public long getTotalDiamond() {
        return this.totalDiamond;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public long getUpgradeNeedConsume() {
        return this.upgradeNeedConsume;
    }

    public UserHonor() {
        super(IBaseUseHonor.class);
    }

    public ImageModel getIconWithLevel() {
        return getNewImIconWithLevel();
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public ImageModel getNewImIconWithLevel() {
        ImageModel imageModel = this.newImIconWithLevel;
        if (imageModel != null) {
            return imageModel;
        }
        return this.imIconWithLevel;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor, com.bytedance.android.live.base.model.user.api.IUserHonor
    public ImageModel getNewLiveIcon() {
        ImageModel imageModel = this.newLiveIcon;
        if (imageModel != null) {
            return imageModel;
        }
        return this.liveIcon;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public ImageModel getHonorBuffBadge() {
        ImageModel imageModel;
        GradeBuffInfo gradeBuffInfo = this.gradeBuffInfo;
        if (gradeBuffInfo != null && (imageModel = gradeBuffInfo.buffBadge) != null) {
            return imageModel;
        }
        ImageModel imageModel2 = this.newImIconWithLevel;
        if (imageModel2 != null) {
            return imageModel2;
        }
        return this.imIconWithLevel;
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
        ImageModel imageModel = this.diamondIcon;
        int iHashCode14 = 0;
        if (imageModel != null) {
            iHashCode = imageModel.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        ImageModel imageModel2 = this.currentHonorIcon;
        if (imageModel2 != null) {
            iHashCode2 = imageModel2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        ImageModel imageModel3 = this.nextHonorIcon;
        if (imageModel3 != null) {
            iHashCode3 = imageModel3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str = this.nextHonorName;
        if (str != null) {
            iHashCode4 = str.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str2 = this.currentHonorName;
        if (str2 != null) {
            iHashCode5 = str2.hashCode();
        } else {
            iHashCode5 = 0;
        }
        long j = this.totalDiamond;
        int i5 = (((i4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.currentDiamond;
        int i6 = (i5 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.nextDiamond;
        int i7 = (i6 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        ImageModel imageModel4 = this.imIcon;
        if (imageModel4 != null) {
            iHashCode6 = imageModel4.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i8 = (i7 + iHashCode6) * 31;
        ImageModel imageModel5 = this.imIconWithLevel;
        if (imageModel5 != null) {
            iHashCode7 = imageModel5.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i9 = (i8 + iHashCode7) * 31;
        ImageModel imageModel6 = this.newImIconWithLevel;
        if (imageModel6 != null) {
            iHashCode8 = imageModel6.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i10 = (i9 + iHashCode8) * 31;
        ImageModel imageModel7 = this.liveIcon;
        if (imageModel7 != null) {
            iHashCode9 = imageModel7.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i11 = (i10 + iHashCode9) * 31;
        ImageModel imageModel8 = this.newLiveIcon;
        if (imageModel8 != null) {
            iHashCode10 = imageModel8.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i12 = (((i11 + iHashCode10) * 31) + this.level) * 31;
        List<C264160AGt> list = this.gradeIconList;
        if (list != null) {
            iHashCode11 = list.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i13 = (i12 + iHashCode11) * 31;
        String str3 = this.gradeDescribe;
        if (str3 != null) {
            iHashCode12 = str3.hashCode();
        } else {
            iHashCode12 = 0;
        }
        long j4 = this.thisGradeMaxDiamond;
        int i14 = (((i13 + iHashCode12) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.thisGradeMinDiamond;
        int i15 = (i14 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        ImageModel imageModel9 = this.profileDialogBg;
        if (imageModel9 != null) {
            iHashCode13 = imageModel9.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i16 = (i15 + iHashCode13) * 31;
        ImageModel imageModel10 = this.profileDialogBackBg;
        if (imageModel10 != null) {
            iHashCode14 = imageModel10.hashCode();
        }
        return i16 + iHashCode14;
    }

    public void setCurrentDiamond(long j) {
        this.currentDiamond = j;
    }

    public void setCurrentHonorName(String str) {
        this.currentHonorName = str;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setGradeDescribe(String str) {
        this.gradeDescribe = str;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setGradeDescribeShining(boolean z) {
        this.gradeDescribeShining = z;
    }

    public void setGradeIconList(List<C264160AGt> list) {
        this.gradeIconList = list;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setLevel(int i) {
        this.level = i;
    }

    public void setNextDiamond(long j) {
        this.nextDiamond = j;
    }

    public void setNextHonorName(String str) {
        this.nextHonorName = str;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public void setNextPrivileges(String str) {
        this.nextPrivileges = str;
    }

    @Override // com.bytedance.android.live.base.model.user.api.IUserHonor
    public void setPayDiamondBak(long j) {
        this.payDiamondBak = j;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setScore(long j) {
        this.score = j;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setScreenChatType(long j) {
        this.screenChatType = j;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setThisGradeMaxDiamond(long j) {
        this.thisGradeMaxDiamond = j;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setThisGradeMinDiamond(long j) {
        this.thisGradeMinDiamond = j;
    }

    public void setTotalDiamond(long j) {
        this.totalDiamond = j;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setBuffInfo(IGradeBuffInfo iGradeBuffInfo) {
        this.gradeBuffInfo = (GradeBuffInfo) iGradeBuffInfo;
    }

    public void setCurrentHonorIcon(IImageModel iImageModel) {
        this.currentHonorIcon = (ImageModel) iImageModel;
    }

    public void setDiamondIcon(IImageModel iImageModel) {
        this.diamondIcon = (ImageModel) iImageModel;
    }

    public void setImIcon(IImageModel iImageModel) {
        this.imIcon = (ImageModel) iImageModel;
    }

    public void setImIconWithLevel(IImageModel iImageModel) {
        this.imIconWithLevel = (ImageModel) iImageModel;
    }

    public void setLiveIcon(IImageModel iImageModel) {
        this.liveIcon = (ImageModel) iImageModel;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setNewImIconWithLevel(IImageModel iImageModel) {
        this.newImIconWithLevel = (ImageModel) iImageModel;
    }

    @Override // com.bytedance.android.live.api.IBaseUseHonor
    public void setNewLiveIcon(IImageModel iImageModel) {
        this.newLiveIcon = (ImageModel) iImageModel;
    }

    public void setNextHonorIcon(IImageModel iImageModel) {
        this.nextHonorIcon = (ImageModel) iImageModel;
    }

    public void setProfileDialogBackBg(IImageModel iImageModel) {
        this.profileDialogBackBg = (ImageModel) iImageModel;
    }

    public void setProfileDialogBg(IImageModel iImageModel) {
        this.profileDialogBg = (ImageModel) iImageModel;
    }

    public static UserHonor from(IUserHonor iUserHonor) {
        if (iUserHonor == null) {
            return null;
        }
        if (iUserHonor instanceof UserHonor) {
            Gson gson = GsonHelper.get();
            return (UserHonor) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, iUserHonor), UserHonor.class);
        }
        UserHonor userHonor = new UserHonor();
        userHonor.initWith(iUserHonor);
        return userHonor;
    }

    private void initWith(IUserHonor iUserHonor) {
        ArrayList arrayList;
        this.diamondIcon = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getDiamondIcon());
        this.currentHonorIcon = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getCurrentHonorIcon());
        this.nextHonorIcon = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getNextHonorIcon());
        this.nextHonorName = iUserHonor.getNextHonorName();
        this.currentHonorName = iUserHonor.getCurrentHonorName();
        this.totalDiamond = iUserHonor.getTotalDiamond();
        this.currentDiamond = iUserHonor.getCurrentDiamond();
        this.nextDiamond = iUserHonor.getNextDiamond();
        this.imIcon = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getImIcon());
        this.imIconWithLevel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getImIconWithLevel());
        this.newImIconWithLevel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getNewImIconWithLevel());
        this.level = iUserHonor.getLevel();
        this.liveIcon = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getLiveIcon());
        this.newLiveIcon = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getNewLiveIcon());
        if (iUserHonor.getGradeIconList() != null) {
            arrayList = new ArrayList(iUserHonor.getGradeIconList());
        } else {
            arrayList = null;
        }
        this.gradeIconList = arrayList;
        this.gradeDescribe = iUserHonor.getGradeDescribe();
        this.gradeDescribeShining = iUserHonor.getGradeDescribeShining();
        this.thisGradeMaxDiamond = iUserHonor.getThisGradeMaxDiamond();
        this.thisGradeMinDiamond = iUserHonor.getThisGradeMinDiamond();
        this.profileDialogBg = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getProfileDialogBg());
        this.profileDialogBackBg = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iUserHonor.getProfileDialogBackBg());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserHonor userHonor = (UserHonor) obj;
        if (this.totalDiamond != userHonor.totalDiamond || this.currentDiamond != userHonor.currentDiamond || this.nextDiamond != userHonor.nextDiamond || this.level != userHonor.level) {
            return false;
        }
        ImageModel imageModel = this.diamondIcon;
        if (imageModel != null) {
            if (!imageModel.equals(userHonor.diamondIcon)) {
                return false;
            }
        } else if (userHonor.diamondIcon != null) {
            return false;
        }
        ImageModel imageModel2 = this.currentHonorIcon;
        if (imageModel2 != null) {
            if (!imageModel2.equals(userHonor.currentHonorIcon)) {
                return false;
            }
        } else if (userHonor.currentHonorIcon != null) {
            return false;
        }
        ImageModel imageModel3 = this.nextHonorIcon;
        if (imageModel3 != null) {
            if (!imageModel3.equals(userHonor.nextHonorIcon)) {
                return false;
            }
        } else if (userHonor.nextHonorIcon != null) {
            return false;
        }
        String str = this.nextHonorName;
        if (str != null) {
            if (!str.equals(userHonor.nextHonorName)) {
                return false;
            }
        } else if (userHonor.nextHonorName != null) {
            return false;
        }
        String str2 = this.currentHonorName;
        if (str2 != null) {
            if (!str2.equals(userHonor.currentHonorName)) {
                return false;
            }
        } else if (userHonor.currentHonorName != null) {
            return false;
        }
        ImageModel imageModel4 = this.imIcon;
        if (imageModel4 != null) {
            if (!imageModel4.equals(userHonor.imIcon)) {
                return false;
            }
        } else if (userHonor.imIcon != null) {
            return false;
        }
        ImageModel imageModel5 = this.imIconWithLevel;
        if (imageModel5 != null) {
            if (!imageModel5.equals(userHonor.imIconWithLevel)) {
                return false;
            }
        } else if (userHonor.imIconWithLevel != null) {
            return false;
        }
        ImageModel imageModel6 = this.newImIconWithLevel;
        if (imageModel6 != null) {
            if (!imageModel6.equals(userHonor.newImIconWithLevel)) {
                return false;
            }
        } else if (userHonor.newImIconWithLevel != null) {
            return false;
        }
        ImageModel imageModel7 = this.liveIcon;
        if (imageModel7 != null) {
            if (!imageModel7.equals(userHonor.liveIcon)) {
                return false;
            }
        } else if (userHonor.liveIcon != null) {
            return false;
        }
        ImageModel imageModel8 = this.newLiveIcon;
        if (imageModel8 != null) {
            if (!imageModel8.equals(userHonor.newLiveIcon)) {
                return false;
            }
        } else if (userHonor.newLiveIcon != null) {
            return false;
        }
        List<C264160AGt> list = this.gradeIconList;
        if (list != null) {
            if (!list.equals(userHonor.gradeIconList)) {
                return false;
            }
        } else if (userHonor.gradeIconList != null) {
            return false;
        }
        if (this.thisGradeMinDiamond != userHonor.thisGradeMinDiamond || this.thisGradeMaxDiamond != userHonor.thisGradeMaxDiamond) {
            return false;
        }
        ImageModel imageModel9 = this.profileDialogBg;
        if (imageModel9 != null) {
            if (!imageModel9.equals(userHonor.profileDialogBg)) {
                return false;
            }
        } else if (userHonor.profileDialogBg != null) {
            return false;
        }
        ImageModel imageModel10 = this.profileDialogBackBg;
        if (imageModel10 != null) {
            if (!imageModel10.equals(userHonor.profileDialogBackBg)) {
                return false;
            }
        } else if (userHonor.profileDialogBackBg != null) {
            return false;
        }
        String str3 = this.gradeDescribe;
        String str4 = userHonor.gradeDescribe;
        if (str3 != null) {
            return str3.equals(str4);
        }
        if (str4 == null) {
            return true;
        }
        return false;
    }
}
