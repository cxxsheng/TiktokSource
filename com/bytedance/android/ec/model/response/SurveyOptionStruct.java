package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SurveyOptionStruct {

    @SerializedName("op_desc")
    public final String opDesc;

    @SerializedName("op_id")
    public final Integer opId;

    public final SurveyOptionStruct copy(Integer num, String str) {
        return new SurveyOptionStruct(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurveyOptionStruct)) {
            return false;
        }
        SurveyOptionStruct surveyOptionStruct = (SurveyOptionStruct) obj;
        return Intrinsics.areEqual(this.opId, surveyOptionStruct.opId) && Intrinsics.areEqual(this.opDesc, surveyOptionStruct.opDesc);
    }

    public int hashCode() {
        Integer num = this.opId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.opDesc;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurveyOptionStruct(opId=");
        sb.append(this.opId);
        sb.append(", opDesc=");
        sb.append(this.opDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOpDesc() {
        return this.opDesc;
    }

    public final Integer getOpId() {
        return this.opId;
    }

    public SurveyOptionStruct() {
        this(null, null);
    }

    public SurveyOptionStruct(Integer num, String str) {
        this.opId = num;
        this.opDesc = str;
    }
}
