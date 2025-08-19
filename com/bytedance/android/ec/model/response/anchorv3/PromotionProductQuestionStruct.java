package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PromotionProductQuestionStruct implements Serializable {

    @SerializedName("answer_count")
    public final long answerCount;

    @SerializedName("image")
    public final ECUrlModel image;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("question_content")
    public final String questionContent;

    @SerializedName("question_id")
    public final long questionId;

    public final PromotionProductQuestionStruct copy(long j, ECUrlModel eCUrlModel, String str, String str2, long j2) {
        return new PromotionProductQuestionStruct(j, eCUrlModel, str, str2, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductQuestionStruct)) {
            return false;
        }
        PromotionProductQuestionStruct promotionProductQuestionStruct = (PromotionProductQuestionStruct) obj;
        return this.questionId == promotionProductQuestionStruct.questionId && Intrinsics.areEqual(this.image, promotionProductQuestionStruct.image) && Intrinsics.areEqual(this.jumpUrl, promotionProductQuestionStruct.jumpUrl) && Intrinsics.areEqual(this.questionContent, promotionProductQuestionStruct.questionContent) && this.answerCount == promotionProductQuestionStruct.answerCount;
    }

    public int hashCode() {
        long j = this.questionId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        ECUrlModel eCUrlModel = this.image;
        int iHashCode = (i + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.questionContent;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        long j2 = this.answerCount;
        return ((iHashCode2 + iHashCode3) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductQuestionStruct(questionId=");
        sb.append(this.questionId);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", questionContent=");
        sb.append(this.questionContent);
        sb.append(", answerCount=");
        sb.append(this.answerCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAnswerCount() {
        return this.answerCount;
    }

    public final ECUrlModel getImage() {
        return this.image;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getQuestionContent() {
        return this.questionContent;
    }

    public final long getQuestionId() {
        return this.questionId;
    }

    public PromotionProductQuestionStruct() {
        this(0L, null, null, null, 0L);
    }

    public PromotionProductQuestionStruct(long j, ECUrlModel eCUrlModel, String str, String str2, long j2) {
        this.questionId = j;
        this.image = eCUrlModel;
        this.jumpUrl = str;
        this.questionContent = str2;
        this.answerCount = j2;
    }
}
