package com.bytedance.android.bst.impl.results;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes47.dex */
public final class ExposureComputeResult {
    public long createTime;
    public float exposurePercent;
    public boolean isAvailable;
    public boolean isCovered;
    public boolean isVisible;
    public long key;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.key), Boolean.valueOf(this.isAvailable), Long.valueOf(this.createTime), Boolean.valueOf(this.isVisible), Boolean.valueOf(this.isCovered), Float.valueOf(this.exposurePercent)};
    }

    public final ExposureComputeResult copy(long j, boolean z, long j2, boolean z2, boolean z3, float f) {
        return new ExposureComputeResult(j, z, j2, z2, z3, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExposureComputeResult) {
            return CheckNpe.checkEqual(((ExposureComputeResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ExposureComputeResult:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final float getExposurePercent() {
        return this.exposurePercent;
    }

    public final long getKey() {
        return this.key;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isCovered() {
        return this.isCovered;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    public final void setCovered(boolean z) {
        this.isCovered = z;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setExposurePercent(float f) {
        this.exposurePercent = f;
    }

    public final void setKey(long j) {
        this.key = j;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }

    public ExposureComputeResult(long j, boolean z, long j2, boolean z2, boolean z3, float f) {
        this.key = j;
        this.isAvailable = z;
        this.createTime = j2;
        this.isVisible = z2;
        this.isCovered = z3;
        this.exposurePercent = f;
    }
}
