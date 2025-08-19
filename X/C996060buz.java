package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0buz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996060buz {
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final boolean LJI;
    public final C961590b1O LJII;
    public final Double LJIIIIZZ;
    public final Double LJIIIZ;

    public C996060buz() {
        this(0.0f, null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C996060buz)) {
            return false;
        }
        C996060buz c996060buz = (C996060buz) obj;
        return Intrinsics.areEqual(this.LIZ, c996060buz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c996060buz.LIZIZ) && Float.compare(this.LIZJ, c996060buz.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c996060buz.LIZLLL) && this.LJ == c996060buz.LJ && this.LJFF == c996060buz.LJFF && this.LJI == c996060buz.LJI && Intrinsics.areEqual(this.LJII, c996060buz.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c996060buz.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c996060buz.LJIIIZ) && Intrinsics.areEqual((Object) null, (Object) null);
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
        return "LoadConfig(loadTag=" + this.LIZ + ", exposureUniqueId=" + this.LIZIZ + ", fontScale=" + this.LIZJ + ", cacheKey=" + this.LIZLLL + ", isAsync=" + this.LJ + ", invisibleWhenAsyncLoad=" + this.LJFF + ", devRedirect=" + this.LJI + ", preloadOptions=" + this.LJII + ", presetHeight=" + this.LJIIIIZZ + ", presetWidth=" + this.LJIIIZ + ", debugLoadConfig=null)";
    }

    public C996060buz(float f, String str, int i) {
        boolean z;
        f = (i & 4) != 0 ? 1.0f : f;
        str = (i & 8) != 0 ? null : str;
        if ((i & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = f;
        this.LIZLLL = str;
        this.LJ = false;
        this.LJFF = z;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
