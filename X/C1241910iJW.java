package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241910iJW {

    @SerializedName("enable_pns_referer")
    public final boolean LIZ;

    @SerializedName("enable_log_detector")
    public final boolean LIZIZ;

    @SerializedName("enable_router_url_detector")
    public final boolean LIZJ;

    @SerializedName("enable_router_url_extracter")
    public final boolean LIZLLL;

    @SerializedName("sync_url_log_cleanup_interval")
    public final long LJ;

    @SerializedName("async_url_log_cleanup_interval")
    public final long LJFF;

    @SerializedName("pns_refer_mock")
    public final boolean LJI;

    @SerializedName("pns_refer_key")
    public final String LJII;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1241910iJW) {
            return CheckNpe.checkEqual(((C1241910iJW) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecUrlRelatedSettings:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final long LJIIIIZZ() {
        return this.LJ;
    }

    public C1241910iJW() {
        this(false, false, false, false, 60L, 60L, false, "x-pns-refer");
    }

    public final boolean LIZ() {
        if (!this.LIZ && !this.LIZIZ) {
            return false;
        }
        return true;
    }

    public C1241910iJW(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, boolean z5, String str) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = z5;
        this.LJII = str;
    }
}
