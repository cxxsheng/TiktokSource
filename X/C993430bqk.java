package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993430bqk {
    public transient long LIZ;
    public transient long LIZIZ;

    @SerializedName("duration")
    public long LIZJ;

    @SerializedName("id")
    public String LIZLLL;

    @SerializedName("type")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C993430bqk)) {
            return false;
        }
        C993430bqk c993430bqk = (C993430bqk) obj;
        return this.LIZ == c993430bqk.LIZ && this.LIZIZ == c993430bqk.LIZIZ && this.LIZJ == c993430bqk.LIZJ && Intrinsics.areEqual(this.LIZLLL, c993430bqk.LIZLLL) && Intrinsics.areEqual(this.LJ, c993430bqk.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        long j3 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceBean(start=");
        sb.append(this.LIZ);
        sb.append(", end=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", id=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public C993430bqk() {
        this(0L, 0L, 0L, null, null);
    }

    public final void LIZIZ(long j) {
        this.LIZJ = j;
    }

    public final void LIZJ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZLLL(String str) {
        this.LJ = str;
    }

    public C993430bqk(long j, long j2, long j3, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
