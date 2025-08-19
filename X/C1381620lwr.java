package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381620lwr {

    @SerializedName("resource_id")
    public final String LIZ;

    @SerializedName("resource_url")
    public final List<String> LIZIZ;

    @SerializedName("particle_num")
    public final Integer LIZJ;

    @SerializedName("particle_size")
    public final List<Integer> LIZLLL;

    @SerializedName("particle_pro_delay")
    public final Integer LJ;

    @SerializedName("particle_fall_x")
    public final List<Integer> LJFF;

    @SerializedName("particle_fall_y")
    public final List<Double> LJI;

    @SerializedName("particle_fall_curve")
    public final List<Double> LJII;

    @SerializedName("particle_fall_speed")
    public final List<Integer> LJIIIIZZ;

    @SerializedName("particle_alpha")
    public final List<Double> LJIIIZ;

    @SerializedName("particle_alpha_start")
    public final Double LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1381620lwr)) {
            return false;
        }
        C1381620lwr c1381620lwr = (C1381620lwr) obj;
        return Intrinsics.areEqual(this.LIZ, c1381620lwr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1381620lwr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1381620lwr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1381620lwr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1381620lwr.LJ) && Intrinsics.areEqual(this.LJFF, c1381620lwr.LJFF) && Intrinsics.areEqual(this.LJI, c1381620lwr.LJI) && Intrinsics.areEqual(this.LJII, c1381620lwr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1381620lwr.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1381620lwr.LJIIIZ) && Intrinsics.areEqual((Object) this.LJIIJ, (Object) c1381620lwr.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Integer> list3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Double> list4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Double> list5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<Integer> list6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<Double> list7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list7 == null ? 0 : list7.hashCode())) * 31;
        Double d = this.LJIIJ;
        return iHashCode10 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "EmojiAnimate(resource_id=" + this.LIZ + ", resource_url=" + this.LIZIZ + ", particle_num=" + this.LIZJ + ", particle_size=" + this.LIZLLL + ", particle_pro_delay=" + this.LJ + ", particle_fall_x=" + this.LJFF + ", particle_fall_y=" + this.LJI + ", particle_fall_curve=" + this.LJII + ", particle_fall_speed=" + this.LJIIIIZZ + ", particle_alpha=" + this.LJIIIZ + ", particle_alpha_start=" + this.LJIIJ + ')';
    }

    public final List<Double> LIZ() {
        return this.LJIIIZ;
    }

    public final Double LIZIZ() {
        return this.LJIIJ;
    }

    public final List<Double> LIZJ() {
        return this.LJII;
    }

    public final List<Integer> LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final List<Integer> LJ() {
        return this.LJFF;
    }

    public final List<Double> LJFF() {
        return this.LJI;
    }

    public final Integer LJI() {
        return this.LIZJ;
    }

    public final List<Integer> LJII() {
        return this.LIZLLL;
    }

    public C1381620lwr() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1381620lwr(String str, List<String> list, Integer num, List<Integer> list2, Integer num2, List<Integer> list3, List<Double> list4, List<Double> list5, List<Integer> list6, List<Double> list7, Double d) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = num;
        this.LIZLLL = list2;
        this.LJ = num2;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = list5;
        this.LJIIIIZZ = list6;
        this.LJIIIZ = list7;
        this.LJIIJ = d;
    }
}
