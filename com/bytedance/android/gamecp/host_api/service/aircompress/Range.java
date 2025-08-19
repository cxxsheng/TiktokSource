package com.bytedance.android.gamecp.host_api.service.aircompress;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Range {
    public final long length;
    public final long offset;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.offset), Long.valueOf(this.length)};
    }

    public final Range copy(long j, long j2) {
        return new Range(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Range) {
            return CheckNpe.checkEqual(((Range) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Range:%s,%s", getObjects());
    }

    public final long getLength() {
        return this.length;
    }

    public final long getOffset() {
        return this.offset;
    }

    public Range() {
        this(0L, 0L);
    }

    public Range(long j, long j2) {
        this.offset = j;
        this.length = j2;
    }
}
