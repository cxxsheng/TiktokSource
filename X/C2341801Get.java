package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Get, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341801Get {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public final C1GSS LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final Map<String, String> LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341801Get)) {
            return false;
        }
        C2341801Get c2341801Get = (C2341801Get) obj;
        return Intrinsics.areEqual(this.LIZ, c2341801Get.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2341801Get.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2341801Get.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2341801Get.LIZLLL) && this.LJ == c2341801Get.LJ && this.LJFF == c2341801Get.LJFF && this.LJI == c2341801Get.LJI && Intrinsics.areEqual(this.LJII, c2341801Get.LJII) && this.LJIIIIZZ == c2341801Get.LJIIIIZZ && this.LJIIIZ == c2341801Get.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2341801Get.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2341801Get.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31;
        Map<String, String> map = this.LJIIJJI;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "GoodsShelvesRequestParams(roomAggCardId=" + this.LIZ + ", locationPermission=" + this.LIZIZ + ", roomId=" + this.LIZJ + ", anchorId=" + this.LIZLLL + ", sourceType=" + this.LJ + ", tabId=" + this.LJFF + ", requestType=" + this.LJI + ", couponMigrationInfo=" + this.LJII + ", pageSize=" + this.LJIIIIZZ + ", firstPageSize=" + this.LJIIIZ + ", scene=" + this.LJIIJ + ", requestData=" + this.LJIIJJI + ')';
    }

    public C2341801Get(String str, String str2, String str3, String str4, int i, int i2, C1GSS couponMigrationInfo, int i3, int i4, Map map) {
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = 0;
        this.LJII = couponMigrationInfo;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = "click";
        this.LJIIJJI = map;
    }
}
