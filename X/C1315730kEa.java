package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315730kEa {

    @SerializedName("current_episode")
    public long LIZ;

    @SerializedName("total_episodes")
    public int LIZIZ;

    @SerializedName("record_episode")
    public int LIZJ;

    @SerializedName("progress")
    public long LIZLLL;

    @SerializedName("play_times")
    public long LJ;

    @SerializedName("record_episode_id")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1315730kEa)) {
            return false;
        }
        C1315730kEa c1315730kEa = (C1315730kEa) obj;
        return this.LIZ == c1315730kEa.LIZ && this.LIZIZ == c1315730kEa.LIZIZ && this.LIZJ == c1315730kEa.LIZJ && this.LIZLLL == c1315730kEa.LIZLLL && this.LJ == c1315730kEa.LJ && Intrinsics.areEqual(this.LJFF, c1315730kEa.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        long j2 = this.LIZLLL;
        long j3 = this.LJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str = this.LJFF;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinorAlbumStatusStruct(currentEpisode=");
        sb.append(this.LIZ);
        sb.append(", totalEpisodes=");
        sb.append(this.LIZIZ);
        sb.append(", recordEpisode=");
        sb.append(this.LIZJ);
        sb.append(", progress=");
        sb.append(this.LIZLLL);
        sb.append(", playTimes=");
        sb.append(this.LJ);
        sb.append(", recordEpisodeId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1315730kEa() {
        this(0L, 0, 0, 0L, 0L, null);
    }

    public final void LJFF(long j) {
        this.LIZLLL = j;
    }

    public final void LJI(int i) {
        this.LIZJ = i;
    }

    public final void LJII(String str) {
        this.LJFF = str;
    }

    public C1315730kEa(long j, int i, int i2, long j2, long j3, String str) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = str;
    }
}
