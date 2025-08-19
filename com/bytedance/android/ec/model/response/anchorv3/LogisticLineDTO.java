package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LogisticLineDTO implements Serializable {

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("logistic_items")
    public final List<LogisticItemDTO> logisticItems;

    @SerializedName("type")
    public final long type;

    public final LogisticLineDTO copy(List<LogisticItemDTO> list, String str, long j) {
        return new LogisticLineDTO(list, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogisticLineDTO)) {
            return false;
        }
        LogisticLineDTO logisticLineDTO = (LogisticLineDTO) obj;
        return Intrinsics.areEqual(this.logisticItems, logisticLineDTO.logisticItems) && Intrinsics.areEqual(this.jumpUrl, logisticLineDTO.jumpUrl) && this.type == logisticLineDTO.type;
    }

    public int hashCode() {
        List<LogisticItemDTO> list = this.logisticItems;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.type;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogisticLineDTO(logisticItems=");
        sb.append(this.logisticItems);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final List<LogisticItemDTO> getLogisticItems() {
        return this.logisticItems;
    }

    public final long getType() {
        return this.type;
    }

    public LogisticLineDTO() {
        this(null, null, 0L);
    }

    public LogisticLineDTO(List<LogisticItemDTO> list, String str, long j) {
        this.logisticItems = list;
        this.jumpUrl = str;
        this.type = j;
    }
}
