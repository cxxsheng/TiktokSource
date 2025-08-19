package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cA4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005410cA4 {

    @SerializedName("polling_task_id")
    public String LIZ;

    @SerializedName("polling_interval")
    public long LIZIZ;

    @SerializedName("polling_count")
    public Integer LIZJ;

    @SerializedName("run_in_background")
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1005410cA4)) {
            return false;
        }
        C1005410cA4 c1005410cA4 = (C1005410cA4) obj;
        return Intrinsics.areEqual(this.LIZ, c1005410cA4.LIZ) && this.LIZIZ == c1005410cA4.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1005410cA4.LIZJ) && this.LIZLLL == c1005410cA4.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZJ;
        return ((i + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PollingTaskConfig(taskId=");
        sb.append(this.LIZ);
        sb.append(", pollingInterval=");
        sb.append(this.LIZIZ);
        sb.append(", pollingCount=");
        sb.append(this.LIZJ);
        sb.append(", runInBackground=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1005410cA4() {
        this("", 0L, null, true);
    }

    public final void LJ(long j) {
        this.LIZIZ = j;
    }

    public C1005410cA4(String taskId, long j, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ = taskId;
        this.LIZIZ = j;
        this.LIZJ = num;
        this.LIZLLL = z;
    }
}
