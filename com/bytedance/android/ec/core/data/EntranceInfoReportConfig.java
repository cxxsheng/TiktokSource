package com.bytedance.android.ec.core.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EntranceInfoReportConfig implements Serializable {

    @SerializedName("enable")
    public final Boolean enable;

    @SerializedName("report_count")
    public int reportCount;

    public final EntranceInfoReportConfig copy(int i, Boolean bool) {
        return new EntranceInfoReportConfig(i, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceInfoReportConfig)) {
            return false;
        }
        EntranceInfoReportConfig entranceInfoReportConfig = (EntranceInfoReportConfig) obj;
        return this.reportCount == entranceInfoReportConfig.reportCount && Intrinsics.areEqual(this.enable, entranceInfoReportConfig.enable);
    }

    public int hashCode() {
        int i = this.reportCount * 31;
        Boolean bool = this.enable;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceInfoReportConfig(reportCount=");
        sb.append(this.reportCount);
        sb.append(", enable=");
        sb.append(this.enable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final int getReportCount() {
        return this.reportCount;
    }

    public EntranceInfoReportConfig() {
        this(5, Boolean.FALSE);
    }

    public final void setReportCount(int i) {
        this.reportCount = i;
    }

    public EntranceInfoReportConfig(int i, Boolean bool) {
        this.reportCount = i;
        this.enable = bool;
    }
}
