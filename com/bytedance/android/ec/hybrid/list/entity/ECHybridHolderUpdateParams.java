package com.bytedance.android.ec.hybrid.list.entity;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridHolderUpdateParams implements Serializable {
    public final int bindType;
    public final Long cardCreateEnd;
    public final Long cardCreateStart;
    public final Long cardPreloadTime;
    public final long cardTransCreateAndBind;
    public final Long cardTransEnd;
    public final Long cardTransStart;
    public final long cardUpdateTime;
    public final boolean hasUserScrolled;
    public final int isFirstBind;
    public final int isFirstScreen;
    public final Integer isFirstUpdate;
    public final int itemType;
    public final String templateUrl;
    public final long updateEnd;
    public final long updateStart;

    public final ECHybridHolderUpdateParams copy(long j, long j2, int i, String templateUrl, int i2, int i3, Integer num, long j3, Long l, Long l2, Long l3, Long l4, Long l5, long j4, boolean z, int i4) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        return new ECHybridHolderUpdateParams(j, j2, i, templateUrl, i2, i3, num, j3, l, l2, l3, l4, l5, j4, z, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECHybridHolderUpdateParams)) {
            return false;
        }
        ECHybridHolderUpdateParams eCHybridHolderUpdateParams = (ECHybridHolderUpdateParams) obj;
        return this.updateStart == eCHybridHolderUpdateParams.updateStart && this.updateEnd == eCHybridHolderUpdateParams.updateEnd && this.itemType == eCHybridHolderUpdateParams.itemType && Intrinsics.areEqual(this.templateUrl, eCHybridHolderUpdateParams.templateUrl) && this.isFirstScreen == eCHybridHolderUpdateParams.isFirstScreen && this.isFirstBind == eCHybridHolderUpdateParams.isFirstBind && Intrinsics.areEqual(this.isFirstUpdate, eCHybridHolderUpdateParams.isFirstUpdate) && this.cardUpdateTime == eCHybridHolderUpdateParams.cardUpdateTime && Intrinsics.areEqual(this.cardPreloadTime, eCHybridHolderUpdateParams.cardPreloadTime) && Intrinsics.areEqual(this.cardCreateStart, eCHybridHolderUpdateParams.cardCreateStart) && Intrinsics.areEqual(this.cardCreateEnd, eCHybridHolderUpdateParams.cardCreateEnd) && Intrinsics.areEqual(this.cardTransStart, eCHybridHolderUpdateParams.cardTransStart) && Intrinsics.areEqual(this.cardTransEnd, eCHybridHolderUpdateParams.cardTransEnd) && this.cardTransCreateAndBind == eCHybridHolderUpdateParams.cardTransCreateAndBind && this.hasUserScrolled == eCHybridHolderUpdateParams.hasUserScrolled && this.bindType == eCHybridHolderUpdateParams.bindType;
    }

    public int hashCode() {
        long j = this.updateStart;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.updateEnd;
        int iHashCode = (((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.itemType) * 31) + this.templateUrl.hashCode()) * 31) + this.isFirstScreen) * 31) + this.isFirstBind) * 31;
        Integer num = this.isFirstUpdate;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        long j3 = this.cardUpdateTime;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Long l = this.cardPreloadTime;
        int iHashCode3 = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.cardCreateStart;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.cardCreateEnd;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.cardTransStart;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.cardTransEnd;
        int iHashCode7 = l5 != null ? l5.hashCode() : 0;
        long j4 = this.cardTransCreateAndBind;
        return ((((((iHashCode6 + iHashCode7) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31) + (this.hasUserScrolled ? 1231 : 1237)) * 31) + this.bindType;
    }

    public String toString() {
        return "ECHybridHolderUpdateParams(updateStart=" + this.updateStart + ", updateEnd=" + this.updateEnd + ", itemType=" + this.itemType + ", templateUrl=" + this.templateUrl + ", isFirstScreen=" + this.isFirstScreen + ", isFirstBind=" + this.isFirstBind + ", isFirstUpdate=" + this.isFirstUpdate + ", cardUpdateTime=" + this.cardUpdateTime + ", cardPreloadTime=" + this.cardPreloadTime + ", cardCreateStart=" + this.cardCreateStart + ", cardCreateEnd=" + this.cardCreateEnd + ", cardTransStart=" + this.cardTransStart + ", cardTransEnd=" + this.cardTransEnd + ", cardTransCreateAndBind=" + this.cardTransCreateAndBind + ", hasUserScrolled=" + this.hasUserScrolled + ", bindType=" + this.bindType + ')';
    }

    public final int getBindType() {
        return this.bindType;
    }

    public final Long getCardCreateEnd() {
        return this.cardCreateEnd;
    }

    public final Long getCardCreateStart() {
        return this.cardCreateStart;
    }

    public final Long getCardPreloadTime() {
        return this.cardPreloadTime;
    }

    public final long getCardTransCreateAndBind() {
        return this.cardTransCreateAndBind;
    }

    public final Long getCardTransEnd() {
        return this.cardTransEnd;
    }

    public final Long getCardTransStart() {
        return this.cardTransStart;
    }

    public final long getCardUpdateTime() {
        return this.cardUpdateTime;
    }

    public final boolean getHasUserScrolled() {
        return this.hasUserScrolled;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final long getUpdateEnd() {
        return this.updateEnd;
    }

    public final long getUpdateStart() {
        return this.updateStart;
    }

    public final int isFirstBind() {
        return this.isFirstBind;
    }

    public final int isFirstScreen() {
        return this.isFirstScreen;
    }

    public final Integer isFirstUpdate() {
        return this.isFirstUpdate;
    }

    public ECHybridHolderUpdateParams(long j, long j2, int i, String templateUrl, int i2, int i3, Integer num, long j3, Long l, Long l2, Long l3, Long l4, Long l5, long j4, boolean z, int i4) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        this.updateStart = j;
        this.updateEnd = j2;
        this.itemType = i;
        this.templateUrl = templateUrl;
        this.isFirstScreen = i2;
        this.isFirstBind = i3;
        this.isFirstUpdate = num;
        this.cardUpdateTime = j3;
        this.cardPreloadTime = l;
        this.cardCreateStart = l2;
        this.cardCreateEnd = l3;
        this.cardTransStart = l4;
        this.cardTransEnd = l5;
        this.cardTransCreateAndBind = j4;
        this.hasUserScrolled = z;
        this.bindType = i4;
    }
}
