package com.bytedance.android.ec.model.response.anchorv3;

import X.C325700Ciz;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GroupInfo implements Serializable {
    public static final C325700Ciz Companion = new Object() { // from class: X.0Ciz
    };

    @SerializedName("id")
    public String activityId;

    @SerializedName("avatar_time_list")
    public List<GroupAvatarTimeStruct> avatars;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("group_id")
    public final long groupId;

    @SerializedName("group_size")
    public final int groupSize;

    @SerializedName("joined")
    public final int joined;

    @SerializedName("persent")
    public final int persent;

    @SerializedName("rule_page_url")
    public final String rulePageUrl;

    @SerializedName("sku_max_price")
    public final long skuMaxPrice;

    @SerializedName("sku_min_price")
    public final long skuMinPrice;

    public final GroupInfo copy(long j, List<GroupAvatarTimeStruct> avatars, int i, int i2, int i3, long j2, long j3, long j4, String rulePageUrl, String str) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        Intrinsics.checkNotNullParameter(rulePageUrl, "rulePageUrl");
        return new GroupInfo(j, avatars, i, i2, i3, j2, j3, j4, rulePageUrl, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupInfo)) {
            return false;
        }
        GroupInfo groupInfo = (GroupInfo) obj;
        return this.endTime == groupInfo.endTime && Intrinsics.areEqual(this.avatars, groupInfo.avatars) && this.joined == groupInfo.joined && this.groupSize == groupInfo.groupSize && this.persent == groupInfo.persent && this.skuMinPrice == groupInfo.skuMinPrice && this.skuMaxPrice == groupInfo.skuMaxPrice && this.groupId == groupInfo.groupId && Intrinsics.areEqual(this.rulePageUrl, groupInfo.rulePageUrl) && Intrinsics.areEqual(this.activityId, groupInfo.activityId);
    }

    public int hashCode() {
        long j = this.endTime;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.avatars.hashCode()) * 31) + this.joined) * 31) + this.groupSize) * 31) + this.persent) * 31;
        long j2 = this.skuMinPrice;
        int i = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.skuMaxPrice;
        long j4 = this.groupId;
        int iHashCode2 = (((((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31) + this.rulePageUrl.hashCode()) * 31;
        String str = this.activityId;
        return iHashCode2 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupInfo(endTime=");
        sb.append(this.endTime);
        sb.append(", avatars=");
        sb.append(this.avatars);
        sb.append(", joined=");
        sb.append(this.joined);
        sb.append(", groupSize=");
        sb.append(this.groupSize);
        sb.append(", persent=");
        sb.append(this.persent);
        sb.append(", skuMinPrice=");
        sb.append(this.skuMinPrice);
        sb.append(", skuMaxPrice=");
        sb.append(this.skuMaxPrice);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", rulePageUrl=");
        sb.append(this.rulePageUrl);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final List<GroupAvatarTimeStruct> getAvatars() {
        return this.avatars;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final int getGroupSize() {
        return this.groupSize;
    }

    public final int getJoined() {
        return this.joined;
    }

    public final int getPersent() {
        return this.persent;
    }

    public final String getRulePageUrl() {
        return this.rulePageUrl;
    }

    public final long getSkuMaxPrice() {
        return this.skuMaxPrice;
    }

    public final long getSkuMinPrice() {
        return this.skuMinPrice;
    }

    public GroupInfo() {
        this(0L, CollectionsKt__CollectionsKt.emptyList(), 0, 0, 0, 0L, 0L, 0L, "", null);
    }

    public final boolean isInGroup() {
        if (System.currentTimeMillis() / 1000 < this.endTime) {
            return true;
        }
        return false;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setAvatars(List<GroupAvatarTimeStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.avatars = list;
    }

    public GroupInfo(long j, List<GroupAvatarTimeStruct> avatars, int i, int i2, int i3, long j2, long j3, long j4, String rulePageUrl, String str) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        Intrinsics.checkNotNullParameter(rulePageUrl, "rulePageUrl");
        this.endTime = j;
        this.avatars = avatars;
        this.joined = i;
        this.groupSize = i2;
        this.persent = i3;
        this.skuMinPrice = j2;
        this.skuMaxPrice = j3;
        this.groupId = j4;
        this.rulePageUrl = rulePageUrl;
        this.activityId = str;
    }
}
