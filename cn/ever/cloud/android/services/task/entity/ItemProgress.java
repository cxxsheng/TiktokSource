package cn.ever.cloud.android.services.task.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class ItemProgress {
    public final long doneBytes;
    public final long totalBytes;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.totalBytes), Long.valueOf(this.doneBytes)};
    }

    public final ItemProgress copy(long j, long j2) {
        return new ItemProgress(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ItemProgress) {
            return CheckNpe.checkEqual(((ItemProgress) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ItemProgress:%s,%s", getObjects());
    }

    public final long getDoneBytes() {
        return this.doneBytes;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public ItemProgress(long j, long j2) {
        this.totalBytes = j;
        this.doneBytes = j2;
    }
}
