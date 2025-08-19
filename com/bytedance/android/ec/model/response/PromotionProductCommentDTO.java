package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentPhotoStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PromotionProductCommentDTO implements Serializable {

    @SerializedName(Constants.APP_ID)
    public final Integer appId;

    @SerializedName("appends")
    public final List<PromotionProductCommentAppendDTO> appends;

    @SerializedName("browse_count")
    public final String browseCount;

    @SerializedName("comment_time")
    public final String commentTime;

    @SerializedName("consed")
    public final Boolean consed;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("highlights")
    public final List<CommentHighlight> highlights;

    @SerializedName("id")
    public Long id;

    @SerializedName("is_anonymous")
    public final Boolean isAnonymous;

    @SerializedName("is_author")
    public boolean isAuthor;

    @SerializedName("is_selected")
    public final Boolean isSelected;

    @SerializedName("liked")
    public Boolean liked;

    @SerializedName("likes")
    public Long likes;

    @SerializedName("log_map")
    public final Map<String, String> logMap;

    @SerializedName("low_quality_type")
    public int lowQualityType;

    @SerializedName("more_actions")
    public MoreActions moreActions;

    @SerializedName("order_id")
    public final Long orderId;

    @SerializedName("orig_content")
    public final String origContent;

    @SerializedName("parent_id")
    public final Long parentId;

    @SerializedName("photo_poster")
    public final PromotionProductCommentPhotoStruct photoPoster;

    @SerializedName("photos")
    public final List<PromotionProductCommentPhotoDTO> photos;

    @SerializedName("poster_url")
    public final String posterUrl;

    @SerializedName("product_card")
    public final PromotionShopCommentProductCard productCard;

    @SerializedName("product_id")
    public final Long productId;

    @SerializedName("rank")
    public final Long rank;

    @SerializedName("rank_logistic")
    public final Long rankLogistic;

    @SerializedName("rank_product")
    public final Long rankProduct;

    @SerializedName("rank_shop")
    public final Long rankShop;

    @SerializedName("rank_type")
    public final Integer rankType;

    @SerializedName("rank_icon")
    public final ECUrlModel rankTypeIcon;

    @SerializedName("recommend")
    public final Boolean recommend;

    @SerializedName("aweme_reply_count")
    public long replyCount;

    @SerializedName("reply_data")
    public ReplyData replyData;

    @SerializedName("shop_description")
    public final String shopDescription;

    @SerializedName("shop_reply")
    public final String shopReply;

    @SerializedName("show_order_info")
    public final ShowOrderInfo showOrderInfo;

    @SerializedName("sku")
    public final String sku;

    @SerializedName("tags")
    public final List<PromotionProductCommentTagsStruct> tags;

    @SerializedName("user_avatar")
    public final ECUrlModel userAvatar;

    @SerializedName("user_id")
    public final Long userId;

    @SerializedName("user_name")
    public final String userName;

    @SerializedName("user_page_schema")
    public final String userPageSchema;

    @SerializedName("user_type")
    public final Long userType;

    @SerializedName("video_poster")
    public final PromotionVideoInfo videoPoster;

    @SerializedName("videos")
    public final List<PromotionVideoInfo> videos;

    @SerializedName("videos_v2")
    public final List<ECCommentVideo> videosV2;

    public final PromotionProductCommentDTO copy(Long l, Long l2, Long l3, Long l4, String str, List<CommentHighlight> list, String str2, String str3, String str4, String str5, String str6, Boolean bool, Long l5, Long l6, String str7, ECUrlModel eCUrlModel, Integer num, Long l7, Boolean bool2, Boolean bool3, Boolean bool4, Long l8, Long l9, Long l10, Long l11, Integer num2, List<PromotionProductCommentAppendDTO> list2, List<PromotionProductCommentPhotoDTO> list3, List<PromotionVideoInfo> list4, List<ECCommentVideo> list5, String str8, PromotionShopCommentProductCard promotionShopCommentProductCard, List<PromotionProductCommentTagsStruct> list6, PromotionProductCommentPhotoStruct promotionProductCommentPhotoStruct, PromotionVideoInfo promotionVideoInfo, String str9, ECUrlModel eCUrlModel2, long j, ShowOrderInfo showOrderInfo, Boolean bool5, String str10, int i, Map<String, String> map, MoreActions moreActions, boolean z, ReplyData replyData) {
        return new PromotionProductCommentDTO(l, l2, l3, l4, str, list, str2, str3, str4, str5, str6, bool, l5, l6, str7, eCUrlModel, num, l7, bool2, bool3, bool4, l8, l9, l10, l11, num2, list2, list3, list4, list5, str8, promotionShopCommentProductCard, list6, promotionProductCommentPhotoStruct, promotionVideoInfo, str9, eCUrlModel2, j, showOrderInfo, bool5, str10, i, map, moreActions, z, replyData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductCommentDTO)) {
            return false;
        }
        PromotionProductCommentDTO promotionProductCommentDTO = (PromotionProductCommentDTO) obj;
        return Intrinsics.areEqual(this.id, promotionProductCommentDTO.id) && Intrinsics.areEqual(this.productId, promotionProductCommentDTO.productId) && Intrinsics.areEqual(this.orderId, promotionProductCommentDTO.orderId) && Intrinsics.areEqual(this.parentId, promotionProductCommentDTO.parentId) && Intrinsics.areEqual(this.content, promotionProductCommentDTO.content) && Intrinsics.areEqual(this.highlights, promotionProductCommentDTO.highlights) && Intrinsics.areEqual(this.origContent, promotionProductCommentDTO.origContent) && Intrinsics.areEqual(this.shopReply, promotionProductCommentDTO.shopReply) && Intrinsics.areEqual(this.commentTime, promotionProductCommentDTO.commentTime) && Intrinsics.areEqual(this.sku, promotionProductCommentDTO.sku) && Intrinsics.areEqual(this.shopDescription, promotionProductCommentDTO.shopDescription) && Intrinsics.areEqual(this.isSelected, promotionProductCommentDTO.isSelected) && Intrinsics.areEqual(this.userId, promotionProductCommentDTO.userId) && Intrinsics.areEqual(this.userType, promotionProductCommentDTO.userType) && Intrinsics.areEqual(this.userName, promotionProductCommentDTO.userName) && Intrinsics.areEqual(this.userAvatar, promotionProductCommentDTO.userAvatar) && Intrinsics.areEqual(this.appId, promotionProductCommentDTO.appId) && Intrinsics.areEqual(this.likes, promotionProductCommentDTO.likes) && Intrinsics.areEqual(this.liked, promotionProductCommentDTO.liked) && Intrinsics.areEqual(this.consed, promotionProductCommentDTO.consed) && Intrinsics.areEqual(this.recommend, promotionProductCommentDTO.recommend) && Intrinsics.areEqual(this.rank, promotionProductCommentDTO.rank) && Intrinsics.areEqual(this.rankShop, promotionProductCommentDTO.rankShop) && Intrinsics.areEqual(this.rankLogistic, promotionProductCommentDTO.rankLogistic) && Intrinsics.areEqual(this.rankProduct, promotionProductCommentDTO.rankProduct) && Intrinsics.areEqual(this.rankType, promotionProductCommentDTO.rankType) && Intrinsics.areEqual(this.appends, promotionProductCommentDTO.appends) && Intrinsics.areEqual(this.photos, promotionProductCommentDTO.photos) && Intrinsics.areEqual(this.videos, promotionProductCommentDTO.videos) && Intrinsics.areEqual(this.videosV2, promotionProductCommentDTO.videosV2) && Intrinsics.areEqual(this.posterUrl, promotionProductCommentDTO.posterUrl) && Intrinsics.areEqual(this.productCard, promotionProductCommentDTO.productCard) && Intrinsics.areEqual(this.tags, promotionProductCommentDTO.tags) && Intrinsics.areEqual(this.photoPoster, promotionProductCommentDTO.photoPoster) && Intrinsics.areEqual(this.videoPoster, promotionProductCommentDTO.videoPoster) && Intrinsics.areEqual(this.browseCount, promotionProductCommentDTO.browseCount) && Intrinsics.areEqual(this.rankTypeIcon, promotionProductCommentDTO.rankTypeIcon) && this.replyCount == promotionProductCommentDTO.replyCount && Intrinsics.areEqual(this.showOrderInfo, promotionProductCommentDTO.showOrderInfo) && Intrinsics.areEqual(this.isAnonymous, promotionProductCommentDTO.isAnonymous) && Intrinsics.areEqual(this.userPageSchema, promotionProductCommentDTO.userPageSchema) && this.lowQualityType == promotionProductCommentDTO.lowQualityType && Intrinsics.areEqual(this.logMap, promotionProductCommentDTO.logMap) && Intrinsics.areEqual(this.moreActions, promotionProductCommentDTO.moreActions) && this.isAuthor == promotionProductCommentDTO.isAuthor && Intrinsics.areEqual(this.replyData, promotionProductCommentDTO.replyData);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.productId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.orderId;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.parentId;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.content;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<CommentHighlight> list = this.highlights;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.origContent;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopReply;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.commentTime;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sku;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shopDescription;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isSelected;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l5 = this.userId;
        int iHashCode13 = (iHashCode12 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.userType;
        int iHashCode14 = (iHashCode13 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str7 = this.userName;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.userAvatar;
        int iHashCode16 = (iHashCode15 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        Integer num = this.appId;
        int iHashCode17 = (iHashCode16 + (num == null ? 0 : num.hashCode())) * 31;
        Long l7 = this.likes;
        int iHashCode18 = (iHashCode17 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Boolean bool2 = this.liked;
        int iHashCode19 = (iHashCode18 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.consed;
        int iHashCode20 = (iHashCode19 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.recommend;
        int iHashCode21 = (iHashCode20 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Long l8 = this.rank;
        int iHashCode22 = (iHashCode21 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.rankShop;
        int iHashCode23 = (iHashCode22 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.rankLogistic;
        int iHashCode24 = (iHashCode23 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.rankProduct;
        int iHashCode25 = (iHashCode24 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num2 = this.rankType;
        int iHashCode26 = (iHashCode25 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<PromotionProductCommentAppendDTO> list2 = this.appends;
        int iHashCode27 = (iHashCode26 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<PromotionProductCommentPhotoDTO> list3 = this.photos;
        int iHashCode28 = (iHashCode27 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<PromotionVideoInfo> list4 = this.videos;
        int iHashCode29 = (iHashCode28 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<ECCommentVideo> list5 = this.videosV2;
        int iHashCode30 = (iHashCode29 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str8 = this.posterUrl;
        int iHashCode31 = (iHashCode30 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PromotionShopCommentProductCard promotionShopCommentProductCard = this.productCard;
        int iHashCode32 = (iHashCode31 + (promotionShopCommentProductCard == null ? 0 : promotionShopCommentProductCard.hashCode())) * 31;
        List<PromotionProductCommentTagsStruct> list6 = this.tags;
        int iHashCode33 = (iHashCode32 + (list6 == null ? 0 : list6.hashCode())) * 31;
        PromotionProductCommentPhotoStruct promotionProductCommentPhotoStruct = this.photoPoster;
        int iHashCode34 = (iHashCode33 + (promotionProductCommentPhotoStruct == null ? 0 : promotionProductCommentPhotoStruct.hashCode())) * 31;
        PromotionVideoInfo promotionVideoInfo = this.videoPoster;
        int iHashCode35 = (iHashCode34 + (promotionVideoInfo == null ? 0 : promotionVideoInfo.hashCode())) * 31;
        String str9 = this.browseCount;
        int iHashCode36 = (iHashCode35 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.rankTypeIcon;
        int iHashCode37 = eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode();
        long j = this.replyCount;
        int i = (((iHashCode36 + iHashCode37) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ShowOrderInfo showOrderInfo = this.showOrderInfo;
        int iHashCode38 = (i + (showOrderInfo == null ? 0 : showOrderInfo.hashCode())) * 31;
        Boolean bool5 = this.isAnonymous;
        int iHashCode39 = (iHashCode38 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str10 = this.userPageSchema;
        int iHashCode40 = (((iHashCode39 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.lowQualityType) * 31;
        Map<String, String> map = this.logMap;
        int iHashCode41 = (iHashCode40 + (map == null ? 0 : map.hashCode())) * 31;
        MoreActions moreActions = this.moreActions;
        int iHashCode42 = (((iHashCode41 + (moreActions == null ? 0 : moreActions.hashCode())) * 31) + (this.isAuthor ? 1231 : 1237)) * 31;
        ReplyData replyData = this.replyData;
        return iHashCode42 + (replyData != null ? replyData.hashCode() : 0);
    }

    public String toString() {
        return "PromotionProductCommentDTO(id=" + this.id + ", productId=" + this.productId + ", orderId=" + this.orderId + ", parentId=" + this.parentId + ", content=" + this.content + ", highlights=" + this.highlights + ", origContent=" + this.origContent + ", shopReply=" + this.shopReply + ", commentTime=" + this.commentTime + ", sku=" + this.sku + ", shopDescription=" + this.shopDescription + ", isSelected=" + this.isSelected + ", userId=" + this.userId + ", userType=" + this.userType + ", userName=" + this.userName + ", userAvatar=" + this.userAvatar + ", appId=" + this.appId + ", likes=" + this.likes + ", liked=" + this.liked + ", consed=" + this.consed + ", recommend=" + this.recommend + ", rank=" + this.rank + ", rankShop=" + this.rankShop + ", rankLogistic=" + this.rankLogistic + ", rankProduct=" + this.rankProduct + ", rankType=" + this.rankType + ", appends=" + this.appends + ", photos=" + this.photos + ", videos=" + this.videos + ", videosV2=" + this.videosV2 + ", posterUrl=" + this.posterUrl + ", productCard=" + this.productCard + ", tags=" + this.tags + ", photoPoster=" + this.photoPoster + ", videoPoster=" + this.videoPoster + ", browseCount=" + this.browseCount + ", rankTypeIcon=" + this.rankTypeIcon + ", replyCount=" + this.replyCount + ", showOrderInfo=" + this.showOrderInfo + ", isAnonymous=" + this.isAnonymous + ", userPageSchema=" + this.userPageSchema + ", lowQualityType=" + this.lowQualityType + ", logMap=" + this.logMap + ", moreActions=" + this.moreActions + ", isAuthor=" + this.isAuthor + ", replyData=" + this.replyData + ')';
    }

    public final Integer getAppId() {
        return this.appId;
    }

    public final List<PromotionProductCommentAppendDTO> getAppends() {
        return this.appends;
    }

    public final String getBrowseCount() {
        return this.browseCount;
    }

    public final String getCommentTime() {
        return this.commentTime;
    }

    public final Boolean getConsed() {
        return this.consed;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<CommentHighlight> getHighlights() {
        return this.highlights;
    }

    public final Long getId() {
        return this.id;
    }

    public final Boolean getLiked() {
        return this.liked;
    }

    public final Long getLikes() {
        return this.likes;
    }

    public final Map<String, String> getLogMap() {
        return this.logMap;
    }

    public final int getLowQualityType() {
        return this.lowQualityType;
    }

    public final MoreActions getMoreActions() {
        return this.moreActions;
    }

    public final Long getOrderId() {
        return this.orderId;
    }

    public final String getOrigContent() {
        return this.origContent;
    }

    public final Long getParentId() {
        return this.parentId;
    }

    public final PromotionProductCommentPhotoStruct getPhotoPoster() {
        return this.photoPoster;
    }

    public final List<PromotionProductCommentPhotoDTO> getPhotos() {
        return this.photos;
    }

    public final String getPosterUrl() {
        return this.posterUrl;
    }

    public final PromotionShopCommentProductCard getProductCard() {
        return this.productCard;
    }

    public final Long getProductId() {
        return this.productId;
    }

    public final Long getRank() {
        return this.rank;
    }

    public final Long getRankLogistic() {
        return this.rankLogistic;
    }

    public final Long getRankProduct() {
        return this.rankProduct;
    }

    public final Long getRankShop() {
        return this.rankShop;
    }

    public final Integer getRankType() {
        return this.rankType;
    }

    public final ECUrlModel getRankTypeIcon() {
        return this.rankTypeIcon;
    }

    public final Boolean getRecommend() {
        return this.recommend;
    }

    public final long getReplyCount() {
        return this.replyCount;
    }

    public final ReplyData getReplyData() {
        return this.replyData;
    }

    public final String getShopDescription() {
        return this.shopDescription;
    }

    public final String getShopReply() {
        return this.shopReply;
    }

    public final ShowOrderInfo getShowOrderInfo() {
        return this.showOrderInfo;
    }

    public final String getSku() {
        return this.sku;
    }

    public final List<PromotionProductCommentTagsStruct> getTags() {
        return this.tags;
    }

    public final ECUrlModel getUserAvatar() {
        return this.userAvatar;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getUserPageSchema() {
        return this.userPageSchema;
    }

    public final Long getUserType() {
        return this.userType;
    }

    public final PromotionVideoInfo getVideoPoster() {
        return this.videoPoster;
    }

    public final List<PromotionVideoInfo> getVideos() {
        return this.videos;
    }

    public final List<ECCommentVideo> getVideosV2() {
        return this.videosV2;
    }

    public final Boolean isAnonymous() {
        return this.isAnonymous;
    }

    public final boolean isAuthor() {
        return this.isAuthor;
    }

    public final Boolean isSelected() {
        return this.isSelected;
    }

    public final void setAuthor(boolean z) {
        this.isAuthor = z;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setLiked(Boolean bool) {
        this.liked = bool;
    }

    public final void setLikes(Long l) {
        this.likes = l;
    }

    public final void setLowQualityType(int i) {
        this.lowQualityType = i;
    }

    public final void setMoreActions(MoreActions moreActions) {
        this.moreActions = moreActions;
    }

    public final void setReplyCount(long j) {
        this.replyCount = j;
    }

    public final void setReplyData(ReplyData replyData) {
        this.replyData = replyData;
    }

    public PromotionProductCommentDTO(Long l, Long l2, Long l3, Long l4, String str, List<CommentHighlight> list, String str2, String str3, String str4, String str5, String str6, Boolean bool, Long l5, Long l6, String str7, ECUrlModel eCUrlModel, Integer num, Long l7, Boolean bool2, Boolean bool3, Boolean bool4, Long l8, Long l9, Long l10, Long l11, Integer num2, List<PromotionProductCommentAppendDTO> list2, List<PromotionProductCommentPhotoDTO> list3, List<PromotionVideoInfo> list4, List<ECCommentVideo> list5, String str8, PromotionShopCommentProductCard promotionShopCommentProductCard, List<PromotionProductCommentTagsStruct> list6, PromotionProductCommentPhotoStruct promotionProductCommentPhotoStruct, PromotionVideoInfo promotionVideoInfo, String str9, ECUrlModel eCUrlModel2, long j, ShowOrderInfo showOrderInfo, Boolean bool5, String str10, int i, Map<String, String> map, MoreActions moreActions, boolean z, ReplyData replyData) {
        this.id = l;
        this.productId = l2;
        this.orderId = l3;
        this.parentId = l4;
        this.content = str;
        this.highlights = list;
        this.origContent = str2;
        this.shopReply = str3;
        this.commentTime = str4;
        this.sku = str5;
        this.shopDescription = str6;
        this.isSelected = bool;
        this.userId = l5;
        this.userType = l6;
        this.userName = str7;
        this.userAvatar = eCUrlModel;
        this.appId = num;
        this.likes = l7;
        this.liked = bool2;
        this.consed = bool3;
        this.recommend = bool4;
        this.rank = l8;
        this.rankShop = l9;
        this.rankLogistic = l10;
        this.rankProduct = l11;
        this.rankType = num2;
        this.appends = list2;
        this.photos = list3;
        this.videos = list4;
        this.videosV2 = list5;
        this.posterUrl = str8;
        this.productCard = promotionShopCommentProductCard;
        this.tags = list6;
        this.photoPoster = promotionProductCommentPhotoStruct;
        this.videoPoster = promotionVideoInfo;
        this.browseCount = str9;
        this.rankTypeIcon = eCUrlModel2;
        this.replyCount = j;
        this.showOrderInfo = showOrderInfo;
        this.isAnonymous = bool5;
        this.userPageSchema = str10;
        this.lowQualityType = i;
        this.logMap = map;
        this.moreActions = moreActions;
        this.isAuthor = z;
        this.replyData = replyData;
    }
}
