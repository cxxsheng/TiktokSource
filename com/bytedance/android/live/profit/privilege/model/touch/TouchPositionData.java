package com.bytedance.android.live.profit.privilege.model.touch;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class TouchPositionData {
    public final boolean needShowTopDetail;
    public final PrivilegeEntranceInfo privilegeEntranceInfo;
    public final String touchPositionsStr;

    public final TouchPositionData copy(String str, boolean z, PrivilegeEntranceInfo privilegeEntranceInfo) {
        return new TouchPositionData(str, z, privilegeEntranceInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TouchPositionData)) {
            return false;
        }
        TouchPositionData touchPositionData = (TouchPositionData) obj;
        return Intrinsics.areEqual(this.touchPositionsStr, touchPositionData.touchPositionsStr) && this.needShowTopDetail == touchPositionData.needShowTopDetail && Intrinsics.areEqual(this.privilegeEntranceInfo, touchPositionData.privilegeEntranceInfo);
    }

    public int hashCode() {
        String str = this.touchPositionsStr;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.needShowTopDetail ? 1231 : 1237)) * 31;
        PrivilegeEntranceInfo privilegeEntranceInfo = this.privilegeEntranceInfo;
        return iHashCode + (privilegeEntranceInfo != null ? privilegeEntranceInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TouchPositionData(touchPositionsStr=");
        sb.append(this.touchPositionsStr);
        sb.append(", needShowTopDetail=");
        sb.append(this.needShowTopDetail);
        sb.append(", privilegeEntranceInfo=");
        sb.append(this.privilegeEntranceInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getNeedShowTopDetail() {
        return this.needShowTopDetail;
    }

    public final PrivilegeEntranceInfo getPrivilegeEntranceInfo() {
        return this.privilegeEntranceInfo;
    }

    public final String getTouchPositionsStr() {
        return this.touchPositionsStr;
    }

    public TouchPositionData() {
        this(null, true, null);
    }

    public TouchPositionData(String str, boolean z, PrivilegeEntranceInfo privilegeEntranceInfo) {
        this.touchPositionsStr = str;
        this.needShowTopDetail = z;
        this.privilegeEntranceInfo = privilegeEntranceInfo;
    }
}
