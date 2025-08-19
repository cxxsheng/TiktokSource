package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i9A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235490i9A {

    @SerializedName("checkin_cost")
    public final long LIZ;

    @SerializedName("checkin_policy_cost")
    public final long LIZIZ;

    @SerializedName("checkin_ruler_total_cost")
    public final long LIZJ;

    @SerializedName("checkout_cost")
    public final long LIZLLL;

    @SerializedName("checkout_policy_cost")
    public final long LJ;

    @SerializedName("checkout_ruler_total_cost")
    public final long LJFF;

    @SerializedName("total_cost")
    public final long LJI;

    @SerializedName("traffic_type")
    public final String LJII;

    @SerializedName("from_external_biz")
    public final String LJIIIIZZ;

    @SerializedName("route_host")
    public final String LJIIIZ;

    @SerializedName("route_path")
    public final String LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235490i9A) {
            return CheckNpe.checkEqual(((C1235490i9A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerfEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public C1235490i9A(long j, long j2, long j3, long j4, long j5, long j6, long j7, String str, String str2, String str3, String str4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = j7;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
    }
}
