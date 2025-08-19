package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.150E, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C150E {

    @SerializedName("cz_activity_name")
    public final String LIZ;

    @SerializedName("cz_scene")
    public final String LIZIZ;

    @SerializedName("task_id")
    public final Integer LIZJ;

    @SerializedName("cz_task_id")
    public final Integer LIZLLL;

    @SerializedName("task_scene")
    public final String LJ;

    @SerializedName("can_award_popup")
    public final boolean LJFF;

    @SerializedName("can_activation_popup")
    public final boolean LJI;

    @SerializedName("task_type")
    public final String LJII;

    @SerializedName("strategy_task_info")
    public final String LJIIIIZZ;

    @SerializedName("acquisition_finish_optimization")
    public final C961450b1A LJIIIZ;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C150E) {
            return CheckNpe.checkEqual(((C150E) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CrossZoneExtra:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final C961450b1A LIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJIIIIZZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LJII;
    }

    public C150E(String str, String str2, Integer num, Integer num2, String str3, boolean z, boolean z2, String str4, String str5, C961450b1A c961450b1A) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = str3;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = c961450b1A;
    }
}
