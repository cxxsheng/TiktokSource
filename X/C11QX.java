package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11QX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11QX {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final int LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final JSONObject LJIIIZ;
    public final JSONObject LJIIJ;

    public C11QX() {
        this(0, 0L, 0L, 0L, 0L, null, 0, false, null, null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11QX)) {
            return false;
        }
        C11QX c11qx = (C11QX) obj;
        return this.LIZ == c11qx.LIZ && this.LIZIZ == c11qx.LIZIZ && this.LIZJ == c11qx.LIZJ && this.LIZLLL == c11qx.LIZLLL && this.LJ == c11qx.LJ && Intrinsics.areEqual(this.LJFF, c11qx.LJFF) && this.LJI == c11qx.LJI && this.LJII == c11qx.LJII && this.LJIIIIZZ == c11qx.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c11qx.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c11qx.LJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJ;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str = this.LJFF;
        int iHashCode = (((((((i5 + (str == null ? 0 : str.hashCode())) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31;
        JSONObject jSONObject = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LJIIJ;
        return iHashCode2 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        return "GameDownloadInfo(status=" + this.LIZ + ", totalBytes=" + this.LIZIZ + ", currentBytes=" + this.LIZJ + ", realCurrentBytes=" + this.LIZLLL + ", downloadTime=" + this.LJ + ", fileName=" + this.LJFF + ", failStatus=" + this.LJI + ", onlyWifi=" + this.LJII + ", realPercent=" + this.LJIIIIZZ + ", reserveInfo=" + this.LJIIIZ + ", enableFeature=" + this.LJIIJ + ')';
    }

    public C11QX(int i, long j, long j2, long j3, long j4, String str, int i2, boolean z, JSONObject jSONObject, JSONObject jSONObject2, int i3) {
        long j5 = j;
        long j6 = j2;
        long j7 = j3;
        int i4 = i2;
        String str2 = str;
        JSONObject jSONObject3 = jSONObject2;
        JSONObject jSONObject4 = jSONObject;
        boolean z2 = z;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        j5 = (i3 & 2) != 0 ? -1L : j5;
        j6 = (i3 & 4) != 0 ? -1L : j6;
        j7 = (i3 & 8) != 0 ? -1L : j7;
        long j8 = (i3 & 16) == 0 ? j4 : -1L;
        str2 = (i3 & 32) != 0 ? null : str2;
        i4 = (i3 & 64) != 0 ? 0 : i4;
        z2 = (i3 & 128) != 0 ? false : z2;
        jSONObject4 = (i3 & 512) != 0 ? null : jSONObject4;
        jSONObject3 = (i3 & 1024) != 0 ? null : jSONObject3;
        this.LIZ = i5;
        this.LIZIZ = j5;
        this.LIZJ = j6;
        this.LIZLLL = j7;
        this.LJ = j8;
        this.LJFF = str2;
        this.LJI = i4;
        this.LJII = z2;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = jSONObject4;
        this.LJIIJ = jSONObject3;
    }
}
