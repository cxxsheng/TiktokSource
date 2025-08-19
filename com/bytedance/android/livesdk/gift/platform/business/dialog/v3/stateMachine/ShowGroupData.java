package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.model.GiftGroupInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShowGroupData {
    public final boolean canShow;
    public final List<GiftGroupInfo> giftGroupList;
    public final long giftId;

    public final ShowGroupData copy(boolean z, List<? extends GiftGroupInfo> list, long j) {
        return new ShowGroupData(z, list, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowGroupData)) {
            return false;
        }
        ShowGroupData showGroupData = (ShowGroupData) obj;
        return this.canShow == showGroupData.canShow && Intrinsics.areEqual(this.giftGroupList, showGroupData.giftGroupList) && this.giftId == showGroupData.giftId;
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        List<GiftGroupInfo> list = this.giftGroupList;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.giftId;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowGroupData(canShow=");
        sb.append(this.canShow);
        sb.append(", giftGroupList=");
        sb.append(this.giftGroupList);
        sb.append(", giftId=");
        sb.append(this.giftId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final List<GiftGroupInfo> getGiftGroupList() {
        return this.giftGroupList;
    }

    public final long getGiftId() {
        return this.giftId;
    }

    public ShowGroupData() {
        this(false, null, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShowGroupData(boolean z, List<? extends GiftGroupInfo> list, long j) {
        this.canShow = z;
        this.giftGroupList = list;
        this.giftId = j;
    }
}
