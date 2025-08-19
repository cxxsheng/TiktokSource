package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oL7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473540oL7 {

    @SerializedName("show_duration")
    public final long LIZ;

    @SerializedName("show_interval")
    public final long LIZIZ;

    @SerializedName("show_count")
    public final long LIZJ;

    @SerializedName("cache_clean_interval")
    public final long LIZLLL;

    @SerializedName("auto_show_interval")
    public final long LJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1473540oL7) {
            return CheckNpe.checkEqual(((C1473540oL7) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformHighIntentionFrequencyControl:%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public final long LJFF() {
        return this.LIZIZ;
    }

    public C1473540oL7() {
        this(0L, 0L, 0L, 0L, 0L);
    }

    public C1473540oL7(long j, long j2, long j3, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
    }
}
