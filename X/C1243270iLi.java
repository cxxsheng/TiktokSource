package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243270iLi {

    @SerializedName("encryption_path")
    public String LIZ;

    @SerializedName("encryption_host")
    public String LIZIZ;

    @SerializedName("transmission_link")
    public String LIZJ;

    @SerializedName("encryption_state")
    public long LIZLLL;

    @SerializedName("error_reason")
    public String LJ;

    @SerializedName("encryption_type")
    public String LJFF;

    @SerializedName("body_field_description")
    public String LJI;

    @SerializedName("body_encryption_cost_time")
    public long LJII;

    @SerializedName("encryption_error_code")
    public String LJIIIIZZ;

    @SerializedName("encryption_server_logid")
    public String LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, Long.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243270iLi) {
            return CheckNpe.checkEqual(((C1243270iLi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EncryptionReportModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1243270iLi() {
        this("", "", "", -1L, "", "", "", 0L, "", "");
    }

    public final void LIZIZ(long j) {
        this.LJII = j;
    }

    public final void LIZJ(String str) {
        this.LJI = str;
    }

    public final void LIZLLL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(String str) {
        this.LIZ = str;
    }

    public final void LJI(String str) {
        this.LJIIIZ = str;
    }

    public final void LJII(long j) {
        this.LIZLLL = j;
    }

    public final void LJIIIIZZ(String str) {
        this.LJFF = str;
    }

    public final void LJIIIZ(String str) {
        this.LJ = str;
    }

    public C1243270iLi(String str, String str2, String str3, long j, String str4, String str5, String str6, long j2, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = j2;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
    }
}
