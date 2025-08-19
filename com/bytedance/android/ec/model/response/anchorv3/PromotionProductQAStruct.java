package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PromotionProductQAStruct implements Serializable {

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("questions")
    public final List<PromotionProductQuestionStruct> questions;

    @SerializedName("total_count")
    public final long totalCount;

    public final PromotionProductQAStruct copy(long j, List<PromotionProductQuestionStruct> list, String str) {
        return new PromotionProductQAStruct(j, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductQAStruct)) {
            return false;
        }
        PromotionProductQAStruct promotionProductQAStruct = (PromotionProductQAStruct) obj;
        return this.totalCount == promotionProductQAStruct.totalCount && Intrinsics.areEqual(this.questions, promotionProductQAStruct.questions) && Intrinsics.areEqual(this.jumpUrl, promotionProductQAStruct.jumpUrl);
    }

    public int hashCode() {
        long j = this.totalCount;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<PromotionProductQuestionStruct> list = this.questions;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.jumpUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductQAStruct(totalCount=");
        sb.append(this.totalCount);
        sb.append(", questions=");
        sb.append(this.questions);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final List<PromotionProductQuestionStruct> getQuestions() {
        return this.questions;
    }

    public final long getTotalCount() {
        return this.totalCount;
    }

    public PromotionProductQAStruct() {
        this(0L, null, null);
    }

    public PromotionProductQAStruct(long j, List<PromotionProductQuestionStruct> list, String str) {
        this.totalCount = j;
        this.questions = list;
        this.jumpUrl = str;
    }
}
