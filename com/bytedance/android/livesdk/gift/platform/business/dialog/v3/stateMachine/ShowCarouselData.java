package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShowCarouselData {
    public final boolean canShow;
    public final GiftExtraInfo extraInfo;

    public final ShowCarouselData copy(boolean z, GiftExtraInfo giftExtraInfo) {
        return new ShowCarouselData(z, giftExtraInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowCarouselData)) {
            return false;
        }
        ShowCarouselData showCarouselData = (ShowCarouselData) obj;
        return this.canShow == showCarouselData.canShow && Intrinsics.areEqual(this.extraInfo, showCarouselData.extraInfo);
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        GiftExtraInfo giftExtraInfo = this.extraInfo;
        return i + (giftExtraInfo == null ? 0 : giftExtraInfo.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowCarouselData(canShow=");
        sb.append(this.canShow);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final GiftExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public ShowCarouselData() {
        this(false, null);
    }

    public ShowCarouselData(boolean z, GiftExtraInfo giftExtraInfo) {
        this.canShow = z;
        this.extraInfo = giftExtraInfo;
    }
}
