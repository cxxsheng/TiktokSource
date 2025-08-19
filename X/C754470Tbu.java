package X;

import com.ss.ugc.aweme.creative.VideoQualityMultiToOne;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754470Tbu {
    public String LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public VideoQualityMultiToOne LJFF;
    public boolean LJI;
    public String LJII;
    public C754640TcB LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    public C754470Tbu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C754470Tbu)) {
            return false;
        }
        C754470Tbu c754470Tbu = (C754470Tbu) obj;
        return Intrinsics.areEqual(this.LIZ, c754470Tbu.LIZ) && this.LIZIZ == c754470Tbu.LIZIZ && Intrinsics.areEqual(this.LIZJ, c754470Tbu.LIZJ) && this.LIZLLL == c754470Tbu.LIZLLL && Intrinsics.areEqual(this.LJ, c754470Tbu.LJ) && Intrinsics.areEqual(this.LJFF, c754470Tbu.LJFF) && this.LJI == c754470Tbu.LJI && Intrinsics.areEqual(this.LJII, c754470Tbu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c754470Tbu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c754470Tbu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c754470Tbu.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c754470Tbu.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VideoQualityMultiToOne videoQualityMultiToOne = this.LJFF;
        int iHashCode4 = (((((iHashCode3 + (videoQualityMultiToOne == null ? 0 : videoQualityMultiToOne.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31;
        C754640TcB c754640TcB = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (c754640TcB == null ? 0 : c754640TcB.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        return ((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "VideoQualityDowngradeKeyParams(compileResolution=" + this.LIZ + ", hasPreEditDowngrade=" + this.LIZIZ + ", preEditDowngradeReason=" + this.LIZJ + ", hasAfterEditDowngrade=" + this.LIZLLL + ", afterEditDowngradeReason=" + this.LJ + ", multiToOne=" + this.LJFF + ", hasPreEditSuper=" + this.LJI + ", packUuid=" + this.LJII + ", wyswygSize=" + this.LJIIIIZZ + ", lastRenderChange=" + this.LJIIIZ + ", templateId=" + this.LJIIJ + ", effectId=" + this.LJIIJJI + ')';
    }

    public C754470Tbu(int i) {
        this.LIZ = null;
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = false;
        this.LJII = "";
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = "";
        this.LJIIJJI = "";
    }
}
