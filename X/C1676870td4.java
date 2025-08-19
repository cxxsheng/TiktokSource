package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0td4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676870td4 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("black_list")
    public List<String> LIZIZ;

    @SerializedName("time_out")
    public long LIZJ;

    @SerializedName("queue_interval")
    public long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1676870td4)) {
            return false;
        }
        C1676870td4 c1676870td4 = (C1676870td4) obj;
        return this.LIZ == c1676870td4.LIZ && Intrinsics.areEqual(this.LIZIZ, c1676870td4.LIZIZ) && this.LIZJ == c1676870td4.LIZJ && this.LIZLLL == c1676870td4.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", blackList=");
        sb.append(this.LIZIZ);
        sb.append(", timeOut=");
        sb.append(this.LIZJ);
        sb.append(", queueInterval=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C1676870td4() {
        this(false, null, 5000L, 500L);
    }

    public C1676870td4(boolean z, List<String> list, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
