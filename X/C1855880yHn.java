package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855880yHn {

    @SerializedName("biz_err_code")
    public final int LIZ;

    @SerializedName("last_update_time")
    public final long LIZIZ;

    @SerializedName("task_list")
    public final List<C1855810yHg> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855880yHn)) {
            return false;
        }
        C1855880yHn c1855880yHn = (C1855880yHn) obj;
        return this.LIZ == c1855880yHn.LIZ && this.LIZIZ == c1855880yHn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1855880yHn.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<C1855810yHg> list = this.LIZJ;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveShareInfo(bizErrCode=");
        sb.append(this.LIZ);
        sb.append(", lastUpdateTime=");
        sb.append(this.LIZIZ);
        sb.append(", taskList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C1855810yHg> LIZJ() {
        return this.LIZJ;
    }

    public C1855880yHn() {
        this(-1, 0L, null);
    }

    public static C1855880yHn LIZ(C1855880yHn c1855880yHn, List list) {
        return new C1855880yHn(c1855880yHn.LIZ, c1855880yHn.LIZIZ, list);
    }

    public C1855880yHn(int i, long j, List<C1855810yHg> list) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = list;
    }
}
