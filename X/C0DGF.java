package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DGF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGF {

    @SerializedName("end_time")
    public final long LIZ;

    @SerializedName("server_time")
    public final long LIZIZ;

    @SerializedName("prefix")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DGF)) {
            return false;
        }
        C0DGF c0dgf = (C0DGF) obj;
        return this.LIZ == c0dgf.LIZ && this.LIZIZ == c0dgf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0dgf.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GirdleCountDown(endTime=");
        sb.append(this.LIZ);
        sb.append(", serverTime=");
        sb.append(this.LIZIZ);
        sb.append(", prefix=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C0DGF() {
        this(0L, 0L, null);
    }

    public C0DGF(long j, long j2, String str) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
    }
}
