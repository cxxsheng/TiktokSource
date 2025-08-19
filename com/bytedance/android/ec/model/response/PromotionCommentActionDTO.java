package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PromotionCommentActionDTO {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final PromotionCommentActionDTO copy(int i, String str) {
        return new PromotionCommentActionDTO(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionCommentActionDTO)) {
            return false;
        }
        PromotionCommentActionDTO promotionCommentActionDTO = (PromotionCommentActionDTO) obj;
        return this.statusCode == promotionCommentActionDTO.statusCode && Intrinsics.areEqual(this.statusMsg, promotionCommentActionDTO.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionCommentActionDTO(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public PromotionCommentActionDTO(int i, String str) {
        this.statusCode = i;
        this.statusMsg = str;
    }
}
