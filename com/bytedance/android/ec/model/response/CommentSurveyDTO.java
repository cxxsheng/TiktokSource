package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentSurveyDTO {

    @SerializedName("begin_time")
    public final int beginTime;

    @SerializedName("continue_time")
    public final int continueTime;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("end_desc")
    public final String endDesc;

    @SerializedName("event_rule")
    public final SurveyEventRule eventRule;

    @SerializedName("id")
    public final Integer id;

    @SerializedName("options")
    public final List<SurveyOptionStruct> options;

    public final CommentSurveyDTO copy(Integer num, String str, List<SurveyOptionStruct> list, int i, int i2, SurveyEventRule surveyEventRule, String str2) {
        return new CommentSurveyDTO(num, str, list, i, i2, surveyEventRule, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentSurveyDTO)) {
            return false;
        }
        CommentSurveyDTO commentSurveyDTO = (CommentSurveyDTO) obj;
        return Intrinsics.areEqual(this.id, commentSurveyDTO.id) && Intrinsics.areEqual(this.desc, commentSurveyDTO.desc) && Intrinsics.areEqual(this.options, commentSurveyDTO.options) && this.beginTime == commentSurveyDTO.beginTime && this.continueTime == commentSurveyDTO.continueTime && Intrinsics.areEqual(this.eventRule, commentSurveyDTO.eventRule) && Intrinsics.areEqual(this.endDesc, commentSurveyDTO.endDesc);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.desc;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<SurveyOptionStruct> list = this.options;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.beginTime) * 31) + this.continueTime) * 31;
        SurveyEventRule surveyEventRule = this.eventRule;
        int iHashCode4 = (iHashCode3 + (surveyEventRule == null ? 0 : surveyEventRule.hashCode())) * 31;
        String str2 = this.endDesc;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentSurveyDTO(id=");
        sb.append(this.id);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", options=");
        sb.append(this.options);
        sb.append(", beginTime=");
        sb.append(this.beginTime);
        sb.append(", continueTime=");
        sb.append(this.continueTime);
        sb.append(", eventRule=");
        sb.append(this.eventRule);
        sb.append(", endDesc=");
        sb.append(this.endDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBeginTime() {
        return this.beginTime;
    }

    public final int getContinueTime() {
        return this.continueTime;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getEndDesc() {
        return this.endDesc;
    }

    public final SurveyEventRule getEventRule() {
        return this.eventRule;
    }

    public final Integer getId() {
        return this.id;
    }

    public final List<SurveyOptionStruct> getOptions() {
        return this.options;
    }

    public CommentSurveyDTO() {
        this(null, null, null, 0, 0, null, null);
    }

    public CommentSurveyDTO(Integer num, String str, List<SurveyOptionStruct> list, int i, int i2, SurveyEventRule surveyEventRule, String str2) {
        this.id = num;
        this.desc = str;
        this.options = list;
        this.beginTime = i;
        this.continueTime = i2;
        this.eventRule = surveyEventRule;
        this.endDesc = str2;
    }
}
