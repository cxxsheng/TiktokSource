package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PromotionCommentsDTO {

    @SerializedName("ai_info")
    public final LynxCellData commentAiSummaryData;

    @SerializedName("nps_info")
    public final LynxCellData commentNpsData;

    @SerializedName("comments")
    public final List<PromotionProductCommentDTO> comments;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final CommentExtraInfo extra;

    @SerializedName("extraInfo")
    public final Map<String, String> extraInfo;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("meaningless_count")
    public final int meanlessCount;

    @SerializedName("notice_desc")
    public final String noticeDesc;

    @SerializedName("notice_pop_up")
    public NoticePopUp noticePopUp;

    @SerializedName("notice_position")
    public final Integer noticePosition;

    @SerializedName("slogan")
    public final String shopSlogan;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("survey_v2")
    public final PromotionProductCommentSurveyDTO surveyV2;

    @SerializedName("total_count")
    public final long totalCount;

    public final PromotionCommentsDTO copy(int i, String str, List<PromotionProductCommentDTO> list, boolean z, String str2, Integer num, long j, CommentExtraInfo commentExtraInfo, int i2, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, Map<String, String> map, String str3, LynxCellData lynxCellData, LynxCellData lynxCellData2, NoticePopUp noticePopUp) {
        return new PromotionCommentsDTO(i, str, list, z, str2, num, j, commentExtraInfo, i2, promotionProductCommentSurveyDTO, map, str3, lynxCellData, lynxCellData2, noticePopUp);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionCommentsDTO)) {
            return false;
        }
        PromotionCommentsDTO promotionCommentsDTO = (PromotionCommentsDTO) obj;
        return this.statusCode == promotionCommentsDTO.statusCode && Intrinsics.areEqual(this.statusMsg, promotionCommentsDTO.statusMsg) && Intrinsics.areEqual(this.comments, promotionCommentsDTO.comments) && this.hasMore == promotionCommentsDTO.hasMore && Intrinsics.areEqual(this.noticeDesc, promotionCommentsDTO.noticeDesc) && Intrinsics.areEqual(this.noticePosition, promotionCommentsDTO.noticePosition) && this.totalCount == promotionCommentsDTO.totalCount && Intrinsics.areEqual(this.extra, promotionCommentsDTO.extra) && this.meanlessCount == promotionCommentsDTO.meanlessCount && Intrinsics.areEqual(this.surveyV2, promotionCommentsDTO.surveyV2) && Intrinsics.areEqual(this.extraInfo, promotionCommentsDTO.extraInfo) && Intrinsics.areEqual(this.shopSlogan, promotionCommentsDTO.shopSlogan) && Intrinsics.areEqual(this.commentAiSummaryData, promotionCommentsDTO.commentAiSummaryData) && Intrinsics.areEqual(this.commentNpsData, promotionCommentsDTO.commentNpsData) && Intrinsics.areEqual(this.noticePopUp, promotionCommentsDTO.noticePopUp);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<PromotionProductCommentDTO> list = this.comments;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        String str2 = this.noticeDesc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.noticePosition;
        int iHashCode4 = num == null ? 0 : num.hashCode();
        long j = this.totalCount;
        int i2 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        CommentExtraInfo commentExtraInfo = this.extra;
        int iHashCode5 = (((i2 + (commentExtraInfo == null ? 0 : commentExtraInfo.hashCode())) * 31) + this.meanlessCount) * 31;
        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO = this.surveyV2;
        int iHashCode6 = (iHashCode5 + (promotionProductCommentSurveyDTO == null ? 0 : promotionProductCommentSurveyDTO.hashCode())) * 31;
        Map<String, String> map = this.extraInfo;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.shopSlogan;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LynxCellData lynxCellData = this.commentAiSummaryData;
        int iHashCode9 = (iHashCode8 + (lynxCellData == null ? 0 : lynxCellData.hashCode())) * 31;
        LynxCellData lynxCellData2 = this.commentNpsData;
        int iHashCode10 = (iHashCode9 + (lynxCellData2 == null ? 0 : lynxCellData2.hashCode())) * 31;
        NoticePopUp noticePopUp = this.noticePopUp;
        return iHashCode10 + (noticePopUp != null ? noticePopUp.hashCode() : 0);
    }

    public String toString() {
        return "PromotionCommentsDTO(statusCode=" + this.statusCode + ", statusMsg=" + this.statusMsg + ", comments=" + this.comments + ", hasMore=" + this.hasMore + ", noticeDesc=" + this.noticeDesc + ", noticePosition=" + this.noticePosition + ", totalCount=" + this.totalCount + ", extra=" + this.extra + ", meanlessCount=" + this.meanlessCount + ", surveyV2=" + this.surveyV2 + ", extraInfo=" + this.extraInfo + ", shopSlogan=" + this.shopSlogan + ", commentAiSummaryData=" + this.commentAiSummaryData + ", commentNpsData=" + this.commentNpsData + ", noticePopUp=" + this.noticePopUp + ')';
    }

    public final LynxCellData getCommentAiSummaryData() {
        return this.commentAiSummaryData;
    }

    public final LynxCellData getCommentNpsData() {
        return this.commentNpsData;
    }

    public final List<PromotionProductCommentDTO> getComments() {
        return this.comments;
    }

    public final CommentExtraInfo getExtra() {
        return this.extra;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getMeanlessCount() {
        return this.meanlessCount;
    }

    public final String getNoticeDesc() {
        return this.noticeDesc;
    }

    public final NoticePopUp getNoticePopUp() {
        return this.noticePopUp;
    }

    public final Integer getNoticePosition() {
        return this.noticePosition;
    }

    public final String getShopSlogan() {
        return this.shopSlogan;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final PromotionProductCommentSurveyDTO getSurveyV2() {
        return this.surveyV2;
    }

    public final long getTotalCount() {
        return this.totalCount;
    }

    public final void setNoticePopUp(NoticePopUp noticePopUp) {
        this.noticePopUp = noticePopUp;
    }

    public PromotionCommentsDTO(int i, String str, List<PromotionProductCommentDTO> list, boolean z, String str2, Integer num, long j, CommentExtraInfo commentExtraInfo, int i2, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, Map<String, String> map, String str3, LynxCellData lynxCellData, LynxCellData lynxCellData2, NoticePopUp noticePopUp) {
        this.statusCode = i;
        this.statusMsg = str;
        this.comments = list;
        this.hasMore = z;
        this.noticeDesc = str2;
        this.noticePosition = num;
        this.totalCount = j;
        this.extra = commentExtraInfo;
        this.meanlessCount = i2;
        this.surveyV2 = promotionProductCommentSurveyDTO;
        this.extraInfo = map;
        this.shopSlogan = str3;
        this.commentAiSummaryData = lynxCellData;
        this.commentNpsData = lynxCellData2;
        this.noticePopUp = noticePopUp;
    }
}
