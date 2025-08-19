package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0iJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242090iJo {

    @SerializedName("enable_rou_tessa")
    public final boolean LIZ;

    @SerializedName("enable_hy_tessa")
    public final boolean LIZIZ;

    @SerializedName("enable_local_disk_tessa")
    public final boolean LIZJ;

    @SerializedName("local_disk_write_interval")
    public final long LIZLLL;

    @SerializedName("tessa_report_interval")
    public final long LJ;

    @SerializedName("perf_sample")
    public final int LJFF;

    @SerializedName("url_valid_schemes")
    public final Set<String> LJI;

    @SerializedName("disk_threshold_limit")
    public final long LJII;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1242090iJo) {
            return CheckNpe.checkEqual(((C1242090iJo) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouterTessaSettings:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZIZ() {
        return this.LJII;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LJ;
    }

    public final Set<String> LJIIIZ() {
        return this.LJI;
    }

    public final boolean LIZ() {
        if (!this.LIZIZ && !this.LIZ) {
            return false;
        }
        return true;
    }

    public C1242090iJo() {
        this(false, false, true, 300L, 300L, 1000, SetsKt__SetsKt.setOf((Object[]) new String[]{"sslocal://", "aweme://", "snssdk", "dypay", "http", "lynx://", "bullet://", "byteio://", "arena://", "precise://", "livetest-https://"}), 50L);
    }

    public C1242090iJo(boolean z, boolean z2, boolean z3, long j, long j2, int i, Set<String> set, long j3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = i;
        this.LJI = set;
        this.LJII = j3;
    }
}
