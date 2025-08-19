package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStatStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentTagStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PromotionCommentTagsDTO {

    @SerializedName("extend_tags")
    public final List<ExtendTag> extendTags;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final CommentExtraInfo extra;

    @SerializedName("log_map")
    public final Map<String, String> logMap;

    @SerializedName("product_name")
    public final String productName;

    @SerializedName("sku_info")
    public final List<PromotionProductSkuStruct> skuInfo;

    @SerializedName("stats")
    public final List<PromotionProductCommentStatStruct> stats;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("tags")
    public final List<PromotionProductCommentTagStruct> tags;

    public final PromotionCommentTagsDTO copy(int i, String str, List<PromotionProductCommentStatStruct> list, List<PromotionProductCommentTagStruct> list2, CommentExtraInfo commentExtraInfo, List<ExtendTag> list3, List<PromotionProductSkuStruct> list4, String str2, Map<String, String> map) {
        return new PromotionCommentTagsDTO(i, str, list, list2, commentExtraInfo, list3, list4, str2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionCommentTagsDTO)) {
            return false;
        }
        PromotionCommentTagsDTO promotionCommentTagsDTO = (PromotionCommentTagsDTO) obj;
        return this.statusCode == promotionCommentTagsDTO.statusCode && Intrinsics.areEqual(this.statusMsg, promotionCommentTagsDTO.statusMsg) && Intrinsics.areEqual(this.stats, promotionCommentTagsDTO.stats) && Intrinsics.areEqual(this.tags, promotionCommentTagsDTO.tags) && Intrinsics.areEqual(this.extra, promotionCommentTagsDTO.extra) && Intrinsics.areEqual(this.extendTags, promotionCommentTagsDTO.extendTags) && Intrinsics.areEqual(this.skuInfo, promotionCommentTagsDTO.skuInfo) && Intrinsics.areEqual(this.productName, promotionCommentTagsDTO.productName) && Intrinsics.areEqual(this.logMap, promotionCommentTagsDTO.logMap);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<PromotionProductCommentStatStruct> list = this.stats;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PromotionProductCommentTagStruct> list2 = this.tags;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CommentExtraInfo commentExtraInfo = this.extra;
        int iHashCode4 = (iHashCode3 + (commentExtraInfo == null ? 0 : commentExtraInfo.hashCode())) * 31;
        List<ExtendTag> list3 = this.extendTags;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<PromotionProductSkuStruct> list4 = this.skuInfo;
        int iHashCode6 = (iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str2 = this.productName;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.logMap;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionCommentTagsDTO(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", stats=");
        sb.append(this.stats);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", extendTags=");
        sb.append(this.extendTags);
        sb.append(", skuInfo=");
        sb.append(this.skuInfo);
        sb.append(", productName=");
        sb.append(this.productName);
        sb.append(", logMap=");
        sb.append(this.logMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ExtendTag> getExtendTags() {
        return this.extendTags;
    }

    public final CommentExtraInfo getExtra() {
        return this.extra;
    }

    public final Map<String, String> getLogMap() {
        return this.logMap;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final List<PromotionProductSkuStruct> getSkuInfo() {
        return this.skuInfo;
    }

    public final List<PromotionProductCommentStatStruct> getStats() {
        return this.stats;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<PromotionProductCommentTagStruct> getTags() {
        return this.tags;
    }

    public PromotionCommentTagsDTO(int i, String str, List<PromotionProductCommentStatStruct> list, List<PromotionProductCommentTagStruct> list2, CommentExtraInfo commentExtraInfo, List<ExtendTag> list3, List<PromotionProductSkuStruct> list4, String str2, Map<String, String> map) {
        this.statusCode = i;
        this.statusMsg = str;
        this.stats = list;
        this.tags = list2;
        this.extra = commentExtraInfo;
        this.extendTags = list3;
        this.skuInfo = list4;
        this.productName = str2;
        this.logMap = map;
    }
}
