package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FF6, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FF6 {

    @SerializedName("start_time")
    public long LIZ;

    @SerializedName("end_time")
    public long LIZIZ;

    @SerializedName("badge_text")
    public String LIZJ;

    @SerializedName("badge_type")
    public int LIZLLL;

    @SerializedName("version")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FF6)) {
            return false;
        }
        C1FF6 c1ff6 = (C1FF6) obj;
        return this.LIZ == c1ff6.LIZ && this.LIZIZ == c1ff6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1ff6.LIZJ) && this.LIZLLL == c1ff6.LIZLLL && this.LJ == c1ff6.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        return ((((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadTabRedPointConfig(startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(", badgeText=");
        sb.append(this.LIZJ);
        sb.append(", badgeType=");
        sb.append(this.LIZLLL);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C1FF6() {
        this(0L, 0L, null, 0, 0);
    }

    public C1FF6(long j, long j2, String str, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
