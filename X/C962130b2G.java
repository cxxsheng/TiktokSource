package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962130b2G {

    @SerializedName("video_monitor_interval")
    public final int LIZ;

    @SerializedName("random_sample_interval")
    public final int LIZIZ;

    @SerializedName("video_monitor_duration")
    public final long LIZJ;

    @SerializedName("downgrade_sample_rate")
    public final double LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962130b2G) {
            return CheckNpe.checkEqual(((C962130b2G) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final double LIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C962130b2G() {
        this(10, 300000, 5000L, 0.25d);
    }

    public C962130b2G(int i, int i2, long j, double d) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = d;
    }
}
