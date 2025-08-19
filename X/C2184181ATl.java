package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ATl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184181ATl {

    @SerializedName("activity_id")
    public final String LIZ;

    @SerializedName("background_image_url")
    public final String LIZIZ;

    @SerializedName("title_image_url")
    public final String LIZJ;

    @SerializedName("schema_url")
    public final String LIZLLL;

    @SerializedName("multi_schema")
    public final String LJ;

    @SerializedName("start_time")
    public final long LJFF;

    @SerializedName("end_time")
    public final long LJI;

    @SerializedName("tab_text")
    public final String LJII;

    @SerializedName("show_red_point")
    public final boolean LJIIIIZZ;

    @SerializedName("disable_pull")
    public final boolean LJIIIZ;

    @SerializedName("token")
    public final String LJIIJ;
    public int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2184181ATl)) {
            return false;
        }
        C2184181ATl c2184181ATl = (C2184181ATl) obj;
        return Intrinsics.areEqual(this.LIZ, c2184181ATl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2184181ATl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2184181ATl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2184181ATl.LIZLLL) && Intrinsics.areEqual(this.LJ, c2184181ATl.LJ) && this.LJFF == c2184181ATl.LJFF && this.LJI == c2184181ATl.LJI && Intrinsics.areEqual(this.LJII, c2184181ATl.LJII) && this.LJIIIIZZ == c2184181ATl.LJIIIIZZ && this.LJIIIZ == c2184181ATl.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2184181ATl.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        return ((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return O.C("MesEntraSetting(activityId=", this.LIZ, ", bgImgUrl=", this.LIZIZ, ", titleImgUrl=", this.LIZJ, ", schemaUrl=", this.LIZLLL, ", multiSchema=", this.LJ, ", startTime=", Long.valueOf(this.LJFF), ", endTime=", Long.valueOf(this.LJI), ", tabText=", this.LJII, ", showRedPoint=", Boolean.valueOf(this.LJIIIIZZ), ", disablePull=", Boolean.valueOf(this.LJIIIZ), ", token=", this.LJIIJ, ')');
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJIIIZ;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final long LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    public C2184181ATl(String activityId, String bgImgUrl, String titleImgUrl, String schemaUrl, String str, long j, long j2, String tabText, boolean z, boolean z2, String token) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(bgImgUrl, "bgImgUrl");
        Intrinsics.checkNotNullParameter(titleImgUrl, "titleImgUrl");
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        Intrinsics.checkNotNullParameter(tabText, "tabText");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = activityId;
        this.LIZIZ = bgImgUrl;
        this.LIZJ = titleImgUrl;
        this.LIZLLL = schemaUrl;
        this.LJ = str;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = tabText;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = token;
        this.LJIIJJI = 1;
    }
}
