package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104860ekT {

    @SerializedName("relative_time")
    public final long LIZ;

    @SerializedName("absolute_time")
    public final long LIZIZ;

    @SerializedName("first_start_time")
    public Long LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1104860ekT() {
        long j = 0;
        this(j, j, null, 7, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104860ekT)) {
            return false;
        }
        C1104860ekT c1104860ekT = (C1104860ekT) obj;
        return this.LIZ == c1104860ekT.LIZ && this.LIZIZ == c1104860ekT.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1104860ekT.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Long l = this.LIZJ;
        return i2 + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpiredTimeInfo(relativeTime=");
        sb.append(this.LIZ);
        sb.append(", absoluteTime=");
        sb.append(this.LIZIZ);
        sb.append(", firstStartTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(Long l) {
        this.LIZJ = l;
    }

    public C1104860ekT(long j, long j2, Long l) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = l;
    }

    public /* synthetic */ C1104860ekT(long j, long j2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) == 0 ? j2 : 0L, (i & 4) != 0 ? null : l);
    }
}
