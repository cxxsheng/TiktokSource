package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vf3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807380Vf3 {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("priority")
    public final int LIZIZ;

    @SerializedName("display_interval")
    public final long LIZJ;

    @SerializedName("display_total_times")
    public final int LIZLLL;

    @SerializedName("display_auto_exit_interval")
    public final long LJ;

    @SerializedName("display_msg_config")
    public final List<C807540VfJ> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C807380Vf3)) {
            return false;
        }
        C807380Vf3 c807380Vf3 = (C807380Vf3) obj;
        return Intrinsics.areEqual(this.LIZ, c807380Vf3.LIZ) && this.LIZIZ == c807380Vf3.LIZIZ && this.LIZJ == c807380Vf3.LIZJ && this.LIZLLL == c807380Vf3.LIZLLL && this.LJ == c807380Vf3.LJ && Intrinsics.areEqual(this.LJFF, c807380Vf3.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<C807540VfJ> list = this.LJFF;
        return i2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedDotTask(taskId=");
        sb.append(this.LIZ);
        sb.append(", priority=");
        sb.append(this.LIZIZ);
        sb.append(", redDotInterval=");
        sb.append(this.LIZJ);
        sb.append(", redDotMaxTimes=");
        sb.append(this.LIZLLL);
        sb.append(", redDotAutoExitInterval=");
        sb.append(this.LJ);
        sb.append(", displayRedDotConfigList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C807540VfJ> LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C807380Vf3() {
        this("", 0, 0L, 0, 0L, null);
    }

    public C807380Vf3(String str, int i, long j, int i2, long j2, List<C807540VfJ> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = i2;
        this.LJ = j2;
        this.LJFF = list;
    }
}
