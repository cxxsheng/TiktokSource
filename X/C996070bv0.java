package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996070bv0 {
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final C961590b1O LJII;
    public final Double LJIIIIZZ;
    public final Double LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C996070bv0() {
        this(null, 0 == true ? 1 : 0, 0.0f, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C996070bv0)) {
            return false;
        }
        C996070bv0 c996070bv0 = (C996070bv0) obj;
        return Intrinsics.areEqual(this.LIZ, c996070bv0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c996070bv0.LIZIZ) && Float.compare(this.LIZJ, c996070bv0.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c996070bv0.LIZLLL) && this.LJ == c996070bv0.LJ && this.LJFF == c996070bv0.LJFF && this.LJI == c996070bv0.LJI && Intrinsics.areEqual(this.LJII, c996070bv0.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c996070bv0.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c996070bv0.LJIIIZ) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C961590b1O c961590b1O = this.LJII;
        int iHashCode4 = (iHashCode3 + (c961590b1O == null ? 0 : c961590b1O.hashCode())) * 31;
        Double d = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.LJIIIZ;
        return (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
    }

    public final String toString() {
        return "TempoViewLoadConfig(loadTag=" + this.LIZ + ", exposureUniqueId=" + this.LIZIZ + ", fontScale=" + this.LIZJ + ", cacheKey=" + this.LIZLLL + ", isAsync=" + this.LJ + ", invisibleWhenAsyncLoad=" + this.LJFF + ", devRedirect=" + this.LJI + ", preloadOptions=" + this.LJII + ", presetHeight=" + this.LJIIIIZZ + ", presetWidth=" + this.LJIIIZ + ", debugLoadConfig=null)";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C996070bv0(String str, String str2, float f, String str3, boolean z, C961590b1O c961590b1O, int i) {
        boolean z2;
        C961590b1O c961590b1O2 = c961590b1O;
        boolean z3 = z;
        String str4 = str3;
        float f2 = f;
        String str5 = str2;
        String str6 = (i & 1) != 0 ? null : str;
        str5 = (i & 2) != 0 ? null : str5;
        f2 = (i & 4) != 0 ? 1.0f : f2;
        str4 = (i & 8) != 0 ? null : str4;
        z3 = (i & 16) != 0 ? false : z3;
        if ((i & 32) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(str6, str5, f2, str4, z3, z2, false, (i & 128) != 0 ? null : c961590b1O2, null, null);
    }

    public C996070bv0(String str, String str2, float f, String str3, boolean z, boolean z2, boolean z3, C961590b1O c961590b1O, Double d, Double d2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
        this.LIZLLL = str3;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = c961590b1O;
        this.LJIIIIZZ = d;
        this.LJIIIZ = d2;
    }
}
