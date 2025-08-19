package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Tl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760120Tl1 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_time")
    public final long LIZIZ;

    @SerializedName("new_video_cover_delay_recommend_cover_seconds")
    public final long LIZJ;

    @SerializedName("new_video_cover_delay_recommend_cover_video_duration")
    public final long LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C760120Tl1) {
            return CheckNpe.checkEqual(((C760120Tl1) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendCoverAfterPrePublishConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public C760120Tl1() {
        this(false, 1000L, 60000L, 8000L);
    }

    public C760120Tl1(boolean z) {
        this(z, 1000L, 60000L, 8000L);
    }

    public C760120Tl1(boolean z, long j) {
        this(z, j, 60000L, 8000L);
    }

    public C760120Tl1(boolean z, long j, long j2) {
        this(z, j, j2, 8000L);
    }

    public C760120Tl1(boolean z, long j, long j2, long j3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
