package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239060iEv {

    @SerializedName("pkg_version")
    public Long LIZ;

    @SerializedName("engine_type")
    public String LIZIZ;

    @SerializedName("load_type")
    public String LIZJ;

    @SerializedName("load_initial")
    public Long LIZLLL;

    @SerializedName("external_sub_file_io")
    public Long LJ;

    @SerializedName("internal_sub_file_io")
    public Long LJFF;

    @SerializedName("resolve_config_perf")
    public Long LJI;

    @SerializedName("err_msg")
    public String LJII;

    @SerializedName("use_builtin")
    public int LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1239060iEv) {
            return CheckNpe.checkEqual(((C1239060iEv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanPerfLog:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1239060iEv() {
        this(null, null, null, null, null, null, null, null, 0);
    }

    public C1239060iEv(Long l, String str, String str2, Long l2, Long l3, Long l4, Long l5, String str3, int i) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
        this.LJI = l5;
        this.LJII = str3;
        this.LJIIIIZZ = i;
    }
}
