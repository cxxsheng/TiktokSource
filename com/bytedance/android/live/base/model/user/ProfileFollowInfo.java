package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes49.dex */
public class ProfileFollowInfo extends FlexModelBase<IFollowInfo> implements IFollowInfo {

    @SerializedName("accounts")
    public List<MutualFollowUser> accounts;

    @SerializedName("follow_status")
    public long followStatus;

    @SerializedName("follower_count")
    public long followerCount;

    @SerializedName("follower_count_enable")
    public boolean followerCountEnable;

    @SerializedName("follower_count_str")
    public String followerCountStr;

    @SerializedName("following_count")
    public long followingCount;

    @SerializedName("following_count_str")
    public String followingCountStr;

    @SerializedName("invalid_follow_status")
    public boolean invalidFollowStatus;

    @SerializedName("follower_list_enable")
    public boolean jumpFollowerListEnable;

    @SerializedName("mutual_follow_count")
    public long mutualFollowCount;

    @IgnoreProtoFieldCheck
    @SerializedName("push_status")
    public long pushStatus;

    @IgnoreProtoFieldCheck
    @SerializedName("remark_name")
    public String remarkName;

    @Override // com.bytedance.android.live.api.IFollowInfo
    public long getFollowStatus() {
        return this.followStatus;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public long getFollowerCount() {
        return this.followerCount;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public String getFollowerCountStr() {
        return this.followerCountStr;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public long getFollowingCount() {
        return this.followingCount;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public String getFollowingCountStr() {
        return this.followingCountStr;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public long getPushStatus() {
        return this.pushStatus;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public String getRemarkName() {
        return this.remarkName;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public boolean isInvalidFollowStatus() {
        return this.invalidFollowStatus;
    }

    public ProfileFollowInfo() {
        super(IFollowInfo.class);
        this.followerCountEnable = true;
        this.jumpFollowerListEnable = true;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public void setFollowStatus(long j) {
        this.followStatus = j;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public void setInvalidFollowStatus(boolean z) {
        this.invalidFollowStatus = z;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public void setPushStatus(long j) {
        this.pushStatus = j;
    }
}
