package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductCommentsStruct implements Serializable {

    @SerializedName("buyer_show")
    public final PromotionProductBuyerShowProduct buyerShow;

    @SerializedName("comment_count")
    public final int commentCount;

    @SerializedName("comments")
    public final List<PromotionProductCommentStruct> comments;

    @SerializedName("good_ratio")
    public final String goodRatio;

    @SerializedName("praise_rate")
    public final Long praiseRate;

    @SerializedName("qa_info")
    public PromotionProductQAStruct qaInfo;

    @SerializedName("referrer")
    public final PromotionProductReferrerStruct referrer;

    @SerializedName("selling_points")
    public final List<String> sellingPoints;

    @SerializedName("shop_comment_stats")
    public final PromotionShopCommentStruct shopComments;

    @SerializedName("stats")
    public final List<PromotionProductCommentStatStruct> stats;

    @SerializedName("tags")
    public final List<PromotionProductCommentTagStruct> tags;

    @SerializedName("total_count")
    public final Long totalCount;

    public final PromotionProductCommentsStruct copy(List<PromotionProductCommentStatStruct> list, List<PromotionProductCommentTagStruct> list2, List<PromotionProductCommentStruct> list3, int i, Long l, PromotionShopCommentStruct promotionShopCommentStruct, List<String> list4, PromotionProductReferrerStruct promotionProductReferrerStruct, String str, Long l2, PromotionProductBuyerShowProduct promotionProductBuyerShowProduct, PromotionProductQAStruct promotionProductQAStruct) {
        return new PromotionProductCommentsStruct(list, list2, list3, i, l, promotionShopCommentStruct, list4, promotionProductReferrerStruct, str, l2, promotionProductBuyerShowProduct, promotionProductQAStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductCommentsStruct)) {
            return false;
        }
        PromotionProductCommentsStruct promotionProductCommentsStruct = (PromotionProductCommentsStruct) obj;
        return Intrinsics.areEqual(this.stats, promotionProductCommentsStruct.stats) && Intrinsics.areEqual(this.tags, promotionProductCommentsStruct.tags) && Intrinsics.areEqual(this.comments, promotionProductCommentsStruct.comments) && this.commentCount == promotionProductCommentsStruct.commentCount && Intrinsics.areEqual(this.praiseRate, promotionProductCommentsStruct.praiseRate) && Intrinsics.areEqual(this.shopComments, promotionProductCommentsStruct.shopComments) && Intrinsics.areEqual(this.sellingPoints, promotionProductCommentsStruct.sellingPoints) && Intrinsics.areEqual(this.referrer, promotionProductCommentsStruct.referrer) && Intrinsics.areEqual(this.goodRatio, promotionProductCommentsStruct.goodRatio) && Intrinsics.areEqual(this.totalCount, promotionProductCommentsStruct.totalCount) && Intrinsics.areEqual(this.buyerShow, promotionProductCommentsStruct.buyerShow) && Intrinsics.areEqual(this.qaInfo, promotionProductCommentsStruct.qaInfo);
    }

    public int hashCode() {
        List<PromotionProductCommentStatStruct> list = this.stats;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PromotionProductCommentTagStruct> list2 = this.tags;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<PromotionProductCommentStruct> list3 = this.comments;
        int iHashCode3 = (((iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.commentCount) * 31;
        Long l = this.praiseRate;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        PromotionShopCommentStruct promotionShopCommentStruct = this.shopComments;
        int iHashCode5 = (iHashCode4 + (promotionShopCommentStruct == null ? 0 : promotionShopCommentStruct.hashCode())) * 31;
        List<String> list4 = this.sellingPoints;
        int iHashCode6 = (iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        PromotionProductReferrerStruct promotionProductReferrerStruct = this.referrer;
        int iHashCode7 = (iHashCode6 + (promotionProductReferrerStruct == null ? 0 : promotionProductReferrerStruct.hashCode())) * 31;
        String str = this.goodRatio;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.totalCount;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        PromotionProductBuyerShowProduct promotionProductBuyerShowProduct = this.buyerShow;
        int iHashCode10 = (iHashCode9 + (promotionProductBuyerShowProduct == null ? 0 : promotionProductBuyerShowProduct.hashCode())) * 31;
        PromotionProductQAStruct promotionProductQAStruct = this.qaInfo;
        return iHashCode10 + (promotionProductQAStruct != null ? promotionProductQAStruct.hashCode() : 0);
    }

    public String toString() {
        return "PromotionProductCommentsStruct(stats=" + this.stats + ", tags=" + this.tags + ", comments=" + this.comments + ", commentCount=" + this.commentCount + ", praiseRate=" + this.praiseRate + ", shopComments=" + this.shopComments + ", sellingPoints=" + this.sellingPoints + ", referrer=" + this.referrer + ", goodRatio=" + this.goodRatio + ", totalCount=" + this.totalCount + ", buyerShow=" + this.buyerShow + ", qaInfo=" + this.qaInfo + ')';
    }

    public final PromotionProductBuyerShowProduct getBuyerShow() {
        return this.buyerShow;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final List<PromotionProductCommentStruct> getComments() {
        return this.comments;
    }

    public final String getGoodRatio() {
        return this.goodRatio;
    }

    public final Long getPraiseRate() {
        return this.praiseRate;
    }

    public final PromotionProductQAStruct getQaInfo() {
        return this.qaInfo;
    }

    public final PromotionProductReferrerStruct getReferrer() {
        return this.referrer;
    }

    public final List<String> getSellingPoints() {
        return this.sellingPoints;
    }

    public final PromotionShopCommentStruct getShopComments() {
        return this.shopComments;
    }

    public final List<PromotionProductCommentStatStruct> getStats() {
        return this.stats;
    }

    public final List<PromotionProductCommentTagStruct> getTags() {
        return this.tags;
    }

    public final Long getTotalCount() {
        return this.totalCount;
    }

    public PromotionProductCommentsStruct() {
        this(null, null, null, 0, null, null, null, null, null, null, null, null);
    }

    public final void setQaInfo(PromotionProductQAStruct promotionProductQAStruct) {
        this.qaInfo = promotionProductQAStruct;
    }

    public PromotionProductCommentsStruct(List<PromotionProductCommentStatStruct> list, List<PromotionProductCommentTagStruct> list2, List<PromotionProductCommentStruct> list3, int i, Long l, PromotionShopCommentStruct promotionShopCommentStruct, List<String> list4, PromotionProductReferrerStruct promotionProductReferrerStruct, String str, Long l2, PromotionProductBuyerShowProduct promotionProductBuyerShowProduct, PromotionProductQAStruct promotionProductQAStruct) {
        this.stats = list;
        this.tags = list2;
        this.comments = list3;
        this.commentCount = i;
        this.praiseRate = l;
        this.shopComments = promotionShopCommentStruct;
        this.sellingPoints = list4;
        this.referrer = promotionProductReferrerStruct;
        this.goodRatio = str;
        this.totalCount = l2;
        this.buyerShow = promotionProductBuyerShowProduct;
        this.qaInfo = promotionProductQAStruct;
    }
}
