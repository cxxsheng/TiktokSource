package com.bytedance.android.livesdk.end;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EcomWindowRankGuideCardData extends CommonLiveEndData {

    @SerializedName("card_jump_url")
    public final String cardJumpUrl;

    @SerializedName("card_text")
    public final String cardText;

    @SerializedName("jump_tip_text")
    public final String jumpTipText;

    @SerializedName("rank_items")
    public final List<EcomWindowRankItem> rankItems;

    public final EcomWindowRankGuideCardData copy(String str, List<EcomWindowRankItem> list, String str2, String str3) {
        return new EcomWindowRankGuideCardData(str, list, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcomWindowRankGuideCardData)) {
            return false;
        }
        EcomWindowRankGuideCardData ecomWindowRankGuideCardData = (EcomWindowRankGuideCardData) obj;
        return Intrinsics.areEqual(this.cardText, ecomWindowRankGuideCardData.cardText) && Intrinsics.areEqual(this.rankItems, ecomWindowRankGuideCardData.rankItems) && Intrinsics.areEqual(this.jumpTipText, ecomWindowRankGuideCardData.jumpTipText) && Intrinsics.areEqual(this.cardJumpUrl, ecomWindowRankGuideCardData.cardJumpUrl);
    }

    public int hashCode() {
        String str = this.cardText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<EcomWindowRankItem> list = this.rankItems;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.jumpTipText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardJumpUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomWindowRankGuideCardData(cardText=");
        sb.append(this.cardText);
        sb.append(", rankItems=");
        sb.append(this.rankItems);
        sb.append(", jumpTipText=");
        sb.append(this.jumpTipText);
        sb.append(", cardJumpUrl=");
        sb.append(this.cardJumpUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardJumpUrl() {
        return this.cardJumpUrl;
    }

    public final String getCardText() {
        return this.cardText;
    }

    public final String getJumpTipText() {
        return this.jumpTipText;
    }

    public final List<EcomWindowRankItem> getRankItems() {
        return this.rankItems;
    }

    public EcomWindowRankGuideCardData() {
        this(null, null, null, null);
    }

    public EcomWindowRankGuideCardData(String str, List<EcomWindowRankItem> list, String str2, String str3) {
        this.cardText = str;
        this.rankItems = list;
        this.jumpTipText = str2;
        this.cardJumpUrl = str3;
    }
}
