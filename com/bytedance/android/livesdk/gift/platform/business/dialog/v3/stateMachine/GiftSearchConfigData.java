package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GiftSearchConfigData {
    public final boolean closeGiftPanel;
    public final IImageModel icon;
    public final boolean isNormalSearch;
    public final String schema;

    public final GiftSearchConfigData copy(IImageModel iImageModel, String str, boolean z, boolean z2) {
        return new GiftSearchConfigData(iImageModel, str, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftSearchConfigData)) {
            return false;
        }
        GiftSearchConfigData giftSearchConfigData = (GiftSearchConfigData) obj;
        return Intrinsics.areEqual(this.icon, giftSearchConfigData.icon) && Intrinsics.areEqual(this.schema, giftSearchConfigData.schema) && this.closeGiftPanel == giftSearchConfigData.closeGiftPanel && this.isNormalSearch == giftSearchConfigData.isNormalSearch;
    }

    public int hashCode() {
        IImageModel iImageModel = this.icon;
        int iHashCode = (iImageModel == null ? 0 : iImageModel.hashCode()) * 31;
        String str = this.schema;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.closeGiftPanel ? 1231 : 1237)) * 31) + (this.isNormalSearch ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftSearchConfigData(icon=");
        sb.append(this.icon);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", closeGiftPanel=");
        sb.append(this.closeGiftPanel);
        sb.append(", isNormalSearch=");
        sb.append(this.isNormalSearch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCloseGiftPanel() {
        return this.closeGiftPanel;
    }

    public final IImageModel getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean isNormalSearch() {
        return this.isNormalSearch;
    }

    public GiftSearchConfigData(IImageModel iImageModel, String str, boolean z, boolean z2) {
        this.icon = iImageModel;
        this.schema = str;
        this.closeGiftPanel = z;
        this.isNormalSearch = z2;
    }
}
