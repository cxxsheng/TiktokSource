package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235220i8j {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("pkg_version")
    public Long LIZIZ;

    @SerializedName("use_builtin")
    public Integer LIZJ;

    @SerializedName("pkg_resolve_cost")
    public Long LIZLLL;

    @SerializedName("pkg_io_cost")
    public Long LJ;

    @SerializedName("total_cost")
    public Long LJFF;

    @SerializedName("error_msg")
    public String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235220i8j) {
            return CheckNpe.checkEqual(((C1235220i8j) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InitialPerEvent:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1235220i8j() {
        this("initial_load", null, null, null, null, null, null);
    }

    public final void LIZIZ(String str) {
        this.LJI = str;
    }

    public final void LIZJ(Long l) {
        this.LJ = l;
    }

    public final void LIZLLL(Long l) {
        this.LIZLLL = l;
    }

    public final void LJ(Long l) {
        this.LIZIZ = l;
    }

    public final void LJFF(Long l) {
        this.LJFF = l;
    }

    public final void LJI(Integer num) {
        this.LIZJ = num;
    }

    public C1235220i8j(String str, Long l, Integer num, Long l2, Long l3, Long l4, String str2) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = num;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
        this.LJI = str2;
    }
}
