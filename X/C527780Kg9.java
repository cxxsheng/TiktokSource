package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527780Kg9 {

    @SerializedName(alternate = {"owner_id"}, value = "o")
    public long LIZ;

    @SerializedName(alternate = {"id"}, value = "i")
    public final long LIZIZ;

    @SerializedName("status")
    public int LIZJ;

    @SerializedName(alternate = {"count"}, value = "c")
    public int LIZLLL;

    @SerializedName(alternate = {"version"}, value = "v")
    public int LJ;

    @SerializedName("gv")
    public final long LJFF;

    @SerializedName("du")
    public final long LJI;

    @SerializedName("ci")
    public final String LJII;
    public long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527780Kg9)) {
            return false;
        }
        C527780Kg9 c527780Kg9 = (C527780Kg9) obj;
        return this.LIZ == c527780Kg9.LIZ && this.LIZIZ == c527780Kg9.LIZIZ && this.LIZJ == c527780Kg9.LIZJ && this.LIZLLL == c527780Kg9.LIZLLL && this.LJ == c527780Kg9.LJ && this.LJFF == c527780Kg9.LJFF && this.LJI == c527780Kg9.LJI && Intrinsics.areEqual(this.LJII, c527780Kg9.LJII) && this.LJIIIIZZ == c527780Kg9.LJIIIIZZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j3 = this.LJFF;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJI;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str = this.LJII;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j5 = this.LJIIIIZZ;
        return ((i4 + iHashCode) * 31) + ((int) ((j5 >>> 32) ^ j5));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPFPMsgInfo(batchOwnerId=");
        sb.append(this.LIZ);
        sb.append(", batchId=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", count=");
        sb.append(this.LIZLLL);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append(", globalVersion=");
        sb.append(this.LJFF);
        sb.append(", dropUser=");
        sb.append(this.LJI);
        sb.append(", clientId=");
        sb.append(this.LJII);
        sb.append(", timeStamp=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public C527780Kg9() {
        this(-1L, 0L, 0, -1, -1, 0L, -1L, null, -1L);
    }

    public final void LJII(int i) {
        this.LIZLLL = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZJ = i;
    }

    public final void LJIIIZ(int i) {
        this.LJ = i;
    }

    public C527780Kg9(long j, long j2, int i, int i2, int i3, long j3, long j4, String str, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = j3;
        this.LJI = j4;
        this.LJII = str;
        this.LJIIIIZZ = j5;
    }
}
