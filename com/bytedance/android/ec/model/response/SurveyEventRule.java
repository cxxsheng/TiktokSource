package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SurveyEventRule {

    @SerializedName("event_type")
    public final String eventType;

    @SerializedName("times")
    public final int times;

    public final SurveyEventRule copy(String str, int i) {
        return new SurveyEventRule(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurveyEventRule)) {
            return false;
        }
        SurveyEventRule surveyEventRule = (SurveyEventRule) obj;
        return Intrinsics.areEqual(this.eventType, surveyEventRule.eventType) && this.times == surveyEventRule.times;
    }

    public int hashCode() {
        String str = this.eventType;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.times;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurveyEventRule(eventType=");
        sb.append(this.eventType);
        sb.append(", times=");
        sb.append(this.times);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final int getTimes() {
        return this.times;
    }

    public SurveyEventRule() {
        this(null, 0);
    }

    public SurveyEventRule(String str, int i) {
        this.eventType = str;
        this.times = i;
    }
}
