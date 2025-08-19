package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103920eix {

    @SerializedName("campaign_task_tag")
    public final String LIZ;

    @SerializedName("campaign_task_type")
    public final String LIZIZ;

    @SerializedName("campaign_scene")
    public final String LIZJ;

    @SerializedName("campaign_action")
    public final String LIZLLL;

    @SerializedName("action_token")
    public final String LJ;

    @SerializedName("campaign_task_id")
    public final String LJFF;

    @SerializedName("activity_id")
    public final String LJI;

    @SerializedName("campaign_extra")
    public Object LJII;

    @SerializedName("campaign_task_origin_schema")
    public String LJIIIIZZ;

    @SerializedName("campaign_base_task_type")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103920eix)) {
            return false;
        }
        C1103920eix c1103920eix = (C1103920eix) obj;
        return Intrinsics.areEqual(this.LIZ, c1103920eix.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103920eix.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103920eix.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1103920eix.LIZLLL) && Intrinsics.areEqual(this.LJ, c1103920eix.LJ) && Intrinsics.areEqual(this.LJFF, c1103920eix.LJFF) && Intrinsics.areEqual(this.LJI, c1103920eix.LJI) && Intrinsics.areEqual(this.LJII, c1103920eix.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1103920eix.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1103920eix.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Object obj = this.LJII;
        int iHashCode8 = (iHashCode7 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskBean(taskTag=");
        sb.append(this.LIZ);
        sb.append(", taskType=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", action=");
        sb.append(this.LIZLLL);
        sb.append(", actionToken=");
        sb.append(this.LJ);
        sb.append(", taskId=");
        sb.append(this.LJFF);
        sb.append(", activityId=");
        sb.append(this.LJI);
        sb.append(", taskParams=");
        sb.append(this.LJII);
        sb.append(", originSchema=");
        sb.append(this.LJIIIIZZ);
        sb.append(", baseTaskType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final Object LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LIZ;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public C1103920eix() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIJ(C1103550eiM c1103550eiM) {
        this.LJII = c1103550eiM;
    }

    public static C1103920eix LIZ(C1103920eix c1103920eix) {
        String str = c1103920eix.LIZ;
        String str2 = c1103920eix.LIZIZ;
        String str3 = c1103920eix.LIZJ;
        String str4 = c1103920eix.LIZLLL;
        String str5 = c1103920eix.LJ;
        String str6 = c1103920eix.LJFF;
        String str7 = c1103920eix.LJI;
        Object obj = c1103920eix.LJII;
        String str8 = c1103920eix.LJIIIIZZ;
        String str9 = c1103920eix.LJIIIZ;
        c1103920eix.getClass();
        return new C1103920eix(str, str2, str3, str4, str5, str6, str7, obj, str8, str9);
    }

    public C1103920eix(String str, String str2, String str3, String str4, String str5, String str6, String str7, Object obj, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = obj;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
    }
}
