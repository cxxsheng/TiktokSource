package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03WY, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WY {
    public String LIZ;

    @SerializedName("s_ts")
    public long LIZIZ;

    @SerializedName("p_t_a")
    public long LIZJ;

    @SerializedName("v_t")
    public long LIZLLL;

    @SerializedName("user_act")
    public int LJ;

    @SerializedName("type")
    public int LJFF;

    @SerializedName("score_infos")
    public String LJI;

    @SerializedName("custom")
    public Map<Object, ? extends Object> LJII;

    @SerializedName("is_dup")
    public int LJIIIIZZ;

    @SerializedName("aid")
    public String LJIIIZ;

    @SerializedName("mid")
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03WY)) {
            return false;
        }
        C03WY c03wy = (C03WY) obj;
        return Intrinsics.areEqual(this.LIZ, c03wy.LIZ) && this.LIZIZ == c03wy.LIZIZ && this.LIZJ == c03wy.LIZJ && this.LIZLLL == c03wy.LIZLLL && this.LJ == c03wy.LJ && this.LJFF == c03wy.LJFF && Intrinsics.areEqual(this.LJI, c03wy.LJI) && Intrinsics.areEqual(this.LJII, c03wy.LJII) && this.LJIIIIZZ == c03wy.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c03wy.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c03wy.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        int iHashCode2 = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        Map<Object, ? extends Object> map = this.LJII;
        int iHashCode3 = (((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "FeatureSequenceItem(id=" + this.LIZ + ", startPlayTime=" + this.LIZIZ + ", playTimeTotal=" + this.LIZJ + ", videoTime=" + this.LIZLLL + ", userAction=" + this.LJ + ", type=" + this.LJFF + ", scoreInfo=" + this.LJI + ", custom=" + this.LJII + ", isDup=" + this.LJIIIIZZ + ", aid=" + this.LJIIIZ + ", mid=" + this.LJIIJ + ')';
    }

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final Map<Object, Object> LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJ;
    }

    public final long LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public C03WY() {
        this("", 0L, 0L, 0L, 0, 0, "", MapsKt__MapsKt.emptyMap(), 0, "", "");
    }

    public final void LJIIJ(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIIJJI(Map<Object, ? extends Object> map) {
        this.LJII = map;
    }

    public final void LJIIL(int i) {
        this.LJIIIIZZ = i;
    }

    public final void LJIILIIL(String str) {
        this.LJIIJ = str;
    }

    public final void LJIILJJIL(long j) {
        this.LIZJ = j;
    }

    public final void LJIILL(String str) {
        this.LJI = str;
    }

    public final void LJIILLIIL(long j) {
        this.LIZIZ = j;
    }

    public final void LJIIZILJ(int i) {
        this.LJFF = i;
    }

    public final void LJIJ(int i) {
        this.LJ = i;
    }

    public final void LJIJI(long j) {
        this.LIZLLL = j;
    }

    public C03WY(String id, long j, long j2, long j3, int i, int i2, String str, Map<Object, ? extends Object> map, int i3, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = str;
        this.LJII = map;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = str2;
        this.LJIIJ = str3;
    }
}
