package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iAA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236110iAA {

    @SerializedName("compose_type")
    public final String LIZ;

    @SerializedName("compose_name")
    public final String LIZIZ;

    @SerializedName("traffic_action")
    public final String LIZJ;

    @SerializedName("traffic_data_type")
    public final String LIZLLL;

    @SerializedName("traffic_url_scheme")
    public final String LJ;

    @SerializedName("traffic_url_host")
    public final String LJFF;

    @SerializedName("traffic_url_path")
    public final String LJI;

    @SerializedName("traffic_url_query_keys")
    public final String LJII;

    @SerializedName("traffic_url_query_infos")
    public String LJIIIIZZ;

    @SerializedName("traffic_bundle_keys")
    public final String LJIIIZ;

    @SerializedName("traffic_bundle_infos")
    public String LJIIJ;

    @SerializedName("from_calling_package")
    public final String LJIIJJI;

    @SerializedName("is_cold_start")
    public final int LJIIL;

    @SerializedName("is_from_push")
    public final int LJIILIIL;

    @SerializedName("is_in_background")
    public final int LJIILJJIL;

    @SerializedName("hit_features")
    public String LJIILL;

    @SerializedName("happens_time")
    public final long LJIILLIIL;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), this.LJIILL, Long.valueOf(this.LJIILLIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236110iAA) {
            return CheckNpe.checkEqual(((C1236110iAA) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final String LJIIJ() {
        return this.LJIIJJI;
    }

    public final String LJIIJJI() {
        return this.LJ;
    }

    public final int LJIIL() {
        return this.LJIIL;
    }

    public final void LJIILIIL(String str) {
        this.LJIILL = str;
    }

    public C1236110iAA(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, int i2, int i3, String str13, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = str11;
        this.LJIIJJI = str12;
        this.LJIIL = i;
        this.LJIILIIL = i2;
        this.LJIILJJIL = i3;
        this.LJIILL = str13;
        this.LJIILLIIL = j;
    }
}
