package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21248617yr;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShowBuffCardData {
    public final String bannerInfo;
    public final List<IGiftBuffInfo> buffInfo;
    public final boolean canShow;
    public final int defaultBuffLevel;
    public final String defaultJumpSchema;
    public final IGift gift;
    public final IGiftMarketingInfo giftMarketingInfo;
    public final String giftSceneMarketingInfo;
    public final int pageType;
    public final Map<String, Object> params;

    public final ShowBuffCardData copy(boolean z, Map<String, ? extends Object> map, int i, String defaultJumpSchema, IGift gift, List<? extends IGiftBuffInfo> buffInfo, int i2, IGiftMarketingInfo iGiftMarketingInfo, String str, String str2) {
        Intrinsics.checkNotNullParameter(defaultJumpSchema, "defaultJumpSchema");
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(buffInfo, "buffInfo");
        return new ShowBuffCardData(z, map, i, defaultJumpSchema, gift, buffInfo, i2, iGiftMarketingInfo, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowBuffCardData)) {
            return false;
        }
        ShowBuffCardData showBuffCardData = (ShowBuffCardData) obj;
        return this.canShow == showBuffCardData.canShow && Intrinsics.areEqual(this.params, showBuffCardData.params) && this.defaultBuffLevel == showBuffCardData.defaultBuffLevel && Intrinsics.areEqual(this.defaultJumpSchema, showBuffCardData.defaultJumpSchema) && Intrinsics.areEqual(this.gift, showBuffCardData.gift) && Intrinsics.areEqual(this.buffInfo, showBuffCardData.buffInfo) && this.pageType == showBuffCardData.pageType && Intrinsics.areEqual(this.giftMarketingInfo, showBuffCardData.giftMarketingInfo) && Intrinsics.areEqual(this.bannerInfo, showBuffCardData.bannerInfo) && Intrinsics.areEqual(this.giftSceneMarketingInfo, showBuffCardData.giftSceneMarketingInfo);
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Map<String, Object> map = this.params;
        int iHashCode = (((((((((((i + (map == null ? 0 : map.hashCode())) * 31) + this.defaultBuffLevel) * 31) + this.defaultJumpSchema.hashCode()) * 31) + this.gift.hashCode()) * 31) + this.buffInfo.hashCode()) * 31) + this.pageType) * 31;
        IGiftMarketingInfo iGiftMarketingInfo = this.giftMarketingInfo;
        int iHashCode2 = (iHashCode + (iGiftMarketingInfo == null ? 0 : iGiftMarketingInfo.hashCode())) * 31;
        String str = this.bannerInfo;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.giftSceneMarketingInfo;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowBuffCardData(canShow=");
        sb.append(this.canShow);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(", defaultBuffLevel=");
        sb.append(this.defaultBuffLevel);
        sb.append(", defaultJumpSchema=");
        sb.append(this.defaultJumpSchema);
        sb.append(", gift=");
        sb.append(this.gift);
        sb.append(", buffInfo=");
        sb.append(this.buffInfo);
        sb.append(", pageType=");
        sb.append(this.pageType);
        sb.append(", giftMarketingInfo=");
        sb.append(this.giftMarketingInfo);
        sb.append(", bannerInfo=");
        sb.append(this.bannerInfo);
        sb.append(", giftSceneMarketingInfo=");
        sb.append(this.giftSceneMarketingInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBannerInfo() {
        return this.bannerInfo;
    }

    public final List<IGiftBuffInfo> getBuffInfo() {
        return this.buffInfo;
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final int getDefaultBuffLevel() {
        return this.defaultBuffLevel;
    }

    public final String getDefaultJumpSchema() {
        return this.defaultJumpSchema;
    }

    public final IGift getGift() {
        return this.gift;
    }

    public final IGiftMarketingInfo getGiftMarketingInfo() {
        return this.giftMarketingInfo;
    }

    public final String getGiftSceneMarketingInfo() {
        return this.giftSceneMarketingInfo;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public ShowBuffCardData() {
        this(false, null, 0, "", (IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class)), CollectionsKt__CollectionsKt.emptyList(), 0, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShowBuffCardData(boolean z, Map<String, ? extends Object> map, int i, String defaultJumpSchema, IGift gift, List<? extends IGiftBuffInfo> buffInfo, int i2, IGiftMarketingInfo iGiftMarketingInfo, String str, String str2) {
        Intrinsics.checkNotNullParameter(defaultJumpSchema, "defaultJumpSchema");
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(buffInfo, "buffInfo");
        this.canShow = z;
        this.params = map;
        this.defaultBuffLevel = i;
        this.defaultJumpSchema = defaultJumpSchema;
        this.gift = gift;
        this.buffInfo = buffInfo;
        this.pageType = i2;
        this.giftMarketingInfo = iGiftMarketingInfo;
        this.bannerInfo = str;
        this.giftSceneMarketingInfo = str2;
    }
}
