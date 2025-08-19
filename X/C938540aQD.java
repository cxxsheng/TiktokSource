package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938540aQD {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_finish")
    public boolean LIZIZ;

    @SerializedName("replace_type")
    public int LIZJ;

    @SerializedName("reflow_replaced_item")
    public boolean LIZLLL;

    @SerializedName("enable_interval")
    public boolean LJ;

    @SerializedName("enable_stream_check")
    public boolean LJFF;

    @SerializedName("min_api_request_interval")
    public int LJI;

    @SerializedName("min_expired_interval")
    public int LJII;

    @SerializedName("reload_under_min_interval")
    public boolean LJIIIIZZ;

    @SerializedName("api_request_item_count")
    public int LJIIIZ;

    @SerializedName("all_finish_data_from_cache")
    public boolean LJIIJ;

    @SerializedName("provide_all_data_to_single_replace")
    public boolean LJIIJJI;

    @SerializedName("reload_after_checking_status_non_Live")
    public boolean LJIIL;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C938540aQD) {
            return CheckNpe.checkEqual(((C938540aQD) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveCachePoolConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LJIIJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final boolean LJII() {
        return this.LJIIJJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LJIIL;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LIZJ;
    }

    public final int LJIIL() {
        return this.LJIIIZ;
    }

    public C938540aQD() {
        this(false, false, 1, false, false, false, 5, 30, false, 10, false, false, false);
    }

    public C938540aQD(boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, int i2, int i3, boolean z6, int i4, boolean z7, boolean z8, boolean z9) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = i4;
        this.LJIIJ = z7;
        this.LJIIJJI = z8;
        this.LJIIL = z9;
    }
}
