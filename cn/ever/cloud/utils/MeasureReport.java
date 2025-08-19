package cn.ever.cloud.utils;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class MeasureReport {
    public final long durationMs;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.durationMs)};
    }

    public final MeasureReport copy(long j) {
        return new MeasureReport(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MeasureReport) {
            return CheckNpe.checkEqual(((MeasureReport) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MeasureReport:%s", getObjects());
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public MeasureReport(long j) {
        this.durationMs = j;
    }
}
