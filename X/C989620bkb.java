package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989620bkb {

    @SerializedName("msg_id")
    public String LIZ;

    @SerializedName("action")
    public Integer LIZIZ;

    @SerializedName("type")
    public Integer LIZJ;

    @SerializedName("scenes")
    public List<Integer> LIZLLL;

    @SerializedName("force_refresh")
    public Integer LJ;

    @SerializedName("card_type")
    public Integer LJFF;

    @SerializedName("refresh_data")
    public String LJI;

    @SerializedName("expire_time")
    public Long LJII;

    @SerializedName("update_data")
    public C965410b7Y LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C989620bkb)) {
            return false;
        }
        C989620bkb c989620bkb = (C989620bkb) obj;
        return Intrinsics.areEqual(this.LIZ, c989620bkb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c989620bkb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c989620bkb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c989620bkb.LIZLLL) && Intrinsics.areEqual(this.LJ, c989620bkb.LJ) && Intrinsics.areEqual(this.LJFF, c989620bkb.LJFF) && Intrinsics.areEqual(this.LJI, c989620bkb.LJI) && Intrinsics.areEqual(this.LJII, c989620bkb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c989620bkb.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJII;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        C965410b7Y c965410b7Y = this.LJIIIIZZ;
        return iHashCode8 + (c965410b7Y != null ? c965410b7Y.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshStruct(msg_id=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", scenes=");
        sb.append(this.LIZLLL);
        sb.append(", forceRefresh=");
        sb.append(this.LJ);
        sb.append(", cardType=");
        sb.append(this.LJFF);
        sb.append(", refreshData=");
        sb.append(this.LJI);
        sb.append(", expireTime=");
        sb.append(this.LJII);
        sb.append(", updateData=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final Long LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final List<Integer> LJII() {
        return this.LIZLLL;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZJ;
    }

    public final C965410b7Y LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public C989620bkb() {
        this(null, null, -1, null, null, null, null, null, null);
    }

    public final void LJIIJ(String str) {
        this.LIZ = str;
    }

    public static C989620bkb LIZ(C989620bkb c989620bkb, String str) {
        return new C989620bkb(c989620bkb.LIZ, c989620bkb.LIZIZ, c989620bkb.LIZJ, c989620bkb.LIZLLL, c989620bkb.LJ, c989620bkb.LJFF, str, c989620bkb.LJII, c989620bkb.LJIIIIZZ);
    }

    public C989620bkb(String str, Integer num, Integer num2, List<Integer> list, Integer num3, Integer num4, String str2, Long l, C965410b7Y c965410b7Y) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = list;
        this.LJ = num3;
        this.LJFF = num4;
        this.LJI = str2;
        this.LJII = l;
        this.LJIIIIZZ = c965410b7Y;
    }
}
