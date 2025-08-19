package X;

import com.ss.android.ugc.aweme.feed.mask.utils.CheckType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14AO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14AO {
    public boolean LIZ;
    public Boolean LIZIZ;
    public Long LIZJ;
    public boolean LIZLLL;
    public float LJ;
    public Integer LJFF;
    public String LJI;
    public String LJII;
    public CheckType LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;

    public C14AO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14AO)) {
            return false;
        }
        C14AO c14ao = (C14AO) obj;
        return this.LIZ == c14ao.LIZ && Intrinsics.areEqual(this.LIZIZ, c14ao.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14ao.LIZJ) && this.LIZLLL == c14ao.LIZLLL && Float.compare(this.LJ, c14ao.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c14ao.LJFF) && Intrinsics.areEqual(this.LJI, c14ao.LJI) && Intrinsics.areEqual(this.LJII, c14ao.LJII) && this.LJIIIIZZ == c14ao.LJIIIIZZ && Float.compare(this.LJIIIZ, c14ao.LJIIIZ) == 0 && Float.compare(this.LJIIJ, c14ao.LJIIJ) == 0;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        Integer num = this.LJFF;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        CheckType checkType = this.LJIIIIZZ;
        return ((((iHashCode3 + (checkType != null ? checkType.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31) + Float.floatToIntBits(this.LJIIJ);
    }

    public final String toString() {
        return "CheckResult(useStatic=" + this.LIZ + ", needDetection=" + this.LIZIZ + ", samplingInterval=" + this.LIZJ + ", isHide=" + this.LIZLLL + ", alpha=" + this.LJ + ", bottomLightInfoIndex=" + this.LJFF + ", checkMessage=" + this.LJI + ", brightFrom=" + this.LJII + ", triggerCheckType=" + this.LJIIIIZZ + ", heightRatio=" + this.LJIIIZ + ", luminance=" + this.LJIIJ + ')';
    }

    public C14AO(int i) {
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = -1.0f;
        this.LJFF = null;
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = null;
        this.LJIIIZ = 0.0f;
        this.LJIIJ = -1.0f;
    }
}
