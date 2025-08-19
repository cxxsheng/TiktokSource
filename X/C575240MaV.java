package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575240MaV {

    @SerializedName("show_max_times")
    public int LIZ;

    @SerializedName("show_interval")
    public long LIZIZ;

    @SerializedName("id_black_list")
    public List<String> LIZJ;

    @SerializedName("self_show_interval")
    public long LIZLLL;

    @SerializedName("self_show_max_times")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C575240MaV)) {
            return false;
        }
        C575240MaV c575240MaV = (C575240MaV) obj;
        return this.LIZ == c575240MaV.LIZ && this.LIZIZ == c575240MaV.LIZIZ && Intrinsics.areEqual(this.LIZJ, c575240MaV.LIZJ) && this.LIZLLL == c575240MaV.LIZLLL && this.LJ == c575240MaV.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j2 = this.LIZLLL;
        return ((((i2 + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DressUpConfig(maxShowCount=");
        sb.append(this.LIZ);
        sb.append(", showInterval=");
        sb.append(this.LIZIZ);
        sb.append(", btnBlackList=");
        sb.append(this.LIZJ);
        sb.append(", selfShowInterval=");
        sb.append(this.LIZLLL);
        sb.append(", selfMaxShowCount=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public C575240MaV() {
        this(3, 86400L, null, 86400L, 3);
    }

    public C575240MaV(int i, long j, List<String> list, long j2, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = list;
        this.LIZLLL = j2;
        this.LJ = i2;
    }
}
