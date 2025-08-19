package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ScrollGuideState {
    public final Long endTime;
    public final IScrollPageNameInfo scrollGuideInfo;
    public final ScrollGuideStatus status;

    public final ScrollGuideState copy(ScrollGuideStatus status, IScrollPageNameInfo iScrollPageNameInfo, Long l) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ScrollGuideState(status, iScrollPageNameInfo, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollGuideState)) {
            return false;
        }
        ScrollGuideState scrollGuideState = (ScrollGuideState) obj;
        return this.status == scrollGuideState.status && Intrinsics.areEqual(this.scrollGuideInfo, scrollGuideState.scrollGuideInfo) && Intrinsics.areEqual(this.endTime, scrollGuideState.endTime);
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        IScrollPageNameInfo iScrollPageNameInfo = this.scrollGuideInfo;
        int iHashCode2 = (iHashCode + (iScrollPageNameInfo == null ? 0 : iScrollPageNameInfo.hashCode())) * 31;
        Long l = this.endTime;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollGuideState(status=");
        sb.append(this.status);
        sb.append(", scrollGuideInfo=");
        sb.append(this.scrollGuideInfo);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final IScrollPageNameInfo getScrollGuideInfo() {
        return this.scrollGuideInfo;
    }

    public final ScrollGuideStatus getStatus() {
        return this.status;
    }

    public ScrollGuideState() {
        this(ScrollGuideStatus.IDLE, null, null);
    }

    public ScrollGuideState(ScrollGuideStatus status, IScrollPageNameInfo iScrollPageNameInfo, Long l) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.scrollGuideInfo = iScrollPageNameInfo;
        this.endTime = l;
    }
}
