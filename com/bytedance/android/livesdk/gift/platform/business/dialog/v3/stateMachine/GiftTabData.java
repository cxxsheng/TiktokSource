package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GiftTabData {
    public boolean isSelected;
    public Integer orderIcon;
    public boolean showRedDot;
    public final String title;

    public final GiftTabData copy(String title, Integer num, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new GiftTabData(title, num, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftTabData)) {
            return false;
        }
        GiftTabData giftTabData = (GiftTabData) obj;
        return Intrinsics.areEqual(this.title, giftTabData.title) && Intrinsics.areEqual(this.orderIcon, giftTabData.orderIcon) && this.isSelected == giftTabData.isSelected && this.showRedDot == giftTabData.showRedDot;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Integer num = this.orderIcon;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.isSelected ? 1231 : 1237)) * 31) + (this.showRedDot ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftTabData(title=");
        sb.append(this.title);
        sb.append(", orderIcon=");
        sb.append(this.orderIcon);
        sb.append(", isSelected=");
        sb.append(this.isSelected);
        sb.append(", showRedDot=");
        sb.append(this.showRedDot);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getOrderIcon() {
        return this.orderIcon;
    }

    public final boolean getShowRedDot() {
        return this.showRedDot;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setOrderIcon(Integer num) {
        this.orderIcon = num;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setShowRedDot(boolean z) {
        this.showRedDot = z;
    }

    public GiftTabData(String title, Integer num, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.orderIcon = num;
        this.isSelected = z;
        this.showRedDot = z2;
    }
}
