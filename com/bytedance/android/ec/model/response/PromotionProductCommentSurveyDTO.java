package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductCommentSurveyDTO {

    @SerializedName("survey_id")
    public final String LIZ;

    @SerializedName("survey_title")
    public final String LIZIZ;

    @SerializedName("survey_url")
    public final String LIZJ;

    @SerializedName("survey_options")
    public final List<Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductCommentSurveyDTO)) {
            return false;
        }
        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO = (PromotionProductCommentSurveyDTO) obj;
        return Intrinsics.areEqual(this.LIZ, promotionProductCommentSurveyDTO.LIZ) && Intrinsics.areEqual(this.LIZIZ, promotionProductCommentSurveyDTO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, promotionProductCommentSurveyDTO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, promotionProductCommentSurveyDTO.LIZLLL);
    }

    public int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Object> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductCommentSurveyDTO(surveyId=");
        sb.append(this.LIZ);
        sb.append(", surveyTitle=");
        sb.append(this.LIZIZ);
        sb.append(", surveyUrl=");
        sb.append(this.LIZJ);
        sb.append(", surveyOptions=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSurveyId() {
        return this.LIZ;
    }

    public final String getSurveyUrl() {
        return this.LIZJ;
    }

    public PromotionProductCommentSurveyDTO() {
        this(null, null, null, null);
    }

    public PromotionProductCommentSurveyDTO(String str, String str2, String str3, List<Object> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
    }
}
