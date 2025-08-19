package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskProgress {
    public final Long bytesDone;
    public final Long bytesTotal;
    public final int itemDone;
    public final int itemFailed;
    public final int itemTotal;
    public final List<String> processList;

    private Object[] getObjects() {
        return new Object[]{this.processList, Integer.valueOf(this.itemFailed), Integer.valueOf(this.itemDone), Integer.valueOf(this.itemTotal), this.bytesDone, this.bytesTotal};
    }

    public final TaskProgress copy(List<String> processList, int i, int i2, int i3, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(processList, "processList");
        return new TaskProgress(processList, i, i2, i3, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaskProgress) {
            return CheckNpe.checkEqual(((TaskProgress) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TaskProgress:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Long getBytesDone() {
        return this.bytesDone;
    }

    public final Long getBytesTotal() {
        return this.bytesTotal;
    }

    public final int getItemDone() {
        return this.itemDone;
    }

    public final int getItemFailed() {
        return this.itemFailed;
    }

    public final int getItemTotal() {
        return this.itemTotal;
    }

    public final List<String> getProcessList() {
        return this.processList;
    }

    public TaskProgress(List<String> processList, int i, int i2, int i3, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(processList, "processList");
        this.processList = processList;
        this.itemFailed = i;
        this.itemDone = i2;
        this.itemTotal = i3;
        this.bytesDone = l;
        this.bytesTotal = l2;
    }
}
