package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0AEG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AEG extends AbstractC650230PVq {

    @SerializedName("song_id")
    public final long LIZ;

    @SerializedName("hot")
    public final long LIZIZ;

    @SerializedName("hot_level")
    public final int LIZJ;

    @SerializedName("user_id")
    public final long LIZLLL;

    @SerializedName("hot_status")
    public final int LJ;

    @SerializedName("level2_threshold")
    public final long LJFF;

    @SerializedName("level3_threshold")
    public final long LJI;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AEG) {
            return CheckNpe.checkEqual(((C0AEG) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvSingHotSeiModel:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public C0AEG() {
        this(0L, -1L, 0, 0L, 0, 0L, 0L);
    }

    public C0AEG(long j, long j2, int i, long j3, int i2, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = j3;
        this.LJ = i2;
        this.LJFF = j4;
        this.LJI = j5;
    }
}
