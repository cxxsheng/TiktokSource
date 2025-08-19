package com.bytedance.android.live.profit.privilege.model.danmu;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PrivilegeBarrageResponse {
    public final IImageModel identityLabel;
    public final long leftDiamond;
    public final long msgId;
    public final String orderId;
    public final int showIdentity;
    public final int skin;
    public final String toast;
    public final IBaseUser user;

    public final PrivilegeBarrageResponse copy(IBaseUser iBaseUser, String str, long j, long j2, String str2, int i, int i2, IImageModel iImageModel) {
        return new PrivilegeBarrageResponse(iBaseUser, str, j, j2, str2, i, i2, iImageModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivilegeBarrageResponse)) {
            return false;
        }
        PrivilegeBarrageResponse privilegeBarrageResponse = (PrivilegeBarrageResponse) obj;
        return Intrinsics.areEqual(this.user, privilegeBarrageResponse.user) && Intrinsics.areEqual(this.orderId, privilegeBarrageResponse.orderId) && this.leftDiamond == privilegeBarrageResponse.leftDiamond && this.msgId == privilegeBarrageResponse.msgId && Intrinsics.areEqual(this.toast, privilegeBarrageResponse.toast) && this.skin == privilegeBarrageResponse.skin && this.showIdentity == privilegeBarrageResponse.showIdentity && Intrinsics.areEqual(this.identityLabel, privilegeBarrageResponse.identityLabel);
    }

    public int hashCode() {
        IBaseUser iBaseUser = this.user;
        int iHashCode = (iBaseUser == null ? 0 : iBaseUser.hashCode()) * 31;
        String str = this.orderId;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.leftDiamond;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.msgId;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.toast;
        int iHashCode3 = (((((i2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.skin) * 31) + this.showIdentity) * 31;
        IImageModel iImageModel = this.identityLabel;
        return iHashCode3 + (iImageModel != null ? iImageModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivilegeBarrageResponse(user=");
        sb.append(this.user);
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(", leftDiamond=");
        sb.append(this.leftDiamond);
        sb.append(", msgId=");
        sb.append(this.msgId);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(", skin=");
        sb.append(this.skin);
        sb.append(", showIdentity=");
        sb.append(this.showIdentity);
        sb.append(", identityLabel=");
        sb.append(this.identityLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IImageModel getIdentityLabel() {
        return this.identityLabel;
    }

    public final long getLeftDiamond() {
        return this.leftDiamond;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final int getShowIdentity() {
        return this.showIdentity;
    }

    public final int getSkin() {
        return this.skin;
    }

    public final String getToast() {
        return this.toast;
    }

    public final IBaseUser getUser() {
        return this.user;
    }

    public PrivilegeBarrageResponse(IBaseUser iBaseUser, String str, long j, long j2, String str2, int i, int i2, IImageModel iImageModel) {
        this.user = iBaseUser;
        this.orderId = str;
        this.leftDiamond = j;
        this.msgId = j2;
        this.toast = str2;
        this.skin = i;
        this.showIdentity = i2;
        this.identityLabel = iImageModel;
    }
}
