package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NO {

    @SerializedName("days")
    public final int LIZ;

    @SerializedName("start")
    public final Long LIZIZ;

    @SerializedName("end")
    public final Long LIZJ;

    @SerializedName("level")
    public final String LIZLLL;

    @SerializedName("state")
    public final int LJ;

    @SerializedName("text")
    public final String LJFF;

    @SerializedName("recover_days")
    public final int LJI;

    @SerializedName("recover_need_days")
    public final int LJII;

    @SerializedName("text_styles")
    public final List<String> LJIIIIZZ;

    @SerializedName("simplify_text")
    public final String LJIIIZ;

    @SerializedName("recover_ddl")
    public final Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15NO)) {
            return false;
        }
        C15NO c15no = (C15NO) obj;
        return this.LIZ == c15no.LIZ && Intrinsics.areEqual(this.LIZIZ, c15no.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15no.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15no.LIZLLL) && this.LJ == c15no.LJ && Intrinsics.areEqual(this.LJFF, c15no.LJFF) && this.LJI == c15no.LJI && this.LJII == c15no.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c15no.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c15no.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c15no.LJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31;
        List<String> list = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJIIJ;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "StreakExtInfo(days=" + this.LIZ + ", start=" + this.LIZIZ + ", end=" + this.LIZJ + ", level=" + this.LIZLLL + ", state=" + this.LJ + ", text=" + this.LJFF + ", recoverDay=" + this.LJI + ", recoverNeedDays=" + this.LJII + ", textStyles=" + this.LJIIIIZZ + ", simplifyText=" + this.LJIIIZ + ", recoverDDL=" + this.LJIIJ + ')';
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LJIIJ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public final Long LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final List<String> LJIIJ() {
        return this.LJIIIIZZ;
    }

    public C15NO(int i, Long l, Long l2, String str, int i2, String str2, int i3, int i4, List<String> list, String str3, Integer num) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = str;
        this.LJ = i2;
        this.LJFF = str2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = list;
        this.LJIIIZ = str3;
        this.LJIIJ = num;
    }
}
