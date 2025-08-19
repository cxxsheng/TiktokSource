package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class FollowInfo extends FlexModelBase<IFollowInfo> implements IFollowInfo {

    @SerializedName("follow_status")
    public long followStatus;

    @SerializedName("follower_count")
    public long followerCount;

    @SerializedName("follower_count_str")
    public String followerCountStr;

    @SerializedName("following_count")
    public long followingCount;

    @SerializedName("following_count_str")
    public String followingCountStr;

    @SerializedName("invalid_follow_status")
    public boolean invalidFollowStatus;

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

    public FollowInfo() {
        super(IFollowInfo.class);
    }

    public int hashCode() {
        long j = this.followingCount;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.followerCount;
        long j3 = this.followStatus;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3));
    }

    public boolean isFollowed() {
        if (getFollowStatus() != 2 && getFollowStatus() != 3) {
            return false;
        }
        return true;
    }

    public boolean isFollowing() {
        if (getFollowStatus() != 2 && getFollowStatus() != 1) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowInfo{followingCount=");
        sb.append(this.followingCount);
        sb.append(", followerCount='");
        sb.append(this.followerCount);
        sb.append('\'');
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(", remarkName=");
        sb.append(this.remarkName);
        sb.append(", pushStatus=");
        sb.append(this.pushStatus);
        sb.append(", followerCountStr=");
        sb.append(this.followerCountStr);
        sb.append(", followingCountStr=");
        sb.append(this.followingCountStr);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public void setFollowStatus(long j) {
        this.followStatus = j;
    }

    public void setFollowerCount(long j) {
        this.followerCount = j;
    }

    public void setFollowerCountStr(String str) {
        this.followerCountStr = str;
    }

    public void setFollowingCount(long j) {
        this.followingCount = j;
    }

    public void setFollowingCountStr(String str) {
        this.followingCountStr = str;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public void setInvalidFollowStatus(boolean z) {
        this.invalidFollowStatus = z;
    }

    @Override // com.bytedance.android.live.api.IFollowInfo
    public void setPushStatus(long j) {
        this.pushStatus = j;
    }

    public void setRemarkName(String str) {
        this.remarkName = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FollowInfo followInfo = (FollowInfo) obj;
        if (this.followingCount == followInfo.followingCount && this.followerCount == followInfo.followerCount && this.followStatus == followInfo.followStatus) {
            return true;
        }
        return false;
    }
}
