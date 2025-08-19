package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECAuctionCurrentUserInfo implements Serializable {

    @SerializedName("is_self")
    public boolean isSelf;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("user_name")
    public String userName;

    @SerializedName("user_pic")
    public ECUrlModel userPic;

    public final ECAuctionCurrentUserInfo copy(String str, ECUrlModel eCUrlModel, long j, boolean z) {
        return new ECAuctionCurrentUserInfo(str, eCUrlModel, j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAuctionCurrentUserInfo)) {
            return false;
        }
        ECAuctionCurrentUserInfo eCAuctionCurrentUserInfo = (ECAuctionCurrentUserInfo) obj;
        return Intrinsics.areEqual(this.userName, eCAuctionCurrentUserInfo.userName) && Intrinsics.areEqual(this.userPic, eCAuctionCurrentUserInfo.userPic) && this.userId == eCAuctionCurrentUserInfo.userId && this.isSelf == eCAuctionCurrentUserInfo.isSelf;
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.userPic;
        int iHashCode2 = (iHashCode + (eCUrlModel != null ? eCUrlModel.hashCode() : 0)) * 31;
        long j = this.userId;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + (this.isSelf ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAuctionCurrentUserInfo(userName=");
        sb.append(this.userName);
        sb.append(", userPic=");
        sb.append(this.userPic);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", isSelf=");
        sb.append(this.isSelf);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final ECUrlModel getUserPic() {
        return this.userPic;
    }

    public final boolean isSelf() {
        return this.isSelf;
    }

    public ECAuctionCurrentUserInfo() {
        this(null, null, 0L, false);
    }

    public final void setSelf(boolean z) {
        this.isSelf = z;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setUserPic(ECUrlModel eCUrlModel) {
        this.userPic = eCUrlModel;
    }

    public ECAuctionCurrentUserInfo(String str, ECUrlModel eCUrlModel, long j, boolean z) {
        this.userName = str;
        this.userPic = eCUrlModel;
        this.userId = j;
        this.isSelf = z;
    }
}
