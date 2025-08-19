package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0j7P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272840j7P {

    @SerializedName("min_big_jank_time")
    public final long LIZ;

    @SerializedName("dump_stack_interval")
    public final long LIZIZ;

    @SerializedName("sample_big_jank_interval")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1272840j7P) {
            return CheckNpe.checkEqual(((C1272840j7P) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BigJankMonitorConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C1272840j7P() {
        this(300L, 30L, 5000L);
    }

    public C1272840j7P(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
