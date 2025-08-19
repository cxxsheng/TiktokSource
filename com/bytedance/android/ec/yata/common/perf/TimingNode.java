package com.bytedance.android.ec.yata.common.perf;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class TimingNode implements Serializable {

    @SerializedName("end")
    public Long end;

    @SerializedName("key")
    public final String key;

    @SerializedName("name")
    public final String name;

    @SerializedName("start")
    public final Long start;

    public final Object[] LIZ() {
        return new Object[]{this.key, this.name, this.start, this.end};
    }

    public final TimingNode copy(String str, String str2, Long l, Long l2) {
        return new TimingNode(str, str2, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TimingNode) {
            return CheckNpe.checkEqual(((TimingNode) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TimingNode:%s,%s,%s,%s", LIZ());
    }

    public final Long getEnd() {
        return this.end;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getStart() {
        return this.start;
    }

    public final Long getDuration() {
        Long l;
        if (this.start != null && (l = this.end) != null) {
            return Long.valueOf(l.longValue() - this.start.longValue());
        }
        return null;
    }

    public final void setEnd(Long l) {
        this.end = l;
    }

    public TimingNode(String str, String str2, Long l, Long l2) {
        this.key = str;
        this.name = str2;
        this.start = l;
        this.end = l2;
    }
}
