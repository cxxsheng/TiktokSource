package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0fef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139700fef {

    @SerializedName("actions")
    public final List<String> LIZ;

    @SerializedName("timer_rules")
    public final Map<String, List<String>> LIZIZ;

    @SerializedName("target_ts")
    public final int LIZJ;

    @SerializedName("acked_ts")
    public int LIZLLL;

    @SerializedName("expire_at")
    public final long LJ;

    @SerializedName("report_interval_ts")
    public final int LJFF;

    @SerializedName("millstones_ts")
    public final List<Integer> LJI;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1139700fef) {
            return CheckNpe.checkEqual(((C1139700fef) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimerConfig:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final List<Integer> LIZLLL() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final Map<String, List<String>> LJII() {
        return this.LIZIZ;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZLLL = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1139700fef(List<String> list, Map<String, ? extends List<String>> map, int i, int i2, long j, int i3, List<Integer> list2) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = j;
        this.LJFF = i3;
        this.LJI = list2;
    }
}
