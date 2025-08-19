package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PostSurveyDTO {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostSurveyDTO)) {
            return false;
        }
        PostSurveyDTO postSurveyDTO = (PostSurveyDTO) obj;
        return Intrinsics.areEqual(this.LIZ, postSurveyDTO.LIZ) && Intrinsics.areEqual(this.LIZIZ, postSurveyDTO.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostSurveyDTO(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PostSurveyDTO() {
        this(null, null);
    }

    public PostSurveyDTO(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
