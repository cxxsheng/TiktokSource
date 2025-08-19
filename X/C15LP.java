package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15LP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15LP {

    @SerializedName("from_app_id)")
    public String LIZ;

    @SerializedName("source")
    public String LIZIZ;

    @SerializedName("need_upload_task")
    public Boolean LIZJ;

    @SerializedName("landing_schema")
    public String LIZLLL;

    @SerializedName("task_params")
    public String LJ;

    @SerializedName("target_uid")
    public String LJFF;

    @SerializedName("from")
    public String LJI;

    @SerializedName("guide_time")
    public Long LJII;

    @SerializedName("log_extra")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15LP)) {
            return false;
        }
        C15LP c15lp = (C15LP) obj;
        return Intrinsics.areEqual(this.LIZ, c15lp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15lp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15lp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15lp.LIZLLL) && Intrinsics.areEqual(this.LJ, c15lp.LJ) && Intrinsics.areEqual(this.LJFF, c15lp.LJFF) && Intrinsics.areEqual(this.LJI, c15lp.LJI) && Intrinsics.areEqual(this.LJII, c15lp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c15lp.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.LJII;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideMayaData(fromAppId=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", needReport=");
        sb.append(this.LIZJ);
        sb.append(", landingScheme=");
        sb.append(this.LIZLLL);
        sb.append(", taskParam=");
        sb.append(this.LJ);
        sb.append(", targetUID=");
        sb.append(this.LJFF);
        sb.append(", from=");
        sb.append(this.LJI);
        sb.append(", time=");
        sb.append(this.LJII);
        sb.append(", logExtra=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJ;
    }

    public C15LP() {
        this("1128", "", Boolean.FALSE, "", "", "", "", 0L, "");
    }

    public C15LP(String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, Long l, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = l;
        this.LJIIIIZZ = str7;
    }
}
