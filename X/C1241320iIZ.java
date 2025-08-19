package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241320iIZ {

    @SerializedName("blocked")
    public int LIZ;

    @SerializedName("hit_cache")
    public int LIZIZ;

    @SerializedName("pkg_version")
    public Long LIZJ;

    @SerializedName("use_builtin")
    public int LIZLLL;

    @SerializedName("refer")
    public String LJ;

    @SerializedName("url")
    public String LJFF;

    @SerializedName("link")
    public String LJI;

    @SerializedName("bizScene")
    public String LJII;

    @SerializedName("fallback")
    public int LJIIIIZZ;

    @SerializedName("fallback_reason")
    public String LJIIIZ;

    @SerializedName("duration")
    public Long LJIIJ;

    @SerializedName("intercept_reason")
    public String LJIIJJI;

    @SerializedName("match_key")
    public String LJIIL;

    @SerializedName("hit_warnings")
    public String LJIILIIL;

    @SerializedName("intercept_detail_reason")
    public String LJIILJJIL;

    @SerializedName("sync_loaded_type")
    public int LJIILL;

    @SerializedName("engine_type")
    public String LJIILLIIL;

    @SerializedName("search_strategy_perf")
    public Long LJIIZILJ;

    @SerializedName("match_rule_perf")
    public Long LJIJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, this.LJII, Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, Integer.valueOf(this.LJIILL), this.LJIILLIIL, this.LJIIZILJ, this.LJIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1241320iIZ) {
            return CheckNpe.checkEqual(((C1241320iIZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScannerLog:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1241320iIZ() {
        this(0, 0, null, 0, null, null, null, null, 0, null, null, null, null, null, null, 0, null, 0L, 0L);
    }

    public C1241320iIZ(int i, int i2, Long l, int i3, String str, String str2, String str3, String str4, int i4, String str5, Long l2, String str6, String str7, String str8, String str9, int i5, String str10, Long l3, Long l4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = l;
        this.LIZLLL = i3;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = str5;
        this.LJIIJ = l2;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = str8;
        this.LJIILJJIL = str9;
        this.LJIILL = i5;
        this.LJIILLIIL = str10;
        this.LJIIZILJ = l3;
        this.LJIJ = l4;
    }
}
