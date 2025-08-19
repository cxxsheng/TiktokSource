package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ice, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474650Ice {
    public final boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public JSONObject LJ;
    public String LJFF;
    public String LJI;
    public Long LJII;
    public Long LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;

    public C474650Ice() {
        this(false, null, null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C474650Ice)) {
            return false;
        }
        C474650Ice c474650Ice = (C474650Ice) obj;
        return this.LIZ == c474650Ice.LIZ && this.LIZIZ == c474650Ice.LIZIZ && this.LIZJ == c474650Ice.LIZJ && Intrinsics.areEqual(this.LIZLLL, c474650Ice.LIZLLL) && Intrinsics.areEqual(this.LJ, c474650Ice.LJ) && Intrinsics.areEqual(this.LJFF, c474650Ice.LJFF) && Intrinsics.areEqual(this.LJI, c474650Ice.LJI) && Intrinsics.areEqual(this.LJII, c474650Ice.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c474650Ice.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c474650Ice.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c474650Ice.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode2 = (((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LJII;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "PicCheckResult(isMockValue=" + this.LIZ + ", isSuccess=" + this.LIZIZ + ", isHit=" + this.LIZJ + ", result=" + this.LIZLLL + ", businessResult=" + this.LJ + ", algorithmOutput=" + this.LJFF + ", errMsg=" + this.LJI + ", duration=" + this.LJII + ", algorithmDuration=" + this.LJIIIIZZ + ", algorithmPkgVersion=" + this.LJIIIZ + ", strategyName=" + this.LJIIJ + ')';
    }

    public C474650Ice(boolean z, String str, String str2, int i) {
        String result;
        z = (i & 1) != 0 ? false : z;
        if ((i & 8) != 0) {
            result = "";
        } else {
            result = null;
        }
        String algorithmOutput = (i & 32) == 0 ? null : "";
        str = (i & 64) != 0 ? null : str;
        str2 = (i & 1024) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(algorithmOutput, "algorithmOutput");
        this.LIZ = z;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = result;
        this.LJ = null;
        this.LJFF = algorithmOutput;
        this.LJI = str;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = str2;
    }
}
