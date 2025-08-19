package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BlenderErrorResponse extends BlenderResponse {

    @SerializedName("blender_error_code")
    public final Integer blenderErrorCode;

    @SerializedName("blender_error_message")
    public final String blenderErrorMessage;

    public final BlenderErrorResponse copy(Integer num, String str) {
        return new BlenderErrorResponse(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlenderErrorResponse)) {
            return false;
        }
        BlenderErrorResponse blenderErrorResponse = (BlenderErrorResponse) obj;
        return Intrinsics.areEqual(this.blenderErrorCode, blenderErrorResponse.blenderErrorCode) && Intrinsics.areEqual(this.blenderErrorMessage, blenderErrorResponse.blenderErrorMessage);
    }

    public int hashCode() {
        Integer num = this.blenderErrorCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.blenderErrorMessage;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlenderErrorResponse(blenderErrorCode=");
        sb.append(this.blenderErrorCode);
        sb.append(", blenderErrorMessage=");
        sb.append(this.blenderErrorMessage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBlenderErrorCode() {
        return this.blenderErrorCode;
    }

    public final String getBlenderErrorMessage() {
        return this.blenderErrorMessage;
    }

    public BlenderErrorResponse() {
        this(-1, "");
    }

    public BlenderErrorResponse(Integer num, String str) {
        super(null, null, null);
        this.blenderErrorCode = num;
        this.blenderErrorMessage = str;
    }
}
